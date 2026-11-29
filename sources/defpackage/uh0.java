package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class uh0 extends mq4 {
    public int P = -1;

    public final boolean w(int i, String[] strArr, int[] iArr) {
        boolean z;
        String M0;
        if (iArr == null) {
            iArr = new int[0];
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            z = true;
        } else {
            z = false;
        }
        if (i == 104) {
            if (z) {
                db5 db5Var = db5.s5;
                if (db5Var != null) {
                    db5Var.r1.callOnClick();
                    return true;
                }
            } else {
                y(2131624117, nd6.M0(2131742905, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624118, nd6.M0(2131747001, null));
                    return false;
                }
                rw2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = op7.z4;
                    int i3 = op7.y4;
                    if (i == 2) {
                        op7 e = op7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        op7 e2 = op7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624117, nd6.M0(2131747003, null));
                }
            } else {
                int min = Math.min(strArr.length, iArr.length);
                boolean z2 = true;
                boolean z3 = true;
                for (int i4 = 0; i4 < min; i4++) {
                    if ("android.permission.RECORD_AUDIO".equals(strArr[i4])) {
                        if (iArr[i4] == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else if ("android.permission.CAMERA".equals(strArr[i4])) {
                        if (iArr[i4] == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (i == 150 && (!z2 || !z3)) {
                    y(2131624117, nd6.M0(2131747004, null));
                    return true;
                } else if (!z2) {
                    y(2131624121, nd6.M0(2131747006, null));
                    return true;
                } else if (!z3) {
                    y(2131624117, nd6.M0(2131747003, null));
                    return true;
                } else {
                    if (rha.v0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = nd6.M0(2131746996, null);
            } else {
                M0 = nd6.M0(2131746994, null);
            }
            y(2131624119, M0);
            return true;
        } else {
            dp5.z().e(null);
            return true;
        }
        return true;
    }

    public final ie x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = brb.L5;
        alertDialog$Builder.l(i, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder S2 = hm.S2(str);
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        alertDialog$Builder.j(nd6.M0(2131746995, null), new zg0(this, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        return ieVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
