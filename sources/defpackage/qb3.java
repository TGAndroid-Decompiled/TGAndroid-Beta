package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {p0c.Qj, p0c.Rj, p0c.Uj, p0c.Tj, p0c.Sj, p0c.Yj, p0c.Zj};
    public static final int[] w = {2131232155, 2131232149, 2131232152, 2131232150, 2131232151, 2131232156, 2131232148};
    public static final int[] x = {2131748428, 2131748437, 2131748432, 2131748111, 2131748434, 2131748444, 2131752570};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public owc a;
    public nwc b;
    public FrameLayout c;
    public View d;
    public final oj9 e;
    public boolean f;
    public int h;
    public int n;

    public qb3() {
        super(null);
        this.e = new oj9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131747960, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        r1c.h(p0c.U6, null, b6Var);
        owc owcVar = new owc(context, null);
        this.a = owcVar;
        owcVar.setAdapter(new wo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.n(-2, true);
        b6Var.addView(this.a, n6f.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, n6f.e(-1, 0, 48));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(oh0.h(this.h) - bm.M(9.66f));
        this.c.addView(this.b, n6f.c(48.0f, -1));
        this.c.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        FrameLayout frameLayout = this.c;
        qm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(v7e.m(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        owc owcVar2 = this.a;
        dxa dxaVar = this.simpleActionBar;
        k0c k0cVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = owcVar2;
        baseSimpleGlass.a.c(owcVar2);
        baseSimpleGlass.l(b6Var, dxaVar, k0cVar);
        getBaseSimpleGlass().p = new nh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, n6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final k0c getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (bm.B(p0c.v0(null, p0c.q8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= bm.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(oh0.h(i2) - bm.M(9.66f));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            nb3 nb3Var = (nb3) it.next();
            qb3 qb3Var = nb3Var.w3;
            oh0.i(nb3Var, qb3Var.h, qb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            xw7.e().k(xw7.z4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void y0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof nb3)) {
            return;
        }
        nb3 nb3Var = (nb3) currentView;
        nb3Var.k1(new jb3(nb3Var));
    }
}
