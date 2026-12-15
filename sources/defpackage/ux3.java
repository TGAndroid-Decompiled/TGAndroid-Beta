package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ux3 extends e {
    public qx3 E;
    public rx3 a;
    public gg9 b;
    public b16 c;
    public ImageView d;
    public final ArrayList e;
    public tx3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public ux3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().k4(arrayList2, true);
        getMessagesController().d4(arrayList3, true);
        f0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(ki6.M0(2131742334, null));
        } else {
            aVar.setTitle(ki6.M0(2131742325, null));
        }
        this.actionBar.x().d(1, ki6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 14));
        this.a = new rx3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        izb.h(gyb.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.setLayoutManager(new qb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        b16 b16Var = new b16(new sx3(this));
        this.c = b16Var;
        b16Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new vj2(this));
        return this.fragmentView;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        bm.g3(new xf3(this, (byte) 22), 1000L);
    }

    public final void e0(Context context, int i) {
        yz5 yz5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            zz5 zz5Var = new zz5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            zz5Var.c2 = new hx3(this, (byte) 1);
            uv7.f(zz5Var.a).b(zz5Var, uv7.r);
            zz5Var.d2 = new ArrayList(oj7.s1(zz5Var.a).F);
            zz5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                yz5Var = zz5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = si3.y(longValue);
                int i5 = zz5Var.a;
                if (y) {
                    X1 = oj7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = oj7.s1(i5).X1(l);
                }
                lj5 lj5Var = new lj5(yz5Var.getContext(), X1);
                yz5Var.a(lj5Var, false);
                lj5Var.setOnClickListener(zz5Var.h2);
                i4++;
            }
            zz5Var.I0(false);
            int childCount = yz5Var.getChildCount();
            Point point = bm.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!bm.R1() && !z) {
                zz5Var.i2 = bm.M(56.0f);
            } else {
                zz5Var.i2 = bm.M(144.0f);
            }
            boolean R1 = bm.R1();
            int i6 = point.x;
            if (R1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(bm.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - bm.M(26.0f);
            int M2 = bm.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = yz5Var.getChildAt(i8);
                if (childAt instanceof lj5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = ss9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = ss9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = bm.M(42.0f) + M2;
            if (zz5Var.c2 != null) {
                if (zz5Var.W1) {
                    d = Math.min(zz5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = o40.d(52.0f, Math.min(zz5Var.i2, M3), 0);
            }
            int i9 = zz5Var.k2;
            if (zz5Var.V1.m() > 0) {
                i3 = bm.M(56.0f);
            }
            zz5Var.k2 = i3;
            if (d != zz5Var.e2 || i9 != i3) {
                zz5Var.e2 = d;
            }
            showDialog(zz5Var);
        }
    }

    public final void f0() {
        this.w = 2;
        this.h = true;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i = this.w;
            this.n = i;
            int size = arrayList.size() + i;
            this.w = size;
            this.r = size;
        }
        int i2 = this.w;
        this.w = i2 + 1;
        this.s = i2;
        rx3 rx3Var = this.a;
        if (rx3Var != null) {
            rx3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A8));
        arrayList.add(new kzb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.y8));
        arrayList.add(new kzb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.z8));
        int i = gyb.k6;
        arrayList.add(new kzb(this.b, 0, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.b, 0, new Class[]{avb.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.E == null) {
            if (z) {
                d0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        om3.y4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
