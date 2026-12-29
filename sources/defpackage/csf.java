package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class csf extends FrameLayout implements SensorEventListener {
    public static final Object r0 = new Object();
    public final boolean H;
    public final float[] I;
    public final float[] J;
    public final lsf K;
    public final int L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public int T;
    public float U;
    public float V;
    public float W;
    public boolean a;
    public float a0;
    public yrf b;
    public boolean b0;
    public int c;
    public long c0;
    public x59 d;
    public boolean d0;
    public final gc2 e;
    public boolean e0;
    public final bsf f;
    public ValueAnimator f0;
    public float g0;
    public final u91 h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public int m0;
    public final asf n;
    public int n0;
    public final oca o0;
    public float p0;
    public float q0;
    public final c3b r;
    public final sve s;
    public final float[] w;
    public final SensorManager x;
    public final Sensor y;

    public csf(Context context, int i, int i2) {
        super(context);
        this.s = new sve((byte) 3);
        this.w = new float[8];
        this.I = new float[9];
        this.J = new float[3];
        this.K = new Object();
        this.M = -0.22f;
        this.N = -0.28f;
        this.T = -1;
        this.i0 = 1.0f;
        this.k0 = Float.NaN;
        this.l0 = Float.NaN;
        this.o0 = new oca(this, (byte) 22);
        this.c = i;
        boolean z = false;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setCameraDistance(nm.M(4800.0f));
        u0i.b(this, 0.02f, 1.2f);
        gc2 gc2Var = new gc2(this, context);
        this.e = gc2Var;
        addView(gc2Var, euh.e(-1, -1, 17));
        bsf bsfVar = new bsf(context);
        this.f = bsfVar;
        bsfVar.setPadding(2, 2, 2, 2);
        bsfVar.setLayerType(2, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(-2, -2, -2, -2);
        gc2Var.addView(bsfVar, layoutParams);
        u91 u91Var = new u91(this, context);
        this.h = u91Var;
        bsfVar.addView(u91Var, euh.e(-1, -1, 17));
        asf asfVar = new asf(this, context);
        this.n = asfVar;
        bsfVar.addView(asfVar, euh.e(-1, -1, 17));
        c3b c3bVar = new c3b((byte) 12, context, this);
        this.r = c3bVar;
        c3bVar.setClipChildren(false);
        c3bVar.setClipToPadding(false);
        c3bVar.setLayerType(2, null);
        c3bVar.setPivotX(0.0f);
        c3bVar.setPivotY(0.0f);
        bsfVar.addView(c3bVar, euh.e(336, 205, 51));
        this.L = ViewConfiguration.get(context).getScaledTouchSlop();
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.x = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        defaultSensor = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        defaultSensor = defaultSensor == null ? sensorManager.getDefaultSensor(4) : defaultSensor;
        this.y = defaultSensor;
        if (defaultSensor != null && defaultSensor.getType() != 4) {
            z = true;
        }
        this.H = z;
        zrf zrfVar = new zrf(this, (byte) 1);
        if (yrf.j0 && yrf.p0.get(Integer.valueOf(i)) != null) {
            this.b = new yrf(context.getApplicationContext(), i, i2, zrfVar);
            return;
        }
        gc2Var.setVisibility(4);
        yrf.l0.postRunnable(new co1(this, context, i, i2, zrfVar));
    }

    public static float c(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
            this.f0 = null;
        }
        float f = this.R;
        float f2 = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f0 = ofFloat;
        ofFloat.setDuration(600L);
        h50.p(1.2f, this.f0);
        this.f0.addUpdateListener(new jz1(this, f, f2, (byte) 11));
        this.f0.addListener(new fkf(this, (byte) 11));
        this.f0.start();
    }

    public final void b(float f, float f2) {
        boolean z;
        float[] fArr;
        this.g0 = f;
        this.j0 = f2;
        float f3 = f + this.p0;
        float f4 = f2 + this.q0;
        if (Math.cos(Math.toRadians(f4)) * Math.cos(Math.toRadians(f3)) < 0.0d) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.a;
        asf asfVar = this.n;
        if (z2 != z) {
            this.a = z;
            this.r.invalidate();
            asfVar.invalidate();
        }
        int width = getWidth();
        int height = getHeight();
        if (this.k0 == f3 && this.l0 == f4 && this.m0 == width && this.n0 == height) {
            return;
        }
        this.k0 = f3;
        this.l0 = f4;
        this.m0 = width;
        this.n0 = height;
        if (width > 0 && height > 0) {
            this.s.e(width, height, f3, f4, z, this.w);
            yrf yrfVar = this.b;
            if (yrfVar != null) {
                float[] fArr2 = yrfVar.n;
                float[] fArr3 = yrfVar.m;
                float[] fArr4 = yrfVar.k;
                float[] fArr5 = yrfVar.l;
                int[] iArr = yrfVar.o;
                yrfVar.r = z;
                float[] fArr6 = yrfVar.i;
                if (z) {
                    fArr = fArr5;
                } else {
                    fArr = fArr4;
                    fArr4 = fArr5;
                }
                sve sveVar = this.s;
                sveVar.getClass();
                int i = 0;
                while (i < fArr6.length / 2) {
                    int i2 = i << 1;
                    float f5 = (fArr6[i2 + 1] * (-1.212122f)) + 0.618561f;
                    float f6 = ((fArr6[i2] * 2.0f) - 1.0f) * 1.0f;
                    float f7 = sveVar.f(-0.0125f, f5, f6, width, height, fArr, i2);
                    float[] fArr7 = fArr;
                    float[] fArr8 = fArr4;
                    fArr3[i] = (f7 + sveVar.f(0.0125f, f5, f6, width, height, fArr8, i2)) * 0.5f;
                    i++;
                    sveVar = sveVar;
                    fArr4 = fArr8;
                    fArr6 = fArr6;
                    iArr = iArr;
                    fArr = fArr7;
                }
                int[] iArr2 = iArr;
                yrfVar.q = width / 336.0f;
                int i3 = 0;
                while (i3 < 76) {
                    int i4 = i3 + 1;
                    fArr2[i3] = (fArr3[i3] + fArr3[i4 % 76]) * 0.5f;
                    iArr2[i3] = i3;
                    i3 = i4;
                }
                for (int i5 = 1; i5 < 76; i5++) {
                    int i6 = iArr2[i5];
                    int i7 = i5 - 1;
                    while (i7 >= 0) {
                        int i8 = iArr2[i7];
                        if (fArr2[i8] < fArr2[i6]) {
                            iArr2[i7 + 1] = i8;
                            i7--;
                        }
                    }
                    iArr2[i7 + 1] = i6;
                }
            }
            gc2 gc2Var = this.e;
            int width2 = gc2Var.getWidth();
            int height2 = gc2Var.getHeight();
            if (width2 != 0 && height2 != 0) {
                float[] fArr9 = (float[]) gc2Var.b;
                fArr9[0] = 0.0f;
                fArr9[1] = 0.0f;
                float f8 = width2;
                fArr9[2] = f8;
                fArr9[3] = 0.0f;
                fArr9[4] = f8;
                float f9 = height2;
                fArr9[5] = f9;
                fArr9[6] = 0.0f;
                fArr9[7] = f9;
                gc2Var.c = ((Matrix) gc2Var.d).setPolyToPoly(fArr9, 0, this.w, 0, 4);
                gc2Var.invalidate();
            }
        }
        yrf yrfVar2 = this.b;
        if (yrfVar2 != null) {
            yrfVar2.n(f3, f4);
        }
        this.h.invalidate();
        asfVar.invalidate();
    }

    public final void d(int i, MotionEvent motionEvent) {
        this.T = motionEvent.getPointerId(i);
        this.U = motionEvent.getX(i);
        this.V = motionEvent.getY(i);
        this.W = this.R;
        this.a0 = this.S;
    }

    public final void e() {
        boolean z;
        SensorManager sensorManager = this.x;
        if (sensorManager != null) {
            if (this.d0 && isShown() && getWindowVisibility() == 0 && hasWindowFocus()) {
                z = true;
            } else {
                z = false;
            }
            if (this.e0 != z) {
                this.e0 = z;
                oca ocaVar = this.o0;
                removeCallbacks(ocaVar);
                if (z) {
                    this.c0 = 0L;
                    Sensor sensor = this.y;
                    if (sensor != null) {
                        sensorManager.registerListener(this, sensor, 1);
                    }
                    postOnAnimation(ocaVar);
                    return;
                }
                sensorManager.unregisterListener(this);
            }
        }
    }

    public float getCardRotationX() {
        return this.g0;
    }

    public float getCardRotationY() {
        return this.j0;
    }

    public FrameLayout getFrontFace() {
        return this.r;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0 = true;
        this.c0 = 0L;
        lsf lsfVar = this.K;
        lsfVar.a = false;
        lsfVar.h = 0L;
        lsfVar.i = 0L;
        lsfVar.j = 0L;
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = 0.0f;
        e();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.d0 = false;
        e();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
            this.f0 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(size / 1.64f), 1073741824));
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.H) {
            float[] fArr = sensorEvent.values;
            float[] fArr2 = this.I;
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = this.J;
            SensorManager.getOrientation(fArr2, fArr3);
            if (!Float.isNaN(fArr3[1]) && !Float.isNaN(fArr3[2])) {
                this.M = c((float) Math.sin(fArr3[2]), -0.82f, 0.82f);
                this.N = c(-((float) Math.sin(fArr3[1])), -0.82f, 0.82f);
            } else {
                return;
            }
        } else {
            long j = this.c0;
            if (j != 0) {
                float f = ((float) (sensorEvent.timestamp - j)) * 1.0E-9f;
                if (f > 0.0f && f < 0.1f) {
                    this.M = c(oq1.f(sensorEvent.values[1], f, -0.75f, this.M), -0.82f, 0.82f);
                    this.N = c(h50.y(sensorEvent.values[0], f, -0.75f, this.N), -0.82f, 0.82f);
                }
            }
            this.c0 = sensorEvent.timestamp;
        }
        float f2 = ((-this.N) / 0.82f) * 15.0f;
        float f3 = (this.M / 0.82f) * 15.0f;
        long j2 = sensorEvent.timestamp;
        lsf lsfVar = this.K;
        lsfVar.getClass();
        if (!Float.isNaN(f2) && !Float.isInfinite(f2) && !Float.isNaN(f3) && !Float.isInfinite(f3)) {
            lsfVar.b = f2;
            lsfVar.c = f3;
            lsfVar.i = j2;
            if (!lsfVar.a) {
                lsfVar.a = true;
                lsfVar.d = f2;
                lsfVar.e = f3;
                lsfVar.f = f2;
                lsfVar.g = f3;
                lsfVar.h = j2;
                return;
            }
            float f4 = f2 - lsfVar.f;
            float f5 = f3 - lsfVar.g;
            if ((f5 * f5) + (f4 * f4) > 1.265625f) {
                lsfVar.f = f2;
                lsfVar.g = f3;
                lsfVar.h = j2;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = i / nm.M(336.0f);
        c3b c3bVar = this.r;
        c3bVar.setScaleX(M);
        c3bVar.setScaleY(i2 / nm.M(205.0f));
        b(this.g0, this.j0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.T) {
                                for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                                    if (i != motionEvent.getActionIndex()) {
                                        d(i, motionEvent);
                                        return true;
                                    }
                                }
                            }
                        } else {
                            d(motionEvent.getActionIndex(), motionEvent);
                            this.b0 = true;
                            setPressed(false);
                            return true;
                        }
                    } else {
                        this.T = -1;
                        getParent().requestDisallowInterceptTouchEvent(false);
                        setPressed(false);
                        if (this.b0) {
                            a();
                            return true;
                        }
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.T);
                    if (findPointerIndex >= 0) {
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        float abs = Math.abs(x - this.U);
                        float f = this.L;
                        if (abs > f || Math.abs(y - this.V) > f) {
                            this.b0 = true;
                            setPressed(false);
                        }
                        if (this.b0) {
                            float f2 = this.a0;
                            this.S = c(y69.d(x, this.U, 0.03f, f2), f2 - 32.0f, f2 + 32.0f);
                            float f3 = this.W;
                            this.R = c(y69.d(y, this.V, 0.03f, f3), f3 - 22.0f, f3 + 22.0f);
                        }
                    }
                }
                return true;
            }
            this.T = -1;
            getParent().requestDisallowInterceptTouchEvent(false);
            setPressed(false);
            if (this.b0) {
                a();
                return true;
            }
            postDelayed(new zrf(this, (byte) 0), Math.max(0L, 80 - (motionEvent.getEventTime() - motionEvent.getDownTime())));
            return true;
        }
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
            this.f0 = null;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        d(0, motionEvent);
        this.b0 = false;
        setPressed(true);
        return true;
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        e();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        e();
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        e();
    }

    @Override
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public void setAdditionalTilt(float f) {
        float f2 = this.h0;
        if (f2 == f) {
            return;
        }
        this.h0 = f;
        b((this.g0 + f) - f2, this.j0);
    }

    public void setCardIcon(int i) {
        asf asfVar = this.n;
        csf csfVar = asfVar.b;
        csfVar.c = i;
        yrf yrfVar = csfVar.b;
        if (yrfVar != null) {
            yrfVar.m(i);
        }
        asfVar.invalidate();
    }

    public void setHasCardNumber(boolean z) {
        asf asfVar = this.n;
        asfVar.a = z;
        asfVar.invalidate();
    }

    public void setStickerStyle(float[] fArr) {
        u91 u91Var = this.h;
        u91Var.b = fArr;
        this.e.invalidate();
        u91Var.invalidate();
        this.n.invalidate();
    }

    public void setUseGyroscope(float f) {
        if (this.i0 == f) {
            return;
        }
        this.i0 = f;
        b((this.P * f) + this.R + this.h0, (this.Q * f) + this.S);
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
