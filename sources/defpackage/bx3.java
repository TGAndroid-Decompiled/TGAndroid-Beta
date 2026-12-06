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
public final class bx3 extends e {
    public xw3 E;
    public yw3 a;
    public ce9 b;
    public yy5 c;
    public ImageView d;
    public final ArrayList e;
    public ax3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public bx3(int i, int i2) {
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
        e0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        ul.f3(new hf3(this, (byte) 22), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(fg6.M0(2131742377, null));
        } else {
            aVar.setTitle(fg6.M0(2131742368, null));
        }
        this.actionBar.x().e(1, fg6.M0(2131751312, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 13));
        this.a = new yw3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        qwb.h(svb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.setLayoutManager(new l96(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ee3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        yy5 yy5Var = new yy5(new zw3(this));
        this.c = yy5Var;
        yy5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new fj2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        ux5 ux5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            vx5 vx5Var = new vx5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            vx5Var.c2 = new ow3(this, (byte) 1);
            yt7.f(vx5Var.a).b(vx5Var, yt7.r);
            vx5Var.d2 = new ArrayList(qh7.s1(vx5Var.a).F);
            vx5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                ux5Var = vx5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = ai3.y(longValue);
                int i5 = vx5Var.a;
                if (y) {
                    X1 = qh7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = qh7.s1(i5).X1(l);
                }
                ih5 ih5Var = new ih5(ux5Var.getContext(), X1);
                ux5Var.a(ih5Var, false);
                ih5Var.setOnClickListener(vx5Var.h2);
                i4++;
            }
            vx5Var.I0(false);
            int childCount = ux5Var.getChildCount();
            Point point = ul.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!ul.Q1() && !z) {
                vx5Var.i2 = ul.M(56.0f);
            } else {
                vx5Var.i2 = ul.M(144.0f);
            }
            boolean Q1 = ul.Q1();
            int i6 = point.x;
            if (Q1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(ul.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - ul.M(26.0f);
            int M2 = ul.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = ux5Var.getChildAt(i8);
                if (childAt instanceof ih5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = to9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = to9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = ul.M(42.0f) + M2;
            if (vx5Var.c2 != null) {
                if (vx5Var.W1) {
                    d = Math.min(vx5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = f10.d(52.0f, Math.min(vx5Var.i2, M3), 0);
            }
            int i9 = vx5Var.k2;
            if (vx5Var.V1.m() > 0) {
                i3 = ul.M(56.0f);
            }
            vx5Var.k2 = i3;
            if (d != vx5Var.e2 || i9 != i3) {
                vx5Var.e2 = d;
            }
            showDialog(vx5Var);
        }
    }

    public final void e0() {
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
        yw3 yw3Var = this.a;
        if (yw3Var != null) {
            yw3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        int i = svb.q6;
        arrayList.add(new swb(this.b, 0, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, i));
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
                c0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        xl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
