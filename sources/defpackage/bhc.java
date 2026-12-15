package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bhc extends zf9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public bhc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = bh9Var.f;
        View view = bh9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                fvb fvbVar = (fvb) view;
                if (i == twoStepVerificationActivity.L) {
                    fvbVar.setText(fi6.M0(2131745182, null));
                    return;
                } else if (i == twoStepVerificationActivity.O) {
                    fvbVar.setText(fi6.M0(2131751101, null));
                    return;
                } else if (i == twoStepVerificationActivity.V) {
                    int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = fi6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = fi6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    fvbVar.setText(fi6.a0("RestorePasswordResetIn", null, 2131745708, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        nwb nwbVar = (nwb) view;
        if (i != twoStepVerificationActivity.T && i != twoStepVerificationActivity.U) {
            xyb.X(nwbVar.getTextView(), vxb.A6, null);
        } else {
            xyb.X(nwbVar.getTextView(), vxb.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            nwbVar.b(fi6.M0(2131752516, null), true);
        } else if (i != twoStepVerificationActivity.K) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                nwbVar.b(fi6.M0(2131743500, null), true);
            } else if (i == twoStepVerificationActivity.N) {
                nwbVar.b(fi6.M0(2131752506, null), false);
            } else if (i == twoStepVerificationActivity.M) {
                nwbVar.b(fi6.M0(2131745149, null), false);
            } else if (i == twoStepVerificationActivity.T) {
                if (twoStepVerificationActivity.E.pending_reset_date == 0) {
                    i4 = 2131750545;
                } else {
                    i4 = 2131745732;
                }
                nwbVar.b(fi6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.U) {
                nwbVar.b(fi6.M0(2131752546, null), false);
            }
        } else {
            nwbVar.b(fi6.M0(2131745183, null), true);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View nwbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        nwbVar = new fvb(context);
                    } else {
                        nwbVar = new wla(context, (ms9) null);
                    }
                } else {
                    nwbVar = twoStepVerificationActivity.n;
                    bm.E2(nwbVar);
                }
            } else {
                nwbVar = twoStepVerificationActivity.d;
                bm.E2(nwbVar);
            }
        } else {
            nwbVar = new nwb(context);
        }
        bh9 bh9Var = new bh9(nwbVar);
        if (i != 2 && i != 3) {
            return bh9Var;
        }
        bh9Var.q(false);
        return bh9Var;
    }
}
