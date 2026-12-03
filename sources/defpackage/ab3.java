package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ab3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {wtb.Yj, wtb.Zj, wtb.ck, wtb.bk, wtb.ak, wtb.gk, wtb.hk};
    public static final int[] w = {2131232149, 2131232143, 2131232146, 2131232144, 2131232145, 2131232150, 2131232142};
    public static final int[] x = {2131748502, 2131748511, 2131748506, 2131748192, 2131748508, 2131748518, 2131752568};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public woc a;
    public voc b;
    public FrameLayout c;
    public View d;
    public final be9 e;
    public boolean f;
    public int h;
    public int n;

    public ab3() {
        super(null);
        this.e = new be9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131748041, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 10));
        b6 b6Var = new b6(context, (byte) 10);
        uub.h(wtb.a7, null, b6Var);
        woc wocVar = new woc(context, null);
        this.a = wocVar;
        wocVar.setAdapter(new eo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, sye.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, sye.e(-1, 0, 48));
        this.d.getLayoutParams().height = pl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(dh0.h(this.h) - pl.M(9.66f));
        this.c.addView(this.b, sye.c(48.0f, -1));
        this.c.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        FrameLayout frameLayout = this.c;
        hm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(h0e.l(this.resourceProvider));
        c.r(pl.M(9.66f));
        c.s(pl.M(18.0f));
        frameLayout.setBackground(c);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        woc wocVar2 = this.a;
        bra braVar = this.simpleActionBar;
        stb stbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = wocVar2;
        baseSimpleGlass.a.c(wocVar2);
        baseSimpleGlass.l(b6Var, braVar, stbVar);
        getBaseSimpleGlass().o = new ch0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final stb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (pl.B(wtb.w0(null, wtb.w8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= pl.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(dh0.h(i2) - pl.M(9.66f));
        this.d.getLayoutParams().height = pl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            xa3 xa3Var = (xa3) it.next();
            ab3 ab3Var = xa3Var.w3;
            dh0.i(xa3Var, ab3Var.h, ab3Var.n, pl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            es7.e().k(es7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof xa3)) {
            return;
        }
        xa3 xa3Var = (xa3) currentView;
        xa3Var.j1(new ta3(xa3Var));
    }
}
