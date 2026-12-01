package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class bmd extends vd9 {
    public final sg0 a;

    public bmd(sg0 sg0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = sg0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        xed xedVar;
        sg0 sg0Var = this.a;
        int i = sg0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (xedVar = (xed) message.obj) != null) {
                xedVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || sg0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                sg0Var.z = new zt2(message.arg2, null, null);
                if (!sg0Var.A) {
                    TextUtils.isEmpty(sg0Var.l());
                }
                zt2 zt2Var = sg0Var.z;
                if (zt2Var == null) {
                    zt2Var = new zt2(8, null, null);
                }
                sg0Var.o.a(zt2Var);
                sg0Var.s(zt2Var);
            } else if (i4 == 5) {
                zt2 zt2Var2 = sg0Var.z;
                if (zt2Var2 == null) {
                    zt2Var2 = new zt2(8, null, null);
                }
                sg0Var.o.a(zt2Var2);
                sg0Var.s(zt2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                zt2 zt2Var3 = new zt2(message.arg2, pendingIntent2, null);
                sg0Var.o.a(zt2Var3);
                sg0Var.s(zt2Var3);
            } else if (i4 == 6) {
                sg0Var.A(5, null);
                bc9 bc9Var = sg0Var.t;
                if (bc9Var != null) {
                    ((z25) bc9Var.b).onConnectionSuspended(message.arg2);
                }
                sg0Var.t(message.arg2);
                sg0Var.y(5, 1, null);
            } else if (i4 == 2 && !sg0Var.q()) {
                xed xedVar2 = (xed) message.obj;
                if (xedVar2 != null) {
                    xedVar2.c();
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
                xed xedVar3 = (xed) message.obj;
                synchronized (xedVar3) {
                    bool = xedVar3.a;
                    if (xedVar3.b) {
                        String obj2 = xedVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    sg0 sg0Var2 = xedVar3.f;
                    int i6 = xedVar3.d;
                    if (i6 == 0) {
                        if (!xedVar3.a()) {
                            sg0Var2.A(1, null);
                            xedVar3.b(new zt2(8, null, null));
                        }
                    } else {
                        sg0Var2.A(1, null);
                        Bundle bundle = xedVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        xedVar3.b(new zt2(i6, pendingIntent, null));
                    }
                }
                synchronized (xedVar3) {
                    xedVar3.b = true;
                }
                xedVar3.c();
            }
        } else {
            xed xedVar4 = (xed) message.obj;
            if (xedVar4 != null) {
                xedVar4.c();
            }
        }
    }
}
