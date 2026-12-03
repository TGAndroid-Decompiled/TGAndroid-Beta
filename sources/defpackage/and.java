package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class and extends le9 {
    public final gh0 a;

    public and(gh0 gh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = gh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        wfd wfdVar;
        gh0 gh0Var = this.a;
        int i = gh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (wfdVar = (wfd) message.obj) != null) {
                wfdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || gh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                gh0Var.z = new su2(message.arg2, null, null);
                if (!gh0Var.A) {
                    TextUtils.isEmpty(gh0Var.l());
                }
                su2 su2Var = gh0Var.z;
                if (su2Var == null) {
                    su2Var = new su2(8, null, null);
                }
                gh0Var.o.a(su2Var);
                gh0Var.s(su2Var);
            } else if (i4 == 5) {
                su2 su2Var2 = gh0Var.z;
                if (su2Var2 == null) {
                    su2Var2 = new su2(8, null, null);
                }
                gh0Var.o.a(su2Var2);
                gh0Var.s(su2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                su2 su2Var3 = new su2(message.arg2, pendingIntent2, null);
                gh0Var.o.a(su2Var3);
                gh0Var.s(su2Var3);
            } else if (i4 == 6) {
                gh0Var.A(5, null);
                gw8 gw8Var = gh0Var.t;
                if (gw8Var != null) {
                    ((v35) gw8Var.b).onConnectionSuspended(message.arg2);
                }
                gh0Var.t(message.arg2);
                gh0Var.y(5, 1, null);
            } else if (i4 == 2 && !gh0Var.q()) {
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
                    gh0 gh0Var2 = wfdVar3.f;
                    int i6 = wfdVar3.d;
                    if (i6 == 0) {
                        if (!wfdVar3.a()) {
                            gh0Var2.A(1, null);
                            wfdVar3.b(new su2(8, null, null));
                        }
                    } else {
                        gh0Var2.A(1, null);
                        Bundle bundle = wfdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        wfdVar3.b(new su2(i6, pendingIntent, null));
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
