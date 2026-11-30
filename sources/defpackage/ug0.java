package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class ug0 extends mq4 {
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
                lb5 lb5Var = lb5.s5;
                if (lb5Var != null) {
                    lb5Var.r1.callOnClick();
                    return true;
                }
            } else {
                y(2131624119, xd6.M0(2131742929, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624120, xd6.M0(2131747025, null));
                    return false;
                }
                wv2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = lq7.z4;
                    int i3 = lq7.y4;
                    if (i == 2) {
                        lq7 e = lq7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        lq7 e2 = lq7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624119, xd6.M0(2131747027, null));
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
                    y(2131624119, xd6.M0(2131747028, null));
                    return true;
                } else if (!z2) {
                    y(2131624123, xd6.M0(2131747030, null));
                    return true;
                } else if (!z3) {
                    y(2131624119, xd6.M0(2131747027, null));
                    return true;
                } else {
                    if (qia.v0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = xd6.M0(2131747020, null);
            } else {
                M0 = xd6.M0(2131747018, null);
            }
            y(2131624121, M0);
            return true;
        } else {
            lp5.z().e(null);
            return true;
        }
        return true;
    }

    public final id x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = xrb.L5;
        alertDialog$Builder.l(i, 72, xrb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder T2 = hl.T2(str);
        id idVar = alertDialog$Builder.a;
        idVar.U = T2;
        alertDialog$Builder.j(xd6.M0(2131747019, null), new tg0(this, (byte) 0));
        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
        return idVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
