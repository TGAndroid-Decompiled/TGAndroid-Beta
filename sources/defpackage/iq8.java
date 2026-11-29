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
public final class iq8 extends e implements kp7 {
    public final boolean E;
    public u99 a;
    public v66 b;
    public hq8 c;
    public g44 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public iq8() {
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
        bw5 I = bw5.I(this, view);
        int i = 0;
        I.X(new ColorDrawable(brb.w0(null, brb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        I.k(0, nd6.M0(2131743534, null), new h78(this, l, (byte) 28), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232421;
        }
        I.l(i, new qi6(this, l), nd6.M0(2131746016, null), z2, true);
        I.Y = 190;
        I.a0();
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
        hq8 hq8Var = this.c;
        if (hq8Var != null) {
            hq8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.v6));
        hashSet.add(Integer.valueOf(brb.u6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        eoa eoaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            eoaVar.setTitle(nd6.M0(2131753642, null));
        } else if (z) {
            eoaVar.setTitle(nd6.M0(2131750662, null));
        } else {
            eoaVar.setTitle(nd6.M0(2131748012, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.d = g44Var;
        if (z) {
            g44Var.setText(nd6.M0(2131747938, null));
        } else {
            g44Var.setText(nd6.M0(2131747922, null));
        }
        u99 u99Var = new u99(context, null);
        this.a = u99Var;
        u99Var.t1();
        this.a.setItemSelectorColorProvider(new gq8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        u99 u99Var2 = this.a;
        v66 v66Var = new v66(1, false);
        this.b = v66Var;
        u99Var2.setLayoutManager(v66Var);
        this.a.setVerticalScrollBarEnabled(false);
        u99 u99Var3 = this.a;
        hq8 hq8Var = new hq8(this, context);
        this.c = hq8Var;
        u99Var3.setAdapter(hq8Var);
        u99 u99Var4 = this.a;
        if (nd6.a0) {
            i = 1;
        }
        u99Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        frameLayout.addView(this.d, dve.c(-1.0f, -1));
        this.a.setOnItemClickListener(new mh4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new gq8(this));
        if (z) {
            this.a.setOnScrollListener(new ur7(this, (byte) 7));
            int i2 = getMessagesController().y0;
            g44 g44Var2 = this.d;
            if (i2 < 0) {
                g44Var2.b();
            } else {
                g44Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u99 u99Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ye7.t5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (u99Var = this.a) != null) {
                int childCount = u99Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof ll6) {
                        ((ll6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == op7.g0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ib2 ib2Var = new ib2(this, (byte) 6);
        arrayList.add(new csb(this.a, 16, new Class[]{ll6.class, il6.class, fh5.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        arrayList.add(new csb(this.a, 0, new Class[]{ll6.class}, new String[]{"statusColor"}, (Drawable[]) null, ib2Var, brb.y6));
        arrayList.add(new csb(this.a, 0, new Class[]{ll6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ib2Var, brb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        op7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            op7.f(this.currentAccount).b(this, op7.g0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            op7.f(this.currentAccount).n(this, op7.g0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hq8 hq8Var = this.c;
        if (hq8Var != null) {
            hq8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            g44 g44Var = this.d;
            if (g44Var != null) {
                g44Var.setProgressBarColor(brb.w0(null, brb.h6, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
