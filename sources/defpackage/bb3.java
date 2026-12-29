package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {yle.Qj, yle.Rj, yle.Uj, yle.Tj, yle.Sj, yle.Yj, yle.Zj};
    public static final int[] w = {2131232156, 2131232150, 2131232153, 2131232151, 2131232152, 2131232157, 2131232149};
    public static final int[] x = {2131748365, 2131748404, 2131748399, 2131748050, 2131748401, 2131748411, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public qjf a;
    public pjf b;
    public FrameLayout c;
    public View d;
    public final oi9 e;
    public boolean f;
    public int h;
    public int n;

    public bb3() {
        super(null);
        this.e = new oi9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof ya3)) {
            return;
        }
        ya3 ya3Var = (ya3) currentView;
        ya3Var.k1(new ua3(ya3Var));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131747899, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 11));
        a6 a6Var = new a6(context, (byte) 12);
        ane.h(yle.U6, null, a6Var);
        qjf qjfVar = new qjf(context, null);
        this.a = qjfVar;
        qjfVar.setAdapter(new jo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        a6Var.addView(this.a, euh.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        a6Var.addView(view, euh.e(-1, 0, 48));
        this.d.getLayoutParams().height = nm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(di0.h(this.h) - nm.M(9.66f));
        this.c.addView(this.b, euh.c(48.0f, -1));
        this.c.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        FrameLayout frameLayout = this.c;
        in0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(awg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        qjf qjfVar2 = this.a;
        gva gvaVar = this.simpleActionBar;
        ule uleVar = this.resourceProvider;
        baseSimpleGlass.n = a6Var;
        baseSimpleGlass.o = qjfVar2;
        baseSimpleGlass.a.c(qjfVar2);
        baseSimpleGlass.l(a6Var, gvaVar, uleVar);
        getBaseSimpleGlass().p = new ci0(this, a6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        a6Var.addView(this.c, euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = a6Var;
        return a6Var;
    }

    @Override
    public final ule getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (nm.B(yle.v0(null, yle.q8, false)) <= 0.721f) {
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
            ya3 ya3Var = (ya3) it.next();
            bb3 bb3Var = ya3Var.z3;
            di0.i(ya3Var, bb3Var.h, bb3Var.n, nm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            ex7.e().k(ex7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
