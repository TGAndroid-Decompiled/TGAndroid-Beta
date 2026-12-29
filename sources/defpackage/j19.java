package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class j19 extends uwa implements ct7 {
    public final ua9 a0;
    public final ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final il7 g0;
    public final ProfileActivity h0;

    public j19(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new ua9((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new il7((byte) 15);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        float f2;
        a aVar;
        boolean z;
        ProfileActivity profileActivity = this.h0;
        gf5 gf5Var = profileActivity.B0;
        Paint paint = profileActivity.u2;
        Paint paint2 = profileActivity.C0;
        if (profileActivity.M1 == 0) {
            f = 1.0f;
        } else {
            f = profileActivity.W1;
        }
        float f3 = 0.0f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint3 = this.d0;
        if (i > 0) {
            paint3.setColor(yle.q1(Math.min(1.0f, f), yle.u0(yle.U6, profileActivity.D0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i2 = yle.U6;
        paint.setColor(yle.u0(i2, profileActivity.D0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(yle.u0(i2, profileActivity.D0));
            if (profileActivity.K1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.K1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.f0;
            arrayList.clear();
            boolean z2 = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = profileActivity.a.getChildAt(i3);
                profileActivity.a.getClass();
                if (RecyclerView.U(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i3));
                } else {
                    z2 = true;
                }
            }
            Collections.sort(arrayList, this.g0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.J1 && size > 0 && !z2) {
                ((View) arrayList.get(0)).getY();
            }
            boolean z3 = false;
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList.get(i4);
                if (view.getBackground() != null) {
                    z = true;
                } else {
                    z = false;
                }
                profileActivity.a.getY();
                view.getY();
                if (z3 == z) {
                    view.getAlpha();
                } else {
                    view.getAlpha();
                    z3 = z;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (gf5Var.getAlpha() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.B0);
        } else {
            canvas2 = canvas;
        }
        if (profileActivity.A0 != null) {
            int save = canvas2.save();
            canvas2.translate(profileActivity.A0.getLeft(), profileActivity.A0.getTop());
            View view2 = profileActivity.A0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((gf5Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float max = Math.max(profileActivity.A0.getMeasuredWidth(), profileActivity.A0.getMeasuredHeight()) / 2;
                canvas2.drawCircle(max, max, 0.7f * max, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.A0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        vv8 vv8Var = profileActivity.X;
        if (vv8Var != null && vv8Var.getVisibility() == 0) {
            int i5 = (profileActivity.X.getAlpha() > 1.0f ? 1 : (profileActivity.X.getAlpha() == 1.0f ? 0 : -1));
            vv8 vv8Var2 = profileActivity.X;
            if (i5 != 0) {
                if (vv8Var2.getAlpha() != 0.0f) {
                    canvas2.saveLayerAlpha(profileActivity.X.getLeft(), profileActivity.X.getTop(), profileActivity.X.getRight(), profileActivity.X.getBottom(), (int) (profileActivity.X.getAlpha() * 255.0f), 31);
                    canvas2.translate(profileActivity.X.getLeft(), profileActivity.X.getTop());
                    profileActivity.X.draw(canvas2);
                    canvas2.restore();
                }
            } else {
                vv8Var2.draw(canvas2);
            }
        }
        if (!profileActivity.M0) {
            canvas2.save();
            g09 g09Var = profileActivity.a;
            if (g09Var != null) {
                f2 = g09Var.getTranslationX();
            } else {
                f2 = 0.0f;
            }
            canvas2.translate(f2, 0.0f);
            int u0 = yle.u0(yle.X5, profileActivity.D0);
            int i6 = profileActivity.e7;
            g09 g09Var2 = profileActivity.a;
            if (g09Var2 != null) {
                f3 = g09Var2.getAlpha();
            }
            nm.P(canvas2, this, u0, i6, f3);
            canvas2.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        o49 o49Var;
        boolean z5;
        k39 k39Var;
        float f;
        float f2;
        k39 k39Var2;
        boolean z6;
        m49 m49Var;
        float f3;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.u6;
        kf5 kf5Var = profileActivity.h5;
        if (kf5Var.n) {
            return kf5Var.h(motionEvent);
        }
        e09 e09Var = profileActivity.R;
        if (e09Var != null && e09Var.u0()) {
            e09 e09Var2 = profileActivity.R;
            if (e09Var2.a) {
                return e09Var2.K(motionEvent);
            }
        }
        o49 o49Var2 = profileActivity.z0;
        if (o49Var2 != null) {
            int i3 = 0;
            if (!o49Var2.A0 && !o49Var2.B0) {
                z = false;
            } else {
                z = true;
            }
            profileActivity.p2(fArr);
            o49 o49Var3 = profileActivity.z0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            l39 l39Var = o49Var3.W;
            float f4 = nm.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (o49Var3.A0 || o49Var3.B0) {
                                i3 = 1;
                            }
                        }
                    } else if (o49Var3.A0 || o49Var3.B0 || o49Var3.C0) {
                        VelocityTracker velocityTracker = o49Var3.F0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - o49Var3.D0;
                        float f6 = y - o49Var3.E0;
                        if (o49Var3.C0) {
                            float scaledTouchSlop = ViewConfiguration.get(o49Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) > scaledTouchSlop && Math.abs(f5) > Math.abs(f6) * 1.2f) {
                                o49Var3.C0 = false;
                                o49Var3.B0 = true;
                                l39Var.n = (byte) 1;
                                l39Var.o = null;
                                ArrayList arrayList = l39Var.m;
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj = arrayList.get(i4);
                                    i4++;
                                    ((k39) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                l39Var.s = 0.0d;
                                l39Var.r = 0.0d;
                                l39Var.q = 0.0d;
                            } else {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    o49Var3.C0 = false;
                                }
                                z2 = z;
                                i = 3;
                                z4 = true;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        l39Var.q = d;
                        l39Var.r = f3 / f4;
                        if (l39Var.n == 1) {
                            double d2 = (d - l39Var.s) / (l39Var.d * 138.0d);
                            ArrayList arrayList2 = l39Var.m;
                            int size2 = arrayList2.size();
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                ((k39) obj2).e -= d2;
                            }
                        }
                        l39Var.s = d;
                        o49Var3.invalidate();
                        z2 = z;
                        i = 3;
                        z4 = true;
                        i3 = 1;
                    }
                    z2 = z;
                    z4 = true;
                    i = 3;
                }
                if (!o49Var3.A0 && !o49Var3.B0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if (i2 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = o49Var3.F0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            o49Var3.F0.computeCurrentVelocity(1000);
                            f = o49Var3.F0.getXVelocity() / f4;
                            f2 = o49Var3.F0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        if (o49Var3.A0) {
                            k39Var2 = l39Var.o;
                        } else {
                            k39Var2 = null;
                        }
                        k39 k39Var3 = k39Var2;
                        double d3 = (x - o49Var3.D0) / f4;
                        z2 = z;
                        double d4 = (y - o49Var3.E0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z7 = o49Var3.b;
                        double[] dArr = l39Var.t;
                        double[] dArr2 = l39Var.x;
                        byte b = l39Var.n;
                        k39 k39Var4 = l39Var.o;
                        l39Var.n = (byte) 0;
                        l39Var.o = null;
                        if (b == 2 && k39Var4 != null) {
                            q66 q66Var = k39Var4.c;
                            if (Math.hypot(d3, d4) < 8.0d) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            double d7 = l39Var.d(k39Var4.c, k39Var4.A, k39Var4.B);
                            k39Var4.e = d7;
                            l39Var.f(q66Var, d7, dArr);
                            k39Var4.g = k39Var4.A - dArr[0];
                            k39Var4.h = k39Var4.B - dArr[1];
                            k39Var4.i = k39Var4.C - dArr[2];
                            l39Var.i(q66Var, k39Var4.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            k39Var4.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            k39Var4.j = d10;
                            k39Var4.k = d11;
                            k39Var4.l = 0.0d;
                            k39Var4.K = true;
                            if (uptimeMillis - l39Var.p < 0.5d && z6) {
                                if (!z7) {
                                    k39Var4.o = uptimeMillis;
                                }
                                if (k39Var3 != null) {
                                    o49Var = o49Var3;
                                    ArrayList arrayList3 = o49Var.P;
                                    int size3 = arrayList3.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size3) {
                                            break;
                                        }
                                        Object obj3 = arrayList3.get(i5);
                                        i5++;
                                        if (((m49) obj3).a == k39Var3.a) {
                                            f21.u(o49Var.getContext(), "https://t.me/nft/" + m49Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            o49Var = o49Var3;
                        } else {
                            o49Var = o49Var3;
                            double d13 = 1.0d;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (l39Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList4 = l39Var.m;
                                int size4 = arrayList4.size();
                                int i6 = 0;
                                while (i6 < size4) {
                                    Object obj4 = arrayList4.get(i6);
                                    i6++;
                                    ((k39) obj4).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    if (min <= 0.0d) {
                                        d13 = -1.0d;
                                    }
                                    l39Var.i = d13;
                                }
                            }
                        }
                        z5 = false;
                    } else {
                        o49Var = o49Var3;
                        z2 = z;
                        double[] dArr3 = l39Var.t;
                        if (l39Var.n == 2 && (k39Var = l39Var.o) != null) {
                            double d14 = l39Var.d(k39Var.c, k39Var.A, k39Var.B);
                            k39Var.e = d14;
                            l39Var.f(k39Var.c, d14, dArr3);
                            k39Var.g = k39Var.A - dArr3[0];
                            k39Var.h = k39Var.B - dArr3[1];
                            k39Var.i = k39Var.C - dArr3[2];
                            k39Var.l = 0.0d;
                            k39Var.k = 0.0d;
                            k39Var.j = 0.0d;
                            k39Var.f = 0.0d;
                        }
                        l39Var.o = null;
                        z5 = false;
                        l39Var.n = (byte) 0;
                    }
                    o49Var.invalidate();
                } else {
                    o49Var = o49Var3;
                    z2 = z;
                    z5 = false;
                }
                o49Var.C0 = z5;
                o49Var.B0 = z5;
                o49Var.A0 = z5;
                VelocityTracker velocityTracker3 = o49Var.F0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    o49Var.F0 = null;
                }
                i3 = i2;
                i = 3;
                z4 = true;
            } else {
                z2 = z;
                k39 k39Var5 = null;
                o49Var3.C0 = false;
                o49Var3.B0 = false;
                o49Var3.A0 = false;
                if (!o49Var3.b(x, y)) {
                    i = 3;
                    z4 = true;
                    i3 = 0;
                } else {
                    o49Var3.D0 = x;
                    o49Var3.E0 = y;
                    VelocityTracker velocityTracker4 = o49Var3.F0;
                    if (velocityTracker4 == null) {
                        o49Var3.F0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    o49Var3.F0.addMovement(motionEvent);
                    if (o49Var3.getParent() != null) {
                        o49Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d15 = x / f4;
                    double d16 = y / f4;
                    if (Math.hypot(d15 - l39Var.a, d16 - l39Var.b) < l39Var.c) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ArrayList arrayList5 = l39Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        k39 k39Var6 = (k39) obj5;
                        double d17 = d16;
                        if (!k39Var6.N && k39Var6.L > 0.5d && ((!z3 || k39Var6.C >= 0.0d) && Math.hypot(d15 - k39Var6.A, d17 - k39Var6.B) < k39Var6.E * 1.1d && (k39Var5 == null || k39Var6.C > k39Var5.C))) {
                            k39Var5 = k39Var6;
                        }
                        d16 = d17;
                    }
                    if (k39Var5 != null) {
                        l39Var.n = (byte) 2;
                        l39Var.o = k39Var5;
                        l39Var.p = uptimeMillis;
                        k39Var5.f = 0.0d;
                        k39Var5.K = false;
                        l39Var.s = 0.0d;
                        l39Var.r = 0.0d;
                        l39Var.q = 0.0d;
                        z4 = true;
                        o49Var3.A0 = true;
                        i = 3;
                        o49Var3.performHapticFeedback(3);
                        o49Var3.invalidate();
                        i3 = 1;
                    } else {
                        i = 3;
                        z4 = true;
                        o49Var3.C0 = true;
                        i3 = 0;
                    }
                }
            }
            if (i3 != 0) {
                if (!z2) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(i);
                    super.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                return z4;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.h0;
        if (profileActivity.h5.n) {
            if (view != profileActivity.c0) {
                aVar = ((e) profileActivity).actionBar;
                if (view == aVar || view == profileActivity.s) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (view == profileActivity.X) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.b0;
        try {
            if (view == profileActivity.a && profileActivity.T) {
                ch9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
            nm.h3(new i19(this, (byte) 1));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.b0.V4 != -1 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = true;
        an anVar = profileActivity.J;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = profileActivity.K;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = false;
        an anVar = profileActivity.J;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = profileActivity.K;
        if (anVar2 != null) {
            anVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        profileActivity.F6 = -1;
        profileActivity.f5 = false;
        profileActivity.g5 = false;
        profileActivity.T1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j19.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        vm0.d(profileActivity.f7, profileActivity.fragmentView);
        profileActivity.g7.d();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        ch9 currentListView;
        int K0;
        int max;
        ProfileActivity profileActivity = this.b0;
        if (view == profileActivity.a) {
            int i5 = -1;
            if (profileActivity.V4 != -1 && profileActivity.T) {
                aVar = ((e) profileActivity).actionBar;
                boolean z = aVar.r0;
                int top = profileActivity.R.getTop();
                boolean z2 = false;
                if (i2 < 0) {
                    if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((xb6) currentListView.getLayoutManager()).K0()) != -1) {
                        ci9 N = currentListView.N(K0);
                        if (N != null) {
                            i5 = N.a.getTop();
                        }
                        int paddingTop = currentListView.getPaddingTop();
                        if (i5 != paddingTop || K0 != 0) {
                            if (K0 != 0) {
                                max = i2;
                            } else {
                                max = Math.max(i2, i5 - paddingTop);
                            }
                            iArr[1] = max;
                            currentListView.scrollBy(0, i2);
                            z2 = true;
                        }
                    }
                    if (z) {
                        if (!z2 && top < 0) {
                            iArr[1] = i2 - Math.max(top, i2);
                        } else {
                            iArr[1] = i2;
                        }
                    }
                } else if (z) {
                    ch9 currentListView2 = profileActivity.R.getCurrentListView();
                    iArr[1] = i2;
                    if (top > 0) {
                        iArr[1] = 0;
                    }
                    if (currentListView2 != null && (i4 = iArr[1]) > 0) {
                        currentListView2.scrollBy(0, i4);
                    }
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
