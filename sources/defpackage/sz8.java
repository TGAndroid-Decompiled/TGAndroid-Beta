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
public final class sz8 extends zua implements xr7 {
    public final b99 a0;
    public final ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final yk7 g0;
    public final ProfileActivity h0;

    public sz8(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new b99((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new yk7((byte) 12);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        float f2;
        a aVar;
        boolean z;
        ProfileActivity profileActivity = this.h0;
        ef5 ef5Var = profileActivity.B0;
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
            paint3.setColor(aje.q1(Math.min(1.0f, f), aje.u0(aje.U6, profileActivity.D0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i2 = aje.U6;
        paint.setColor(aje.u0(i2, profileActivity.D0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(aje.u0(i2, profileActivity.D0));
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
        if (ef5Var.getAlpha() > 0) {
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
                paint2.setAlpha((int) (((ef5Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float max = Math.max(profileActivity.A0.getMeasuredWidth(), profileActivity.A0.getMeasuredHeight()) / 2;
                canvas2.drawCircle(max, max, 0.7f * max, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.A0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        cu8 cu8Var = profileActivity.X;
        if (cu8Var != null && cu8Var.getVisibility() == 0) {
            int i5 = (profileActivity.X.getAlpha() > 1.0f ? 1 : (profileActivity.X.getAlpha() == 1.0f ? 0 : -1));
            cu8 cu8Var2 = profileActivity.X;
            if (i5 != 0) {
                if (cu8Var2.getAlpha() != 0.0f) {
                    canvas2.saveLayerAlpha(profileActivity.X.getLeft(), profileActivity.X.getTop(), profileActivity.X.getRight(), profileActivity.X.getBottom(), (int) (profileActivity.X.getAlpha() * 255.0f), 31);
                    canvas2.translate(profileActivity.X.getLeft(), profileActivity.X.getTop());
                    profileActivity.X.draw(canvas2);
                    canvas2.restore();
                }
            } else {
                cu8Var2.draw(canvas2);
            }
        }
        if (!profileActivity.M0) {
            canvas2.save();
            oy8 oy8Var = profileActivity.a;
            if (oy8Var != null) {
                f2 = oy8Var.getTranslationX();
            } else {
                f2 = 0.0f;
            }
            canvas2.translate(f2, 0.0f);
            int u0 = aje.u0(aje.X5, profileActivity.D0);
            int i6 = profileActivity.e7;
            oy8 oy8Var2 = profileActivity.a;
            if (oy8Var2 != null) {
                f3 = oy8Var2.getAlpha();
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
        w29 w29Var;
        boolean z5;
        t19 t19Var;
        float f;
        float f2;
        t19 t19Var2;
        boolean z6;
        u29 u29Var;
        float f3;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.u6;
        if5 if5Var = profileActivity.h5;
        if (if5Var.n) {
            return if5Var.h(motionEvent);
        }
        my8 my8Var = profileActivity.R;
        if (my8Var != null && my8Var.u0()) {
            my8 my8Var2 = profileActivity.R;
            if (my8Var2.a) {
                return my8Var2.K(motionEvent);
            }
        }
        w29 w29Var2 = profileActivity.z0;
        if (w29Var2 != null) {
            int i3 = 0;
            if (!w29Var2.A0 && !w29Var2.B0) {
                z = false;
            } else {
                z = true;
            }
            profileActivity.p2(fArr);
            w29 w29Var3 = profileActivity.z0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            u19 u19Var = w29Var3.W;
            float f4 = nm.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (w29Var3.A0 || w29Var3.B0) {
                                i3 = 1;
                            }
                        }
                    } else if (w29Var3.A0 || w29Var3.B0 || w29Var3.C0) {
                        VelocityTracker velocityTracker = w29Var3.F0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - w29Var3.D0;
                        float f6 = y - w29Var3.E0;
                        if (w29Var3.C0) {
                            float scaledTouchSlop = ViewConfiguration.get(w29Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) > scaledTouchSlop && Math.abs(f5) > Math.abs(f6) * 1.2f) {
                                w29Var3.C0 = false;
                                w29Var3.B0 = true;
                                u19Var.n = (byte) 1;
                                u19Var.o = null;
                                ArrayList arrayList = u19Var.m;
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj = arrayList.get(i4);
                                    i4++;
                                    ((t19) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                u19Var.s = 0.0d;
                                u19Var.r = 0.0d;
                                u19Var.q = 0.0d;
                            } else {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    w29Var3.C0 = false;
                                }
                                z2 = z;
                                i = 3;
                                z4 = true;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        u19Var.q = d;
                        u19Var.r = f3 / f4;
                        if (u19Var.n == 1) {
                            double d2 = (d - u19Var.s) / (u19Var.d * 138.0d);
                            ArrayList arrayList2 = u19Var.m;
                            int size2 = arrayList2.size();
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                ((t19) obj2).e -= d2;
                            }
                        }
                        u19Var.s = d;
                        w29Var3.invalidate();
                        z2 = z;
                        i = 3;
                        z4 = true;
                        i3 = 1;
                    }
                    z2 = z;
                    z4 = true;
                    i = 3;
                }
                if (!w29Var3.A0 && !w29Var3.B0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if (i2 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = w29Var3.F0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            w29Var3.F0.computeCurrentVelocity(1000);
                            f = w29Var3.F0.getXVelocity() / f4;
                            f2 = w29Var3.F0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        if (w29Var3.A0) {
                            t19Var2 = u19Var.o;
                        } else {
                            t19Var2 = null;
                        }
                        t19 t19Var3 = t19Var2;
                        double d3 = (x - w29Var3.D0) / f4;
                        z2 = z;
                        double d4 = (y - w29Var3.E0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z7 = w29Var3.b;
                        double[] dArr = u19Var.t;
                        double[] dArr2 = u19Var.x;
                        byte b = u19Var.n;
                        t19 t19Var4 = u19Var.o;
                        u19Var.n = (byte) 0;
                        u19Var.o = null;
                        if (b == 2 && t19Var4 != null) {
                            n66 n66Var = t19Var4.c;
                            if (Math.hypot(d3, d4) < 8.0d) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            double d7 = u19Var.d(t19Var4.c, t19Var4.A, t19Var4.B);
                            t19Var4.e = d7;
                            u19Var.f(n66Var, d7, dArr);
                            t19Var4.g = t19Var4.A - dArr[0];
                            t19Var4.h = t19Var4.B - dArr[1];
                            t19Var4.i = t19Var4.C - dArr[2];
                            u19Var.i(n66Var, t19Var4.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            t19Var4.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            t19Var4.j = d10;
                            t19Var4.k = d11;
                            t19Var4.l = 0.0d;
                            t19Var4.K = true;
                            if (uptimeMillis - u19Var.p < 0.5d && z6) {
                                if (!z7) {
                                    t19Var4.o = uptimeMillis;
                                }
                                if (t19Var3 != null) {
                                    w29Var = w29Var3;
                                    ArrayList arrayList3 = w29Var.P;
                                    int size3 = arrayList3.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size3) {
                                            break;
                                        }
                                        Object obj3 = arrayList3.get(i5);
                                        i5++;
                                        if (((u29) obj3).a == t19Var3.a) {
                                            e21.u(w29Var.getContext(), "https://t.me/nft/" + u29Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            w29Var = w29Var3;
                        } else {
                            w29Var = w29Var3;
                            double d13 = 1.0d;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (u19Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList4 = u19Var.m;
                                int size4 = arrayList4.size();
                                int i6 = 0;
                                while (i6 < size4) {
                                    Object obj4 = arrayList4.get(i6);
                                    i6++;
                                    ((t19) obj4).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    if (min <= 0.0d) {
                                        d13 = -1.0d;
                                    }
                                    u19Var.i = d13;
                                }
                            }
                        }
                        z5 = false;
                    } else {
                        w29Var = w29Var3;
                        z2 = z;
                        double[] dArr3 = u19Var.t;
                        if (u19Var.n == 2 && (t19Var = u19Var.o) != null) {
                            double d14 = u19Var.d(t19Var.c, t19Var.A, t19Var.B);
                            t19Var.e = d14;
                            u19Var.f(t19Var.c, d14, dArr3);
                            t19Var.g = t19Var.A - dArr3[0];
                            t19Var.h = t19Var.B - dArr3[1];
                            t19Var.i = t19Var.C - dArr3[2];
                            t19Var.l = 0.0d;
                            t19Var.k = 0.0d;
                            t19Var.j = 0.0d;
                            t19Var.f = 0.0d;
                        }
                        u19Var.o = null;
                        z5 = false;
                        u19Var.n = (byte) 0;
                    }
                    w29Var.invalidate();
                } else {
                    w29Var = w29Var3;
                    z2 = z;
                    z5 = false;
                }
                w29Var.C0 = z5;
                w29Var.B0 = z5;
                w29Var.A0 = z5;
                VelocityTracker velocityTracker3 = w29Var.F0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    w29Var.F0 = null;
                }
                i3 = i2;
                i = 3;
                z4 = true;
            } else {
                z2 = z;
                t19 t19Var5 = null;
                w29Var3.C0 = false;
                w29Var3.B0 = false;
                w29Var3.A0 = false;
                if (!w29Var3.b(x, y)) {
                    i = 3;
                    z4 = true;
                    i3 = 0;
                } else {
                    w29Var3.D0 = x;
                    w29Var3.E0 = y;
                    VelocityTracker velocityTracker4 = w29Var3.F0;
                    if (velocityTracker4 == null) {
                        w29Var3.F0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    w29Var3.F0.addMovement(motionEvent);
                    if (w29Var3.getParent() != null) {
                        w29Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d15 = x / f4;
                    double d16 = y / f4;
                    if (Math.hypot(d15 - u19Var.a, d16 - u19Var.b) < u19Var.c) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ArrayList arrayList5 = u19Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        t19 t19Var6 = (t19) obj5;
                        double d17 = d16;
                        if (!t19Var6.N && t19Var6.L > 0.5d && ((!z3 || t19Var6.C >= 0.0d) && Math.hypot(d15 - t19Var6.A, d17 - t19Var6.B) < t19Var6.E * 1.1d && (t19Var5 == null || t19Var6.C > t19Var5.C))) {
                            t19Var5 = t19Var6;
                        }
                        d16 = d17;
                    }
                    if (t19Var5 != null) {
                        u19Var.n = (byte) 2;
                        u19Var.o = t19Var5;
                        u19Var.p = uptimeMillis;
                        t19Var5.f = 0.0d;
                        t19Var5.K = false;
                        u19Var.s = 0.0d;
                        u19Var.r = 0.0d;
                        u19Var.q = 0.0d;
                        z4 = true;
                        w29Var3.A0 = true;
                        i = 3;
                        w29Var3.performHapticFeedback(3);
                        w29Var3.invalidate();
                        i3 = 1;
                    } else {
                        i = 3;
                        z4 = true;
                        w29Var3.C0 = true;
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
                kf9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
            nm.h3(new rz8(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz8.onMeasure(int, int):void");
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
        kf9 currentListView;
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
                    if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((tb6) currentListView.getLayoutManager()).K0()) != -1) {
                        kg9 N = currentListView.N(K0);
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
                    kf9 currentListView2 = profileActivity.R.getCurrentListView();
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
