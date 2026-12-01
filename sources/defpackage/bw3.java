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
public final class bw3 extends e {
    public xv3 E;
    public yv3 a;
    public ub9 b;
    public nx5 c;
    public ImageView d;
    public final ArrayList e;
    public aw3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public bw3(int i, int i2) {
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
        e0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        gl.e3(new ie3(this, (byte) 23), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(ue6.M0(2131742425, null));
        } else {
            aVar.setTitle(ue6.M0(2131742416, null));
        }
        this.actionBar.x().e(1, ue6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 13));
        this.a = new yv3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        cub.h(etb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.setLayoutManager(new a86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((fd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        nx5 nx5Var = new nx5(new zv3(this));
        this.c = nx5Var;
        nx5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new ni2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        lw5 lw5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            mw5 mw5Var = new mw5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            mw5Var.c2 = new ov3(this, (byte) 1);
            or7.f(mw5Var.a).b(mw5Var, or7.r);
            mw5Var.d2 = new ArrayList(fg7.s1(mw5Var.a).F);
            mw5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                lw5Var = mw5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = bh3.y(longValue);
                int i5 = mw5Var.a;
                if (y) {
                    X1 = fg7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = fg7.s1(i5).X1(l);
                }
                zf5 zf5Var = new zf5(lw5Var.getContext(), X1);
                lw5Var.a(zf5Var, false);
                zf5Var.setOnClickListener(mw5Var.h2);
                i4++;
            }
            mw5Var.I0(false);
            int childCount = lw5Var.getChildCount();
            Point point = gl.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!gl.P1() && !z) {
                mw5Var.i2 = gl.M(56.0f);
            } else {
                mw5Var.i2 = gl.M(144.0f);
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
                View childAt = lw5Var.getChildAt(i8);
                if (childAt instanceof zf5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = nm9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = nm9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = gl.M(42.0f) + M2;
            if (mw5Var.c2 != null) {
                if (mw5Var.W1) {
                    d = Math.min(mw5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = m00.d(52.0f, Math.min(mw5Var.i2, M3), 0);
            }
            int i9 = mw5Var.k2;
            if (mw5Var.V1.m() > 0) {
                i3 = gl.M(56.0f);
            }
            mw5Var.k2 = i3;
            if (d != mw5Var.e2 || i9 != i3) {
                mw5Var.e2 = d;
            }
            showDialog(mw5Var);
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
        yv3 yv3Var = this.a;
        if (yv3Var != null) {
            yv3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G8));
        arrayList.add(new eub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E8));
        arrayList.add(new eub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F8));
        int i = etb.q6;
        arrayList.add(new eub(this.b, 0, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 0, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, i));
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
        yk3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
