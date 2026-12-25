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
public final class p79 extends j5b implements sy7 {
    public final gh9 a0;
    public final ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final iv7 g0;
    public final ProfileActivity h0;

    public p79(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new gh9((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new iv7((byte) 11);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        Canvas canvas2;
        float f2;
        a aVar;
        boolean z;
        ProfileActivity profileActivity = this.h0;
        r69 r69Var = profileActivity.B0;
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
            paint3.setColor(d7c.q1(Math.min(1.0f, f), d7c.u0(d7c.U6, profileActivity.D0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i2 = d7c.U6;
        paint.setColor(d7c.u0(i2, profileActivity.D0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(d7c.u0(i2, profileActivity.D0));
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
        if (r69Var.getAlpha() > 0) {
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
                paint2.setAlpha((int) (((r69Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float max = Math.max(profileActivity.A0.getMeasuredWidth(), profileActivity.A0.getMeasuredHeight()) / 2;
                canvas2.drawCircle(max, max, 0.7f * max, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.A0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        a79 a79Var = profileActivity.X;
        if (a79Var != null && a79Var.getVisibility() == 0) {
            int i5 = (profileActivity.X.getAlpha() > 1.0f ? 1 : (profileActivity.X.getAlpha() == 1.0f ? 0 : -1));
            a79 a79Var2 = profileActivity.X;
            if (i5 != 0) {
                if (a79Var2.getAlpha() != 0.0f) {
                    canvas2.saveLayerAlpha(profileActivity.X.getLeft(), profileActivity.X.getTop(), profileActivity.X.getRight(), profileActivity.X.getBottom(), (int) (profileActivity.X.getAlpha() * 255.0f), 31);
                    canvas2.translate(profileActivity.X.getLeft(), profileActivity.X.getTop());
                    profileActivity.X.draw(canvas2);
                    canvas2.restore();
                }
            } else {
                a79Var2.draw(canvas2);
            }
        }
        if (!profileActivity.M0) {
            canvas2.save();
            i69 i69Var = profileActivity.a;
            if (i69Var != null) {
                f2 = i69Var.getTranslationX();
            } else {
                f2 = 0.0f;
            }
            canvas2.translate(f2, 0.0f);
            int u0 = d7c.u0(d7c.X5, profileActivity.D0);
            int i6 = profileActivity.e7;
            i69 i69Var2 = profileActivity.a;
            if (i69Var2 != null) {
                f3 = i69Var2.getAlpha();
            }
            cn.P(canvas2, this, u0, i6, f3);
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
        wa9 wa9Var;
        boolean z5;
        r99 r99Var;
        float f;
        float f2;
        r99 r99Var2;
        boolean z6;
        ua9 ua9Var;
        float f3;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.u6;
        z69 z69Var = profileActivity.h5;
        if (z69Var.n) {
            return z69Var.h(motionEvent);
        }
        g69 g69Var = profileActivity.R;
        if (g69Var != null && g69Var.t0()) {
            g69 g69Var2 = profileActivity.R;
            if (g69Var2.a) {
                return g69Var2.K(motionEvent);
            }
        }
        wa9 wa9Var2 = profileActivity.z0;
        if (wa9Var2 != null) {
            int i3 = 0;
            if (!wa9Var2.A0 && !wa9Var2.B0) {
                z = false;
            } else {
                z = true;
            }
            profileActivity.p2(fArr);
            wa9 wa9Var3 = profileActivity.z0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            s99 s99Var = wa9Var3.W;
            float f4 = cn.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (wa9Var3.A0 || wa9Var3.B0) {
                                i3 = 1;
                            }
                        }
                    } else if (wa9Var3.A0 || wa9Var3.B0 || wa9Var3.C0) {
                        VelocityTracker velocityTracker = wa9Var3.F0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - wa9Var3.D0;
                        float f6 = y - wa9Var3.E0;
                        if (wa9Var3.C0) {
                            float scaledTouchSlop = ViewConfiguration.get(wa9Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) > scaledTouchSlop && Math.abs(f5) > Math.abs(f6) * 1.2f) {
                                wa9Var3.C0 = false;
                                wa9Var3.B0 = true;
                                s99Var.n = (byte) 1;
                                s99Var.o = null;
                                ArrayList arrayList = s99Var.m;
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj = arrayList.get(i4);
                                    i4++;
                                    ((r99) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                s99Var.s = 0.0d;
                                s99Var.r = 0.0d;
                                s99Var.q = 0.0d;
                            } else {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    wa9Var3.C0 = false;
                                }
                                z2 = z;
                                i = 3;
                                z4 = true;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        s99Var.q = d;
                        s99Var.r = f3 / f4;
                        if (s99Var.n == 1) {
                            double d2 = (d - s99Var.s) / (s99Var.d * 138.0d);
                            ArrayList arrayList2 = s99Var.m;
                            int size2 = arrayList2.size();
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                ((r99) obj2).e -= d2;
                            }
                        }
                        s99Var.s = d;
                        wa9Var3.invalidate();
                        z2 = z;
                        i = 3;
                        z4 = true;
                        i3 = 1;
                    }
                    z2 = z;
                    z4 = true;
                    i = 3;
                }
                if (!wa9Var3.A0 && !wa9Var3.B0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if (i2 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = wa9Var3.F0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            wa9Var3.F0.computeCurrentVelocity(1000);
                            f = wa9Var3.F0.getXVelocity() / f4;
                            f2 = wa9Var3.F0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        if (wa9Var3.A0) {
                            r99Var2 = s99Var.o;
                        } else {
                            r99Var2 = null;
                        }
                        r99 r99Var3 = r99Var2;
                        double d3 = (x - wa9Var3.D0) / f4;
                        z2 = z;
                        double d4 = (y - wa9Var3.E0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z7 = wa9Var3.b;
                        double[] dArr = s99Var.t;
                        double[] dArr2 = s99Var.x;
                        byte b = s99Var.n;
                        r99 r99Var4 = s99Var.o;
                        s99Var.n = (byte) 0;
                        s99Var.o = null;
                        if (b == 2 && r99Var4 != null) {
                            qc6 qc6Var = r99Var4.c;
                            if (Math.hypot(d3, d4) < 8.0d) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            double d7 = s99Var.d(r99Var4.c, r99Var4.A, r99Var4.B);
                            r99Var4.e = d7;
                            s99Var.f(qc6Var, d7, dArr);
                            r99Var4.g = r99Var4.A - dArr[0];
                            r99Var4.h = r99Var4.B - dArr[1];
                            r99Var4.i = r99Var4.C - dArr[2];
                            s99Var.i(qc6Var, r99Var4.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            r99Var4.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            r99Var4.j = d10;
                            r99Var4.k = d11;
                            r99Var4.l = 0.0d;
                            r99Var4.K = true;
                            if (uptimeMillis - s99Var.p < 0.5d && z6) {
                                if (!z7) {
                                    r99Var4.o = uptimeMillis;
                                }
                                if (r99Var3 != null) {
                                    wa9Var = wa9Var3;
                                    ArrayList arrayList3 = wa9Var.P;
                                    int size3 = arrayList3.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size3) {
                                            break;
                                        }
                                        Object obj3 = arrayList3.get(i5);
                                        i5++;
                                        if (((ua9) obj3).a == r99Var3.a) {
                                            k31.u(wa9Var.getContext(), "https://t.me/nft/" + ua9Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            wa9Var = wa9Var3;
                        } else {
                            wa9Var = wa9Var3;
                            double d13 = 1.0d;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (s99Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList4 = s99Var.m;
                                int size4 = arrayList4.size();
                                int i6 = 0;
                                while (i6 < size4) {
                                    Object obj4 = arrayList4.get(i6);
                                    i6++;
                                    ((r99) obj4).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    if (min <= 0.0d) {
                                        d13 = -1.0d;
                                    }
                                    s99Var.i = d13;
                                }
                            }
                        }
                        z5 = false;
                    } else {
                        wa9Var = wa9Var3;
                        z2 = z;
                        double[] dArr3 = s99Var.t;
                        if (s99Var.n == 2 && (r99Var = s99Var.o) != null) {
                            double d14 = s99Var.d(r99Var.c, r99Var.A, r99Var.B);
                            r99Var.e = d14;
                            s99Var.f(r99Var.c, d14, dArr3);
                            r99Var.g = r99Var.A - dArr3[0];
                            r99Var.h = r99Var.B - dArr3[1];
                            r99Var.i = r99Var.C - dArr3[2];
                            r99Var.l = 0.0d;
                            r99Var.k = 0.0d;
                            r99Var.j = 0.0d;
                            r99Var.f = 0.0d;
                        }
                        s99Var.o = null;
                        z5 = false;
                        s99Var.n = (byte) 0;
                    }
                    wa9Var.invalidate();
                } else {
                    wa9Var = wa9Var3;
                    z2 = z;
                    z5 = false;
                }
                wa9Var.C0 = z5;
                wa9Var.B0 = z5;
                wa9Var.A0 = z5;
                VelocityTracker velocityTracker3 = wa9Var.F0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    wa9Var.F0 = null;
                }
                i3 = i2;
                i = 3;
                z4 = true;
            } else {
                z2 = z;
                r99 r99Var5 = null;
                wa9Var3.C0 = false;
                wa9Var3.B0 = false;
                wa9Var3.A0 = false;
                if (!wa9Var3.b(x, y)) {
                    i = 3;
                    z4 = true;
                    i3 = 0;
                } else {
                    wa9Var3.D0 = x;
                    wa9Var3.E0 = y;
                    VelocityTracker velocityTracker4 = wa9Var3.F0;
                    if (velocityTracker4 == null) {
                        wa9Var3.F0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    wa9Var3.F0.addMovement(motionEvent);
                    if (wa9Var3.getParent() != null) {
                        wa9Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d15 = x / f4;
                    double d16 = y / f4;
                    if (Math.hypot(d15 - s99Var.a, d16 - s99Var.b) < s99Var.c) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ArrayList arrayList5 = s99Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        r99 r99Var6 = (r99) obj5;
                        double d17 = d16;
                        if (!r99Var6.N && r99Var6.L > 0.5d && ((!z3 || r99Var6.C >= 0.0d) && Math.hypot(d15 - r99Var6.A, d17 - r99Var6.B) < r99Var6.E * 1.1d && (r99Var5 == null || r99Var6.C > r99Var5.C))) {
                            r99Var5 = r99Var6;
                        }
                        d16 = d17;
                    }
                    if (r99Var5 != null) {
                        s99Var.n = (byte) 2;
                        s99Var.o = r99Var5;
                        s99Var.p = uptimeMillis;
                        r99Var5.f = 0.0d;
                        r99Var5.K = false;
                        s99Var.s = 0.0d;
                        s99Var.r = 0.0d;
                        s99Var.q = 0.0d;
                        z4 = true;
                        wa9Var3.A0 = true;
                        i = 3;
                        wa9Var3.performHapticFeedback(3);
                        wa9Var3.invalidate();
                        i3 = 1;
                    } else {
                        i = 3;
                        z4 = true;
                        wa9Var3.C0 = true;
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
                un9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
            cn.g3(new o79(this, (byte) 1));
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
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = profileActivity.K;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = false;
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = profileActivity.K;
        if (pnVar2 != null) {
            pnVar2.b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p79.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        un0.d(profileActivity.f7, profileActivity.fragmentView);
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
        un9 currentListView;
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
                    if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((bi6) currentListView.getLayoutManager()).K0()) != -1) {
                        vo9 N = currentListView.N(K0);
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
                    un9 currentListView2 = profileActivity.R.getCurrentListView();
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
