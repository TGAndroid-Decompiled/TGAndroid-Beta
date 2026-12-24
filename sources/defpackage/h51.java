package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class h51 extends d51 implements f38 {
    public final e51 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public w51 n;

    public h51(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(mgf.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(mgf.h(56.0f, 48.0f, 8388659));
        e51 e51Var = new e51(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = e51Var;
        e51Var.setPadding(cn.M(4.0f), cn.M(24.0f), cn.M(4.0f), cn.M(0.0f));
        this.d.setDelegate(new g51(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-cn.M(80.0f));
        this.d.setHint(xo6.M0(2131745434, null));
        addView(this.d, mgf.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override
    public int getMeasuredBackgroundHeight() {
        return cn.M(30.0f) + this.b.getMeasuredHeight();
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
        j38.f(hwc.w0).b(this, j38.q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(hwc.w0).n(this, j38.q3);
    }

    public void setBulletin(w51 w51Var) {
        this.n = w51Var;
    }
}
