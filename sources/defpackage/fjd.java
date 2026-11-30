package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class fjd extends jb9 {
    public final hg0 a;

    public fjd(hg0 hg0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = hg0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        bcd bcdVar;
        hg0 hg0Var = this.a;
        int i = hg0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (bcdVar = (bcd) message.obj) != null) {
                bcdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || hg0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                hg0Var.z = new ft2(message.arg2, null, null);
                if (!hg0Var.A) {
                    TextUtils.isEmpty(hg0Var.l());
                }
                ft2 ft2Var = hg0Var.z;
                if (ft2Var == null) {
                    ft2Var = new ft2(8, null, null);
                }
                hg0Var.o.a(ft2Var);
                hg0Var.s(ft2Var);
            } else if (i4 == 5) {
                ft2 ft2Var2 = hg0Var.z;
                if (ft2Var2 == null) {
                    ft2Var2 = new ft2(8, null, null);
                }
                hg0Var.o.a(ft2Var2);
                hg0Var.s(ft2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                ft2 ft2Var3 = new ft2(message.arg2, pendingIntent2, null);
                hg0Var.o.a(ft2Var3);
                hg0Var.s(ft2Var3);
            } else if (i4 == 6) {
                hg0Var.A(5, null);
                r29 r29Var = hg0Var.t;
                if (r29Var != null) {
                    ((h15) r29Var.b).onConnectionSuspended(message.arg2);
                }
                hg0Var.t(message.arg2);
                hg0Var.y(5, 1, null);
            } else if (i4 == 2 && !hg0Var.q()) {
                bcd bcdVar2 = (bcd) message.obj;
                if (bcdVar2 != null) {
                    bcdVar2.c();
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
                bcd bcdVar3 = (bcd) message.obj;
                synchronized (bcdVar3) {
                    bool = bcdVar3.a;
                    if (bcdVar3.b) {
                        String obj2 = bcdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    hg0 hg0Var2 = bcdVar3.f;
                    int i6 = bcdVar3.d;
                    if (i6 == 0) {
                        if (!bcdVar3.a()) {
                            hg0Var2.A(1, null);
                            bcdVar3.b(new ft2(8, null, null));
                        }
                    } else {
                        hg0Var2.A(1, null);
                        Bundle bundle = bcdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        bcdVar3.b(new ft2(i6, pendingIntent, null));
                    }
                }
                synchronized (bcdVar3) {
                    bcdVar3.b = true;
                }
                bcdVar3.c();
            }
        } else {
            bcd bcdVar4 = (bcd) message.obj;
            if (bcdVar4 != null) {
                bcdVar4.c();
            }
        }
    }
}
