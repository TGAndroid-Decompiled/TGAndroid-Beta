package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class tcf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public tcf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        zef zefVar = (zef) this.b;
        synchronized (zefVar) {
            SparseArray sparseArray = zefVar.e;
            rif rifVar = (rif) sparseArray.get(i);
            if (rifVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            zefVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                rifVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (rifVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        rifVar.b(null);
                        return true;
                    }
                    rifVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    rifVar.b(bundle);
                    return true;
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        return false;
                    }
                    xgf xgfVar = (xgf) this.b;
                    synchronized (xgfVar.a) {
                        laf lafVar = (laf) message.obj;
                        vcf vcfVar = (vcf) xgfVar.a.get(lafVar);
                        if (vcfVar != null && vcfVar.b == 3) {
                            String valueOf = String.valueOf(lafVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = vcfVar.f;
                            if (componentName == null) {
                                lafVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = lafVar.b;
                                vye.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            vcfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    xgf xgfVar2 = (xgf) this.b;
                    synchronized (xgfVar2.a) {
                        laf lafVar2 = (laf) message.obj;
                        vcf vcfVar2 = (vcf) xgfVar2.a.get(lafVar2);
                        if (vcfVar2 != null && vcfVar2.a.isEmpty()) {
                            if (vcfVar2.c) {
                                laf lafVar3 = vcfVar2.e;
                                xgf xgfVar3 = vcfVar2.h;
                                xgfVar3.c.removeMessages(1, lafVar3);
                                xgfVar3.d.K(xgfVar3.b, vcfVar2);
                                vcfVar2.c = false;
                                vcfVar2.b = (byte) 2;
                            }
                            xgfVar2.a.remove(lafVar2);
                        }
                    }
                }
                return true;
        }
    }
}
