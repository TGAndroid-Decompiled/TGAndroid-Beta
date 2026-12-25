package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class de3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {d7c.Qj, d7c.Rj, d7c.Uj, d7c.Tj, d7c.Sj, d7c.Yj, d7c.Zj};
    public static final int[] w = {2131232156, 2131232150, 2131232153, 2131232151, 2131232152, 2131232157, 2131232149};
    public static final int[] x = {2131748398, 2131748407, 2131748402, 2131748083, 2131748404, 2131748414, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public o4d a;
    public n4d b;
    public FrameLayout c;
    public View d;
    public final hp9 e;
    public boolean f;
    public int h;
    public int n;

    public de3() {
        super(null);
        this.e = new hp9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof ae3)) {
            return;
        }
        ae3 ae3Var = (ae3) currentView;
        ae3Var.k1(new wd3(ae3Var));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131747932, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        f8c.h(d7c.U6, null, b6Var);
        o4d o4dVar = new o4d(context, null);
        this.a = o4dVar;
        o4dVar.setAdapter(new dr2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.m(-2, true);
        b6Var.addView(this.a, eff.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, eff.e(-1, 0, 48));
        this.d.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(zi0.h(this.h) - cn.M(9.66f));
        this.c.addView(this.b, eff.c(48.0f, -1));
        this.c.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        FrameLayout frameLayout = this.c;
        ho0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(che.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        o4d o4dVar2 = this.a;
        v3b v3bVar = this.simpleActionBar;
        z6c z6cVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = o4dVar2;
        baseSimpleGlass.a.c(o4dVar2);
        baseSimpleGlass.l(b6Var, v3bVar, z6cVar);
        getBaseSimpleGlass().p = new yi0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final z6c getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (cn.B(d7c.v0(null, d7c.q8, false)) <= 0.721f) {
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
            ae3 ae3Var = (ae3) it.next();
            de3 de3Var = ae3Var.z3;
            zi0.i(ae3Var, de3Var.h, de3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            v28.e().k(v28.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
