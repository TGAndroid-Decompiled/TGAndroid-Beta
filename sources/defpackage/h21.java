package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class h21 extends d21 implements ap7 {
    public final e21 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public w21 n;

    public h21(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(que.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(que.h(56.0f, 48.0f, 8388659));
        e21 e21Var = new e21(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = e21Var;
        e21Var.setPadding(gl.M(4.0f), gl.M(24.0f), gl.M(4.0f), gl.M(0.0f));
        this.d.setDelegate(new g21(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-gl.M(80.0f));
        this.d.setHint(sc6.M0(2131745595, null));
        addView(this.d, que.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.m3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override
    public int getMeasuredBackgroundHeight() {
        return gl.M(30.0f) + this.b.getMeasuredHeight();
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
        ep7.f(pdc.t0).b(this, ep7.m3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(pdc.t0).n(this, ep7.m3);
    }

    public void setBulletin(w21 w21Var) {
        this.n = w21Var;
    }
}
