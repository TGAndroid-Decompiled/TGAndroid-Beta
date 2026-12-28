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
    public static final int[] s = {aje.Qj, aje.Rj, aje.Uj, aje.Tj, aje.Sj, aje.Yj, aje.Zj};
    public static final int[] w = {2131232156, 2131232150, 2131232153, 2131232151, 2131232152, 2131232157, 2131232149};
    public static final int[] x = {2131748398, 2131748407, 2131748402, 2131748083, 2131748404, 2131748414, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public tff a;
    public sff b;
    public FrameLayout c;
    public View d;
    public final wg9 e;
    public boolean f;
    public int h;
    public int n;

    public ab3() {
        super(null);
        this.e = new wg9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof xa3)) {
            return;
        }
        xa3 xa3Var = (xa3) currentView;
        xa3Var.k1(new ta3(xa3Var));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131747932, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 11));
        a6 a6Var = new a6(context, (byte) 12);
        cke.h(aje.U6, null, a6Var);
        tff tffVar = new tff(context, null);
        this.a = tffVar;
        tffVar.setAdapter(new io2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        a6Var.addView(this.a, nqh.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        a6Var.addView(view, nqh.e(-1, 0, 48));
        this.d.getLayoutParams().height = nm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(di0.h(this.h) - nm.M(9.66f));
        this.c.addView(this.b, nqh.c(48.0f, -1));
        this.c.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        FrameLayout frameLayout = this.c;
        in0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(ksg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        tff tffVar2 = this.a;
        mta mtaVar = this.simpleActionBar;
        wie wieVar = this.resourceProvider;
        baseSimpleGlass.n = a6Var;
        baseSimpleGlass.o = tffVar2;
        baseSimpleGlass.a.c(tffVar2);
        baseSimpleGlass.l(a6Var, mtaVar, wieVar);
        getBaseSimpleGlass().p = new ci0(this, a6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        a6Var.addView(this.c, nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = a6Var;
        return a6Var;
    }

    @Override
    public final wie getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (nm.B(aje.v0(null, aje.q8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= nm.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(di0.h(i2) - nm.M(9.66f));
        this.d.getLayoutParams().height = nm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            xa3 xa3Var = (xa3) it.next();
            ab3 ab3Var = xa3Var.z3;
            di0.i(xa3Var, ab3Var.h, ab3Var.n, nm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            yv7.e().k(yv7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
