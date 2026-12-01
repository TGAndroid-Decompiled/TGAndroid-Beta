package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class off implements Handler.Callback {
    public final byte a;
    public final Object b;

    public off(Object obj, byte b) {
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
        uhf uhfVar = (uhf) this.b;
        synchronized (uhfVar) {
            SparseArray sparseArray = uhfVar.e;
            mlf mlfVar = (mlf) sparseArray.get(i);
            if (mlfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            uhfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                mlfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (mlfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        mlfVar.b(null);
                        return true;
                    }
                    mlfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    mlfVar.b(bundle);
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
                    sjf sjfVar = (sjf) this.b;
                    synchronized (sjfVar.a) {
                        gdf gdfVar = (gdf) message.obj;
                        qff qffVar = (qff) sjfVar.a.get(gdfVar);
                        if (qffVar != null && qffVar.b == 3) {
                            String valueOf = String.valueOf(gdfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = qffVar.f;
                            if (componentName == null) {
                                gdfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = gdfVar.b;
                                x1f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            qffVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    sjf sjfVar2 = (sjf) this.b;
                    synchronized (sjfVar2.a) {
                        gdf gdfVar2 = (gdf) message.obj;
                        qff qffVar2 = (qff) sjfVar2.a.get(gdfVar2);
                        if (qffVar2 != null && qffVar2.a.isEmpty()) {
                            if (qffVar2.c) {
                                gdf gdfVar3 = qffVar2.e;
                                sjf sjfVar3 = qffVar2.h;
                                sjfVar3.c.removeMessages(1, gdfVar3);
                                sjfVar3.d.Q(sjfVar3.b, qffVar2);
                                qffVar2.c = false;
                                qffVar2.b = (byte) 2;
                            }
                            sjfVar2.a.remove(gdfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
