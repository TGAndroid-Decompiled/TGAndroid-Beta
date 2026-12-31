package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class pd2 extends vb9 {
    public final byte c;
    public final Context d;
    public final Object e;

    public pd2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override
    public final int b() {
        int i;
        switch (this.c) {
            case 0:
                qd2 qd2Var = (qd2) this.e;
                if (!qd2Var.d.isEmpty()) {
                    i = qd2Var.n.size() + 1;
                } else {
                    i = 0;
                }
                return i + 2;
            default:
                return 14;
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 3;
                }
                if (i == 1) {
                    return 0;
                }
                if (i == 2) {
                    return 1;
                }
                return 2;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        float f;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = rc9Var.a;
                qd2 qd2Var = (qd2) obj;
                int d = d(i);
                if (d != 0) {
                    if (d != 1) {
                        if (d == 2) {
                            blb blbVar = (blb) qd2Var.n.get(i - 3);
                            ((uc0) view).a(blbVar, qd2Var.d.contains(blbVar.reaction), qd2.e0(qd2Var));
                            return;
                        }
                        return;
                    }
                    ((xi5) view).setText(rf6.M0(2131747354, null));
                    return;
                }
                hse hseVar = (hse) view;
                bwe.X(hseVar.getTextView(), ave.v6, null);
                int i2 = qd2Var.s;
                if (i2 == 1) {
                    hseVar.setText(rf6.M0(2131751070, null));
                    return;
                } else if (i2 == 0) {
                    hseVar.setText(rf6.M0(2131751082, null));
                    return;
                } else if (i2 == 2) {
                    hseVar.setText(rf6.M0(2131751352, null));
                    return;
                } else {
                    return;
                }
            default:
                h18 h18Var = (h18) rc9Var.a;
                i18 i18Var = (i18) obj;
                h18Var.getLayoutParams().height = ((i18Var.getHeight() - i18Var.getPaddingTop()) - i18Var.getPaddingBottom()) / 2;
                jc8 jc8Var = i18Var.l3;
                if (jc8Var != null) {
                    h18Var.a = jc8Var.b(i);
                    h18Var.invalidate();
                    if (i18Var.k3 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    h18Var.b = f;
                    h18Var.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                qd2 qd2Var = (qd2) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            return new rc9(new uc0(context, false, false));
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        pm.F2(qd2Var.r);
                        frameLayout.addView(qd2Var.r);
                        frameLayout.setLayoutParams(new dc9(-1, -2));
                        return new rc9(frameLayout);
                    }
                    return new rc9(new xi5(context, 23));
                }
                return new rc9(new hse(context));
            default:
                return new rc9(new h18((i18) obj, context));
        }
    }
}
