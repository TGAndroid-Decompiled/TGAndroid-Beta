package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class j48 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public kv7 f;
    public lv7 h;
    public l8f n;
    public boolean r;

    public j48(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 16));
        FrameLayout frameLayout = new FrameLayout(context);
        l8f l8fVar = new l8f(this, new jz4(this, (byte) 26), new c18(this, (byte) 2), null);
        this.n = l8fVar;
        l8fVar.z1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, euh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.n;
    }

    public final boolean h0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((g48) arrayList.get(0)).a != 0 || ((g48) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean i0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !h0() && ((g48) h50.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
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
        lv7 lv7Var = this.h;
        if (lv7Var != null) {
            lv7Var.run();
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
                kv7 kv7Var = this.f;
                if (kv7Var != null) {
                    kv7Var.run();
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
                    if ((childAt instanceof tie) && ((tie) childAt).b == -1) {
                        if (this.r) {
                            i = yle.Z5;
                        } else {
                            i = yle.Y5;
                        }
                        ane.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
