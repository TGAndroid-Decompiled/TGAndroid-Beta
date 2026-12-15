package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ihc extends cg9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public ihc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = eh9Var.f;
        View view = eh9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                mvb mvbVar = (mvb) view;
                if (i == twoStepVerificationActivity.L) {
                    mvbVar.setText(hi6.M0(2131745182, null));
                    return;
                } else if (i == twoStepVerificationActivity.O) {
                    mvbVar.setText(hi6.M0(2131751101, null));
                    return;
                } else if (i == twoStepVerificationActivity.V) {
                    int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = hi6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = hi6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    mvbVar.setText(hi6.a0("RestorePasswordResetIn", null, 2131745708, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        uwb uwbVar = (uwb) view;
        if (i != twoStepVerificationActivity.T && i != twoStepVerificationActivity.U) {
            ezb.X(uwbVar.getTextView(), cyb.A6, null);
        } else {
            ezb.X(uwbVar.getTextView(), cyb.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            uwbVar.b(hi6.M0(2131752516, null), true);
        } else if (i != twoStepVerificationActivity.K) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                uwbVar.b(hi6.M0(2131743500, null), true);
            } else if (i == twoStepVerificationActivity.N) {
                uwbVar.b(hi6.M0(2131752506, null), false);
            } else if (i == twoStepVerificationActivity.M) {
                uwbVar.b(hi6.M0(2131745149, null), false);
            } else if (i == twoStepVerificationActivity.T) {
                if (twoStepVerificationActivity.E.pending_reset_date == 0) {
                    i4 = 2131750545;
                } else {
                    i4 = 2131745732;
                }
                uwbVar.b(hi6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.U) {
                uwbVar.b(hi6.M0(2131752546, null), false);
            }
        } else {
            uwbVar.b(hi6.M0(2131745183, null), true);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View uwbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        uwbVar = new mvb(context);
                    } else {
                        uwbVar = new zla(context, (ps9) null);
                    }
                } else {
                    uwbVar = twoStepVerificationActivity.n;
                    bm.E2(uwbVar);
                }
            } else {
                uwbVar = twoStepVerificationActivity.d;
                bm.E2(uwbVar);
            }
        } else {
            uwbVar = new uwb(context);
        }
        eh9 eh9Var = new eh9(uwbVar);
        if (i != 2 && i != 3) {
            return eh9Var;
        }
        eh9Var.q(false);
        return eh9Var;
    }
}
