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
public final class utc extends FrameLayout implements SensorEventListener {
    public static final Object o0 = new Object();
    public final boolean E;
    public final float[] F;
    public final float[] G;
    public final duc H;
    public final int I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public int Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public boolean V;
    public long W;
    public boolean a;
    public boolean a0;
    public qtc b;
    public boolean b0;
    public int c;
    public ValueAnimator c0;
    public ux8 d;
    public float d0;
    public final wa2 e;
    public float e0;
    public final ttc f;
    public float f0;
    public float g0;
    public final b81 h;
    public float h0;
    public float i0;
    public int j0;
    public int k0;
    public final pxa l0;
    public float m0;
    public final stc n;
    public float n0;
    public final wab r;
    public final f0c s;
    public final float[] w;
    public final SensorManager x;
    public final Sensor y;

    public utc(Context context, int i, int i2) {
        super(context);
        this.s = new f0c();
        this.w = new float[8];
        this.F = new float[9];
        this.G = new float[3];
        this.H = new Object();
        this.J = -0.22f;
        this.K = -0.28f;
        this.Q = -1;
        this.f0 = 1.0f;
        this.h0 = Float.NaN;
        this.i0 = Float.NaN;
        this.l0 = new pxa(this, (byte) 15);
        this.c = i;
        boolean z = false;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setCameraDistance(gl.M(4800.0f));
        g1f.b(this, 0.02f, 1.2f);
        wa2 wa2Var = new wa2(this, context);
        this.e = wa2Var;
        addView(wa2Var, que.e(-1, -1, 17));
        ttc ttcVar = new ttc(context);
        this.f = ttcVar;
        ttcVar.setPadding(2, 2, 2, 2);
        ttcVar.setLayerType(2, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(-2, -2, -2, -2);
        wa2Var.addView(ttcVar, layoutParams);
        b81 b81Var = new b81(this, context);
        this.h = b81Var;
        ttcVar.addView(b81Var, que.e(-1, -1, 17));
        stc stcVar = new stc(this, context);
        this.n = stcVar;
        ttcVar.addView(stcVar, que.e(-1, -1, 17));
        wab wabVar = new wab((byte) 8, context, this);
        this.r = wabVar;
        wabVar.setClipChildren(false);
        wabVar.setClipToPadding(false);
        wabVar.setLayerType(2, null);
        wabVar.setPivotX(0.0f);
        wabVar.setPivotY(0.0f);
        ttcVar.addView(wabVar, que.e(336, 205, 51));
        this.I = ViewConfiguration.get(context).getScaledTouchSlop();
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.x = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        defaultSensor = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        defaultSensor = defaultSensor == null ? sensorManager.getDefaultSensor(4) : defaultSensor;
        this.y = defaultSensor;
        if (defaultSensor != null && defaultSensor.getType() != 4) {
            z = true;
        }
        this.E = z;
        rtc rtcVar = new rtc(this, (byte) 1);
        if (qtc.j0 && qtc.p0.get(Integer.valueOf(i)) != null) {
            this.b = new qtc(context.getApplicationContext(), i, i2, rtcVar);
            return;
        }
        wa2Var.setVisibility(4);
        qtc.l0.postRunnable(new tm1(this, context, i, i2, rtcVar));
    }

    public static float c(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
            this.c0 = null;
        }
        float f = this.O;
        float f2 = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.c0 = ofFloat;
        ofFloat.setDuration(600L);
        b00.o(1.2f, this.c0);
        this.c0.addUpdateListener(new jy1(this, f, f2, (byte) 8));
        this.c0.addListener(new epb(this, (byte) 27));
        this.c0.start();
    }

