package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class j93 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {pqb.Yj, pqb.Zj, pqb.ck, pqb.bk, pqb.ak, pqb.gk, pqb.hk};
    public static final int[] w = {2131232149, 2131232143, 2131232146, 2131232144, 2131232145, 2131232150, 2131232142};
    public static final int[] x = {2131748505, 2131748514, 2131748509, 2131748195, 2131748511, 2131748521, 2131752568};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public mlc a;
    public llc b;
    public FrameLayout c;
    public View d;
    public final za9 e;
    public boolean f;
    public int h;
    public int n;

    public j93() {
        super(null);
        this.e = new za9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131748044, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        nrb.h(pqb.a7, null, b6Var);
        mlc mlcVar = new mlc(context, null);
        this.a = mlcVar;
        mlcVar.setAdapter(new vm2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        b6Var.addView(this.a, que.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, que.e(-1, 0, 48));
        this.d.getLayoutParams().height = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(eg0.f(this.h) - gl.M(9.66f));
        this.c.addView(this.b, que.c(48.0f, -1));
        this.c.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        FrameLayout frameLayout = this.c;
        jl0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(awd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        mlc mlcVar2 = this.a;
        vna vnaVar = this.simpleActionBar;
        kqb kqbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = mlcVar2;
        baseSimpleGlass.a.c(mlcVar2);
        baseSimpleGlass.j(b6Var, vnaVar, kqbVar);
        getBaseSimpleGlass().o = new dg0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().a(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final kqb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (gl.B(pqb.w0(null, pqb.w8, false)) <= 0.721f) {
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
        this.c.setTranslationY(eg0.f(i2) - gl.M(9.66f));
        this.d.getLayoutParams().height = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            g93 g93Var = (g93) it.next();
            j93 j93Var = g93Var.w3;
            eg0.g(g93Var, j93Var.h, j93Var.n, gl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            ep7.e().k(ep7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof g93)) {
            return;
        }
        g93 g93Var = (g93) currentView;
        g93Var.i1(new c93(g93Var), 700, true);
    }
}
