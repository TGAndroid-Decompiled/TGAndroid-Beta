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
public final class nw8 extends e implements kv7 {
    public final boolean E;
    public ag9 a;
    public lb6 b;
    public mw8 c;
    public z54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public nw8() {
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
        q06 K = q06.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(vxb.v0(null, vxb.X5, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, fi6.M0(2131743469, null), new bl8(this, l, (byte) 16), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232425;
        }
        K.m(i, new in6(this, l), fi6.M0(2131745963, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.p6));
        hashSet.add(Integer.valueOf(vxb.o6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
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
        mw8 mw8Var = this.c;
        if (mw8Var != null) {
            mw8Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        yua yuaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            yuaVar.setTitle(fi6.M0(2131753667, null));
        } else if (z) {
            yuaVar.setTitle(fi6.M0(2131750688, null));
        } else {
            yuaVar.setTitle(fi6.M0(2131748001, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        z54 z54Var = new z54(context, null);
        this.d = z54Var;
        if (z) {
            z54Var.setText(fi6.M0(2131747885, null));
        } else {
            z54Var.setText(fi6.M0(2131747869, null));
        }
        ag9 ag9Var = new ag9(context, null);
        this.a = ag9Var;
        ag9Var.y1();
        this.a.setItemSelectorColorProvider(new kw8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        ag9 ag9Var2 = this.a;
        lb6 lb6Var = new lb6(1, false);
        this.b = lb6Var;
        ag9Var2.setLayoutManager(lb6Var);
        this.a.setVerticalScrollBarEnabled(false);
        ag9 ag9Var3 = this.a;
        mw8 mw8Var = new mw8(this, context);
        this.c = mw8Var;
        ag9Var3.setAdapter(mw8Var);
        ag9 ag9Var4 = this.a;
        if (fi6.a0) {
            i = 1;
        }
        ag9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, x2f.c(-1.0f, -1));
        frameLayout.addView(this.d, x2f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new xk4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new kw8(this));
        if (z) {
            this.a.setOnScrollListener(new wo7(this, (byte) 9));
            int i2 = getMessagesController().A0;
            z54 z54Var2 = this.d;
            if (i2 < 0) {
                z54Var2.b();
            } else {
                z54Var2.c();
            }
        }
        b0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ag9 ag9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ij7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (ag9Var = this.a) != null) {
                int childCount = ag9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof cq6) {
                        ((cq6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == ov7.i0) {
            this.d.c();
            b0();
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 6);
        arrayList.add(new zyb(this.a, 16, new Class[]{cq6.class, zp6.class, tl5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        arrayList.add(new zyb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b6));
        arrayList.add(new zyb(this.a, 0, new Class[]{cq6.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, vxb.s6));
        arrayList.add(new zyb(this.a, 0, new Class[]{cq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, vxb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ov7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            ov7.f(this.currentAccount).b(this, ov7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            ov7.f(this.currentAccount).n(this, ov7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        mw8 mw8Var = this.c;
        if (mw8Var != null) {
            mw8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            z54 z54Var = this.d;
            if (z54Var != null) {
                z54Var.setProgressBarColor(vxb.v0(null, vxb.b6, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
