package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class pi0 extends dx4 {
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
                rk5 rk5Var = rk5.r5;
                if (rk5Var != null) {
                    rk5Var.q1.callOnClick();
                    return true;
                }
            } else {
                y(2131624136, on6.M0(2131742803, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624137, on6.M0(2131746912, null));
                    return false;
                }
                gz2.r(this.S).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = v18.B4;
                    int i3 = v18.A4;
                    if (i == 2) {
                        v18 e = v18.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        v18 e2 = v18.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624136, on6.M0(2131746914, null));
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
                    y(2131624136, on6.M0(2131746915, null));
                    return true;
                } else if (!z2) {
                    y(2131624140, on6.M0(2131746917, null));
                    return true;
                } else if (!z3) {
                    y(2131624136, on6.M0(2131746914, null));
                    return true;
                } else {
                    if (hwa.u0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = on6.M0(2131746907, null);
            } else {
                M0 = on6.M0(2131746905, null);
            }
            y(2131624138, M0);
            return true;
        } else {
            py5.z().e(null);
            return true;
        }
        return true;
    }

    public final ee x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = j6c.F5;
        alertDialog$Builder.l(i, 72, j6c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = cm.V2(str);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = V2;
        alertDialog$Builder.j(on6.M0(2131746906, null), new xh0(this, (byte) 1));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        return eeVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
