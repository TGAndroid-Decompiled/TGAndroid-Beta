package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class ti0 extends cu4 {
    public int S = -1;

    public final boolean v(int i, String[] strArr, int[] iArr) {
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
                mg5 mg5Var = mg5.r5;
                if (mg5Var != null) {
                    mg5Var.q1.callOnClick();
                    return true;
                }
            } else {
                y(2131624137, ki6.M0(2131742730, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624138, ki6.M0(2131746871, null));
                    return false;
                }
                hx2.r(this.S).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = yv7.F4;
                    int i3 = yv7.E4;
                    if (i == 2) {
                        yv7 e = yv7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        yv7 e2 = yv7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624137, ki6.M0(2131746873, null));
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
                    y(2131624137, ki6.M0(2131746874, null));
                    return true;
                } else if (!z2) {
                    y(2131624141, ki6.M0(2131746876, null));
                    return true;
                } else if (!z3) {
                    y(2131624137, ki6.M0(2131746873, null));
                    return true;
                } else {
                    if (fna.t0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = ki6.M0(2131746866, null);
            } else {
                M0 = ki6.M0(2131746864, null);
            }
            y(2131624139, M0);
            return true;
        } else {
            xt5.z().e(null);
            return true;
        }
        return true;
    }

    public final ze x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = aje.F5;
        alertDialog$Builder.l(i, 72, aje.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder X2 = nm.X2(str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        alertDialog$Builder.j(ki6.M0(2131746865, null), new ag0(this, (byte) 3));
        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
        return zeVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
