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
public final class g7a extends Dialog {
    public TextView E;
    public final cw3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public yxb M;
    public ab7 N;
    public f7a O;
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
    public final b7a a0;
    public final s86 b;
    public float b0;
    public final e7a c;
    public boolean c0;
    public lxb d;
    public de d0;
    public uw5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public tpc x;
    public um5 y;

    public g7a(Activity activity) {
        super(activity, 2131755352);
        this.e = uw5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new b7a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        bm.T(getWindow());
        s86 s86Var = new s86((byte) 20, activity, this);
        this.b = s86Var;
        s86Var.setOnClickListener(new c7a(this, (byte) 0));
        e7a e7aVar = new e7a(this, activity);
        this.c = e7aVar;
        e7aVar.setClipToPadding(false);
        s86Var.addView(e7aVar, h3f.e(-1, -1, 119));
        d7a d7aVar = new d7a(this, (byte) 0);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(s86Var, d7aVar);
        if (goa.o0) {
            this.F = new cw3();
        }
    }

    public final void a(boolean z, b7a b7aVar) {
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
        this.e0.addListener(new nx(this, z, b7aVar, (byte) 12));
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
        ofFloat2.addUpdateListener(new e29(this, (byte) 27));
        this.f0.addListener(new fj4((byte) 29, this, z));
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
            s86 s86Var = this.b;
            if (s86Var.getWidth() > 0) {
                yd2 yd2Var = this.P;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int width = s86Var.getWidth();
                    uw5 uw5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - uw5Var.a) - uw5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = s86Var.getHeight();
                    uw5 uw5Var2 = this.e;
                    this.H = io4.w(((height - uw5Var2.b) - uw5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], s86Var.getHeight() * 0.7f, s86Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((s86Var.getHeight() - this.P.getHeight()) / 2.0f);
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
        f7a f7aVar;
        if (!this.c0) {
            de deVar = this.d0;
            if (deVar != null) {
                deVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            um5 um5Var = this.y;
            if (um5Var != null) {
                um5Var.f(true);
            }
            tpc tpcVar = this.x;
            if (tpcVar != null) {
                tpcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (f7aVar = this.O) != null && f7aVar.getSeekBarWaveform() != null) {
                v7a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                yd2 yd2Var = seekBarWaveform.n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new b7a(this, (byte) 3));
            s86 s86Var = this.b;
            s86Var.invalidate();
            bh2 bh2Var = this.Z;
            if (bh2Var != null) {
                yd2 yd2Var2 = this.P;
                if (yd2Var2 != null) {
                    yd2Var2.Gb = true;
                }
                bm.f3(bh2Var);
                this.Z = null;
                lxb lxbVar = new lxb(this.a, null);
                this.d = lxbVar;
                s86Var.addView(lxbVar, h3f.e(-1, -1, 119));
                lxb lxbVar2 = this.d;
                f7a f7aVar2 = this.O;
                b7a b7aVar = new b7a(this, (byte) 1);
                jxb jxbVar = lxbVar2.a;
                if (jxbVar != null) {
                    jxbVar.b(1.5f, f7aVar2, b7aVar);
                    Choreographer.getInstance().postFrameCallback(lxbVar2.b);
                } else {
                    kxb kxbVar = new kxb(f7aVar2, b7aVar);
                    kxbVar.g = 1.5f;
                    lxbVar2.c.add(kxbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            cw3 cw3Var = this.F;
            if (cw3Var != null) {
                PowerManager.WakeLock wakeLock = cw3Var.h;
                SensorManager sensorManager = cw3Var.a;
                if (cw3Var.n) {
                    Sensor sensor = cw3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(cw3Var, sensor);
                    }
                    Sensor sensor2 = cw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(cw3Var, sensor2);
                    }
                    Sensor sensor3 = cw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(cw3Var, sensor3);
                    }
                    sensorManager.unregisterListener(cw3Var, cw3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    cw3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(bm.U1(this.G, 0.0f, this.s));
            this.O.setTranslationY(bm.U1(this.H, this.J, this.s));
            um5 um5Var = this.y;
            if (um5Var != null) {
                um5Var.setTranslationX(bm.U1(this.G, 0.0f, this.s));
                this.y.setTranslationY(bm.U1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        ab7 ab7Var;
        int i;
        int i2;
        de deVar = this.d0;
        if (deVar != null) {
            deVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (ab7Var = this.N) != null && !ab7Var.Q3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743150;
            } else {
                i = 2131743072;
            }
            String M0 = hi6.M0(i, null);
            de deVar2 = alertDialog$Builder.a;
            deVar2.S = M0;
            if (this.T) {
                i2 = 2131743151;
            } else {
                i2 = 2131743073;
            }
            deVar2.U = hi6.M0(i2, null);
            alertDialog$Builder.j(hi6.M0(2131751730, null), new d7a(this, (byte) 1));
            alertDialog$Builder.g(hi6.M0(2131751557, null), new d7a(this, (byte) 2));
            this.d0 = deVar2;
            deVar2.show();
            TextView textView = (TextView) this.d0.d(-2);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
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
        s86 s86Var = this.b;
        setContentView(s86Var, layoutParams);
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
        s86Var.setSystemUiVisibility(1284);
        bm.m3(s86Var, !cyb.I.o());
    }

    @Override
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            yd2 yd2Var = this.P;
            if (yd2Var != null) {
                yd2Var.setVisibility(4);
            }
            bm.m2(new to9(this, yd2Var, (byte) 5), 14.0f);
            this.X = true;
            a(true, null);
            nn1 nn1Var = this.Y;
            if (nn1Var != null) {
                bm.f3(nn1Var);
                this.Y = null;
            }
            cw3 cw3Var = this.F;
            if (cw3Var != null) {
                PowerManager.WakeLock wakeLock = cw3Var.h;
                SensorManager sensorManager = cw3Var.a;
                if (!cw3Var.n) {
                    Sensor sensor = cw3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(cw3Var, sensor, 30000);
                    }
                    Sensor sensor2 = cw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(cw3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = cw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(cw3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(cw3Var, cw3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    cw3Var.n = true;
                }
            }
        }
    }
}
