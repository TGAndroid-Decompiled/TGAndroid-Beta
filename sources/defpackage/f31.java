package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class f31 extends b31 implements as7 {
    public final c31 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public u31 n;

    public f31(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(sye.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(sye.h(56.0f, 48.0f, 8388659));
        c31 c31Var = new c31(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = c31Var;
        c31Var.setPadding(pl.M(4.0f), pl.M(24.0f), pl.M(4.0f), pl.M(0.0f));
        this.d.setDelegate(new e31(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-pl.M(80.0f));
        this.d.setHint(qf6.M0(2131745587, null));
        addView(this.d, sye.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override
    public int getMeasuredBackgroundHeight() {
        return pl.M(30.0f) + this.b.getMeasuredHeight();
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
        es7.f(ygc.t0).b(this, es7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(ygc.t0).n(this, es7.l3);
    }

    public void setBulletin(u31 u31Var) {
        this.n = u31Var;
    }
}
