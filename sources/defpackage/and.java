package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class and extends ke9 {
    public final fh0 a;

    public and(fh0 fh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = fh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        wfd wfdVar;
        fh0 fh0Var = this.a;
        int i = fh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (wfdVar = (wfd) message.obj) != null) {
                wfdVar.c();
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
                fw8 fw8Var = fh0Var.t;
                if (fw8Var != null) {
                    ((t35) fw8Var.b).onConnectionSuspended(message.arg2);
                }
                fh0Var.t(message.arg2);
                fh0Var.y(5, 1, null);
            } else if (i4 == 2 && !fh0Var.q()) {
                wfd wfdVar2 = (wfd) message.obj;
                if (wfdVar2 != null) {
                    wfdVar2.c();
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
                wfd wfdVar3 = (wfd) message.obj;
                synchronized (wfdVar3) {
                    bool = wfdVar3.a;
                    if (wfdVar3.b) {
                        String obj2 = wfdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    fh0 fh0Var2 = wfdVar3.f;
                    int i6 = wfdVar3.d;
                    if (i6 == 0) {
                        if (!wfdVar3.a()) {
                            fh0Var2.A(1, null);
                            wfdVar3.b(new ru2(8, null, null));
                        }
                    } else {
                        fh0Var2.A(1, null);
                        Bundle bundle = wfdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        wfdVar3.b(new ru2(i6, pendingIntent, null));
                    }
                }
                synchronized (wfdVar3) {
                    wfdVar3.b = true;
                }
                wfdVar3.c();
            }
        } else {
            wfd wfdVar4 = (wfd) message.obj;
            if (wfdVar4 != null) {
                wfdVar4.c();
            }
        }
    }
}
