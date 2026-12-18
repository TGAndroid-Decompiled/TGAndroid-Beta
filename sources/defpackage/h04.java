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
public final class h04 extends e {
    public d04 H;
    public e04 a;
    public bn9 b;
    public e66 c;
    public ImageView d;
    public final ArrayList e;
    public g04 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public h04(int i, int i2) {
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
        l0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(false);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(on6.M0(2131742296, null));
        } else {
            aVar.setTitle(on6.M0(2131742287, null));
        }
        this.actionBar.w().d(1, on6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 14));
        this.a = new e04(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        m7c.h(j6c.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.setLayoutManager(new ug6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((pg3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        e66 e66Var = new e66(new f04(this));
        this.c = e66Var;
        e66Var.h(this.b);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new yk2(this));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A8));
        arrayList.add(new o7c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.y8));
        arrayList.add(new o7c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.z8));
        int i = j6c.k6;
        arrayList.add(new o7c(this.b, 0, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, i));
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
        cm.g3(new pi3(this, (byte) 21), 1000L);
    }

    public final void k0(Context context, int i) {
        b56 b56Var;
        boolean z;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            c56 c56Var = new c56(context, this.currentAccount, null, 0L, this, null);
            int i3 = 0;
            c56Var.f2 = new b04(this, (byte) 0);
            v18.f(c56Var.a).b(c56Var, v18.r);
            c56Var.g2 = new ArrayList(ep7.s1(c56Var.a).I);
            c56Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                b56Var = c56Var.N1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = gl3.y(longValue);
                int i5 = c56Var.a;
                if (y) {
                    X1 = ep7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = ep7.s1(i5).X1(l);
                }
                eo5 eo5Var = new eo5(b56Var.getContext(), X1);
                b56Var.a(eo5Var, false);
                eo5Var.setOnClickListener(c56Var.k2);
                i4++;
            }
            c56Var.I0(false);
            int childCount = b56Var.getChildCount();
            Point point = cm.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!cm.R1() && !z) {
                c56Var.l2 = cm.M(56.0f);
            } else {
                c56Var.l2 = cm.M(144.0f);
            }
            boolean R1 = cm.R1();
            int i6 = point.x;
            if (R1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(cm.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - cm.M(26.0f);
            int M2 = cm.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = b56Var.getChildAt(i8);
                if (childAt instanceof eo5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = le9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = le9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = cm.M(42.0f) + M2;
            if (c56Var.f2 != null) {
                if (c56Var.Z1) {
                    d = Math.min(c56Var.l2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = y40.d(52.0f, Math.min(c56Var.l2, M3), 0);
            }
            int i9 = c56Var.n2;
            if (c56Var.Y1.m() > 0) {
                i3 = cm.M(56.0f);
            }
            c56Var.n2 = i3;
            if (d != c56Var.h2 || i9 != i3) {
                c56Var.h2 = d;
            }
            showDialog(c56Var);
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
        e04 e04Var = this.a;
        if (e04Var != null) {
            e04Var.f();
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
        bp3.F4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
