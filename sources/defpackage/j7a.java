package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class j7a extends Dialog {
    public TextView E;
    public final dw3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public cyb M;
    public db7 N;
    public i7a O;
    public yd2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public x50 W;
    public boolean X;
    public nn1 Y;
    public bh2 Z;
    public final Activity a;
    public final e7a a0;
    public final v86 b;
    public float b0;
    public final h7a c;
    public boolean c0;
    public pxb d;
    public de d0;
    public xw5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public xpc x;
    public xm5 y;

    public j7a(Activity activity) {
        super(activity, 2131755352);
        this.e = xw5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new e7a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        bm.T(getWindow());
        v86 v86Var = new v86((byte) 20, activity, this);
        this.b = v86Var;
        v86Var.setOnClickListener(new f7a(this, (byte) 0));
        h7a h7aVar = new h7a(this, activity);
        this.c = h7aVar;
        h7aVar.setClipToPadding(false);
        v86Var.addView(h7aVar, l3f.e(-1, -1, 119));
        g7a g7aVar = new g7a(this, (byte) 0);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(v86Var, g7aVar);
        if (joa.o0) {
            this.F = new dw3();
        }
    }

    public final void a(boolean z, e7a e7aVar) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.s;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 8, this, z));
        this.e0.addListener(new nx(this, z, e7aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new h29(this, (byte) 27));
        this.f0.addListener(new gj4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(f73Var);
        this.f0.start();
    }

    public final void b() {
        super.dismiss();
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        if (!this.I) {
            v86 v86Var = this.b;
            if (v86Var.getWidth() > 0) {
                yd2 yd2Var = this.P;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int width = v86Var.getWidth();
                    xw5 xw5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - xw5Var.a) - xw5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = v86Var.getHeight();
                    xw5 xw5Var2 = this.e;
                    this.H = jo4.w(((height - xw5Var2.b) - xw5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], v86Var.getHeight() * 0.7f, v86Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((v86Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = bm.U1(0.0f, i, 0.78f);
                        }
                    }
                    e();
                } else {
                    this.H = 0.0f;
                    this.G = 0.0f;
                }
                this.I = true;
            }
        }
    }

    @Override
    public final void dismiss() {
        i7a i7aVar;
        if (!this.c0) {
            de deVar = this.d0;
            if (deVar != null) {
                deVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            xm5 xm5Var = this.y;
            if (xm5Var != null) {
                xm5Var.f(true);
            }
            xpc xpcVar = this.x;
            if (xpcVar != null) {
                xpcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (i7aVar = this.O) != null && i7aVar.getSeekBarWaveform() != null) {
                y7a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                yd2 yd2Var = seekBarWaveform.n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new e7a(this, (byte) 3));
            v86 v86Var = this.b;
            v86Var.invalidate();
            bh2 bh2Var = this.Z;
            if (bh2Var != null) {
                yd2 yd2Var2 = this.P;
                if (yd2Var2 != null) {
                    yd2Var2.Gb = true;
                }
                bm.f3(bh2Var);
                this.Z = null;
                pxb pxbVar = new pxb(this.a, null);
                this.d = pxbVar;
                v86Var.addView(pxbVar, l3f.e(-1, -1, 119));
                pxb pxbVar2 = this.d;
                i7a i7aVar2 = this.O;
                e7a e7aVar = new e7a(this, (byte) 1);
                nxb nxbVar = pxbVar2.a;
                if (nxbVar != null) {
                    nxbVar.b(1.5f, i7aVar2, e7aVar);
                    Choreographer.getInstance().postFrameCallback(pxbVar2.b);
                } else {
                    oxb oxbVar = new oxb(i7aVar2, e7aVar);
                    oxbVar.g = 1.5f;
                    pxbVar2.c.add(oxbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            dw3 dw3Var = this.F;
            if (dw3Var != null) {
                PowerManager.WakeLock wakeLock = dw3Var.h;
                SensorManager sensorManager = dw3Var.a;
                if (dw3Var.n) {
                    Sensor sensor = dw3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(dw3Var, sensor);
                    }
                    Sensor sensor2 = dw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(dw3Var, sensor2);
                    }
                    Sensor sensor3 = dw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(dw3Var, sensor3);
                    }
                    sensorManager.unregisterListener(dw3Var, dw3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    dw3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(bm.U1(this.G, 0.0f, this.s));
            this.O.setTranslationY(bm.U1(this.H, this.J, this.s));
            xm5 xm5Var = this.y;
            if (xm5Var != null) {
                xm5Var.setTranslationX(bm.U1(this.G, 0.0f, this.s));
                this.y.setTranslationY(bm.U1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        db7 db7Var;
        int i;
        int i2;
        de deVar = this.d0;
        if (deVar != null) {
            deVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (db7Var = this.N) != null && !db7Var.Q3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743150;
            } else {
                i = 2131743072;
            }
            String M0 = ki6.M0(i, null);
            de deVar2 = alertDialog$Builder.a;
            deVar2.S = M0;
            if (this.T) {
                i2 = 2131743151;
            } else {
                i2 = 2131743073;
            }
            deVar2.U = ki6.M0(i2, null);
            alertDialog$Builder.j(ki6.M0(2131751730, null), new g7a(this, (byte) 1));
            alertDialog$Builder.g(ki6.M0(2131751557, null), new g7a(this, (byte) 2));
            this.d0 = deVar2;
            deVar2.show();
            TextView textView = (TextView) this.d0.d(-2);
            if (textView != null) {
                izb.X(textView, gyb.k7, null);
            }
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        v86 v86Var = this.b;
        setContentView(v86Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = o21.a;
        attributes.flags = i | (-2013060864);
        bm.i2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        v86Var.setSystemUiVisibility(1284);
        bm.m3(v86Var, !gyb.I.o());
    }

    @Override
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            yd2 yd2Var = this.P;
            if (yd2Var != null) {
                yd2Var.setVisibility(4);
            }
            bm.m2(new wo9(this, yd2Var, (byte) 5), 14.0f);
            this.X = true;
            a(true, null);
            nn1 nn1Var = this.Y;
            if (nn1Var != null) {
                bm.f3(nn1Var);
                this.Y = null;
            }
            dw3 dw3Var = this.F;
            if (dw3Var != null) {
                PowerManager.WakeLock wakeLock = dw3Var.h;
                SensorManager sensorManager = dw3Var.a;
                if (!dw3Var.n) {
                    Sensor sensor = dw3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(dw3Var, sensor, 30000);
                    }
                    Sensor sensor2 = dw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(dw3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = dw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(dw3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(dw3Var, dw3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    dw3Var.n = true;
                }
            }
        }
    }
}