    public final void b(float f, float f2) {
        boolean z;
        float[] fArr;
        this.d0 = f;
        this.g0 = f2;
        float f3 = f + this.m0;
        float f4 = f2 + this.n0;
        if (Math.cos(Math.toRadians(f4)) * Math.cos(Math.toRadians(f3)) < 0.0d) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.a;
        stc stcVar = this.n;
        if (z2 != z) {
            this.a = z;
            this.r.invalidate();
            stcVar.invalidate();
        }
        int width = getWidth();
        int height = getHeight();
        if (this.h0 == f3 && this.i0 == f4 && this.j0 == width && this.k0 == height) {
            return;
        }
        this.h0 = f3;
        this.i0 = f4;
        this.j0 = width;
        this.k0 = height;
        if (width > 0 && height > 0) {
            this.s.a(width, height, f3, f4, z, this.w);
            qtc qtcVar = this.b;
            if (qtcVar != null) {
                float[] fArr2 = qtcVar.n;
                float[] fArr3 = qtcVar.m;
                float[] fArr4 = qtcVar.k;
                float[] fArr5 = qtcVar.l;
                int[] iArr = qtcVar.o;
                qtcVar.r = z;
                float[] fArr6 = qtcVar.i;
                if (z) {
                    fArr = fArr5;
                } else {
                    fArr = fArr4;
                    fArr4 = fArr5;
                }
                f0c f0cVar = this.s;
                f0cVar.getClass();
                int i = 0;
                while (i < fArr6.length / 2) {
                    int i2 = i << 1;
                    float f5 = (fArr6[i2 + 1] * (-1.212122f)) + 0.618561f;
                    float f6 = ((fArr6[i2] * 2.0f) - 1.0f) * 1.0f;
                    float b = f0cVar.b(-0.0125f, f5, f6, width, height, fArr, i2);
                    float[] fArr7 = fArr;
                    float[] fArr8 = fArr4;
                    fArr3[i] = (b + f0cVar.b(0.0125f, f5, f6, width, height, fArr8, i2)) * 0.5f;
                    i++;
                    f0cVar = f0cVar;
                    fArr4 = fArr8;
                    fArr6 = fArr6;
                    iArr = iArr;
                    fArr = fArr7;
                }
                int[] iArr2 = iArr;
                qtcVar.q = width / 336.0f;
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
            wa2 wa2Var = this.e;
            int width2 = wa2Var.getWidth();
            int height2 = wa2Var.getHeight();
            if (width2 != 0 && height2 != 0) {
                float[] fArr9 = (float[]) wa2Var.b;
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
                wa2Var.c = ((Matrix) wa2Var.d).setPolyToPoly(fArr9, 0, this.w, 0, 4);
                wa2Var.invalidate();
            }
        }
        qtc qtcVar2 = this.b;
        if (qtcVar2 != null) {
            qtcVar2.n(f3, f4);
        }
        this.h.invalidate();
        stcVar.invalidate();
    }

    public final void d(int i, MotionEvent motionEvent) {
        this.Q = motionEvent.getPointerId(i);
        this.R = motionEvent.getX(i);
        this.S = motionEvent.getY(i);
        this.T = this.O;
        this.U = this.P;
    }

    public final void e() {
        boolean z;
        SensorManager sensorManager = this.x;
        if (sensorManager != null) {
            if (this.a0 && isShown() && getWindowVisibility() == 0 && hasWindowFocus()) {
                z = true;
            } else {
                z = false;
            }
            if (this.b0 != z) {
                this.b0 = z;
                pxa pxaVar = this.l0;
                removeCallbacks(pxaVar);
                if (z) {
                    this.W = 0L;
                    Sensor sensor = this.y;
                    if (sensor != null) {
                        sensorManager.registerListener(this, sensor, 1);
                    }
                    postOnAnimation(pxaVar);
                    return;
                }
                sensorManager.unregisterListener(this);
            }
        }
    }

    public float getCardRotationX() {
        return this.d0;
    }

    public float getCardRotationY() {
        return this.g0;
    }

    public FrameLayout getFrontFace() {
        return this.r;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        this.W = 0L;
        duc ducVar = this.H;
        ducVar.a = false;
        ducVar.h = 0L;
        ducVar.i = 0L;
        ducVar.j = 0L;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = 0.0f;
        e();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.a0 = false;
        e();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
            this.c0 = null;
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
        if (this.E) {
            float[] fArr = sensorEvent.values;
            float[] fArr2 = this.F;
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = this.G;
            SensorManager.getOrientation(fArr2, fArr3);
            if (!Float.isNaN(fArr3[1]) && !Float.isNaN(fArr3[2])) {
                this.J = c((float) Math.sin(fArr3[2]), -0.82f, 0.82f);
                this.K = c(-((float) Math.sin(fArr3[1])), -0.82f, 0.82f);
            } else {
                return;
            }
        } else {
            long j = this.W;
            if (j != 0) {
                float f = ((float) (sensorEvent.timestamp - j)) * 1.0E-9f;
                if (f > 0.0f && f < 0.1f) {
                    this.J = c(dp1.v(sensorEvent.values[1], f, -0.75f, this.J), -0.82f, 0.82f);
                    this.K = c(b00.x(sensorEvent.values[0], f, -0.75f, this.K), -0.82f, 0.82f);
                }
            }
            this.W = sensorEvent.timestamp;
        }
        float f2 = ((-this.K) / 0.82f) * 15.0f;
        float f3 = (this.J / 0.82f) * 15.0f;
        long j2 = sensorEvent.timestamp;
        duc ducVar = this.H;
        ducVar.getClass();
        if (!Float.isNaN(f2) && !Float.isInfinite(f2) && !Float.isNaN(f3) && !Float.isInfinite(f3)) {
            ducVar.b = f2;
            ducVar.c = f3;
            ducVar.i = j2;
            if (!ducVar.a) {
                ducVar.a = true;
                ducVar.d = f2;
                ducVar.e = f3;
                ducVar.f = f2;
                ducVar.g = f3;
                ducVar.h = j2;
                return;
            }
            float f4 = f2 - ducVar.f;
            float f5 = f3 - ducVar.g;
            if ((f5 * f5) + (f4 * f4) > 1.265625f) {
                ducVar.f = f2;
                ducVar.g = f3;
                ducVar.h = j2;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = i / gl.M(336.0f);
        wab wabVar = this.r;
        wabVar.setScaleX(M);
        wabVar.setScaleY(i2 / gl.M(205.0f));
        b(this.d0, this.g0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.Q) {
                                for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                                    if (i != motionEvent.getActionIndex()) {
                                        d(i, motionEvent);
                                        return true;
                                    }
                                }
                            }
                        } else {
                            d(motionEvent.getActionIndex(), motionEvent);
                            this.V = true;
                            setPressed(false);
                            return true;
                        }
                    } else {
                        this.Q = -1;
                        getParent().requestDisallowInterceptTouchEvent(false);
                        setPressed(false);
                        if (this.V) {
                            a();
                            return true;
                        }
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.Q);
                    if (findPointerIndex >= 0) {
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        float abs = Math.abs(x - this.R);
                        float f = this.I;
                        if (abs > f || Math.abs(y - this.S) > f) {
                            this.V = true;
                            setPressed(false);
                        }
                        if (this.V) {
                            float f2 = this.U;
                            this.P = c(uv6.B(x, this.R, 0.03f, f2), f2 - 32.0f, f2 + 32.0f);
                            float f3 = this.T;
                            this.O = c(uv6.B(y, this.S, 0.03f, f3), f3 - 22.0f, f3 + 22.0f);
                        }
                    }
                }
                return true;
            }
            this.Q = -1;
            getParent().requestDisallowInterceptTouchEvent(false);
            setPressed(false);
            if (this.V) {
                a();
                return true;
            }
            postDelayed(new rtc(this, (byte) 0), Math.max(0L, 80 - (motionEvent.getEventTime() - motionEvent.getDownTime())));
            return true;
        }
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
            this.c0 = null;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        d(0, motionEvent);
        this.V = false;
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
        float f2 = this.e0;
        if (f2 == f) {
            return;
        }
        this.e0 = f;
        b((this.d0 + f) - f2, this.g0);
    }

    public void setCardIcon(int i) {
        stc stcVar = this.n;
        utc utcVar = stcVar.b;
        utcVar.c = i;
        qtc qtcVar = utcVar.b;
        if (qtcVar != null) {
            qtcVar.m(i);
        }
        stcVar.invalidate();
    }

    public void setHasCardNumber(boolean z) {
        stc stcVar = this.n;
        stcVar.a = z;
        stcVar.invalidate();
    }

    public void setStickerStyle(float[] fArr) {
        b81 b81Var = this.h;
        b81Var.b = fArr;
        this.e.invalidate();
        b81Var.invalidate();
        this.n.invalidate();
    }

    public void setUseGyroscope(float f) {
        if (this.f0 == f) {
            return;
        }
        this.f0 = f;
        b((this.M * f) + this.O + this.e0, (this.N * f) + this.P);
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
