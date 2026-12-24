package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
public final class g2a extends p1a {
    public static Paint s0;
    public static Paint t0;
    public final boolean c0;
    public final ArrayList d0;
    public final int e0;
    public final int f0;
    public int g0;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public int m0;
    public int n0;
    public int o0;
    public VelocityTracker p0;
    public ValueAnimator q0;
    private final Path r0;

    public g2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockSlideshow pageblockslideshow, boolean z) {
        super(t2aVar, rect, i);
        j1a j1aVar;
        this.d0 = new ArrayList();
        this.r0 = new Path();
        this.c0 = z;
        for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
            TL_iv.PageBlock pageBlock = pageblockslideshow.items.get(i2);
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                j1aVar = new j1a(t2aVar, (TL_iv.pageBlockPhoto) pageBlock);
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                j1aVar = new j1a(t2aVar, (TL_iv.pageBlockVideo) pageBlock);
            } else {
                j1aVar = null;
            }
            if (j1aVar != null) {
                this.d0.add(j1aVar);
            }
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            this.f0 = 0;
            this.e0 = 0;
            return;
        }
        this.e0 = this.c;
        int size = arrayList.size();
        int i3 = 0;
        float f = 0.0f;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            float f2 = ((j1a) obj).I;
            if (f2 <= 0.0f) {
                f2 = 1.0f;
            }
            f += f2;
        }
        int max = (int) (this.e0 / Math.max(0.5f, f / arrayList.size()));
        Point point = cn.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        this.f0 = max > max2 ? max2 : max;
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            ((j1a) obj2).l(0, 0, this.e0, this.f0);
        }
    }

    @Override
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = rect2.left;
        int i3 = ((int) this.S) + rect2.top;
        rect.set(i2, i3, this.e0 + i2, this.f0 + i3);
    }

    @Override
    public final int C() {
        return !this.d0.isEmpty();
    }

    @Override
    public final CharSequence E(int i) {
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return null;
        }
        int max = Math.max(0, Math.min(this.g0, arrayList.size() - 1));
        return TextUtils.concat(((j1a) arrayList.get(max)).f(), ", ", xo6.a0(null, null, 2131747391, Integer.valueOf(max + 1), Integer.valueOf(arrayList.size())));
    }

    @Override
    public final int J() {
        return this.f0;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override
    public final boolean Q() {
        if (!this.i0) {
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void U() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j1a j1aVar = (j1a) obj;
            View view = this.b0;
            j1aVar.W = view;
            ImageReceiver imageReceiver = j1aVar.c;
            imageReceiver.o0(view);
            imageReceiver.H();
            ImageReceiver imageReceiver2 = j1aVar.d;
            imageReceiver2.o0(view);
            imageReceiver2.H();
            j1aVar.d(view);
            j1aVar.m(view, false);
        }
    }

    @Override
    public final boolean V(int i, View view) {
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return false;
        }
        return ((j1a) arrayList.get(Math.max(0, Math.min(this.g0, arrayList.size() - 1)))).j(view);
    }

    @Override
    public final void W() {
        int i = 0;
        b0(false);
        this.i0 = false;
        this.j0 = false;
        VelocityTracker velocityTracker = this.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.p0 = null;
        }
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j1a j1aVar = (j1a) obj;
            j1aVar.c.J();
            j1aVar.d.J();
            j1aVar.e = null;
            ix3.q(j1aVar.a.a).v(j1aVar);
        }
    }

    @Override
    public final void X(android.graphics.Canvas r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g2a.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        boolean k;
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        ArrayList arrayList = this.d0;
        try {
            if (actionMasked == 0) {
                if (this.m0 == 0 && (view = this.b0) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.m0 = viewConfiguration.getScaledTouchSlop();
                    this.n0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.o0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                this.k0 = motionEvent.getX();
                this.l0 = motionEvent.getY();
                this.i0 = false;
                this.j0 = false;
                VelocityTracker velocityTracker2 = this.p0;
                if (velocityTracker2 == null) {
                    this.p0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.p0.addMovement(motionEvent);
                b0(true);
                ValueAnimator valueAnimator = this.q0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0 = null;
                }
                int i = this.g0;
                if (i >= 0 && i < arrayList.size()) {
                    ((j1a) arrayList.get(this.g0)).k(this.b0, motionEvent);
                }
            } else {
                float f = 0.0f;
                if (actionMasked == 2) {
                    if (!this.j0) {
                        VelocityTracker velocityTracker3 = this.p0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                        }
                        float x = motionEvent.getX() - this.k0;
                        float y = motionEvent.getY() - this.l0;
                        if (!this.i0 && Math.abs(y) > this.m0 && Math.abs(y) > Math.abs(x)) {
                            this.j0 = true;
                            int i2 = this.g0;
                            if (i2 >= 0 && i2 < arrayList.size()) {
                                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                                obtain.setAction(3);
                                ((j1a) arrayList.get(this.g0)).k(this.b0, obtain);
                                obtain.recycle();
                            }
                            b0(false);
                        } else {
                            if (!this.i0 && Math.abs(x) > this.m0 && Math.abs(x) > Math.abs(y)) {
                                this.i0 = true;
                                int i3 = this.g0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                                    obtain2.setAction(3);
                                    ((j1a) arrayList.get(this.g0)).k(this.b0, obtain2);
                                    obtain2.recycle();
                                }
                            }
                            if (this.i0) {
                                float f2 = (-x) / this.e0;
                                int i4 = this.g0;
                                if (i4 == 0 && f2 < 0.0f) {
                                    f2 *= 0.3f;
                                }
                                if (i4 == arrayList.size() - 1 && f2 > 0.0f) {
                                    f2 *= 0.3f;
                                }
                                this.h0 = f2;
                                View view2 = this.b0;
                                if (view2 != null) {
                                    view2.invalidate();
                                }
                            } else {
                                int i5 = this.g0;
                                if (i5 >= 0 && i5 < arrayList.size()) {
                                    k = ((j1a) arrayList.get(this.g0)).k(this.b0, motionEvent);
                                    return k;
                                }
                                return false;
                            }
                        }
                    }
                } else {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.j0;
                        this.j0 = false;
                        if (!z && actionMasked == 1 && (velocityTracker = this.p0) != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.p0.computeCurrentVelocity(1000, this.o0);
                            float xVelocity = this.p0.getXVelocity();
                            float yVelocity = this.p0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.n0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                        VelocityTracker velocityTracker4 = this.p0;
                        if (velocityTracker4 != null) {
                            velocityTracker4.recycle();
                            this.p0 = null;
                        }
                        b0(false);
                        if (!z) {
                            if (this.i0) {
                                this.i0 = false;
                                j0(f);
                            } else {
                                int i6 = this.g0;
                                if (i6 >= 0 && i6 < arrayList.size()) {
                                    k = ((j1a) arrayList.get(this.g0)).k(this.b0, motionEvent);
                                    return k;
                                }
                            }
                        }
                    }
                    return false;
                }
            }
            return true;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    public final void j0(float f) {
        int i;
        int i2;
        int i3 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        ArrayList arrayList = this.d0;
        if (i3 >= 0 || this.g0 >= arrayList.size() - 1) {
            i = -1;
            if (f <= 0.0f || this.g0 <= 0) {
                if (this.h0 <= 0.5f || this.g0 >= arrayList.size() - 1) {
                    if (this.h0 >= -0.5f || this.g0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i4 = i + this.g0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, i4 - i2);
            this.q0 = ofFloat;
            ofFloat.setDuration(420L);
            this.q0.setInterpolator(m93.h);
            this.q0.addUpdateListener(new f99(this, (byte) 17));
            this.q0.addListener(new fp(this, i4, (byte) 10));
            this.q0.start();
        }
        i = 1;
        int i42 = i + this.g0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.h0, i42 - i2);
        this.q0 = ofFloat2;
        ofFloat2.setDuration(420L);
        this.q0.setInterpolator(m93.h);
        this.q0.addUpdateListener(new f99(this, (byte) 17));
        this.q0.addListener(new fp(this, i42, (byte) 10));
        this.q0.start();
    }
}
