package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hb3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {jwb.Wj, jwb.Xj, jwb.ak, jwb.Zj, jwb.Yj, jwb.ek, jwb.fk};
    public static final int[] w = {2131232151, 2131232145, 2131232148, 2131232146, 2131232147, 2131232152, 2131232144};
    public static final int[] x = {2131748486, 2131748495, 2131748490, 2131748176, 2131748492, 2131748502, 2131752570};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public crc a;
    public brc b;
    public FrameLayout c;
    public View d;
    public final lg9 e;
    public boolean f;
    public int h;
    public int n;

    public hb3() {
        super(null);
        this.e = new lg9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131748025, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        hxb.h(jwb.a7, null, b6Var);
        crc crcVar = new crc(context, null);
        this.a = crcVar;
        crcVar.setAdapter(new mo2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, b1f.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, b1f.e(-1, 0, 48));
        this.d.getLayoutParams().height = am.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(oh0.h(this.h) - am.M(9.66f));
        this.c.addView(this.b, b1f.c(48.0f, -1));
        this.c.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        FrameLayout frameLayout = this.c;
        rm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(o2e.l(this.resourceProvider));
        c.r(am.M(9.66f));
        c.s(am.M(18.0f));
        frameLayout.setBackground(c);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        crc crcVar2 = this.a;
        qta qtaVar = this.simpleActionBar;
        ewb ewbVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = crcVar2;
        baseSimpleGlass.a.c(crcVar2);
        baseSimpleGlass.l(b6Var, qtaVar, ewbVar);
        getBaseSimpleGlass().p = new nh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final ewb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (am.B(jwb.x0(null, jwb.w8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= am.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(oh0.h(i2) - am.M(9.66f));
        this.d.getLayoutParams().height = am.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            eb3 eb3Var = (eb3) it.next();
            hb3 hb3Var = eb3Var.x3;
            oh0.i(eb3Var, hb3Var.h, hb3Var.n, am.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            ru7.e().k(ru7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void y0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof eb3)) {
            return;
        }
        eb3 eb3Var = (eb3) currentView;
        eb3Var.j1(new ab3(eb3Var));
    }
}
