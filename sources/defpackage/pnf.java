package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class pnf extends lq9 {
    public final aj0 a;

    public pnf(aj0 aj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = aj0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        rgf rgfVar;
        aj0 aj0Var = this.a;
        int i = aj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (rgfVar = (rgf) message.obj) != null) {
                rgfVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || aj0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                aj0Var.z = new nx2(message.arg2, null, null);
                if (!aj0Var.A) {
                    TextUtils.isEmpty(aj0Var.l());
                }
                nx2 nx2Var = aj0Var.z;
                if (nx2Var == null) {
                    nx2Var = new nx2(8, null, null);
                }
                aj0Var.o.a(nx2Var);
                aj0Var.s(nx2Var);
            } else if (i4 == 5) {
                nx2 nx2Var2 = aj0Var.z;
                if (nx2Var2 == null) {
                    nx2Var2 = new nx2(8, null, null);
                }
                aj0Var.o.a(nx2Var2);
                aj0Var.s(nx2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                nx2 nx2Var3 = new nx2(message.arg2, pendingIntent2, null);
                aj0Var.o.a(nx2Var3);
                aj0Var.s(nx2Var3);
            } else if (i4 == 6) {
                aj0Var.A(5, null);
                g9a g9aVar = aj0Var.t;
                if (g9aVar != null) {
                    ((yb5) g9aVar.b).onConnectionSuspended(message.arg2);
                }
                aj0Var.t(message.arg2);
                aj0Var.y(5, 1, null);
            } else if (i4 == 2 && !aj0Var.q()) {
                rgf rgfVar2 = (rgf) message.obj;
                if (rgfVar2 != null) {
                    rgfVar2.c();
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
                rgf rgfVar3 = (rgf) message.obj;
                synchronized (rgfVar3) {
                    bool = rgfVar3.a;
                    if (rgfVar3.b) {
                        String obj2 = rgfVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    aj0 aj0Var2 = rgfVar3.f;
                    int i6 = rgfVar3.d;
                    if (i6 == 0) {
                        if (!rgfVar3.a()) {
                            aj0Var2.A(1, null);
                            rgfVar3.b(new nx2(8, null, null));
                        }
                    } else {
                        aj0Var2.A(1, null);
                        Bundle bundle = rgfVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        rgfVar3.b(new nx2(i6, pendingIntent, null));
                    }
                }
                synchronized (rgfVar3) {
                    rgfVar3.b = true;
                }
                rgfVar3.c();
            }
        } else {
            rgf rgfVar4 = (rgf) message.obj;
            if (rgfVar4 != null) {
                rgfVar4.c();
            }
        }
    }
}
