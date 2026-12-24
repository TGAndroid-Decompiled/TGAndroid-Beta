package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class isc extends to9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public isc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = vp9Var.f;
        View view = vp9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                s5c s5cVar = (s5c) view;
                if (i == twoStepVerificationActivity.O) {
                    s5cVar.setText(xo6.M0(2131745101, null));
                    return;
                } else if (i == twoStepVerificationActivity.R) {
                    s5cVar.setText(xo6.M0(2131751065, null));
                    return;
                } else if (i == twoStepVerificationActivity.Y) {
                    int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = xo6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = xo6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    s5cVar.setText(xo6.a0("RestorePasswordResetIn", null, 2131745627, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        b7c b7cVar = (b7c) view;
        if (i != twoStepVerificationActivity.W && i != twoStepVerificationActivity.X) {
            n9c.X(b7cVar.getTextView(), l8c.A6, null);
        } else {
            n9c.X(b7cVar.getTextView(), l8c.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            b7cVar.b(xo6.M0(2131752484, null), true);
        } else if (i != twoStepVerificationActivity.N) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                b7cVar.b(xo6.M0(2131743388, null), true);
            } else if (i == twoStepVerificationActivity.Q) {
                b7cVar.b(xo6.M0(2131752474, null), false);
            } else if (i == twoStepVerificationActivity.P) {
                b7cVar.b(xo6.M0(2131745068, null), false);
            } else if (i == twoStepVerificationActivity.W) {
                if (twoStepVerificationActivity.H.pending_reset_date == 0) {
                    i4 = 2131750509;
                } else {
                    i4 = 2131745651;
                }
                b7cVar.b(xo6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.X) {
                b7cVar.b(xo6.M0(2131752514, null), false);
            }
        } else {
            b7cVar.b(xo6.M0(2131745102, null), true);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View b7cVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        b7cVar = new s5c(context);
                    } else {
                        b7cVar = new qva(context, (dg9) null);
                    }
                } else {
                    b7cVar = twoStepVerificationActivity.n;
                    cn.F2(b7cVar);
                }
            } else {
                b7cVar = twoStepVerificationActivity.d;
                cn.F2(b7cVar);
            }
        } else {
            b7cVar = new b7c(context);
        }
        vp9 vp9Var = new vp9(b7cVar);
        if (i != 2 && i != 3) {
            return vp9Var;
        }
        vp9Var.q(false);
        return vp9Var;
    }
}
