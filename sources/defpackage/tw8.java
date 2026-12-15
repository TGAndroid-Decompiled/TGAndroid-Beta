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
public final class tw8 extends e implements qv7 {
    public final boolean E;
    public gg9 a;
    public qb6 b;
    public sw8 c;
    public c64 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public tw8() {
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
        v06 K = v06.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(gyb.v0(null, gyb.X5, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, ki6.M0(2131743469, null), new hl8(this, l, (byte) 17), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232425;
        }
        K.m(i, new nn6(this, l), ki6.M0(2131745963, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.p6));
        hashSet.add(Integer.valueOf(gyb.o6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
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
        sw8 sw8Var = this.c;
        if (sw8Var != null) {
            sw8Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        eva evaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            evaVar.setTitle(ki6.M0(2131753667, null));
        } else if (z) {
            evaVar.setTitle(ki6.M0(2131750688, null));
        } else {
            evaVar.setTitle(ki6.M0(2131748001, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        if (z) {
            c64Var.setText(ki6.M0(2131747885, null));
        } else {
            c64Var.setText(ki6.M0(2131747869, null));
        }
        gg9 gg9Var = new gg9(context, null);
        this.a = gg9Var;
        gg9Var.y1();
        this.a.setItemSelectorColorProvider(new qw8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        gg9 gg9Var2 = this.a;
        qb6 qb6Var = new qb6(1, false);
        this.b = qb6Var;
        gg9Var2.setLayoutManager(qb6Var);
        this.a.setVerticalScrollBarEnabled(false);
        gg9 gg9Var3 = this.a;
        sw8 sw8Var = new sw8(this, context);
        this.c = sw8Var;
        gg9Var3.setAdapter(sw8Var);
        gg9 gg9Var4 = this.a;
        if (ki6.a0) {
            i = 1;
        }
        gg9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        frameLayout.addView(this.d, l3f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new al4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new qw8(this));
        if (z) {
            this.a.setOnScrollListener(new cp7(this, (byte) 9));
            int i2 = getMessagesController().A0;
            c64 c64Var2 = this.d;
            if (i2 < 0) {
                c64Var2.b();
            } else {
                c64Var2.c();
            }
        }
        b0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gg9 gg9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = oj7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (gg9Var = this.a) != null) {
                int childCount = gg9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof hq6) {
                        ((hq6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == uv7.i0) {
            this.d.c();
            b0();
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 6);
        arrayList.add(new kzb(this.a, 16, new Class[]{hq6.class, eq6.class, yl5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        arrayList.add(new kzb(this.a, 0, new Class[]{hq6.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, gyb.s6));
        arrayList.add(new kzb(this.a, 0, new Class[]{hq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, gyb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uv7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            uv7.f(this.currentAccount).b(this, uv7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            uv7.f(this.currentAccount).n(this, uv7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        sw8 sw8Var = this.c;
        if (sw8Var != null) {
            sw8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            c64 c64Var = this.d;
            if (c64Var != null) {
                c64Var.setProgressBarColor(gyb.v0(null, gyb.b6, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
