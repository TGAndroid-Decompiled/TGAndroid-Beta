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
public final class u49 extends e implements a38 {
    public final boolean H;
    public oo9 a;
    public xh6 b;
    public t49 c;
    public w94 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public u49() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.p6));
        hashSet.add(Integer.valueOf(ord.o6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        n4b n4bVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.H;
        if (z) {
            n4bVar.setTitle(qo6.M0(2131753635, null));
        } else if (z) {
            n4bVar.setTitle(qo6.M0(2131750652, null));
        } else {
            n4bVar.setTitle(qo6.M0(2131747924, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.d = w94Var;
        if (z) {
            w94Var.setText(qo6.M0(2131747808, null));
        } else {
            w94Var.setText(qo6.M0(2131747792, null));
        }
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.z1();
        this.a.setItemSelectorColorProvider(new s49(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        oo9 oo9Var2 = this.a;
        xh6 xh6Var = new xh6(1, false);
        this.b = xh6Var;
        oo9Var2.setLayoutManager(xh6Var);
        this.a.setVerticalScrollBarEnabled(false);
        oo9 oo9Var3 = this.a;
        t49 t49Var = new t49(this, context);
        this.c = t49Var;
        oo9Var3.setAdapter(t49Var);
        oo9 oo9Var4 = this.a;
        if (qo6.a0) {
            i = 1;
        }
        oo9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        frameLayout.addView(this.d, tzg.c(-1.0f, -1));
        this.a.setOnItemClickListener(new uo4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new s49(this));
        if (z) {
            this.a.setOnScrollListener(new bk7(this, (byte) 10));
            int i2 = getMessagesController().D0;
            w94 w94Var2 = this.d;
            if (i2 < 0) {
                w94Var2.b();
            } else {
                w94Var2.c();
            }
        }
        i0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo9 oo9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kq7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (oo9Var = this.a) != null) {
                int childCount = oo9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof sw6) {
                        ((sw6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == e38.i0) {
            this.d.c();
            i0();
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 6);
        arrayList.add(new ssd(this.a, 16, new Class[]{sw6.class, ow6.class, or5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.a, 0, new Class[]{sw6.class}, new String[]{"statusColor"}, (Drawable[]) null, be2Var, ord.s6));
        arrayList.add(new ssd(this.a, 0, new Class[]{sw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        return arrayList;
    }

    public final void h0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        y66 K = y66.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(ord.v0(null, ord.X5, false)));
        boolean z3 = this.H;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, qo6.M0(2131743360, null), new g49(this, l, (byte) 3), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232430;
        }
        K.m(i, new w07(this, l), qo6.M0(2131745885, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    public final void i0() {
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
        t49 t49Var = this.c;
        if (t49Var != null) {
            t49Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        e38.f(this.currentAccount).b(this, 2);
        if (this.H) {
            e38.f(this.currentAccount).b(this, e38.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, 2);
        if (this.H) {
            e38.f(this.currentAccount).n(this, e38.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t49 t49Var = this.c;
        if (t49Var != null) {
            t49Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            w94 w94Var = this.d;
            if (w94Var != null) {
                w94Var.setProgressBarColor(ord.v0(null, ord.b6, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
