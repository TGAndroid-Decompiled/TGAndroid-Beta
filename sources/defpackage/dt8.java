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
public final class dt8 extends e implements as7 {
    public final boolean E;
    public mc9 a;
    public v86 b;
    public ct8 c;
    public e54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public dt8() {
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
        cy5 K = cy5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(xtb.w0(null, xtb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, pf6.M0(2131743552, null), new ns8(this, l, (byte) 3), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232423;
        }
        K.m(i, new rk6(this, l), pf6.M0(2131746035, null), z2, true);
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
        ct8 ct8Var = this.c;
        if (ct8Var != null) {
            ct8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.v6));
        hashSet.add(Integer.valueOf(xtb.u6));
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        bra braVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            braVar.setTitle(pf6.M0(2131753666, null));
        } else if (z) {
            braVar.setTitle(pf6.M0(2131750686, null));
        } else {
            braVar.setTitle(pf6.M0(2131748033, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        if (z) {
            e54Var.setText(pf6.M0(2131747957, null));
        } else {
            e54Var.setText(pf6.M0(2131747941, null));
        }
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.y1();
        this.a.setItemSelectorColorProvider(new at8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        mc9 mc9Var2 = this.a;
        v86 v86Var = new v86(1, false);
        this.b = v86Var;
        mc9Var2.setLayoutManager(v86Var);
        this.a.setVerticalScrollBarEnabled(false);
        mc9 mc9Var3 = this.a;
        ct8 ct8Var = new ct8(this, context);
        this.c = ct8Var;
        mc9Var3.setAdapter(ct8Var);
        mc9 mc9Var4 = this.a;
        if (pf6.a0) {
            i = 1;
        }
        mc9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, tye.c(-1.0f, -1));
        frameLayout.addView(this.d, tye.c(-1.0f, -1));
        this.a.setOnItemClickListener(new vj4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new at8(this));
        if (z) {
            this.a.setOnScrollListener(new mu7(this, (byte) 7));
            int i2 = getMessagesController().y0;
            e54 e54Var2 = this.d;
            if (i2 < 0) {
                e54Var2.b();
            } else {
                e54Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mc9 mc9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = zg7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (mc9Var = this.a) != null) {
                int childCount = mc9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof ln6) {
                        ((ln6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == es7.g0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 6);
        arrayList.add(new xub(this.a, 16, new Class[]{ln6.class, in6.class, gj5.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        arrayList.add(new xub(this.a, 0, new Class[]{ln6.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, xtb.y6));
        arrayList.add(new xub(this.a, 0, new Class[]{ln6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, xtb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        es7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            es7.f(this.currentAccount).b(this, es7.g0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            es7.f(this.currentAccount).n(this, es7.g0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ct8 ct8Var = this.c;
        if (ct8Var != null) {
            ct8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            e54 e54Var = this.d;
            if (e54Var != null) {
                e54Var.setProgressBarColor(xtb.w0(null, xtb.h6, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
