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
public final class ev3 extends e {
    public av3 E;
    public bv3 a;
    public ra9 b;
    public pw5 c;
    public ImageView d;
    public final ArrayList e;
    public dv3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public ev3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().j4(arrayList2, true);
        getMessagesController().c4(arrayList3, true);
        d0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void b0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        hl.e3(new lh3(this, (byte) 20), 1000L);
    }

    public final void c0(Context context, int i) {
        nv5 nv5Var;
        boolean z;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            ov5 ov5Var = new ov5(context, this.currentAccount, null, 0L, this, null);
            int i3 = 0;
            ov5Var.g2 = new yu3(this, (byte) 0);
            lq7.f(ov5Var.a).b(ov5Var, lq7.r);
            ov5Var.h2 = new ArrayList(ef7.s1(ov5Var.a).F);
            ov5Var.P0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                nv5Var = ov5Var.O1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = ig3.y(longValue);
                int i5 = ov5Var.a;
                if (y) {
                    X1 = ef7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = ef7.s1(i5).X1(l);
                }
                bf5 bf5Var = new bf5(nv5Var.getContext(), X1);
                nv5Var.a(bf5Var, false);
                bf5Var.setOnClickListener(ov5Var.l2);
                i4++;
            }
            ov5Var.O0(false);
            int childCount = nv5Var.getChildCount();
            Point point = hl.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!hl.P1() && !z) {
                ov5Var.m2 = hl.M(56.0f);
            } else {
                ov5Var.m2 = hl.M(144.0f);
            }
            boolean P1 = hl.P1();
            int i6 = point.x;
            if (P1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(hl.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - hl.M(26.0f);
            int M2 = hl.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = nv5Var.getChildAt(i8);
                if (childAt instanceof bf5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = jl9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = jl9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = hl.M(42.0f) + M2;
            if (ov5Var.g2 != null) {
                if (ov5Var.a2) {
                    d = Math.min(ov5Var.m2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = b00.d(52.0f, Math.min(ov5Var.m2, M3), 0);
            }
            int i9 = ov5Var.o2;
            if (ov5Var.Z1.m() > 0) {
                i3 = hl.M(56.0f);
            }
            ov5Var.o2 = i3;
            if (d != ov5Var.i2 || i9 != i3) {
                ov5Var.i2 = d;
            }
            showDialog(ov5Var);
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(xd6.M0(2131742427, null));
        } else {
            aVar.setTitle(xd6.M0(2131742418, null));
        }
        this.actionBar.t().e(1, xd6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 14));
        this.a = new bv3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        vsb.h(xrb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.setLayoutManager(new e76(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((lc3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        pw5 pw5Var = new pw5(new cv3(this));
        this.c = pw5Var;
        pw5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new vz6(this));
        return this.fragmentView;
    }

    public final void d0() {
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
        bv3 bv3Var = this.a;
        if (bv3Var != null) {
            bv3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        int i = xrb.q6;
        arrayList.add(new xsb(this.b, 0, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.b, 0, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, i));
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
                b0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        gk3.w4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
