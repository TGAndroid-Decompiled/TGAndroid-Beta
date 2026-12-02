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
public final class f3a extends Dialog {
    public TextView E;
    public final ku3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public atb M;
    public z77 N;
    public e3a O;
    public yc2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public y40 W;
    public boolean X;
    public tm1 Y;
    public xf2 Z;
    public final Activity a;
    public final a3a a0;
    public final f56 b;
    public float b0;
    public final d3a c;
    public boolean c0;
    public msb d;
    public hd d0;
    public kt5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public rkc x;
    public kj5 y;

    public f3a(Activity activity) {
        super(activity, 2131755352);
        this.e = kt5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new a3a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        gl.T(getWindow());
        f56 f56Var = new f56((byte) 20, activity, this);
        this.b = f56Var;
        f56Var.setOnClickListener(new b3a(this, (byte) 0));
        d3a d3aVar = new d3a(this, activity);
        this.c = d3aVar;
        d3aVar.setClipToPadding(false);
        f56Var.addView(d3aVar, vxe.e(-1, -1, 119));
        c3a c3aVar = new c3a(this, (byte) 0);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(f56Var, c3aVar);
        if (wja.p0) {
            this.F = new ku3();
        }
    }

    public final void a(boolean z, a3a a3aVar) {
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
        ofFloat.addUpdateListener(new n20((byte) 8, this, z));
        this.e0.addListener(new pw(this, z, a3aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        q53 q53Var = q53.h;
        valueAnimator3.setInterpolator(q53Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new x79(this, (byte) 20));
        this.f0.addListener(new eh4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(q53Var);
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
            f56 f56Var = this.b;
            if (f56Var.getWidth() > 0) {
                yc2 yc2Var = this.P;
                if (yc2Var != null) {
                    int[] iArr = new int[2];
                    yc2Var.getLocationOnScreen(iArr);
                    int width = f56Var.getWidth();
                    kt5 kt5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - kt5Var.a) - kt5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = f56Var.getHeight();
                    kt5 kt5Var2 = this.e;
                    this.H = nf4.y(((height - kt5Var2.b) - kt5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], f56Var.getHeight() * 0.7f, f56Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((f56Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = gl.S1(0.0f, i, 0.78f);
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
        e3a e3aVar;
        if (!this.c0) {
            hd hdVar = this.d0;
            if (hdVar != null) {
                hdVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            kj5 kj5Var = this.y;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            rkc rkcVar = this.x;
            if (rkcVar != null) {
                rkcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (e3aVar = this.O) != null && e3aVar.getSeekBarWaveform() != null) {
                s3a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                yc2 yc2Var = seekBarWaveform.n;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new a3a(this, (byte) 3));
            f56 f56Var = this.b;
            f56Var.invalidate();
            xf2 xf2Var = this.Z;
            if (xf2Var != null) {
                yc2 yc2Var2 = this.P;
                if (yc2Var2 != null) {
                    yc2Var2.Bb = true;
                }
                gl.d3(xf2Var);
                this.Z = null;
                msb msbVar = new msb(this.a, null);
                this.d = msbVar;
                f56Var.addView(msbVar, vxe.e(-1, -1, 119));
                msb msbVar2 = this.d;
                e3a e3aVar2 = this.O;
                a3a a3aVar = new a3a(this, (byte) 1);
                ksb ksbVar = msbVar2.a;
                if (ksbVar != null) {
                    ksbVar.b(1.5f, e3aVar2, a3aVar);
                    Choreographer.getInstance().postFrameCallback(msbVar2.b);
                } else {
                    lsb lsbVar = new lsb(e3aVar2, a3aVar);
                    lsbVar.g = 1.5f;
                    msbVar2.c.add(lsbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            ku3 ku3Var = this.F;
            if (ku3Var != null) {
                PowerManager.WakeLock wakeLock = ku3Var.h;
                SensorManager sensorManager = ku3Var.a;
                if (ku3Var.n) {
                    Sensor sensor = ku3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(ku3Var, sensor);
                    }
                    Sensor sensor2 = ku3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(ku3Var, sensor2);
                    }
                    Sensor sensor3 = ku3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(ku3Var, sensor3);
                    }
                    sensorManager.unregisterListener(ku3Var, ku3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    ku3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(gl.S1(this.G, 0.0f, this.s));
            this.O.setTranslationY(gl.S1(this.H, this.J, this.s));
            kj5 kj5Var = this.y;
            if (kj5Var != null) {
                kj5Var.setTranslationX(gl.S1(this.G, 0.0f, this.s));
                this.y.setTranslationY(gl.S1(this.H, this.J, this.s));
            }
        }
    }

    @Override
    public final void onBackPressed() {
        z77 z77Var;
        int i;
        int i2;
        hd hdVar = this.d0;
        if (hdVar != null) {
            hdVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (z77Var = this.N) != null && !z77Var.O3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743234;
            } else {
                i = 2131743156;
            }
            String M0 = ue6.M0(i, null);
            hd hdVar2 = alertDialog$Builder.a;
            hdVar2.S = M0;
            if (this.T) {
                i2 = 2131743235;
            } else {
                i2 = 2131743157;
            }
            hdVar2.U = ue6.M0(i2, null);
            alertDialog$Builder.j(ue6.M0(2131751728, null), new c3a(this, (byte) 1));
            alertDialog$Builder.g(ue6.M0(2131751555, null), new c3a(this, (byte) 2));
            this.d0 = hdVar2;
            hdVar2.show();
            TextView textView = (TextView) this.d0.c(-2);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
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
        f56 f56Var = this.b;
        setContentView(f56Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = r11.a;
        attributes.flags = i | (-2013060864);
        gl.g2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        f56Var.setSystemUiVisibility(1284);
        gl.k3(f56Var, !etb.I.o());
    }

    @Override
    public final void show() {
        if (gl.L1(getContext())) {
            super.show();
            yc2 yc2Var = this.P;
            if (yc2Var != null) {
                yc2Var.setVisibility(4);
            }
            gl.k2(new zv9(this, yc2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            tm1 tm1Var = this.Y;
            if (tm1Var != null) {
                gl.d3(tm1Var);
                this.Y = null;
            }
            ku3 ku3Var = this.F;
            if (ku3Var != null) {
                PowerManager.WakeLock wakeLock = ku3Var.h;
                SensorManager sensorManager = ku3Var.a;
                if (!ku3Var.n) {
                    Sensor sensor = ku3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(ku3Var, sensor, 30000);
                    }
                    Sensor sensor2 = ku3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(ku3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = ku3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(ku3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(ku3Var, ku3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    ku3Var.n = true;
                }
            }
        }
    }
}
