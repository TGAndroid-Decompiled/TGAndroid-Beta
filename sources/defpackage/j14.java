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
public final class j14 extends e {
    public f14 H;
    public g14 a;
    public oo9 b;
    public e76 c;
    public ImageView d;
    public final ArrayList e;
    public i14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public j14(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().q0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().q4(arrayList2, true);
        getMessagesController().j4(arrayList3, true);
        m0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(qo6.M0(2131742223, null));
        } else {
            aVar.setTitle(qo6.M0(2131742214, null));
        }
        this.actionBar.y().d(1, qo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 14));
        this.a = new g14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.setLayoutManager(new xh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((lh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        e76 e76Var = new e76(new h14(this));
        this.c = e76Var;
        e76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new sa7(this));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        int i = ord.k6;
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        an.i3(new bg3(this, (byte) 24), 1000L);
    }

    public final void l0(Context context, int i) {
        b66 b66Var;
        boolean z;
        int i2;
        int d;
        Object b2;
        if (i == this.h) {
            c66 c66Var = new c66(context, this.currentAccount, null, 0L, this, null);
            c66Var.f2 = new ux3(this, (byte) 3);
            e38.f(c66Var.a).b(c66Var, e38.r);
            c66Var.g2 = new ArrayList(kq7.w1(c66Var.a).I);
            c66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                b66Var = c66Var.N1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = dm3.y(longValue);
                int i5 = c66Var.a;
                if (y) {
                    b2 = kq7.w1(i5).O0(Long.valueOf(-longValue));
                } else {
                    b2 = kq7.w1(i5).b2(l);
                }
                cp5 cp5Var = new cp5(b66Var.getContext(), b2);
                b66Var.a(cp5Var, false);
                cp5Var.setOnClickListener(c66Var.k2);
                i4++;
            }
            c66Var.J0(false);
            int childCount = b66Var.getChildCount();
            Point point = an.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!an.S1() && !z) {
                c66Var.l2 = an.M(56.0f);
            } else {
                c66Var.l2 = an.M(144.0f);
            }
            boolean S1 = an.S1();
            int i6 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(an.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - an.M(26.0f);
            int M2 = an.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = b66Var.getChildAt(i8);
                if (childAt instanceof cp5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = de9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = de9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = an.M(42.0f) + M2;
            if (c66Var.f2 != null) {
                if (c66Var.Z1) {
                    d = Math.min(c66Var.l2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = w50.d(52.0f, Math.min(c66Var.l2, M3), 0);
            }
            int i9 = c66Var.n2;
            if (c66Var.Y1.m() > 0) {
                i3 = an.M(56.0f);
            }
            c66Var.n2 = i3;
            if (d != c66Var.h2 || i9 != i3) {
                c66Var.h2 = d;
            }
            showDialog(c66Var);
        }
    }

    public final void m0() {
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
        g14 g14Var = this.a;
        if (g14Var != null) {
            g14Var.f();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.H == null) {
            if (z) {
                k0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        zp3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
