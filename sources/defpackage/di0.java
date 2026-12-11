package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class di0 extends rs4 {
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
                xe5 xe5Var = xe5.o5;
                if (xe5Var != null) {
                    xe5Var.n1.callOnClick();
                    return true;
                }
            } else {
                y(2131624120, jh6.M0(2131742856, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624121, jh6.M0(2131746964, null));
                    return false;
                }
                px2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = ru7.B4;
                    int i3 = ru7.A4;
                    if (i == 2) {
                        ru7 e = ru7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        ru7 e2 = ru7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624120, jh6.M0(2131746966, null));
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
                    y(2131624120, jh6.M0(2131746967, null));
                    return true;
                } else if (!z2) {
                    y(2131624124, jh6.M0(2131746969, null));
                    return true;
                } else if (!z3) {
                    y(2131624120, jh6.M0(2131746966, null));
                    return true;
                } else {
                    if (uma.u0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = jh6.M0(2131746959, null);
            } else {
                M0 = jh6.M0(2131746957, null);
            }
            y(2131624122, M0);
            return true;
        } else {
            us5.z().e(null);
            return true;
        }
        return true;
    }

    public final ce x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = jwb.L5;
        alertDialog$Builder.l(i, 72, jwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder V2 = am.V2(str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = V2;
        alertDialog$Builder.j(jh6.M0(2131746958, null), new mh0(this, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        return ceVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
