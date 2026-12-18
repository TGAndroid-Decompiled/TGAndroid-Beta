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
public final class m39 extends e implements r18 {
    public final boolean H;
    public bn9 a;
    public ug6 b;
    public l39 c;
    public v84 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public m39() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.p6));
        hashSet.add(Integer.valueOf(j6c.o6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        z2b z2bVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.H;
        if (z) {
            z2bVar.setTitle(on6.M0(2131753667, null));
        } else if (z) {
            z2bVar.setTitle(on6.M0(2131750688, null));
        } else {
            z2bVar.setTitle(on6.M0(2131747965, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.d = v84Var;
        if (z) {
            v84Var.setText(on6.M0(2131747849, null));
        } else {
            v84Var.setText(on6.M0(2131747833, null));
        }
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.y1();
        this.a.setItemSelectorColorProvider(new j39(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        bn9 bn9Var2 = this.a;
        ug6 ug6Var = new ug6(1, false);
        this.b = ug6Var;
        bn9Var2.setLayoutManager(ug6Var);
        this.a.setVerticalScrollBarEnabled(false);
        bn9 bn9Var3 = this.a;
        l39 l39Var = new l39(this, context);
        this.c = l39Var;
        bn9Var3.setAdapter(l39Var);
        bn9 bn9Var4 = this.a;
        if (on6.a0) {
            i = 1;
        }
        bn9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        this.a.setOnItemClickListener(new qo4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new j39(this));
        if (z) {
            this.a.setOnScrollListener(new xu7(this, (byte) 9));
            int i2 = getMessagesController().D0;
            v84 v84Var2 = this.d;
            if (i2 < 0) {
                v84Var2.b();
            } else {
                v84Var2.c();
            }
        }
        h0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ep7.z5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (bn9Var = this.a) != null) {
                int childCount = bn9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof ov6) {
                        ((ov6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == v18.i0) {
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
        y56 K = y56.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(j6c.v0(null, j6c.X5, false)));
        boolean z3 = this.H;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, on6.M0(2131743433, null), new k39(this, l, (byte) 0), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232429;
        }
        K.m(i, new us6(this, l), on6.M0(2131745927, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 6);
        arrayList.add(new o7c(this.a, 16, new Class[]{ov6.class, lv6.class, qq5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.a, 0, new Class[]{ov6.class}, new String[]{"statusColor"}, (Drawable[]) null, id2Var, j6c.s6));
        arrayList.add(new o7c(this.a, 0, new Class[]{ov6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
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
        l39 l39Var = this.c;
        if (l39Var != null) {
            l39Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v18.f(this.currentAccount).b(this, 2);
        if (this.H) {
            v18.f(this.currentAccount).b(this, v18.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, 2);
        if (this.H) {
            v18.f(this.currentAccount).n(this, v18.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        l39 l39Var = this.c;
        if (l39Var != null) {
            l39Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            v84 v84Var = this.d;
            if (v84Var != null) {
                v84Var.setProgressBarColor(j6c.v0(null, j6c.b6, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
