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
public final class m14 extends e {
    public i14 H;
    public j14 a;
    public un9 b;
    public j76 c;
    public ImageView d;
    public final ArrayList e;
    public l14 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public m14(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().p4(arrayList2, true);
        getMessagesController().i4(arrayList3, true);
        l0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(false);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(uo6.M0(2131742223, null));
        } else {
            aVar.setTitle(uo6.M0(2131742214, null));
        }
        this.actionBar.z().d(1, uo6.M0(2131751277, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 14));
        this.a = new j14(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        f8c.h(d7c.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.setLayoutManager(new bi6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((rh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        j76 j76Var = new j76(new k14(this));
        this.c = j76Var;
        j76Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new la7(this));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        int i = d7c.k6;
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i));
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
        cn.h3(new hg3(this, (byte) 26), 1000L);
    }

    public final void k0(Context context, int i) {
        g66 g66Var;
        boolean z;
        int i2;
        int d;
        Object b2;
        if (i == this.h) {
            h66 h66Var = new h66(context, this.currentAccount, null, 0L, this, null);
            h66Var.f2 = new yx3(this, (byte) 3);
            v28.f(h66Var.a).b(h66Var, v28.r);
            h66Var.g2 = new ArrayList(cq7.w1(h66Var.a).I);
            h66Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                g66Var = h66Var.N1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = im3.y(longValue);
                int i5 = h66Var.a;
                if (y) {
                    b2 = cq7.w1(i5).O0(Long.valueOf(-longValue));
                } else {
                    b2 = cq7.w1(i5).b2(l);
                }
                hp5 hp5Var = new hp5(g66Var.getContext(), b2);
                g66Var.a(hp5Var, false);
                hp5Var.setOnClickListener(h66Var.k2);
                i4++;
            }
            h66Var.J0(false);
            int childCount = g66Var.getChildCount();
            Point point = cn.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!cn.S1() && !z) {
                h66Var.l2 = cn.M(56.0f);
            } else {
                h66Var.l2 = cn.M(144.0f);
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
                View childAt = g66Var.getChildAt(i8);
                if (childAt instanceof hp5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = hd9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = hd9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = cn.M(42.0f) + M2;
            if (h66Var.f2 != null) {
                if (h66Var.Z1) {
                    d = Math.min(h66Var.l2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = y50.d(52.0f, Math.min(h66Var.l2, M3), 0);
            }
            int i9 = h66Var.n2;
            if (h66Var.Y1.m() > 0) {
                i3 = cn.M(56.0f);
            }
            h66Var.n2 = i3;
            if (d != h66Var.h2 || i9 != i3) {
                h66Var.h2 = d;
            }
            showDialog(h66Var);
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
        j14 j14Var = this.a;
        if (j14Var != null) {
            j14Var.f();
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
        eq3.F4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
