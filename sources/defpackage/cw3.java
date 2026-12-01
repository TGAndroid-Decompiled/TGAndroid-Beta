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
public final class cw3 extends e {
    public yv3 E;
    public zv3 a;
    public tb9 b;
    public ox5 c;
    public ImageView d;
    public final ArrayList e;
    public bw3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public cw3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final void b0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        gl.e3(new ie3(this, (byte) 21), 1000L);
    }

    public final void c0(Context context, int i) {
        mw5 mw5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            nw5 nw5Var = new nw5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            nw5Var.c2 = new pv3(this, (byte) 1);
            nr7.f(nw5Var.a).b(nw5Var, nr7.r);
            nw5Var.d2 = new ArrayList(fg7.s1(nw5Var.a).F);
            nw5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                mw5Var = nw5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = bh3.y(longValue);
                int i5 = nw5Var.a;
                if (y) {
                    X1 = fg7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = fg7.s1(i5).X1(l);
                }
                ag5 ag5Var = new ag5(mw5Var.getContext(), X1);
                mw5Var.a(ag5Var, false);
                ag5Var.setOnClickListener(nw5Var.h2);
                i4++;
            }
            nw5Var.I0(false);
            int childCount = mw5Var.getChildCount();
            Point point = gl.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!gl.P1() && !z) {
                nw5Var.i2 = gl.M(56.0f);
            } else {
                nw5Var.i2 = gl.M(144.0f);
            }
            boolean P1 = gl.P1();
            int i6 = point.x;
            if (P1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(gl.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - gl.M(26.0f);
            int M2 = gl.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = mw5Var.getChildAt(i8);
                if (childAt instanceof ag5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = mm9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = mm9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = gl.M(42.0f) + M2;
            if (nw5Var.c2 != null) {
                if (nw5Var.W1) {
                    d = Math.min(nw5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = m00.d(52.0f, Math.min(nw5Var.i2, M3), 0);
            }
            int i9 = nw5Var.k2;
            if (nw5Var.V1.m() > 0) {
                i3 = gl.M(56.0f);
            }
            nw5Var.k2 = i3;
            if (d != nw5Var.e2 || i9 != i3) {
                nw5Var.e2 = d;
            }
            showDialog(nw5Var);
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(ve6.M0(2131742427, null));
        } else {
            aVar.setTitle(ve6.M0(2131742418, null));
        }
        this.actionBar.x().e(1, ve6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 13));
        this.a = new zv3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        aub.h(ctb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.setLayoutManager(new b86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((fd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        ox5 ox5Var = new ox5(new aw3(this));
        this.c = ox5Var;
        ox5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new ni2(this));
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
        zv3 zv3Var = this.a;
        if (zv3Var != null) {
            zv3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G8));
        arrayList.add(new cub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.E8));
        arrayList.add(new cub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.F8));
        int i = ctb.q6;
        arrayList.add(new cub(this.b, 0, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.b, 0, new Class[]{vpb.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, i));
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
        yk3.w4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
