package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class l28 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public da7 f;
    public h28 h;
    public yjc n;
    public boolean r;

    public l28(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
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
        if (arrayList.size() != 1 || ((i28) arrayList.get(0)).a != 0 || ((i28) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean b0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !a0() && ((i28) o40.h(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 15));
        FrameLayout frameLayout = new FrameLayout(context);
        yjc yjcVar = new yjc(this, new hy4(this, (byte) 26), new us6(this, (byte) 24), null);
        this.n = yjcVar;
        yjcVar.y1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, j3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.n;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        h28 h28Var = this.h;
        if (h28Var != null) {
            h28Var.run();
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
                da7 da7Var = this.f;
                if (da7Var != null) {
                    da7Var.run();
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
                    if ((childAt instanceof cvb) && ((cvb) childAt).b == -1) {
                        if (this.r) {
                            i = eyb.Z5;
                        } else {
                            i = eyb.Y5;
                        }
                        gzb.h(i, null, childAt);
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
