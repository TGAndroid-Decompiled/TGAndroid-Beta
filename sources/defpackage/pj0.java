package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class pj0 extends hy4 {
    public int S = -1;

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
                yl5 yl5Var = yl5.r5;
                if (yl5Var != null) {
                    yl5Var.q1.callOnClick();
                    return true;
                }
            } else {
                y(2131624137, xo6.M0(2131742727, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624138, xo6.M0(2131746868, null));
                    return false;
                }
                j03.r(this.S).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = j38.F4;
                    int i3 = j38.E4;
                    if (i == 2) {
                        j38 e = j38.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        j38 e2 = j38.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624137, xo6.M0(2131746870, null));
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
                    y(2131624137, xo6.M0(2131746871, null));
                    return true;
                } else if (!z2) {
                    y(2131624141, xo6.M0(2131746873, null));
                    return true;
                } else if (!z3) {
                    y(2131624137, xo6.M0(2131746870, null));
                    return true;
                } else {
                    if (yxa.t0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = xo6.M0(2131746863, null);
            } else {
                M0 = xo6.M0(2131746861, null);
            }
            y(2131624139, M0);
            return true;
        } else {
            wz5.z().e(null);
            return true;
        }
        return true;
    }

    public final ef x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = l8c.F5;
        alertDialog$Builder.l(i, 72, l8c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder W2 = cn.W2(str);
        ef efVar = alertDialog$Builder.a;
        efVar.X = W2;
        alertDialog$Builder.j(xo6.M0(2131746862, null), new wg0(this, (byte) 3));
        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
        return efVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
