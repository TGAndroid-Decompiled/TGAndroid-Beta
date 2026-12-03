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
public final class u3a extends Dialog {
    public TextView E;
    public final ev3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public rtb M;
    public s87 N;
    public t3a O;
    public ld2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public l50 W;
    public boolean X;
    public gn1 Y;
    public kg2 Z;
    public final Activity a;
    public final p3a a0;
    public final z56 b;
    public float b0;
    public final s3a c;
    public boolean c0;
    public etb d;
    public pd d0;
    public eu5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public llc x;
    public ek5 y;

    public u3a(Activity activity) {
        super(activity, 2131755352);
        this.e = eu5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new p3a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        ol.T(getWindow());
        z56 z56Var = new z56((byte) 20, activity, this);
        this.b = z56Var;
        z56Var.setOnClickListener(new q3a(this, (byte) 0));
        s3a s3aVar = new s3a(this, activity);
        this.c = s3aVar;
        s3aVar.setClipToPadding(false);
        z56Var.addView(s3aVar, sye.e(-1, -1, 119));
        r3a r3aVar = new r3a(this, (byte) 0);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z56Var, r3aVar);
        if (lka.o0) {
            this.F = new ev3();
        }
    }

    public final void a(boolean z, p3a p3aVar) {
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
        ofFloat.addUpdateListener(new a30((byte) 8, this, z));
        this.e0.addListener(new cx(this, z, p3aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new o89(this, (byte) 20));
        this.f0.addListener(new zh4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(j63Var);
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
            z56 z56Var = this.b;
            if (z56Var.getWidth() > 0) {
                ld2 ld2Var = this.P;
                if (ld2Var != null) {
                    int[] iArr = new int[2];
                    ld2Var.getLocationOnScreen(iArr);
                    int width = z56Var.getWidth();
                    eu5 eu5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - eu5Var.a) - eu5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = z56Var.getHeight();
                    eu5 eu5Var2 = this.e;
                    this.H = ig4.x(((height - eu5Var2.b) - eu5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], z56Var.getHeight() * 0.7f, z56Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((z56Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = ol.S1(0.0f, i, 0.78f);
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
        t3a t3aVar;
        if (!this.c0) {
            pd pdVar = this.d0;
            if (pdVar != null) {
                pdVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            ek5 ek5Var = this.y;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            llc llcVar = this.x;
            if (llcVar != null) {
                llcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (t3aVar = this.O) != null && t3aVar.getSeekBarWaveform() != null) {
                h4a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                ld2 ld2Var = seekBarWaveform.n;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new p3a(this, (byte) 3));
            z56 z56Var = this.b;
            z56Var.invalidate();
            kg2 kg2Var = this.Z;
            if (kg2Var != null) {
                ld2 ld2Var2 = this.P;
                if (ld2Var2 != null) {
                    ld2Var2.Eb = true;
                }
                ol.d3(kg2Var);
                this.Z = null;
                etb etbVar = new etb(this.a, null);
                this.d = etbVar;
                z56Var.addView(etbVar, sye.e(-1, -1, 119));
                etb etbVar2 = this.d;
                t3a t3aVar2 = this.O;
                p3a p3aVar = new p3a(this, (byte) 1);
                ctb ctbVar = etbVar2.a;
                if (ctbVar != null) {
                    ctbVar.b(1.5f, t3aVar2, p3aVar);
                    Choreographer.getInstance().postFrameCallback(etbVar2.b);
                } else {
                    dtb dtbVar = new dtb(t3aVar2, p3aVar);
                    dtbVar.g = 1.5f;
                    etbVar2.c.add(dtbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            ev3 ev3Var = this.F;
            if (ev3Var != null) {
                PowerManager.WakeLock wakeLock = ev3Var.h;
                SensorManager sensorManager = ev3Var.a;
                if (ev3Var.n) {
                    Sensor sensor = ev3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(ev3Var, sensor);
                    }
                    Sensor sensor2 = ev3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(ev3Var, sensor2);
                    }
                    Sensor sensor3 = ev3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(ev3Var, sensor3);
                    }
                    sensorManager.unregisterListener(ev3Var, ev3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    ev3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(ol.S1(this.G, 0.0f, this.s));
            this.O.setTranslationY(ol.S1(this.H, this.J, this.s));
            ek5 ek5Var = this.y;
            if (ek5Var != null) {
                ek5Var.setTranslationX(ol.S1(this.G, 0.0f, this.s));
                this.y.setTranslationY(ol.S1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        s87 s87Var;
        int i;
        int i2;
        pd pdVar = this.d0;
        if (pdVar != null) {
            pdVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (s87Var = this.N) != null && !s87Var.O3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743233;
            } else {
                i = 2131743155;
            }
            String M0 = of6.M0(i, null);
            pd pdVar2 = alertDialog$Builder.a;
            pdVar2.S = M0;
            if (this.T) {
                i2 = 2131743234;
            } else {
                i2 = 2131743156;
            }
            pdVar2.U = of6.M0(i2, null);
            alertDialog$Builder.j(of6.M0(2131751728, null), new r3a(this, (byte) 1));
            alertDialog$Builder.g(of6.M0(2131751555, null), new r3a(this, (byte) 2));
            this.d0 = pdVar2;
            pdVar2.show();
            TextView textView = (TextView) this.d0.c(-2);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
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
        z56 z56Var = this.b;
        setContentView(z56Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = d21.a;
        attributes.flags = i | (-2013060864);
        ol.g2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        z56Var.setSystemUiVisibility(1284);
        ol.k3(z56Var, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (ol.L1(getContext())) {
            super.show();
            ld2 ld2Var = this.P;
            if (ld2Var != null) {
                ld2Var.setVisibility(4);
            }
            ol.k2(new ow9(this, ld2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            gn1 gn1Var = this.Y;
            if (gn1Var != null) {
                ol.d3(gn1Var);
                this.Y = null;
            }
            ev3 ev3Var = this.F;
            if (ev3Var != null) {
                PowerManager.WakeLock wakeLock = ev3Var.h;
                SensorManager sensorManager = ev3Var.a;
                if (!ev3Var.n) {
                    Sensor sensor = ev3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(ev3Var, sensor, 30000);
                    }
                    Sensor sensor2 = ev3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(ev3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = ev3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(ev3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(ev3Var, ev3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    ev3Var.n = true;
                }
            }
        }
    }
}
