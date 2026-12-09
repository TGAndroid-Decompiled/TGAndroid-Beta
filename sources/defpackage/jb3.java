package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {nwb.Wj, nwb.Xj, nwb.ak, nwb.Zj, nwb.Yj, nwb.ek, nwb.fk};
    public static final int[] w = {2131232151, 2131232145, 2131232148, 2131232146, 2131232147, 2131232152, 2131232144};
    public static final int[] x = {2131748494, 2131748503, 2131748498, 2131748184, 2131748500, 2131748510, 2131752569};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public mrc a;
    public lrc b;
    public FrameLayout c;
    public View d;
    public final ug9 e;
    public boolean f;
    public int h;
    public int n;

    public jb3() {
        super(null);
        this.e = new ug9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131748033, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 10));
        b6 b6Var = new b6(context, (byte) 10);
        lxb.h(nwb.a7, null, b6Var);
        mrc mrcVar = new mrc(context, null);
        this.a = mrcVar;
        mrcVar.setAdapter(new mo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, k1f.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, k1f.e(-1, 0, 48));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(nh0.h(this.h) - bm.M(9.66f));
        this.c.addView(this.b, k1f.c(48.0f, -1));
        this.c.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        FrameLayout frameLayout = this.c;
        qm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(v2e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        mrc mrcVar2 = this.a;
        xta xtaVar = this.simpleActionBar;
        iwb iwbVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = mrcVar2;
        baseSimpleGlass.a.c(mrcVar2);
        baseSimpleGlass.l(b6Var, xtaVar, iwbVar);
        getBaseSimpleGlass().p = new mh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, k1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final iwb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (bm.B(nwb.x0(null, nwb.w8, false)) <= 0.721f) {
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
        this.c.setTranslationY(nh0.h(i2) - bm.M(9.66f));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            gb3 gb3Var = (gb3) it.next();
            jb3 jb3Var = gb3Var.x3;
            nh0.i(gb3Var, jb3Var.h, jb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            dv7.e().k(dv7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof gb3)) {
            return;
        }
        gb3 gb3Var = (gb3) currentView;
        gb3Var.j1(new cb3(gb3Var));
    }
}
