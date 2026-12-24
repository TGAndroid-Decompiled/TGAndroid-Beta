package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class di0 extends ht4 {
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
                jg5 jg5Var = jg5.o5;
                if (jg5Var != null) {
                    jg5Var.n1.callOnClick();
                    return true;
                }
            } else {
                y(2131624121, wi6.M0(2131742758, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624122, wi6.M0(2131746899, null));
                    return false;
                }
                yx2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = xw7.E4;
                    int i3 = xw7.D4;
                    if (i == 2) {
                        xw7 e = xw7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        xw7 e2 = xw7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624121, wi6.M0(2131746901, null));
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
                    y(2131624121, wi6.M0(2131746902, null));
                    return true;
                } else if (!z2) {
                    y(2131624125, wi6.M0(2131746904, null));
                    return true;
                } else if (!z3) {
                    y(2131624121, wi6.M0(2131746901, null));
                    return true;
                } else {
                    if (hqa.t0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = wi6.M0(2131746894, null);
            } else {
                M0 = wi6.M0(2131746892, null);
            }
            y(2131624123, M0);
            return true;
        } else {
            fu5.z().e(null);
            return true;
        }
        return true;
    }

    public final de x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = p0c.F5;
        alertDialog$Builder.l(i, 72, p0c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder W2 = bm.W2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = W2;
        alertDialog$Builder.j(wi6.M0(2131746893, null), new mh0(this, (byte) 1));
        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
        return deVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
