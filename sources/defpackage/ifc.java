package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ifc extends xe9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public ifc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        int i4;
        String format;
        int i5 = zf9Var.f;
        View view = zf9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i5 != 0) {
            if (i5 == 1) {
                rtb rtbVar = (rtb) view;
                if (i == twoStepVerificationActivity.L) {
                    rtbVar.setText(jh6.M0(2131745198, null));
                    return;
                } else if (i == twoStepVerificationActivity.O) {
                    rtbVar.setText(jh6.M0(2131751101, null));
                    return;
                } else if (i == twoStepVerificationActivity.V) {
                    int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                    if (max > 86400) {
                        format = jh6.G(max / 86400, "Days", new Object[0]);
                    } else if (max >= 3600) {
                        format = jh6.G(max / 3600, "Hours", new Object[0]);
                    } else {
                        format = String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60));
                    }
                    rtbVar.setText(jh6.a0("RestorePasswordResetIn", null, 2131745724, format));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        avb avbVar = (avb) view;
        if (i != twoStepVerificationActivity.T && i != twoStepVerificationActivity.U) {
            hxb.X(avbVar.getTextView(), jwb.G6, null);
        } else {
            hxb.X(avbVar.getTextView(), jwb.q6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            avbVar.b(jh6.M0(2131752516, null), true);
        } else if (i != twoStepVerificationActivity.K) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                avbVar.b(jh6.M0(2131743516, null), true);
            } else if (i == twoStepVerificationActivity.N) {
                avbVar.b(jh6.M0(2131752506, null), false);
            } else if (i == twoStepVerificationActivity.M) {
                avbVar.b(jh6.M0(2131745165, null), false);
            } else if (i == twoStepVerificationActivity.T) {
                if (twoStepVerificationActivity.E.pending_reset_date == 0) {
                    i4 = 2131750545;
                } else {
                    i4 = 2131745748;
                }
                avbVar.b(jh6.M0(i4, null), false);
            } else if (i == twoStepVerificationActivity.U) {
                avbVar.b(jh6.M0(2131752546, null), false);
            }
        } else {
            avbVar.b(jh6.M0(2131745199, null), true);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View avbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        avbVar = new rtb(context);
                    } else {
                        avbVar = new mka(context, (gp9) null);
                    }
                } else {
                    avbVar = twoStepVerificationActivity.n;
                    am.E2(avbVar);
                }
            } else {
                avbVar = twoStepVerificationActivity.d;
                am.E2(avbVar);
            }
        } else {
            avbVar = new avb(context);
        }
        zf9 zf9Var = new zf9(avbVar);
        if (i != 2 && i != 3) {
            return zf9Var;
        }
        zf9Var.q(false);
        return zf9Var;
    }
}
