package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class vod extends ag9 {
    public final kh0 a;

    public vod(kh0 kh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = kh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        rhd rhdVar;
        kh0 kh0Var = this.a;
        int i = kh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (rhdVar = (rhd) message.obj) != null) {
                rhdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || kh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                kh0Var.z = new wu2(message.arg2, null, null);
                if (!kh0Var.A) {
                    TextUtils.isEmpty(kh0Var.l());
                }
                wu2 wu2Var = kh0Var.z;
                if (wu2Var == null) {
                    wu2Var = new wu2(8, null, null);
                }
                kh0Var.o.a(wu2Var);
                kh0Var.s(wu2Var);
            } else if (i4 == 5) {
                wu2 wu2Var2 = kh0Var.z;
                if (wu2Var2 == null) {
                    wu2Var2 = new wu2(8, null, null);
                }
                kh0Var.o.a(wu2Var2);
                kh0Var.s(wu2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                wu2 wu2Var3 = new wu2(message.arg2, pendingIntent2, null);
                kh0Var.o.a(wu2Var3);
                kh0Var.s(wu2Var3);
            } else if (i4 == 6) {
                kh0Var.A(5, null);
                n59 n59Var = kh0Var.t;
                if (n59Var != null) {
                    ((j45) n59Var.b).onConnectionSuspended(message.arg2);
                }
                kh0Var.t(message.arg2);
                kh0Var.y(5, 1, null);
            } else if (i4 == 2 && !kh0Var.q()) {
                rhd rhdVar2 = (rhd) message.obj;
                if (rhdVar2 != null) {
                    rhdVar2.c();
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
                rhd rhdVar3 = (rhd) message.obj;
                synchronized (rhdVar3) {
                    bool = rhdVar3.a;
                    if (rhdVar3.b) {
                        String obj2 = rhdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    kh0 kh0Var2 = rhdVar3.f;
                    int i6 = rhdVar3.d;
                    if (i6 == 0) {
                        if (!rhdVar3.a()) {
                            kh0Var2.A(1, null);
                            rhdVar3.b(new wu2(8, null, null));
                        }
                    } else {
                        kh0Var2.A(1, null);
                        Bundle bundle = rhdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        rhdVar3.b(new wu2(i6, pendingIntent, null));
                    }
                }
                synchronized (rhdVar3) {
                    rhdVar3.b = true;
                }
                rhdVar3.c();
            }
        } else {
            rhd rhdVar4 = (rhd) message.obj;
            if (rhdVar4 != null) {
                rhdVar4.c();
            }
        }
    }
}
