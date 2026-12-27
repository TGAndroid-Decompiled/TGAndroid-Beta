package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class b51 extends x41 implements a38 {
    public final y41 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public q51 n;

    public b51(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(tzg.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(tzg.h(56.0f, 48.0f, 8388659));
        y41 y41Var = new y41(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = y41Var;
        y41Var.setPadding(an.M(4.0f), an.M(24.0f), an.M(4.0f), an.M(0.0f));
        this.d.setDelegate(new a51(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-an.M(80.0f));
        this.d.setHint(qo6.M0(2131745437, null));
        addView(this.d, tzg.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override
    public int getMeasuredBackgroundHeight() {
        return an.M(30.0f) + this.b.getMeasuredHeight();
    }

    public final void j() {
        if (this.d.getReactionsWindow() != null) {
            this.d.b();
            if (this.d.getReactionsWindow().a != null) {
                this.d.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(mfe.w0).b(this, e38.q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(mfe.w0).n(this, e38.q3);
    }

    public void setBulletin(q51 q51Var) {
        this.n = q51Var;
    }
}
