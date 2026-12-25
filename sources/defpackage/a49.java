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
public final class a49 extends e implements r28 {
    public final boolean H;
    public un9 a;
    public bi6 b;
    public z39 c;
    public aa4 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public a49() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.p6));
        hashSet.add(Integer.valueOf(d7c.o6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        v3b v3bVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.H;
        if (z) {
            v3bVar.setTitle(uo6.M0(2131753635, null));
        } else if (z) {
            v3bVar.setTitle(uo6.M0(2131750652, null));
        } else {
            v3bVar.setTitle(uo6.M0(2131747924, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.d = aa4Var;
        if (z) {
            aa4Var.setText(uo6.M0(2131747808, null));
        } else {
            aa4Var.setText(uo6.M0(2131747792, null));
        }
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.z1();
        this.a.setItemSelectorColorProvider(new w39(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        un9 un9Var2 = this.a;
        bi6 bi6Var = new bi6(1, false);
        this.b = bi6Var;
        un9Var2.setLayoutManager(bi6Var);
        this.a.setVerticalScrollBarEnabled(false);
        un9 un9Var3 = this.a;
        z39 z39Var = new z39(this, context);
        this.c = z39Var;
        un9Var3.setAdapter(z39Var);
        un9 un9Var4 = this.a;
        if (uo6.a0) {
            i = 1;
        }
        un9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        this.a.setOnItemClickListener(new cp4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new w39(this));
        if (z) {
            this.a.setOnScrollListener(new wj7(this, (byte) 10));
            int i2 = getMessagesController().D0;
            aa4 aa4Var2 = this.d;
            if (i2 < 0) {
                aa4Var2.b();
            } else {
                aa4Var2.c();
            }
        }
        h0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        un9 un9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = cq7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (un9Var = this.a) != null) {
                int childCount = un9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof ww6) {
                        ((ww6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == v28.i0) {
            this.d.c();
            h0();
        }
    }

    public final void g0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        d76 K = d76.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(d7c.v0(null, d7c.X5, false)));
        boolean z3 = this.H;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, uo6.M0(2131743360, null), new x39(this, l, (byte) 0), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232430;
        }
        K.m(i, new sy6(this, l), uo6.M0(2131745885, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 6);
        arrayList.add(new h8c(this.a, 16, new Class[]{ww6.class, sw6.class, tr5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.a, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, ie2Var, d7c.s6));
        arrayList.add(new h8c(this.a, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        return arrayList;
    }

    public final void h0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().D0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.H;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().C0.size();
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
        z39 z39Var = this.c;
        if (z39Var != null) {
            z39Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v28.f(this.currentAccount).b(this, 2);
        if (this.H) {
            v28.f(this.currentAccount).b(this, v28.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, 2);
        if (this.H) {
            v28.f(this.currentAccount).n(this, v28.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        z39 z39Var = this.c;
        if (z39Var != null) {
            z39Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            aa4 aa4Var = this.d;
            if (aa4Var != null) {
                aa4Var.setProgressBarColor(d7c.v0(null, d7c.b6, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
