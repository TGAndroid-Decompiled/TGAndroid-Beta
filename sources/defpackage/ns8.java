package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ns8 extends e implements jr7 {
    public final boolean E;
    public tb9 a;
    public b86 b;
    public ms8 c;
    public k44 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public ns8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void Y(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        ix5 K = ix5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(ctb.w0(null, ctb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, ve6.M0(2131743558, null), new is8(this, l, (byte) 2), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232423;
        }
        K.m(i, new xj6(this, l), ve6.M0(2131746040, null), z2, true);
        K.d0 = 190;
        K.c0();
    }

    public final void Z() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().y0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.E;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().x0.size();
                if (size != 0) {
                    if (z) {
                        int i3 = this.e;
                        this.e = i3 + 1;
                        this.n = i3;
                    }
                    int i4 = this.e;
                    this.r = i4;
                    int i5 = i4 + size;
                    this.s = i5;
                    int i6 = i5 + 1;
                    this.e = i6;
                    this.w = i5;
                    if (!z) {
                        this.e = i5 + 2;
                        this.x = i6;
                    }
                } else {
                    this.n = -1;
                    this.r = -1;
                    this.s = -1;
                    this.w = -1;
                    this.x = -1;
                }
            } else {
                throw null;
            }
        }
        ms8 ms8Var = this.c;
        if (ms8Var != null) {
            ms8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.v6));
        hashSet.add(Integer.valueOf(ctb.u6));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        kqa kqaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            kqaVar.setTitle(ve6.M0(2131753666, null));
        } else if (z) {
            kqaVar.setTitle(ve6.M0(2131750686, null));
        } else {
            kqaVar.setTitle(ve6.M0(2131748036, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k44 k44Var = new k44(context, null);
        this.d = k44Var;
        if (z) {
            k44Var.setText(ve6.M0(2131747962, null));
        } else {
            k44Var.setText(ve6.M0(2131747946, null));
        }
        tb9 tb9Var = new tb9(context, null);
        this.a = tb9Var;
        tb9Var.x1();
        this.a.setItemSelectorColorProvider(new ks8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        tb9 tb9Var2 = this.a;
        b86 b86Var = new b86(1, false);
        this.b = b86Var;
        tb9Var2.setLayoutManager(b86Var);
        this.a.setVerticalScrollBarEnabled(false);
        tb9 tb9Var3 = this.a;
        ms8 ms8Var = new ms8(this, context);
        this.c = ms8Var;
        tb9Var3.setAdapter(ms8Var);
        tb9 tb9Var4 = this.a;
        if (ve6.a0) {
            i = 1;
        }
        tb9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        frameLayout.addView(this.d, uxe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new bj4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new ks8(this));
        if (z) {
            this.a.setOnScrollListener(new vt7(this, (byte) 7));
            int i2 = getMessagesController().y0;
            k44 k44Var2 = this.d;
            if (i2 < 0) {
                k44Var2.b();
            } else {
                k44Var2.c();
            }
        }
        Z();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tb9 tb9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = fg7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (tb9Var = this.a) != null) {
                int childCount = tb9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof sm6) {
                        ((sm6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == nr7.g0) {
            this.d.c();
            Z();
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 6);
        arrayList.add(new cub(this.a, 16, new Class[]{sm6.class, pm6.class, mi5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        arrayList.add(new cub(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(this.a, 0, new Class[]{sm6.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, ctb.y6));
        arrayList.add(new cub(this.a, 0, new Class[]{sm6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, ctb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        nr7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            nr7.f(this.currentAccount).b(this, nr7.g0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            nr7.f(this.currentAccount).n(this, nr7.g0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ms8 ms8Var = this.c;
        if (ms8Var != null) {
            ms8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            k44 k44Var = this.d;
            if (k44Var != null) {
                k44Var.setProgressBarColor(ctb.w0(null, ctb.h6, false));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
