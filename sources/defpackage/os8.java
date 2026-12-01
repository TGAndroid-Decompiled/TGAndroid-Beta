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
public final class os8 extends e implements kr7 {
    public final boolean E;
    public ub9 a;
    public a86 b;
    public ns8 c;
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

    public os8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void Z(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        hx5 K = hx5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(etb.w0(null, etb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, ue6.M0(2131743556, null), new yr8(this, l, (byte) 3), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232423;
        }
        K.m(i, new wj6(this, l), ue6.M0(2131746038, null), z2, true);
        K.d0 = 190;
        K.c0();
    }

    public final void a0() {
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
        ns8 ns8Var = this.c;
        if (ns8Var != null) {
            ns8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.v6));
        hashSet.add(Integer.valueOf(etb.u6));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        lqa lqaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            lqaVar.setTitle(ue6.M0(2131753666, null));
        } else if (z) {
            lqaVar.setTitle(ue6.M0(2131750686, null));
        } else {
            lqaVar.setTitle(ue6.M0(2131748036, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        if (z) {
            j44Var.setText(ue6.M0(2131747960, null));
        } else {
            j44Var.setText(ue6.M0(2131747944, null));
        }
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.x1();
        this.a.setItemSelectorColorProvider(new ls8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        ub9 ub9Var2 = this.a;
        a86 a86Var = new a86(1, false);
        this.b = a86Var;
        ub9Var2.setLayoutManager(a86Var);
        this.a.setVerticalScrollBarEnabled(false);
        ub9 ub9Var3 = this.a;
        ns8 ns8Var = new ns8(this, context);
        this.c = ns8Var;
        ub9Var3.setAdapter(ns8Var);
        ub9 ub9Var4 = this.a;
        if (ue6.a0) {
            i = 1;
        }
        ub9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        frameLayout.addView(this.d, vxe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new aj4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new ls8(this));
        if (z) {
            this.a.setOnScrollListener(new wt7(this, (byte) 7));
            int i2 = getMessagesController().y0;
            j44 j44Var2 = this.d;
            if (i2 < 0) {
                j44Var2.b();
            } else {
                j44Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ub9 ub9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = fg7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (ub9Var = this.a) != null) {
                int childCount = ub9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof rm6) {
                        ((rm6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == or7.g0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 6);
        arrayList.add(new eub(this.a, 16, new Class[]{rm6.class, om6.class, li5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        arrayList.add(new eub(this.a, 0, new Class[]{rm6.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, etb.y6));
        arrayList.add(new eub(this.a, 0, new Class[]{rm6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, etb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        or7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            or7.f(this.currentAccount).b(this, or7.g0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            or7.f(this.currentAccount).n(this, or7.g0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ns8 ns8Var = this.c;
        if (ns8Var != null) {
            ns8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j44 j44Var = this.d;
            if (j44Var != null) {
                j44Var.setProgressBarColor(etb.w0(null, etb.h6, false));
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
