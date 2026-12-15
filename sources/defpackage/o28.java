package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class o28 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public j28 f;
    public k28 h;
    public akc n;
    public boolean r;

    public o28(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
        super(null);
        this.a = charSequence;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.r = !arrayList.isEmpty();
    }

    public final boolean a0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((l28) arrayList.get(0)).a != 0 || ((l28) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean b0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !a0() && ((l28) o40.h(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 15));
        FrameLayout frameLayout = new FrameLayout(context);
        akc akcVar = new akc(this, new jy4(this, (byte) 26), new ws6(this, (byte) 24), null);
        this.n = akcVar;
        akcVar.y1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, l3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.n;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        k28 k28Var = this.h;
        if (k28Var != null) {
            k28Var.run();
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
                j28 j28Var = this.f;
                if (j28Var != null) {
                    j28Var.run();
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
                    if ((childAt instanceof evb) && ((evb) childAt).b == -1) {
                        if (this.r) {
                            i = gyb.Z5;
                        } else {
                            i = gyb.Y5;
                        }
                        izb.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
