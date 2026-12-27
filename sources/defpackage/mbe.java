package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mbe extends no9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public mbe(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (!twoStepVerificationActivity.x && twoStepVerificationActivity.H != null) {
            return twoStepVerificationActivity.Z;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i != twoStepVerificationActivity.O && i != twoStepVerificationActivity.R && i != twoStepVerificationActivity.Y) {
            if (i == twoStepVerificationActivity.S) {
                return 2;
            }
            if (i == twoStepVerificationActivity.U) {
                return 3;
            }
            if (i == twoStepVerificationActivity.V) {
                return 4;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = pp9Var.f;
        View view = pp9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                xod xodVar = (xod) view;
                if (i == twoStepVerificationActivity.O) {
                    xodVar.setText(qo6.M0(2131745104, null));
                    return;
                } else if (i == twoStepVerificationActivity.R) {
                    xodVar.setText(qo6.M0(2131751065, null));
                    return;
                } else if (i == twoStepVerificationActivity.Y) {
                    int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = qo6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = qo6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    xodVar.setText(qo6.a0("RestorePasswordResetIn", null, 2131745630, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        fqd fqdVar = (fqd) view;
        if (i != twoStepVerificationActivity.W && i != twoStepVerificationActivity.X) {
            qsd.X(fqdVar.getTextView(), ord.A6, null);
        } else {
            qsd.X(fqdVar.getTextView(), ord.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            fqdVar.b(qo6.M0(2131752484, null), true);
        } else if (i != twoStepVerificationActivity.N) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                fqdVar.b(qo6.M0(2131743391, null), true);
            } else if (i == twoStepVerificationActivity.Q) {
                fqdVar.b(qo6.M0(2131752474, null), false);
            } else if (i == twoStepVerificationActivity.P) {
                fqdVar.b(qo6.M0(2131745071, null), false);
            } else if (i == twoStepVerificationActivity.W) {
                if (twoStepVerificationActivity.H.pending_reset_date == 0) {
                    i4 = 2131750509;
                } else {
                    i4 = 2131745654;
                }
                fqdVar.b(qo6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.X) {
                fqdVar.b(qo6.M0(2131752514, null), false);
            }
        } else {
            fqdVar.b(qo6.M0(2131745105, null), true);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View fqdVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        fqdVar = new xod(context);
                    } else {
                        fqdVar = new iva(context, (de9) null);
                    }
                } else {
                    fqdVar = twoStepVerificationActivity.n;
                    an.F2(fqdVar);
                }
            } else {
                fqdVar = twoStepVerificationActivity.d;
                an.F2(fqdVar);
            }
        } else {
            fqdVar = new fqd(context);
        }
        pp9 pp9Var = new pp9(fqdVar);
        if (i != 2 && i != 3) {
            return pp9Var;
        }
        pp9Var.q(false);
        return pp9Var;
    }
}
