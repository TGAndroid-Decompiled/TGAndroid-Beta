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
public final class rx3 extends e {
    public nx3 E;
    public ox3 a;
    public ag9 b;
    public w06 c;
    public ImageView d;
    public final ArrayList e;
    public qx3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public rx3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(fi6.M0(2131742334, null));
        } else {
            aVar.setTitle(fi6.M0(2131742325, null));
        }
        this.actionBar.x().d(1, fi6.M0(2131751313, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 14));
        this.a = new ox3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        xyb.h(vxb.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.setLayoutManager(new lb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        w06 w06Var = new w06(new px3(this));
        this.c = w06Var;
        w06Var.h(this.b);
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
        tz5 tz5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            uz5 uz5Var = new uz5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            uz5Var.c2 = new ex3(this, (byte) 1);
            ov7.f(uz5Var.a).b(uz5Var, ov7.r);
            uz5Var.d2 = new ArrayList(ij7.s1(uz5Var.a).F);
            uz5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                tz5Var = uz5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = ri3.y(longValue);
                int i5 = uz5Var.a;
                if (y) {
                    X1 = ij7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = ij7.s1(i5).X1(l);
                }
                gj5 gj5Var = new gj5(tz5Var.getContext(), X1);
                tz5Var.a(gj5Var, false);
                gj5Var.setOnClickListener(uz5Var.h2);
                i4++;
            }
            uz5Var.I0(false);
            int childCount = tz5Var.getChildCount();
            Point point = bm.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!bm.R1() && !z) {
                uz5Var.i2 = bm.M(56.0f);
            } else {
                uz5Var.i2 = bm.M(144.0f);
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
                View childAt = tz5Var.getChildAt(i8);
                if (childAt instanceof gj5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = ms9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = ms9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = bm.M(42.0f) + M2;
            if (uz5Var.c2 != null) {
                if (uz5Var.W1) {
                    d = Math.min(uz5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = o40.d(52.0f, Math.min(uz5Var.i2, M3), 0);
            }
            int i9 = uz5Var.k2;
            if (uz5Var.V1.m() > 0) {
                i3 = bm.M(56.0f);
            }
            uz5Var.k2 = i3;
            if (d != uz5Var.e2 || i9 != i3) {
                uz5Var.e2 = d;
            }
            showDialog(uz5Var);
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
        ox3 ox3Var = this.a;
        if (ox3Var != null) {
            ox3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A8));
        arrayList.add(new zyb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.y8));
        arrayList.add(new zyb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.z8));
        int i = vxb.k6;
        arrayList.add(new zyb(this.b, 0, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.b, 0, new Class[]{pub.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, i));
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
        nm3.y4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
