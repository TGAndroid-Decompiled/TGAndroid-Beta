package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class na8 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public x28 f;
    public d28 h;
    public yuc n;
    public boolean r;

    public na8(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 16));
        FrameLayout frameLayout = new FrameLayout(context);
        yuc yucVar = new yuc(this, new o35(this, (byte) 26), new xs6(this, (byte) 29), null);
        this.n = yucVar;
        yucVar.z1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, mgf.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final boolean g0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((ka8) arrayList.get(0)).a != 0 || ((ka8) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.n;
    }

    public final boolean h0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !g0() && ((ka8) y50.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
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
        d28 d28Var = this.h;
        if (d28Var != null) {
            d28Var.run();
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
                x28 x28Var = this.f;
                if (x28Var != null) {
                    x28Var.run();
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
                    if ((childAt instanceof g5c) && ((g5c) childAt).b == -1) {
                        if (this.r) {
                            i = l8c.Z5;
                        } else {
                            i = l8c.Y5;
                        }
                        n9c.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
