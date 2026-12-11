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
public final class dx3 extends e {
    public zw3 E;
    public ax3 a;
    public ye9 b;
    public a06 c;
    public ImageView d;
    public final ArrayList e;
    public cx3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public dx3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(jh6.M0(2131742354, null));
        } else {
            aVar.setTitle(jh6.M0(2131742345, null));
        }
        this.actionBar.x().d(1, jh6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 14));
        this.a = new ax3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        hxb.h(jwb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.setLayoutManager(new pa6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((he3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        a06 a06Var = new a06(new bx3(this));
        this.c = a06Var;
        a06Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new jj2(this));
        return this.fragmentView;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        am.g3(new kf3(this, (byte) 22), 1000L);
    }

    public final void e0(Context context, int i) {
        xy5 xy5Var;
        boolean z;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            yy5 yy5Var = new yy5(context, this.currentAccount, null, 0L, this, null);
            yy5Var.c2 = new lw3(this, (byte) 2);
            ru7.f(yy5Var.a).b(yy5Var, ru7.r);
            yy5Var.d2 = new ArrayList(li7.s1(yy5Var.a).F);
            yy5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                xy5Var = yy5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = fi3.y(longValue);
                int i5 = yy5Var.a;
                if (y) {
                    X1 = li7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = li7.s1(i5).X1(l);
                }
                li5 li5Var = new li5(xy5Var.getContext(), X1);
                xy5Var.a(li5Var, false);
                li5Var.setOnClickListener(yy5Var.h2);
                i4++;
            }
            yy5Var.I0(false);
            int childCount = xy5Var.getChildCount();
            Point point = am.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!am.R1() && !z) {
                yy5Var.i2 = am.M(56.0f);
            } else {
                yy5Var.i2 = am.M(144.0f);
            }
            boolean R1 = am.R1();
            int i6 = point.x;
            if (R1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(am.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - am.M(26.0f);
            int M2 = am.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = xy5Var.getChildAt(i8);
                if (childAt instanceof li5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = gp9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = gp9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = am.M(42.0f) + M2;
            if (yy5Var.c2 != null) {
                if (yy5Var.W1) {
                    d = Math.min(yy5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = j10.d(52.0f, Math.min(yy5Var.i2, M3), 0);
            }
            int i9 = yy5Var.k2;
            if (yy5Var.V1.m() > 0) {
                i3 = am.M(56.0f);
            }
            yy5Var.k2 = i3;
            if (d != yy5Var.e2 || i9 != i3) {
                yy5Var.e2 = d;
            }
            showDialog(yy5Var);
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
        ax3 ax3Var = this.a;
        if (ax3Var != null) {
            ax3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        int i = jwb.q6;
        arrayList.add(new jxb(this.b, 0, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.b, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, i));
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
        am3.y4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
