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
public final class ks8 extends e implements gr7 {
    public final boolean E;
    public qb9 a;
    public a86 b;
    public js8 c;
    public j44 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public ks8() {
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
        hx5 K = hx5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(zsb.w0(null, zsb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, ue6.M0(2131743558, null), new fs8(this, l, (byte) 2), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232423;
        }
        K.m(i, new wj6(this, l), ue6.M0(2131746040, null), z2, true);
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
        js8 js8Var = this.c;
        if (js8Var != null) {
            js8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.v6));
        hashSet.add(Integer.valueOf(zsb.u6));
        hashSet.add(Integer.valueOf(zsb.m6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        hqa hqaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            hqaVar.setTitle(ue6.M0(2131753666, null));
        } else if (z) {
            hqaVar.setTitle(ue6.M0(2131750686, null));
        } else {
            hqaVar.setTitle(ue6.M0(2131748036, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        if (z) {
            j44Var.setText(ue6.M0(2131747962, null));
        } else {
            j44Var.setText(ue6.M0(2131747946, null));
        }
        qb9 qb9Var = new qb9(context, null);
        this.a = qb9Var;
        qb9Var.x1();
        this.a.setItemSelectorColorProvider(new hs8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        qb9 qb9Var2 = this.a;
        a86 a86Var = new a86(1, false);
        this.b = a86Var;
        qb9Var2.setLayoutManager(a86Var);
        this.a.setVerticalScrollBarEnabled(false);
        qb9 qb9Var3 = this.a;
        js8 js8Var = new js8(this, context);
        this.c = js8Var;
        qb9Var3.setAdapter(js8Var);
        qb9 qb9Var4 = this.a;
        if (ue6.a0) {
            i = 1;
        }
        qb9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, rxe.c(-1.0f, -1));
        frameLayout.addView(this.d, rxe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new aj4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new hs8(this));
        if (z) {
            this.a.setOnScrollListener(new st7(this, (byte) 7));
            int i2 = getMessagesController().y0;
            j44 j44Var2 = this.d;
            if (i2 < 0) {
                j44Var2.b();
            } else {
                j44Var2.c();
            }
        }
        Z();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qb9 qb9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = fg7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (qb9Var = this.a) != null) {
                int childCount = qb9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof rm6) {
                        ((rm6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == kr7.g0) {
            this.d.c();
            Z();
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 6);
        arrayList.add(new ztb(this.a, 16, new Class[]{rm6.class, om6.class, li5.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        arrayList.add(new ztb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.c7));
        arrayList.add(new ztb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h6));
        arrayList.add(new ztb(this.a, 0, new Class[]{rm6.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, zsb.y6));
        arrayList.add(new ztb(this.a, 0, new Class[]{rm6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, zsb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        kr7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            kr7.f(this.currentAccount).b(this, kr7.g0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kr7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            kr7.f(this.currentAccount).n(this, kr7.g0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        js8 js8Var = this.c;
        if (js8Var != null) {
            js8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j44 j44Var = this.d;
            if (j44Var != null) {
                j44Var.setProgressBarColor(zsb.w0(null, zsb.h6, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
