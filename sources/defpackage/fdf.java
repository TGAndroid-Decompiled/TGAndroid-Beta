package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class fdf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public fdf(Object obj, byte b) {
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
        lff lffVar = (lff) this.b;
        synchronized (lffVar) {
            SparseArray sparseArray = lffVar.e;
            djf djfVar = (djf) sparseArray.get(i);
            if (djfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            lffVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                djfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (djfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        djfVar.b(null);
                        return true;
                    }
                    djfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    djfVar.b(bundle);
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
                    jhf jhfVar = (jhf) this.b;
                    synchronized (jhfVar.a) {
                        xaf xafVar = (xaf) message.obj;
                        hdf hdfVar = (hdf) jhfVar.a.get(xafVar);
                        if (hdfVar != null && hdfVar.b == 3) {
                            String valueOf = String.valueOf(xafVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = hdfVar.f;
                            if (componentName == null) {
                                xafVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = xafVar.b;
                                hze.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            hdfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    jhf jhfVar2 = (jhf) this.b;
                    synchronized (jhfVar2.a) {
                        xaf xafVar2 = (xaf) message.obj;
                        hdf hdfVar2 = (hdf) jhfVar2.a.get(xafVar2);
                        if (hdfVar2 != null && hdfVar2.a.isEmpty()) {
                            if (hdfVar2.c) {
                                xaf xafVar3 = hdfVar2.e;
                                jhf jhfVar3 = hdfVar2.h;
                                jhfVar3.c.removeMessages(1, xafVar3);
                                jhfVar3.d.K(jhfVar3.b, hdfVar2);
                                hdfVar2.c = false;
                                hdfVar2.b = (byte) 2;
                            }
                            jhfVar2.a.remove(xafVar2);
                        }
                    }
                }
                return true;
        }
    }
}
