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
public final class bcd extends FrameLayout implements SensorEventListener {
    public static final Object r0 = new Object();
    public final boolean H;
    public final float[] I;
    public final float[] J;
    public final kcd K;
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
    public xbd b;
    public boolean b0;
    public int c;
    public long c0;
    public ob9 d;
    public boolean d0;
    public final ud2 e;
    public boolean e0;
    public final acd f;
    public ValueAnimator f0;
    public float g0;
    public final ea1 h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public int m0;
    public final zbd n;
    public int n0;
    public final x1b o0;
    public float p0;
    public float q0;
    public final ylb r;
    public final wk4 s;
    public final float[] w;
    public final SensorManager x;
    public final Sensor y;

    public bcd(Context context, int i, int i2) {
        super(context);
        this.s = new wk4();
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
        this.o0 = new x1b(this, (byte) 17);
        this.c = i;
        boolean z = false;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setCameraDistance(cm.M(4800.0f));
        nkf.b(this, 0.02f, 1.2f);
        ud2 ud2Var = new ud2(this, context);
        this.e = ud2Var;
        addView(ud2Var, zdf.e(-1, -1, 17));
        acd acdVar = new acd(context);
        this.f = acdVar;
        acdVar.setPadding(2, 2, 2, 2);
        acdVar.setLayerType(2, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(-2, -2, -2, -2);
        ud2Var.addView(acdVar, layoutParams);
        ea1 ea1Var = new ea1(this, context);
        this.h = ea1Var;
        acdVar.addView(ea1Var, zdf.e(-1, -1, 17));
        zbd zbdVar = new zbd(this, context);
        this.n = zbdVar;
        acdVar.addView(zbdVar, zdf.e(-1, -1, 17));
        ylb ylbVar = new ylb((byte) 9, context, this);
        this.r = ylbVar;
        ylbVar.setClipChildren(false);
        ylbVar.setClipToPadding(false);
        ylbVar.setLayerType(2, null);
        ylbVar.setPivotX(0.0f);
        ylbVar.setPivotY(0.0f);
        acdVar.addView(ylbVar, zdf.e(336, 205, 51));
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
        ybd ybdVar = new ybd(this, (byte) 1);
        if (xbd.j0 && xbd.p0.get(Integer.valueOf(i)) != null) {
            this.b = new xbd(context.getApplicationContext(), i, i2, ybdVar);
            return;
        }
        ud2Var.setVisibility(4);
        xbd.l0.postRunnable(new uo1(this, context, i, i2, ybdVar));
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
        y40.p(1.2f, this.f0);
        this.f0.addUpdateListener(new m02(this, f, f2, (byte) 11));
        this.f0.addListener(new n7d(this, (byte) 6));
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
        zbd zbdVar = this.n;
        if (z2 != z) {
            this.a = z;
            this.r.invalidate();
            zbdVar.invalidate();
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
            this.s.d(width, height, f3, f4, z, this.w);
            xbd xbdVar = this.b;
            if (xbdVar != null) {
                float[] fArr2 = xbdVar.n;
                float[] fArr3 = xbdVar.m;
                float[] fArr4 = xbdVar.k;
                float[] fArr5 = xbdVar.l;
                int[] iArr = xbdVar.o;
                xbdVar.r = z;
                float[] fArr6 = xbdVar.i;
                if (z) {
                    fArr = fArr5;
                } else {
                    fArr = fArr4;
                    fArr4 = fArr5;
                }
                wk4 wk4Var = this.s;
                wk4Var.getClass();
                int i = 0;
                while (i < fArr6.length / 2) {
                    int i2 = i << 1;
                    float f5 = (fArr6[i2 + 1] * (-1.212122f)) + 0.618561f;
                    float f6 = ((fArr6[i2] * 2.0f) - 1.0f) * 1.0f;
                    float e = wk4Var.e(-0.0125f, f5, f6, width, height, fArr, i2);
                    float[] fArr7 = fArr;
                    float[] fArr8 = fArr4;
                    fArr3[i] = (e + wk4Var.e(0.0125f, f5, f6, width, height, fArr8, i2)) * 0.5f;
                    i++;
                    wk4Var = wk4Var;
                    fArr4 = fArr8;
                    fArr6 = fArr6;
                    iArr = iArr;
                    fArr = fArr7;
                }
                int[] iArr2 = iArr;
                xbdVar.q = width / 336.0f;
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
            ud2 ud2Var = this.e;
            int width2 = ud2Var.getWidth();
            int height2 = ud2Var.getHeight();
            if (width2 != 0 && height2 != 0) {
                float[] fArr9 = (float[]) ud2Var.b;
                fArr9[0] = 0.0f;
                fArr9[1] = 0.0f;
                float f7 = width2;
                fArr9[2] = f7;
                fArr9[3] = 0.0f;
                fArr9[4] = f7;
                float f8 = height2;
                fArr9[5] = f8;
                fArr9[6] = 0.0f;
                fArr9[7] = f8;
                ud2Var.c = ((Matrix) ud2Var.d).setPolyToPoly(fArr9, 0, this.w, 0, 4);
                ud2Var.invalidate();
            }
        }
        xbd xbdVar2 = this.b;
        if (xbdVar2 != null) {
            xbdVar2.n(f3, f4);
        }
        this.h.invalidate();
        zbdVar.invalidate();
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
                x1b x1bVar = this.o0;
                removeCallbacks(x1bVar);
                if (z) {
                    this.c0 = 0L;
                    Sensor sensor = this.y;
                    if (sensor != null) {
                        sensorManager.registerListener(this, sensor, 1);
                    }
                    postOnAnimation(x1bVar);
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
        kcd kcdVar = this.K;
        kcdVar.a = false;
        kcdVar.h = 0L;
        kcdVar.i = 0L;
        kcdVar.j = 0L;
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
                    this.M = c(fr1.f(sensorEvent.values[1], f, -0.75f, this.M), -0.82f, 0.82f);
                    this.N = c(y40.y(sensorEvent.values[0], f, -0.75f, this.N), -0.82f, 0.82f);
                }
            }
            this.c0 = sensorEvent.timestamp;
        }
        float f2 = ((-this.N) / 0.82f) * 15.0f;
        float f3 = (this.M / 0.82f) * 15.0f;
        long j2 = sensorEvent.timestamp;
        kcd kcdVar = this.K;
        kcdVar.getClass();
        if (!Float.isNaN(f2) && !Float.isInfinite(f2) && !Float.isNaN(f3) && !Float.isInfinite(f3)) {
            kcdVar.b = f2;
            kcdVar.c = f3;
            kcdVar.i = j2;
            if (!kcdVar.a) {
                kcdVar.a = true;
                kcdVar.d = f2;
                kcdVar.e = f3;
                kcdVar.f = f2;
                kcdVar.g = f3;
                kcdVar.h = j2;
                return;
            }
            float f4 = f2 - kcdVar.f;
            float f5 = f3 - kcdVar.g;
            if ((f5 * f5) + (f4 * f4) > 1.265625f) {
                kcdVar.f = f2;
                kcdVar.g = f3;
                kcdVar.h = j2;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = i / cm.M(336.0f);
        ylb ylbVar = this.r;
        ylbVar.setScaleX(M);
        ylbVar.setScaleY(i2 / cm.M(205.0f));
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
                            this.S = c(le9.e(x, this.U, 0.03f, f2), f2 - 32.0f, f2 + 32.0f);
                            float f3 = this.W;
                            this.R = c(le9.e(y, this.V, 0.03f, f3), f3 - 22.0f, f3 + 22.0f);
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
            postDelayed(new ybd(this, (byte) 0), Math.max(0L, 80 - (motionEvent.getEventTime() - motionEvent.getDownTime())));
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
        zbd zbdVar = this.n;
        bcd bcdVar = zbdVar.b;
        bcdVar.c = i;
        xbd xbdVar = bcdVar.b;
        if (xbdVar != null) {
            xbdVar.m(i);
        }
        zbdVar.invalidate();
    }

    public void setHasCardNumber(boolean z) {
        zbd zbdVar = this.n;
        zbdVar.a = z;
        zbdVar.invalidate();
    }

    public void setStickerStyle(float[] fArr) {
        ea1 ea1Var = this.h;
        ea1Var.b = fArr;
        this.e.invalidate();
        ea1Var.invalidate();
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
