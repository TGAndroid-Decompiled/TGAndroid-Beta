package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class n93 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {ave.Qj, ave.Rj, ave.Uj, ave.Tj, ave.Sj, ave.Yj, ave.Zj};
    public static final int[] w = {2131232156, 2131232150, 2131232153, 2131232151, 2131232152, 2131232157, 2131232149};
    public static final int[] x = {2131748365, 2131748404, 2131748399, 2131748050, 2131748401, 2131748411, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public urf a;
    public trf b;
    public FrameLayout c;
    public View d;
    public final ed9 e;
    public boolean f;
    public int h;
    public int n;

    public n93() {
        super(null);
        this.e = new ed9(0, false);
    }

    public final void E0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof k93)) {
            return;
        }
        k93 k93Var = (k93) currentView;
        k93Var.k1(new g93(k93Var));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131747899, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 11));
        c6 c6Var = new c6(context, (byte) 12);
        bwe.h(ave.U6, null, c6Var);
        urf urfVar = new urf(context, null);
        this.a = urfVar;
        urfVar.setAdapter(new vm2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        c6Var.addView(this.a, g2i.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        c6Var.addView(view, g2i.e(-1, 0, 48));
        this.d.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(xh0.h(this.h) - pm.M(9.66f));
        this.c.addView(this.b, g2i.c(48.0f, -1));
        this.c.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        FrameLayout frameLayout = this.c;
        cn0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        frameLayout.setBackground(c);
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        urf urfVar2 = this.a;
        poa poaVar = this.simpleActionBar;
        wue wueVar = this.resourceProvider;
        baseSimpleGlass.n = c6Var;
        baseSimpleGlass.o = urfVar2;
        baseSimpleGlass.a.c(urfVar2);
        baseSimpleGlass.l(c6Var, poaVar, wueVar);
        getBaseSimpleGlass().p = new wh0(this, c6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        c6Var.addView(this.c, g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = c6Var;
        return c6Var;
    }

    @Override
    public final wue getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (pm.B(ave.v0(null, ave.q8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= pm.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(xh0.h(i2) - pm.M(9.66f));
        this.d.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            k93 k93Var = (k93) it.next();
            n93 n93Var = k93Var.z3;
            xh0.i(k93Var, n93Var.h, n93Var.n, pm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            ws7.e().k(ws7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
