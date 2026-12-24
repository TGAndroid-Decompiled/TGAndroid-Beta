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
public final class v19 extends oya implements us7 {
    public final mb9 U;
    public final ProfileActivity V;
    public boolean W;
    public final Paint a0;
    public boolean b0;
    public final ArrayList c0;
    public final wt7 d0;
    public final ProfileActivity e0;

    public v19(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.e0 = profileActivity;
        this.V = profileActivity;
        this.U = new mb9((byte) 3);
        this.a0 = new Paint();
        this.c0 = new ArrayList();
        this.d0 = new wt7((byte) 10);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        float f2;
        a aVar;
        boolean z;
        ProfileActivity profileActivity = this.e0;
        y09 y09Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        if (profileActivity.J1 == 0) {
            f = 1.0f;
        } else {
            f = profileActivity.T1;
        }
        float f3 = 0.0f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint3 = this.a0;
        if (i > 0) {
            paint3.setColor(p0c.p1(Math.min(1.0f, f), p0c.u0(p0c.U6, profileActivity.A0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i2 = p0c.U6;
        paint.setColor(p0c.u0(i2, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(p0c.u0(i2, profileActivity.A0));
            if (profileActivity.H1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.H1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.c0;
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
            Collections.sort(arrayList, this.d0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.G1 && size > 0 && !z2) {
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
        if (y09Var.getAlpha() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.y0);
        } else {
            canvas2 = canvas;
        }
        if (profileActivity.x0 != null) {
            int save = canvas2.save();
            canvas2.translate(profileActivity.x0.getLeft(), profileActivity.x0.getTop());
            View view2 = profileActivity.x0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((y09Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float max = Math.max(profileActivity.x0.getMeasuredWidth(), profileActivity.x0.getMeasuredHeight()) / 2;
                canvas2.drawCircle(max, max, 0.7f * max, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        g19 g19Var = profileActivity.U;
        if (g19Var != null && g19Var.getVisibility() == 0) {
            int i5 = (profileActivity.U.getAlpha() > 1.0f ? 1 : (profileActivity.U.getAlpha() == 1.0f ? 0 : -1));
            g19 g19Var2 = profileActivity.U;
            if (i5 != 0) {
                if (g19Var2.getAlpha() != 0.0f) {
                    canvas2.saveLayerAlpha(profileActivity.U.getLeft(), profileActivity.U.getTop(), profileActivity.U.getRight(), profileActivity.U.getBottom(), (int) (profileActivity.U.getAlpha() * 255.0f), 31);
                    canvas2.translate(profileActivity.U.getLeft(), profileActivity.U.getTop());
                    profileActivity.U.draw(canvas2);
                    canvas2.restore();
                }
            } else {
                g19Var2.draw(canvas2);
            }
        }
        if (!profileActivity.J0) {
            canvas2.save();
            q09 q09Var = profileActivity.a;
            if (q09Var != null) {
                f2 = q09Var.getTranslationX();
            } else {
                f2 = 0.0f;
            }
            canvas2.translate(f2, 0.0f);
            int u0 = p0c.u0(p0c.X5, profileActivity.A0);
            int i6 = profileActivity.W6;
            q09 q09Var2 = profileActivity.a;
            if (q09Var2 != null) {
                f3 = q09Var2.getAlpha();
            }
            bm.P(canvas2, this, u0, i6, f3);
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
        e59 e59Var;
        boolean z5;
        z39 z39Var;
        float f;
        float f2;
        z39 z39Var2;
        boolean z6;
        c59 c59Var;
        float f3;
        ProfileActivity profileActivity = this.e0;
        float[] fArr = profileActivity.m6;
        f19 f19Var = profileActivity.Z4;
        if (f19Var.n) {
            return f19Var.h(motionEvent);
        }
        o09 o09Var = profileActivity.O;
        if (o09Var != null && o09Var.t0()) {
            o09 o09Var2 = profileActivity.O;
            if (o09Var2.a) {
                return o09Var2.K(motionEvent);
            }
        }
        e59 e59Var2 = profileActivity.w0;
        if (e59Var2 != null) {
            int i3 = 0;
            if (!e59Var2.x0 && !e59Var2.y0) {
                z = false;
            } else {
                z = true;
            }
            profileActivity.h2(fArr);
            e59 e59Var3 = profileActivity.w0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            a49 a49Var = e59Var3.T;
            float f4 = bm.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (e59Var3.x0 || e59Var3.y0) {
                                i3 = 1;
                            }
                        }
                    } else if (e59Var3.x0 || e59Var3.y0 || e59Var3.z0) {
                        VelocityTracker velocityTracker = e59Var3.C0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - e59Var3.A0;
                        float f6 = y - e59Var3.B0;
                        if (e59Var3.z0) {
                            float scaledTouchSlop = ViewConfiguration.get(e59Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) > scaledTouchSlop && Math.abs(f5) > Math.abs(f6) * 1.2f) {
                                e59Var3.z0 = false;
                                e59Var3.y0 = true;
                                a49Var.n = (byte) 1;
                                a49Var.o = null;
                                ArrayList arrayList = a49Var.m;
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj = arrayList.get(i4);
                                    i4++;
                                    ((z39) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                a49Var.s = 0.0d;
                                a49Var.r = 0.0d;
                                a49Var.q = 0.0d;
                            } else {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    e59Var3.z0 = false;
                                }
                                z2 = z;
                                i = 3;
                                z4 = true;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        a49Var.q = d;
                        a49Var.r = f3 / f4;
                        if (a49Var.n == 1) {
                            double d2 = (d - a49Var.s) / (a49Var.d * 138.0d);
                            ArrayList arrayList2 = a49Var.m;
                            int size2 = arrayList2.size();
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                ((z39) obj2).e -= d2;
                            }
                        }
                        a49Var.s = d;
                        e59Var3.invalidate();
                        z2 = z;
                        i = 3;
                        z4 = true;
                        i3 = 1;
                    }
                    z2 = z;
                    z4 = true;
                    i = 3;
                }
                if (!e59Var3.x0 && !e59Var3.y0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if (i2 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = e59Var3.C0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            e59Var3.C0.computeCurrentVelocity(1000);
                            f = e59Var3.C0.getXVelocity() / f4;
                            f2 = e59Var3.C0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        if (e59Var3.x0) {
                            z39Var2 = a49Var.o;
                        } else {
                            z39Var2 = null;
                        }
                        z39 z39Var3 = z39Var2;
                        double d3 = (x - e59Var3.A0) / f4;
                        z2 = z;
                        double d4 = (y - e59Var3.B0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z7 = e59Var3.b;
                        double[] dArr = a49Var.t;
                        double[] dArr2 = a49Var.x;
                        byte b = a49Var.n;
                        z39 z39Var4 = a49Var.o;
                        a49Var.n = (byte) 0;
                        a49Var.o = null;
                        if (b == 2 && z39Var4 != null) {
                            r66 r66Var = z39Var4.c;
                            if (Math.hypot(d3, d4) < 8.0d) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            double d7 = a49Var.d(z39Var4.c, z39Var4.A, z39Var4.B);
                            z39Var4.e = d7;
                            a49Var.f(r66Var, d7, dArr);
                            z39Var4.g = z39Var4.A - dArr[0];
                            z39Var4.h = z39Var4.B - dArr[1];
                            z39Var4.i = z39Var4.C - dArr[2];
                            a49Var.i(r66Var, z39Var4.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            z39Var4.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            z39Var4.j = d10;
                            z39Var4.k = d11;
                            z39Var4.l = 0.0d;
                            z39Var4.K = true;
                            if (uptimeMillis - a49Var.p < 0.5d && z6) {
                                if (!z7) {
                                    z39Var4.o = uptimeMillis;
                                }
                                if (z39Var3 != null) {
                                    e59Var = e59Var3;
                                    ArrayList arrayList3 = e59Var.M;
                                    int size3 = arrayList3.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size3) {
                                            break;
                                        }
                                        Object obj3 = arrayList3.get(i5);
                                        i5++;
                                        if (((c59) obj3).a == z39Var3.a) {
                                            s11.u(e59Var.getContext(), "https://t.me/nft/" + c59Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            e59Var = e59Var3;
                        } else {
                            e59Var = e59Var3;
                            double d13 = 1.0d;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (a49Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList4 = a49Var.m;
                                int size4 = arrayList4.size();
                                int i6 = 0;
                                while (i6 < size4) {
                                    Object obj4 = arrayList4.get(i6);
                                    i6++;
                                    ((z39) obj4).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    if (min <= 0.0d) {
                                        d13 = -1.0d;
                                    }
                                    a49Var.i = d13;
                                }
                            }
                        }
                        z5 = false;
                    } else {
                        e59Var = e59Var3;
                        z2 = z;
                        double[] dArr3 = a49Var.t;
                        if (a49Var.n == 2 && (z39Var = a49Var.o) != null) {
                            double d14 = a49Var.d(z39Var.c, z39Var.A, z39Var.B);
                            z39Var.e = d14;
                            a49Var.f(z39Var.c, d14, dArr3);
                            z39Var.g = z39Var.A - dArr3[0];
                            z39Var.h = z39Var.B - dArr3[1];
                            z39Var.i = z39Var.C - dArr3[2];
                            z39Var.l = 0.0d;
                            z39Var.k = 0.0d;
                            z39Var.j = 0.0d;
                            z39Var.f = 0.0d;
                        }
                        a49Var.o = null;
                        z5 = false;
                        a49Var.n = (byte) 0;
                    }
                    e59Var.invalidate();
                } else {
                    e59Var = e59Var3;
                    z2 = z;
                    z5 = false;
                }
                e59Var.z0 = z5;
                e59Var.y0 = z5;
                e59Var.x0 = z5;
                VelocityTracker velocityTracker3 = e59Var.C0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    e59Var.C0 = null;
                }
                i3 = i2;
                i = 3;
                z4 = true;
            } else {
                z2 = z;
                z39 z39Var5 = null;
                e59Var3.z0 = false;
                e59Var3.y0 = false;
                e59Var3.x0 = false;
                if (!e59Var3.b(x, y)) {
                    i = 3;
                    z4 = true;
                    i3 = 0;
                } else {
                    e59Var3.A0 = x;
                    e59Var3.B0 = y;
                    VelocityTracker velocityTracker4 = e59Var3.C0;
                    if (velocityTracker4 == null) {
                        e59Var3.C0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    e59Var3.C0.addMovement(motionEvent);
                    if (e59Var3.getParent() != null) {
                        e59Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d15 = x / f4;
                    double d16 = y / f4;
                    if (Math.hypot(d15 - a49Var.a, d16 - a49Var.b) < a49Var.c) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ArrayList arrayList5 = a49Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        z39 z39Var6 = (z39) obj5;
                        double d17 = d16;
                        if (!z39Var6.N && z39Var6.L > 0.5d && ((!z3 || z39Var6.C >= 0.0d) && Math.hypot(d15 - z39Var6.A, d17 - z39Var6.B) < z39Var6.E * 1.1d && (z39Var5 == null || z39Var6.C > z39Var5.C))) {
                            z39Var5 = z39Var6;
                        }
                        d16 = d17;
                    }
                    if (z39Var5 != null) {
                        a49Var.n = (byte) 2;
                        a49Var.o = z39Var5;
                        a49Var.p = uptimeMillis;
                        z39Var5.f = 0.0d;
                        z39Var5.K = false;
                        a49Var.s = 0.0d;
                        a49Var.r = 0.0d;
                        a49Var.q = 0.0d;
                        z4 = true;
                        e59Var3.x0 = true;
                        i = 3;
                        e59Var3.performHapticFeedback(3);
                        e59Var3.invalidate();
                        i3 = 1;
                    } else {
                        i = 3;
                        z4 = true;
                        e59Var3.z0 = true;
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
        ProfileActivity profileActivity = this.e0;
        if (profileActivity.Z4.n) {
            if (view != profileActivity.Z) {
                aVar = ((e) profileActivity).actionBar;
                if (view == aVar || view == profileActivity.s) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (view == profileActivity.U) {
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
        this.U.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.V;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                bi9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
            bm.g3(new u19(this, (byte) 1));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.V.N4 != -1 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.e0;
        profileActivity.H0 = true;
        om omVar = profileActivity.G;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = profileActivity.H;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.e0;
        profileActivity.H0 = false;
        om omVar = profileActivity.G;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = profileActivity.H;
        if (omVar2 != null) {
            omVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        profileActivity.x6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.L1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v19.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        dm0.d(profileActivity.X6, profileActivity.fragmentView);
        profileActivity.Y6.d();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        bi9 currentListView;
        int K0;
        int max;
        ProfileActivity profileActivity = this.V;
        if (view == profileActivity.a) {
            int i5 = -1;
            if (profileActivity.N4 != -1 && profileActivity.Q) {
                aVar = ((e) profileActivity).actionBar;
                boolean z = aVar.o0;
                int top = profileActivity.O.getTop();
                boolean z2 = false;
                if (i2 < 0) {
                    if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((cc6) currentListView.getLayoutManager()).K0()) != -1) {
                        cj9 N = currentListView.N(K0);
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
                    bi9 currentListView2 = profileActivity.O.getCurrentListView();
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
        if (this.W) {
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
