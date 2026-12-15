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
public final class rw8 extends e implements ov7 {
    public final boolean E;
    public eg9 a;
    public ob6 b;
    public qw8 c;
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

    public rw8() {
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
        t06 K = t06.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(eyb.v0(null, eyb.X5, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, ii6.M0(2131743469, null), new fl8(this, l, (byte) 17), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232425;
        }
        K.m(i, new ln6(this, l), ii6.M0(2131745963, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.p6));
        hashSet.add(Integer.valueOf(eyb.o6));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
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
        qw8 qw8Var = this.c;
        if (qw8Var != null) {
            qw8Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        cva cvaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            cvaVar.setTitle(ii6.M0(2131753667, null));
        } else if (z) {
            cvaVar.setTitle(ii6.M0(2131750688, null));
        } else {
            cvaVar.setTitle(ii6.M0(2131748001, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        if (z) {
            c64Var.setText(ii6.M0(2131747885, null));
        } else {
            c64Var.setText(ii6.M0(2131747869, null));
        }
        eg9 eg9Var = new eg9(context, null);
        this.a = eg9Var;
        eg9Var.y1();
        this.a.setItemSelectorColorProvider(new ow8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        eg9 eg9Var2 = this.a;
        ob6 ob6Var = new ob6(1, false);
        this.b = ob6Var;
        eg9Var2.setLayoutManager(ob6Var);
        this.a.setVerticalScrollBarEnabled(false);
        eg9 eg9Var3 = this.a;
        qw8 qw8Var = new qw8(this, context);
        this.c = qw8Var;
        eg9Var3.setAdapter(qw8Var);
        eg9 eg9Var4 = this.a;
        if (ii6.a0) {
            i = 1;
        }
        eg9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, j3f.c(-1.0f, -1));
        frameLayout.addView(this.d, j3f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new al4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new ow8(this));
        if (z) {
            this.a.setOnScrollListener(new ap7(this, (byte) 9));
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
        eg9 eg9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mj7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (eg9Var = this.a) != null) {
                int childCount = eg9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof fq6) {
                        ((fq6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == sv7.i0) {
            this.d.c();
            b0();
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 6);
        arrayList.add(new izb(this.a, 16, new Class[]{fq6.class, cq6.class, wl5.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
        arrayList.add(new izb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b6));
        arrayList.add(new izb(this.a, 0, new Class[]{fq6.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, eyb.s6));
        arrayList.add(new izb(this.a, 0, new Class[]{fq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, eyb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sv7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            sv7.f(this.currentAccount).b(this, sv7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            sv7.f(this.currentAccount).n(this, sv7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        qw8 qw8Var = this.c;
        if (qw8Var != null) {
            qw8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            c64 c64Var = this.d;
            if (c64Var != null) {
                c64Var.setProgressBarColor(eyb.v0(null, eyb.b6, false));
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
