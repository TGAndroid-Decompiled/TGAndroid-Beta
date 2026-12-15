package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {eyb.Qj, eyb.Rj, eyb.Uj, eyb.Tj, eyb.Sj, eyb.Yj, eyb.Zj};
    public static final int[] w = {2131232151, 2131232145, 2131232148, 2131232146, 2131232147, 2131232152, 2131232144};
    public static final int[] x = {2131748477, 2131748486, 2131748481, 2131748160, 2131748483, 2131748493, 2131752570};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public ftc a;
    public etc b;
    public FrameLayout c;
    public View d;
    public final rh9 e;
    public boolean f;
    public int h;
    public int n;

    public vb3() {
        super(null);
        this.e = new rh9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131748009, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        gzb.h(eyb.U6, null, b6Var);
        ftc ftcVar = new ftc(context, null);
        this.a = ftcVar;
        ftcVar.setAdapter(new yo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        b6Var.addView(this.a, j3f.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, j3f.e(-1, 0, 48));
        this.d.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(oh0.h(this.h) - bm.M(9.66f));
        this.c.addView(this.b, j3f.c(48.0f, -1));
        this.c.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        FrameLayout frameLayout = this.c;
        rm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(s4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        ftc ftcVar2 = this.a;
        cva cvaVar = this.simpleActionBar;
        ayb aybVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = ftcVar2;
        baseSimpleGlass.a.c(ftcVar2);
        baseSimpleGlass.l(b6Var, cvaVar, aybVar);
        getBaseSimpleGlass().p = new nh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, j3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final ayb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (bm.B(eyb.v0(null, eyb.q8, false)) <= 0.721f) {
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
            sb3 sb3Var = (sb3) it.next();
            vb3 vb3Var = sb3Var.x3;
            oh0.i(sb3Var, vb3Var.h, vb3Var.n, bm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            sv7.e().k(sv7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void y0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof sb3)) {
            return;
        }
        sb3 sb3Var = (sb3) currentView;
        sb3Var.j1(new ob3(sb3Var));
    }
}
