package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class akc extends ai9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public akc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (!twoStepVerificationActivity.x && twoStepVerificationActivity.E != null) {
            return twoStepVerificationActivity.W;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i != twoStepVerificationActivity.L && i != twoStepVerificationActivity.O && i != twoStepVerificationActivity.V) {
            if (i == twoStepVerificationActivity.P) {
                return 2;
            }
            if (i == twoStepVerificationActivity.R) {
                return 3;
            }
            if (i == twoStepVerificationActivity.S) {
                return 4;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = cj9Var.f;
        View view = cj9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                wxb wxbVar = (wxb) view;
                if (i == twoStepVerificationActivity.L) {
                    wxbVar.setText(wi6.M0(2131745132, null));
                    return;
                } else if (i == twoStepVerificationActivity.O) {
                    wxbVar.setText(wi6.M0(2131751098, null));
                    return;
                } else if (i == twoStepVerificationActivity.V) {
                    int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = wi6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = wi6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    wxbVar.setText(wi6.a0("RestorePasswordResetIn", null, 2131745658, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        fzb fzbVar = (fzb) view;
        if (i != twoStepVerificationActivity.T && i != twoStepVerificationActivity.U) {
            r1c.X(fzbVar.getTextView(), p0c.A6, null);
        } else {
            r1c.X(fzbVar.getTextView(), p0c.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            fzbVar.b(wi6.M0(2131752516, null), true);
        } else if (i != twoStepVerificationActivity.K) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                fzbVar.b(wi6.M0(2131743419, null), true);
            } else if (i == twoStepVerificationActivity.N) {
                fzbVar.b(wi6.M0(2131752506, null), false);
            } else if (i == twoStepVerificationActivity.M) {
                fzbVar.b(wi6.M0(2131745099, null), false);
            } else if (i == twoStepVerificationActivity.T) {
                if (twoStepVerificationActivity.E.pending_reset_date == 0) {
                    i4 = 2131750542;
                } else {
                    i4 = 2131745682;
                }
                fzbVar.b(wi6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.U) {
                fzbVar.b(wi6.M0(2131752546, null), false);
            }
        } else {
            fzbVar.b(wi6.M0(2131745133, null), true);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View fzbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        fzbVar = new wxb(context);
                    } else {
                        fzbVar = new aoa(context, (nu9) null);
                    }
                } else {
                    fzbVar = twoStepVerificationActivity.n;
                    bm.F2(fzbVar);
                }
            } else {
                fzbVar = twoStepVerificationActivity.d;
                bm.F2(fzbVar);
            }
        } else {
            fzbVar = new fzb(context);
        }
        cj9 cj9Var = new cj9(fzbVar);
        if (i != 2 && i != 3) {
            return cj9Var;
        }
        cj9Var.q(false);
        return cj9Var;
    }
}
