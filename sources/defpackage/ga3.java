package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ga3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {etb.Yj, etb.Zj, etb.ck, etb.bk, etb.ak, etb.gk, etb.hk};
    public static final int[] w = {2131232149, 2131232143, 2131232146, 2131232144, 2131232145, 2131232150, 2131232142};
    public static final int[] x = {2131748505, 2131748514, 2131748509, 2131748195, 2131748511, 2131748521, 2131752568};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public boc a;
    public aoc b;
    public FrameLayout c;
    public View d;
    public final ld9 e;
    public boolean f;
    public int h;
    public int n;

    public ga3() {
        super(null);
        this.e = new ld9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131748044, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 10));
        b6 b6Var = new b6(context, (byte) 10);
        cub.h(etb.a7, null, b6Var);
        boc bocVar = new boc(context, null);
        this.a = bocVar;
        bocVar.setAdapter(new pn2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, vxe.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, vxe.e(-1, 0, 48));
        this.d.getLayoutParams().height = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(pg0.h(this.h) - gl.M(9.66f));
        this.c.addView(this.b, vxe.c(48.0f, -1));
        this.c.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        FrameLayout frameLayout = this.c;
        ul0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(izd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        boc bocVar2 = this.a;
        lqa lqaVar = this.simpleActionBar;
        atb atbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = bocVar2;
        baseSimpleGlass.a.c(bocVar2);
        baseSimpleGlass.l(b6Var, lqaVar, atbVar);
        getBaseSimpleGlass().o = new og0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, vxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final atb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (gl.B(etb.w0(null, etb.w8, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= gl.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        if (this.a.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(pg0.h(i2) - gl.M(9.66f));
        this.d.getLayoutParams().height = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            da3 da3Var = (da3) it.next();
            ga3 ga3Var = da3Var.w3;
            pg0.i(da3Var, ga3Var.h, ga3Var.n, gl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            or7.e().k(or7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof da3)) {
            return;
        }
        da3 da3Var = (da3) currentView;
        da3Var.j1(new z93(da3Var), 700, true);
    }
}
