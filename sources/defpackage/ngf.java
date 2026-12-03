package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class ngf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public ngf(Object obj, byte b) {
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
        tif tifVar = (tif) this.b;
        synchronized (tifVar) {
            SparseArray sparseArray = tifVar.e;
            lmf lmfVar = (lmf) sparseArray.get(i);
            if (lmfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            tifVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                lmfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (lmfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        lmfVar.b(null);
                        return true;
                    }
                    lmfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    lmfVar.b(bundle);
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
                    rkf rkfVar = (rkf) this.b;
                    synchronized (rkfVar.a) {
                        fef fefVar = (fef) message.obj;
                        pgf pgfVar = (pgf) rkfVar.a.get(fefVar);
                        if (pgfVar != null && pgfVar.b == 3) {
                            String valueOf = String.valueOf(fefVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = pgfVar.f;
                            if (componentName == null) {
                                fefVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = fefVar.b;
                                u2f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            pgfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    rkf rkfVar2 = (rkf) this.b;
                    synchronized (rkfVar2.a) {
                        fef fefVar2 = (fef) message.obj;
                        pgf pgfVar2 = (pgf) rkfVar2.a.get(fefVar2);
                        if (pgfVar2 != null && pgfVar2.a.isEmpty()) {
                            if (pgfVar2.c) {
                                fef fefVar3 = pgfVar2.e;
                                rkf rkfVar3 = pgfVar2.h;
                                rkfVar3.c.removeMessages(1, fefVar3);
                                rkfVar3.d.L(rkfVar3.b, pgfVar2);
                                pgfVar2.c = false;
                                pgfVar2.b = (byte) 2;
                            }
                            rkfVar2.a.remove(fefVar2);
                        }
                    }
                }
                return true;
        }
    }
}
