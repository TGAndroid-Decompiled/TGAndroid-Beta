package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class bnd extends le9 {
    public final fh0 a;

    public bnd(fh0 fh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = fh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        xfd xfdVar;
        fh0 fh0Var = this.a;
        int i = fh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (xfdVar = (xfd) message.obj) != null) {
                xfdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || fh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                fh0Var.z = new ru2(message.arg2, null, null);
                if (!fh0Var.A) {
                    TextUtils.isEmpty(fh0Var.l());
                }
                ru2 ru2Var = fh0Var.z;
                if (ru2Var == null) {
                    ru2Var = new ru2(8, null, null);
                }
                fh0Var.o.a(ru2Var);
                fh0Var.s(ru2Var);
            } else if (i4 == 5) {
                ru2 ru2Var2 = fh0Var.z;
                if (ru2Var2 == null) {
                    ru2Var2 = new ru2(8, null, null);
                }
                fh0Var.o.a(ru2Var2);
                fh0Var.s(ru2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                ru2 ru2Var3 = new ru2(message.arg2, pendingIntent2, null);
                fh0Var.o.a(ru2Var3);
                fh0Var.s(ru2Var3);
            } else if (i4 == 6) {
                fh0Var.A(5, null);
                gw8 gw8Var = fh0Var.t;
                if (gw8Var != null) {
                    ((u35) gw8Var.b).onConnectionSuspended(message.arg2);
                }
                fh0Var.t(message.arg2);
                fh0Var.y(5, 1, null);
            } else if (i4 == 2 && !fh0Var.q()) {
                xfd xfdVar2 = (xfd) message.obj;
                if (xfdVar2 != null) {
                    xfdVar2.c();
                }
            } else {
                int i5 = message.what;
                if (i5 != 2 && i5 != 1 && i5 != 7) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i5);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                    return;
                }
                xfd xfdVar3 = (xfd) message.obj;
                synchronized (xfdVar3) {
                    bool = xfdVar3.a;
                    if (xfdVar3.b) {
                        String obj2 = xfdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    fh0 fh0Var2 = xfdVar3.f;
                    int i6 = xfdVar3.d;
                    if (i6 == 0) {
                        if (!xfdVar3.a()) {
                            fh0Var2.A(1, null);
                            xfdVar3.b(new ru2(8, null, null));
                        }
                    } else {
                        fh0Var2.A(1, null);
                        Bundle bundle = xfdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        xfdVar3.b(new ru2(i6, pendingIntent, null));
                    }
                }
                synchronized (xfdVar3) {
                    xfdVar3.b = true;
                }
                xfdVar3.c();
            }
        } else {
            xfd xfdVar4 = (xfd) message.obj;
            if (xfdVar4 != null) {
                xfdVar4.c();
            }
        }
    }
}
