package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class k31 extends g31 implements ut7 {
    public final h31 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public z31 n;

    public k31(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(n0f.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(n0f.h(56.0f, 48.0f, 8388659));
        h31 h31Var = new h31(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = h31Var;
        h31Var.setPadding(ul.M(4.0f), ul.M(24.0f), ul.M(4.0f), ul.M(0.0f));
        this.d.setDelegate(new j31(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-ul.M(80.0f));
        this.d.setHint(fg6.M0(2131745548, null));
        addView(this.d, n0f.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override
    public int getMeasuredBackgroundHeight() {
        return ul.M(30.0f) + this.b.getMeasuredHeight();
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
        yt7.f(uic.t0).b(this, yt7.n3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(uic.t0).n(this, yt7.n3);
    }

    public void setBulletin(z31 z31Var) {
        this.n = z31Var;
    }
}
