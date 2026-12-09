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
public final class fx3 extends e {
    public bx3 E;
    public cx3 a;
    public hf9 b;
    public c06 c;
    public ImageView d;
    public final ArrayList e;
    public ex3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public fx3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        bm.g3(new ed3(this, (byte) 24), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(kh6.M0(2131742368, null));
        } else {
            aVar.setTitle(kh6.M0(2131742359, null));
        }
        this.actionBar.x().e(1, kh6.M0(2131751312, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 13));
        this.a = new cx3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        lxb.h(nwb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.setLayoutManager(new ra6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((je3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        c06 c06Var = new c06(new dx3(this));
        this.c = c06Var;
        c06Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new jj2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        zy5 zy5Var;
        boolean z;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            az5 az5Var = new az5(context, this.currentAccount, null, 0L, this, null);
            az5Var.c2 = new nw3(this, (byte) 2);
            dv7.f(az5Var.a).b(az5Var, dv7.r);
            az5Var.d2 = new ArrayList(xi7.s1(az5Var.a).F);
            az5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                zy5Var = az5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = gi3.y(longValue);
                int i5 = az5Var.a;
                if (y) {
                    X1 = xi7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = xi7.s1(i5).X1(l);
                }
                mi5 mi5Var = new mi5(zy5Var.getContext(), X1);
                zy5Var.a(mi5Var, false);
                mi5Var.setOnClickListener(az5Var.h2);
                i4++;
            }
            az5Var.I0(false);
            int childCount = zy5Var.getChildCount();
            Point point = bm.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!bm.R1() && !z) {
                az5Var.i2 = bm.M(56.0f);
            } else {
                az5Var.i2 = bm.M(144.0f);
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
                View childAt = zy5Var.getChildAt(i8);
                if (childAt instanceof mi5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = op9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = op9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = bm.M(42.0f) + M2;
            if (az5Var.c2 != null) {
                if (az5Var.W1) {
                    d = Math.min(az5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = k10.d(52.0f, Math.min(az5Var.i2, M3), 0);
            }
            int i9 = az5Var.k2;
            if (az5Var.V1.m() > 0) {
                i3 = bm.M(56.0f);
            }
            az5Var.k2 = i3;
            if (d != az5Var.e2 || i9 != i3) {
                az5Var.e2 = d;
            }
            showDialog(az5Var);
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
        cx3 cx3Var = this.a;
        if (cx3Var != null) {
            cx3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        int i = nwb.q6;
        arrayList.add(new nxb(this.b, 0, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.b, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, i));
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
        bm3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
