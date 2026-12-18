package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bqc extends an9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public bqc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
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
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = co9Var.f;
        View view = co9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                r3c r3cVar = (r3c) view;
                if (i == twoStepVerificationActivity.O) {
                    r3cVar.setText(on6.M0(2131745146, null));
                    return;
                } else if (i == twoStepVerificationActivity.R) {
                    r3cVar.setText(on6.M0(2131751101, null));
                    return;
                } else if (i == twoStepVerificationActivity.Y) {
                    int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = on6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = on6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    r3cVar.setText(on6.a0("RestorePasswordResetIn", null, 2131745672, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        z4c z4cVar = (z4c) view;
        if (i != twoStepVerificationActivity.W && i != twoStepVerificationActivity.X) {
            m7c.X(z4cVar.getTextView(), j6c.A6, null);
        } else {
            m7c.X(z4cVar.getTextView(), j6c.k6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            z4cVar.b(on6.M0(2131752516, null), true);
        } else if (i != twoStepVerificationActivity.N) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                z4cVar.b(on6.M0(2131743464, null), true);
            } else if (i == twoStepVerificationActivity.Q) {
                z4cVar.b(on6.M0(2131752506, null), false);
            } else if (i == twoStepVerificationActivity.P) {
                z4cVar.b(on6.M0(2131745113, null), false);
            } else if (i == twoStepVerificationActivity.W) {
                if (twoStepVerificationActivity.H.pending_reset_date == 0) {
                    i4 = 2131750545;
                } else {
                    i4 = 2131745696;
                }
                z4cVar.b(on6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.X) {
                z4cVar.b(on6.M0(2131752546, null), false);
            }
        } else {
            z4cVar.b(on6.M0(2131745147, null), true);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View z4cVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        z4cVar = new r3c(context);
                    } else {
                        z4cVar = new aua(context, (le9) null);
                    }
                } else {
                    z4cVar = twoStepVerificationActivity.n;
                    cm.E2(z4cVar);
                }
            } else {
                z4cVar = twoStepVerificationActivity.d;
                cm.E2(z4cVar);
            }
        } else {
            z4cVar = new z4c(context);
        }
        co9 co9Var = new co9(z4cVar);
        if (i != 2 && i != 3) {
            return co9Var;
        }
        co9Var.q(false);
        return co9Var;
    }
}
