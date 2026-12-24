package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fe3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {l8c.Qj, l8c.Rj, l8c.Uj, l8c.Tj, l8c.Sj, l8c.Yj, l8c.Zj};
    public static final int[] w = {2131232156, 2131232150, 2131232153, 2131232151, 2131232152, 2131232157, 2131232149};
    public static final int[] x = {2131748395, 2131748404, 2131748399, 2131748080, 2131748401, 2131748411, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public z5d a;
    public y5d b;
    public FrameLayout c;
    public View d;
    public final hq9 e;
    public boolean f;
    public int h;
    public int n;

    public fe3() {
        super(null);
        this.e = new hq9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof ce3)) {
            return;
        }
        ce3 ce3Var = (ce3) currentView;
        ce3Var.k1(new yd3(ce3Var));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131747929, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        n9c.h(l8c.U6, null, b6Var);
        z5d z5dVar = new z5d(context, null);
        this.a = z5dVar;
        z5dVar.setAdapter(new fr2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.m(-2, true);
        b6Var.addView(this.a, mgf.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, mgf.e(-1, 0, 48));
        this.d.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(zi0.h(this.h) - cn.M(9.66f));
        this.c.addView(this.b, mgf.c(48.0f, -1));
        this.c.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        FrameLayout frameLayout = this.c;
        io0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        z5d z5dVar2 = this.a;
        v4b v4bVar = this.simpleActionBar;
        h8c h8cVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = z5dVar2;
        baseSimpleGlass.a.c(z5dVar2);
        baseSimpleGlass.l(b6Var, v4bVar, h8cVar);
        getBaseSimpleGlass().p = new yi0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final h8c getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (cn.B(l8c.v0(null, l8c.q8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= cn.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(zi0.h(i2) - cn.M(9.66f));
        this.d.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ce3 ce3Var = (ce3) it.next();
            fe3 fe3Var = ce3Var.z3;
            zi0.i(ce3Var, fe3Var.h, fe3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            j38.e().k(j38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
