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
public final class iy8 extends e implements tw7 {
    public final boolean E;
    public bi9 a;
    public cc6 b;
    public hy8 c;
    public a64 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public iy8() {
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
        g16 K = g16.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(p0c.v0(null, p0c.X5, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, wi6.M0(2131743388, null), new vk8(this, l, (byte) 22), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232429;
        }
        K.m(i, new ft6(this, l), wi6.M0(2131745913, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    public final void a0() {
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
        hy8 hy8Var = this.c;
        if (hy8Var != null) {
            hy8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.p6));
        hashSet.add(Integer.valueOf(p0c.o6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        dxa dxaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            dxaVar.setTitle(wi6.M0(2131753667, null));
        } else if (z) {
            dxaVar.setTitle(wi6.M0(2131750685, null));
        } else {
            dxaVar.setTitle(wi6.M0(2131747952, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.d = a64Var;
        if (z) {
            a64Var.setText(wi6.M0(2131747836, null));
        } else {
            a64Var.setText(wi6.M0(2131747820, null));
        }
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.z1();
        this.a.setItemSelectorColorProvider(new gy8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        bi9 bi9Var2 = this.a;
        cc6 cc6Var = new cc6(1, false);
        this.b = cc6Var;
        bi9Var2.setLayoutManager(cc6Var);
        this.a.setVerticalScrollBarEnabled(false);
        bi9 bi9Var3 = this.a;
        hy8 hy8Var = new hy8(this, context);
        this.c = hy8Var;
        bi9Var3.setAdapter(hy8Var);
        bi9 bi9Var4 = this.a;
        if (wi6.a0) {
            i = 1;
        }
        bi9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, n6f.c(-1.0f, -1));
        frameLayout.addView(this.d, n6f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new wk4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new gy8(this));
        if (z) {
            this.a.setOnScrollListener(new eq7(this, (byte) 9));
            int i2 = getMessagesController().A0;
            a64 a64Var2 = this.d;
            if (i2 < 0) {
                a64Var2.b();
            } else {
                a64Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pk7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (bi9Var = this.a) != null) {
                int childCount = bi9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof xq6) {
                        ((xq6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == xw7.i0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 6);
        arrayList.add(new t1c(this.a, 16, new Class[]{xq6.class, uq6.class, jm5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.a, 0, new Class[]{xq6.class}, new String[]{"statusColor"}, (Drawable[]) null, ec2Var, p0c.s6));
        arrayList.add(new t1c(this.a, 0, new Class[]{xq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        xw7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            xw7.f(this.currentAccount).b(this, xw7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            xw7.f(this.currentAccount).n(this, xw7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hy8 hy8Var = this.c;
        if (hy8Var != null) {
            hy8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            a64 a64Var = this.d;
            if (a64Var != null) {
                a64Var.setProgressBarColor(p0c.v0(null, p0c.b6, false));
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
