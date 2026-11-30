package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class tv7 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public vi7 f;
    public an7 h;
    public hcc n;
    public boolean r;

    public tv7(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
        super(null);
        this.a = charSequence;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.r = !arrayList.isEmpty();
    }

    public final boolean X() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((qv7) arrayList.get(0)).a != 0 || ((qv7) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean Y() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !X() && ((qv7) b00.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 16));
        FrameLayout frameLayout = new FrameLayout(context);
        hcc hccVar = new hcc(this, new vu4(this, (byte) 24), new gn6(this, (byte) 25), null);
        this.n = hccVar;
        hccVar.u1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, que.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.n;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        an7 an7Var = this.h;
        if (an7Var != null) {
            an7Var.run();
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
                vi7 vi7Var = this.f;
                if (vi7Var != null) {
                    vi7Var.run();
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
                    if ((childAt instanceof lnb) && ((lnb) childAt).b == -1) {
                        if (this.r) {
                            i = pqb.f6;
                        } else {
                            i = pqb.e6;
                        }
                        nrb.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
