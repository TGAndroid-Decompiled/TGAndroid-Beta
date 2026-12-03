package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class uy7 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public nf7 f;
    public rp7 h;
    public pfc n;
    public boolean r;

    public uy7(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
        super(null);
        this.a = charSequence;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.r = !arrayList.isEmpty();
    }

    public final boolean Z() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((ry7) arrayList.get(0)).a != 0 || ((ry7) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean a0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !Z() && ((ry7) z00.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 15));
        FrameLayout frameLayout = new FrameLayout(context);
        pfc pfcVar = new pfc(this, new yw4(this, (byte) 25), new zp6(this, (byte) 24), null);
        this.n = pfcVar;
        pfcVar.y1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, sye.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.n;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        rp7 rp7Var = this.h;
        if (rp7Var != null) {
            rp7Var.run();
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
                nf7 nf7Var = this.f;
                if (nf7Var != null) {
                    nf7Var.run();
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
                    if ((childAt instanceof tqb) && ((tqb) childAt).b == -1) {
                        if (this.r) {
                            i = wtb.f6;
                        } else {
                            i = wtb.e6;
                        }
                        uub.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
