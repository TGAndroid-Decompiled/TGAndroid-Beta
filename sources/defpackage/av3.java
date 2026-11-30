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
public final class av3 extends e {
    public wu3 E;
    public xu3 a;
    public l99 b;
    public mv5 c;
    public ImageView d;
    public final ArrayList e;
    public zu3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public av3(int i, int i2) {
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
        c0();
    }

    public final void a0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        gl.e3(new ih3(this, (byte) 20), 1000L);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0(Context context, int i) {
        ku5 ku5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            lu5 lu5Var = new lu5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            lu5Var.g2 = new ou3(this, (byte) 1);
            ep7.f(lu5Var.a).b(lu5Var, ep7.r);
            lu5Var.h2 = new ArrayList(ce7.s1(lu5Var.a).F);
            lu5Var.P0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                ku5Var = lu5Var.O1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = fg3.y(longValue);
                int i5 = lu5Var.a;
                if (y) {
                    X1 = ce7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = ce7.s1(i5).X1(l);
                }
                xd5 xd5Var = new xd5(ku5Var.getContext(), X1);
                ku5Var.a(xd5Var, false);
                xd5Var.setOnClickListener(lu5Var.l2);
                i4++;
            }
            lu5Var.O0(false);
            int childCount = ku5Var.getChildCount();
            Point point = gl.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!gl.P1() && !z) {
                lu5Var.m2 = gl.M(56.0f);
            } else {
                lu5Var.m2 = gl.M(144.0f);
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
                View childAt = ku5Var.getChildAt(i8);
                if (childAt instanceof xd5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = ck9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = ck9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = gl.M(42.0f) + M2;
            if (lu5Var.g2 != null) {
                if (lu5Var.a2) {
                    d = Math.min(lu5Var.m2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = b00.d(52.0f, Math.min(lu5Var.m2, M3), 0);
            }
            int i9 = lu5Var.o2;
            if (lu5Var.Z1.m() > 0) {
                i3 = gl.M(56.0f);
            }
            lu5Var.o2 = i3;
            if (d != lu5Var.i2 || i9 != i3) {
                lu5Var.i2 = d;
            }
            showDialog(lu5Var);
        }
    }

    public final void c0() {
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
        xu3 xu3Var = this.a;
        if (xu3Var != null) {
            xu3Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(sc6.M0(2131742500, null));
        } else {
            aVar.setTitle(sc6.M0(2131742491, null));
        }
        this.actionBar.u().e(1, sc6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 14));
        this.a = new xu3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        nrb.h(pqb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.setLayoutManager(new a66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ic3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        mv5 mv5Var = new mv5(new yu3(this));
        this.c = mv5Var;
        mv5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new uy6(this));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        int i = pqb.q6;
        arrayList.add(new prb(this.b, 0, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, i));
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
                a0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        dk3.w4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
