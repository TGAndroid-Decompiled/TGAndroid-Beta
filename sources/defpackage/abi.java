package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class abi implements Handler.Callback {
    public final byte a;
    public final Object b;

    public abi(Object obj, byte b) {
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
        fdi fdiVar = (fdi) this.b;
        synchronized (fdiVar) {
            SparseArray sparseArray = fdiVar.e;
            ygi ygiVar = (ygi) sparseArray.get(i);
            if (ygiVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            fdiVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                ygiVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (ygiVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        ygiVar.b(null);
                        return true;
                    }
                    ygiVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ygiVar.b(bundle);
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
                    efi efiVar = (efi) this.b;
                    synchronized (efiVar.a) {
                        s8i s8iVar = (s8i) message.obj;
                        cbi cbiVar = (cbi) efiVar.a.get(s8iVar);
                        if (cbiVar != null && cbiVar.b == 3) {
                            String valueOf = String.valueOf(s8iVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = cbiVar.f;
                            if (componentName == null) {
                                s8iVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = s8iVar.b;
                                ryh.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            cbiVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    efi efiVar2 = (efi) this.b;
                    synchronized (efiVar2.a) {
                        s8i s8iVar2 = (s8i) message.obj;
                        cbi cbiVar2 = (cbi) efiVar2.a.get(s8iVar2);
                        if (cbiVar2 != null && cbiVar2.a.isEmpty()) {
                            if (cbiVar2.c) {
                                s8i s8iVar3 = cbiVar2.e;
                                efi efiVar3 = cbiVar2.h;
                                efiVar3.c.removeMessages(1, s8iVar3);
                                efiVar3.d.Q(efiVar3.b, cbiVar2);
                                cbiVar2.c = false;
                                cbiVar2.b = (byte) 2;
                            }
                            efiVar2.a.remove(s8iVar2);
                        }
                    }
                }
                return true;
        }
    }
}
