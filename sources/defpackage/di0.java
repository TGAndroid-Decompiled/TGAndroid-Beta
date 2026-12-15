package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class di0 extends et4 {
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
                sf5 sf5Var = sf5.o5;
                if (sf5Var != null) {
                    sf5Var.n1.callOnClick();
                    return true;
                }
            } else {
                y(2131624120, fi6.M0(2131742839, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624121, fi6.M0(2131746948, null));
                    return false;
                }
                by2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = ov7.B4;
                    int i3 = ov7.A4;
                    if (i == 2) {
                        ov7 e = ov7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        ov7 e2 = ov7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624120, fi6.M0(2131746950, null));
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
                    y(2131624120, fi6.M0(2131746951, null));
                    return true;
                } else if (!z2) {
                    y(2131624124, fi6.M0(2131746953, null));
                    return true;
                } else if (!z3) {
                    y(2131624120, fi6.M0(2131746950, null));
                    return true;
                } else {
                    if (doa.u0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = fi6.M0(2131746943, null);
            } else {
                M0 = fi6.M0(2131746941, null);
            }
            y(2131624122, M0);
            return true;
        } else {
            pt5.z().e(null);
            return true;
        }
        return true;
    }

    public final de x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = vxb.F5;
        alertDialog$Builder.l(i, 72, vxb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        alertDialog$Builder.j(fi6.M0(2131746942, null), new mh0(this, (byte) 1));
        alertDialog$Builder.g(fi6.M0(2131751731, null), null);
        return deVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
