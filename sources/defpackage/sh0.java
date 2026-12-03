package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class sh0 extends ds4 {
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
                fd5 fd5Var = fd5.o5;
                if (fd5Var != null) {
                    fd5Var.n1.callOnClick();
                    return true;
                }
            } else {
                y(2131624119, qf6.M0(2131742921, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624120, qf6.M0(2131747020, null));
                    return false;
                }
                jx2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = es7.z4;
                    int i3 = es7.y4;
                    if (i == 2) {
                        es7 e = es7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        es7 e2 = es7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624119, qf6.M0(2131747022, null));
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
                    y(2131624119, qf6.M0(2131747023, null));
                    return true;
                } else if (!z2) {
                    y(2131624123, qf6.M0(2131747025, null));
                    return true;
                } else if (!z3) {
                    y(2131624119, qf6.M0(2131747022, null));
                    return true;
                } else {
                    if (mka.u0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = qf6.M0(2131747015, null);
            } else {
                M0 = qf6.M0(2131747013, null);
            }
            y(2131624121, M0);
            return true;
        } else {
            dr5.z().e(null);
            return true;
        }
        return true;
    }

    public final qd x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = wtb.L5;
        alertDialog$Builder.l(i, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder U2 = pl.U2(str);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = U2;
        alertDialog$Builder.j(qf6.M0(2131747014, null), new bh0(this, (byte) 1));
        alertDialog$Builder.g(qf6.M0(2131751729, null), null);
        return qdVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
