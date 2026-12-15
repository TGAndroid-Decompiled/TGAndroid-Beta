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
public final class qw8 extends e implements nv7 {
    public final boolean E;
    public dg9 a;
    public nb6 b;
    public pw8 c;
    public b64 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public qw8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void a0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        s06 K = s06.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(cyb.v0(null, cyb.X5, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, hi6.M0(2131743469, null), new el8(this, l, (byte) 17), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232425;
        }
        K.m(i, new kn6(this, l), hi6.M0(2131745963, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.p6));
        hashSet.add(Integer.valueOf(cyb.o6));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    public final void b0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().A0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.E;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().z0.size();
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
        pw8 pw8Var = this.c;
        if (pw8Var != null) {
            pw8Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        bva bvaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            bvaVar.setTitle(hi6.M0(2131753667, null));
        } else if (z) {
            bvaVar.setTitle(hi6.M0(2131750688, null));
        } else {
            bvaVar.setTitle(hi6.M0(2131748001, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        b64 b64Var = new b64(context, null);
        this.d = b64Var;
        if (z) {
            b64Var.setText(hi6.M0(2131747885, null));
        } else {
            b64Var.setText(hi6.M0(2131747869, null));
        }
        dg9 dg9Var = new dg9(context, null);
        this.a = dg9Var;
        dg9Var.y1();
        this.a.setItemSelectorColorProvider(new nw8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        dg9 dg9Var2 = this.a;
        nb6 nb6Var = new nb6(1, false);
        this.b = nb6Var;
        dg9Var2.setLayoutManager(nb6Var);
        this.a.setVerticalScrollBarEnabled(false);
        dg9 dg9Var3 = this.a;
        pw8 pw8Var = new pw8(this, context);
        this.c = pw8Var;
        dg9Var3.setAdapter(pw8Var);
        dg9 dg9Var4 = this.a;
        if (hi6.a0) {
            i = 1;
        }
        dg9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, h3f.c(-1.0f, -1));
        frameLayout.addView(this.d, h3f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new zk4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new nw8(this));
        if (z) {
            this.a.setOnScrollListener(new zo7(this, (byte) 9));
            int i2 = getMessagesController().A0;
            b64 b64Var2 = this.d;
            if (i2 < 0) {
                b64Var2.b();
            } else {
                b64Var2.c();
            }
        }
        b0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dg9 dg9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = lj7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (dg9Var = this.a) != null) {
                int childCount = dg9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof eq6) {
                        ((eq6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == rv7.i0) {
            this.d.c();
            b0();
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 6);
        arrayList.add(new gzb(this.a, 16, new Class[]{eq6.class, bq6.class, vl5.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b6));
        arrayList.add(new gzb(this.a, 0, new Class[]{eq6.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, cyb.s6));
        arrayList.add(new gzb(this.a, 0, new Class[]{eq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, cyb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        rv7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            rv7.f(this.currentAccount).b(this, rv7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            rv7.f(this.currentAccount).n(this, rv7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        pw8 pw8Var = this.c;
        if (pw8Var != null) {
            pw8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            b64 b64Var = this.d;
            if (b64Var != null) {
                b64Var.setProgressBarColor(cyb.v0(null, cyb.b6, false));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
