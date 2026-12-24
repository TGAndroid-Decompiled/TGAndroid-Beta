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
public final class o14 extends e {
    public k14 H;
    public l14 a;
    public uo9 b;
    public m76 c;
    public ImageView d;
    public final ArrayList e;
    public n14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public o14(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().o4(arrayList2, true);
        getMessagesController().h4(arrayList3, true);
        l0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(xo6.M0(2131742220, null));
        } else {
            aVar.setTitle(xo6.M0(2131742211, null));
        }
        this.actionBar.y().d(1, xo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 14));
        this.a = new l14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        n9c.h(l8c.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.setLayoutManager(new di6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((th3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        m76 m76Var = new m76(new m14(this));
        this.c = m76Var;
        m76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new ab7(this));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A8));
        arrayList.add(new p9c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.y8));
        arrayList.add(new p9c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.z8));
        int i = l8c.k6;
        arrayList.add(new p9c(this.b, 0, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        cn.h3(new kg3(this, (byte) 25), 1000L);
    }

    public final void k0(Context context, int i) {
        j66 j66Var;
        boolean z;
        int i2;
        int d;
        Object a2;
        if (i == this.h) {
            k66 k66Var = new k66(context, this.currentAccount, null, 0L, this, null);
            k66Var.f2 = new ay3(this, (byte) 3);
            j38.f(k66Var.a).b(k66Var, j38.r);
            k66Var.g2 = new ArrayList(pq7.v1(k66Var.a).I);
            k66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                j66Var = k66Var.N1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = km3.y(longValue);
                int i5 = k66Var.a;
                if (y) {
                    a2 = pq7.v1(i5).N0(Long.valueOf(-longValue));
                } else {
                    a2 = pq7.v1(i5).a2(l);
                }
                lp5 lp5Var = new lp5(j66Var.getContext(), a2);
                j66Var.a(lp5Var, false);
                lp5Var.setOnClickListener(k66Var.k2);
                i4++;
            }
            k66Var.J0(false);
            int childCount = j66Var.getChildCount();
            Point point = cn.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!cn.S1() && !z) {
                k66Var.l2 = cn.M(56.0f);
            } else {
                k66Var.l2 = cn.M(144.0f);
            }
            boolean S1 = cn.S1();
            int i6 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(cn.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - cn.M(26.0f);
            int M2 = cn.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = j66Var.getChildAt(i8);
                if (childAt instanceof lp5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = dg9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = dg9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = cn.M(42.0f) + M2;
            if (k66Var.f2 != null) {
                if (k66Var.Z1) {
                    d = Math.min(k66Var.l2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = y50.d(52.0f, Math.min(k66Var.l2, M3), 0);
            }
            int i9 = k66Var.n2;
            if (k66Var.Y1.m() > 0) {
                i3 = cn.M(56.0f);
            }
            k66Var.n2 = i3;
            if (d != k66Var.h2 || i9 != i3) {
                k66Var.h2 = d;
            }
            showDialog(k66Var);
        }
    }

    public final void l0() {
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
        l14 l14Var = this.a;
        if (l14Var != null) {
            l14Var.f();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.H == null) {
            if (z) {
                j0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        gq3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
