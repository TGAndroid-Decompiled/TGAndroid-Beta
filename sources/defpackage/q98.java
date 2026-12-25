package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class q98 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public p18 f;
    public t18 h;
    public ptc n;
    public boolean r;

    public q98(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
        super(null);
        this.a = charSequence;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.r = !arrayList.isEmpty();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 15));
        FrameLayout frameLayout = new FrameLayout(context);
        ptc ptcVar = new ptc(this, new m35(this, (byte) 26), new gs6(this, (byte) 28), null);
        this.n = ptcVar;
        ptcVar.z1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, eff.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final boolean g0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((n98) arrayList.get(0)).a != 0 || ((n98) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.n;
    }

    public final boolean h0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !g0() && ((n98) y50.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        t18 t18Var = this.h;
        if (t18Var != null) {
            t18Var.run();
        }
        super.onBecomeFullyHidden();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.r) {
            ArrayList arrayList = this.b;
            if (!arrayList.isEmpty()) {
                arrayList.clear();
                p18 p18Var = this.f;
                if (p18Var != null) {
                    p18Var.run();
                }
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        super.onThemeColorsChanged();
        try {
            if (this.n != null) {
                for (int i2 = 0; i2 < this.n.getChildCount(); i2++) {
                    View childAt = this.n.getChildAt(i2);
                    if ((childAt instanceof a4c) && ((a4c) childAt).b == -1) {
                        if (this.r) {
                            i = d7c.Z5;
                        } else {
                            i = d7c.Y5;
                        }
                        f8c.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
