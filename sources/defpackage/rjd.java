package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class rjd extends tb9 {
    public final ih0 a;

    public rjd(ih0 ih0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = ih0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        ocd ocdVar;
        ih0 ih0Var = this.a;
        int i = ih0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (ocdVar = (ocd) message.obj) != null) {
                ocdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || ih0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                ih0Var.z = new cu2(message.arg2, null, null);
                if (!ih0Var.A) {
                    TextUtils.isEmpty(ih0Var.l());
                }
                cu2 cu2Var = ih0Var.z;
                if (cu2Var == null) {
                    cu2Var = new cu2(8, null, null);
                }
                ih0Var.o.a(cu2Var);
                ih0Var.s(cu2Var);
            } else if (i4 == 5) {
                cu2 cu2Var2 = ih0Var.z;
                if (cu2Var2 == null) {
                    cu2Var2 = new cu2(8, null, null);
                }
                ih0Var.o.a(cu2Var2);
                ih0Var.s(cu2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                cu2 cu2Var3 = new cu2(message.arg2, pendingIntent2, null);
                ih0Var.o.a(cu2Var3);
                ih0Var.s(cu2Var3);
            } else if (i4 == 6) {
                ih0Var.A(5, null);
                ha9 ha9Var = ih0Var.t;
                if (ha9Var != null) {
                    ((c25) ha9Var.b).onConnectionSuspended(message.arg2);
                }
                ih0Var.t(message.arg2);
                ih0Var.y(5, 1, null);
            } else if (i4 == 2 && !ih0Var.q()) {
                ocd ocdVar2 = (ocd) message.obj;
                if (ocdVar2 != null) {
                    ocdVar2.c();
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
                ocd ocdVar3 = (ocd) message.obj;
                synchronized (ocdVar3) {
                    bool = ocdVar3.a;
                    if (ocdVar3.b) {
                        String obj2 = ocdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    ih0 ih0Var2 = ocdVar3.f;
                    int i6 = ocdVar3.d;
                    if (i6 == 0) {
                        if (!ocdVar3.a()) {
                            ih0Var2.A(1, null);
                            ocdVar3.b(new cu2(8, null, null));
                        }
                    } else {
                        ih0Var2.A(1, null);
                        Bundle bundle = ocdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        ocdVar3.b(new cu2(i6, pendingIntent, null));
                    }
                }
                synchronized (ocdVar3) {
                    ocdVar3.b = true;
                }
                ocdVar3.c();
            }
        } else {
            ocd ocdVar4 = (ocd) message.obj;
            if (ocdVar4 != null) {
                ocdVar4.c();
            }
        }
    }
}
