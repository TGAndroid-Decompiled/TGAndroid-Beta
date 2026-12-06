package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class eb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {svb.Wj, svb.Xj, svb.ak, svb.Zj, svb.Yj, svb.ek, svb.fk};
    public static final int[] w = {2131232149, 2131232143, 2131232146, 2131232144, 2131232145, 2131232150, 2131232142};
    public static final int[] x = {2131748503, 2131748512, 2131748507, 2131748193, 2131748509, 2131748519, 2131752569};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public tqc a;
    public sqc b;
    public FrameLayout c;
    public View d;
    public final qf9 e;
    public boolean f;
    public int h;
    public int n;

    public eb3() {
        super(null);
        this.e = new qf9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131748042, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 10));
        b6 b6Var = new b6(context, (byte) 10);
        qwb.h(svb.a7, null, b6Var);
        tqc tqcVar = new tqc(context, null);
        this.a = tqcVar;
        tqcVar.setAdapter(new ho2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, n0f.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, n0f.e(-1, 0, 48));
        this.d.getLayoutParams().height = ul.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(hh0.h(this.h) - ul.M(9.66f));
        this.c.addView(this.b, n0f.c(48.0f, -1));
        this.c.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        FrameLayout frameLayout = this.c;
        lm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(c2e.l(this.resourceProvider));
        c.r(ul.M(9.66f));
        c.s(ul.M(18.0f));
        frameLayout.setBackground(c);
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        tqc tqcVar2 = this.a;
        ata ataVar = this.simpleActionBar;
        nvb nvbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = tqcVar2;
        baseSimpleGlass.a.c(tqcVar2);
        baseSimpleGlass.l(b6Var, ataVar, nvbVar);
        getBaseSimpleGlass().o = new gh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final nvb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (ul.B(svb.x0(null, svb.w8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= ul.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(hh0.h(i2) - ul.M(9.66f));
        this.d.getLayoutParams().height = ul.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            bb3 bb3Var = (bb3) it.next();
            eb3 eb3Var = bb3Var.x3;
            hh0.i(bb3Var, eb3Var.h, eb3Var.n, ul.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            yt7.e().k(yt7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof bb3)) {
            return;
        }
        bb3 bb3Var = (bb3) currentView;
        bb3Var.j1(new xa3(bb3Var));
    }
}
