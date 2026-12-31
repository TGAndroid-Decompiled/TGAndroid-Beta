package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class nii implements Handler.Callback {
    public final byte a;
    public final Object b;

    public nii(Object obj, byte b) {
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
        ski skiVar = (ski) this.b;
        synchronized (skiVar) {
            SparseArray sparseArray = skiVar.e;
            joi joiVar = (joi) sparseArray.get(i);
            if (joiVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            skiVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                joiVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (joiVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        joiVar.b(null);
                        return true;
                    }
                    joiVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    joiVar.b(bundle);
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
                    pmi pmiVar = (pmi) this.b;
                    synchronized (pmiVar.a) {
                        fgi fgiVar = (fgi) message.obj;
                        pii piiVar = (pii) pmiVar.a.get(fgiVar);
                        if (piiVar != null && piiVar.b == 3) {
                            String valueOf = String.valueOf(fgiVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = piiVar.f;
                            if (componentName == null) {
                                fgiVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = fgiVar.b;
                                z6i.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            piiVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    pmi pmiVar2 = (pmi) this.b;
                    synchronized (pmiVar2.a) {
                        fgi fgiVar2 = (fgi) message.obj;
                        pii piiVar2 = (pii) pmiVar2.a.get(fgiVar2);
                        if (piiVar2 != null && piiVar2.a.isEmpty()) {
                            if (piiVar2.c) {
                                fgi fgiVar3 = piiVar2.e;
                                pmi pmiVar3 = piiVar2.h;
                                pmiVar3.c.removeMessages(1, fgiVar3);
                                pmiVar3.d.v(pmiVar3.b, piiVar2);
                                piiVar2.c = false;
                                piiVar2.b = (byte) 2;
                            }
                            pmiVar2.a.remove(fgiVar2);
                        }
                    }
                }
                return true;
        }
    }
}
