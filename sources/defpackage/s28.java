package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class s28 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public su7 f;
    public wu7 h;
    public t4f n;
    public boolean r;

    public s28(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 15));
        FrameLayout frameLayout = new FrameLayout(context);
        t4f t4fVar = new t4f(this, new iz4(this, (byte) 26), new vl6(this, (byte) 28), null);
        this.n = t4fVar;
        t4fVar.z1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, nqh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.n;
    }

    public final boolean h0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((p28) arrayList.get(0)).a != 0 || ((p28) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean i0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !h0() && ((p28) h50.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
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
        wu7 wu7Var = this.h;
        if (wu7Var != null) {
            wu7Var.run();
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
                su7 su7Var = this.f;
                if (su7Var != null) {
                    su7Var.run();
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
                    if ((childAt instanceof xfe) && ((xfe) childAt).b == -1) {
                        if (this.r) {
                            i = aje.Z5;
                        } else {
                            i = aje.Y5;
                        }
                        cke.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
