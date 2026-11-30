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
public final class v0a extends Dialog {
    public TextView E;
    public final mt3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public kqb M;
    public y57 N;
    public u0a O;
    public ec2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public o40 W;
    public boolean X;
    public hm1 Y;
    public df2 Z;
    public final Activity a;
    public final q0a a0;
    public final f36 b;
    public float b0;
    public final t0a c;
    public boolean c0;
    public xpb d;
    public hd d0;
    public lr5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public bic x;
    public jh5 y;

    public v0a(Activity activity) {
        super(activity, 2131755352);
        this.e = lr5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new q0a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        gl.T(getWindow());
        f36 f36Var = new f36((byte) 20, activity, this);
        this.b = f36Var;
        f36Var.setOnClickListener(new r0a(this, (byte) 0));
        t0a t0aVar = new t0a(this, activity);
        this.c = t0aVar;
        t0aVar.setClipToPadding(false);
        f36Var.addView(t0aVar, que.e(-1, -1, 119));
        s0a s0aVar = new s0a(this, (byte) 0);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(f36Var, s0aVar);
        if (kha.p0) {
            this.F = new mt3();
        }
    }

    public final void a(boolean z, q0a q0aVar) {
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
        ofFloat.addUpdateListener(new d20((byte) 8, this, z));
        this.e0.addListener(new qw(this, z, q0aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        t43 t43Var = t43.h;
        valueAnimator3.setInterpolator(t43Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new k69(this, (byte) 16));
        this.f0.addListener(new dg4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(t43Var);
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
            f36 f36Var = this.b;
            if (f36Var.getWidth() > 0) {
                ec2 ec2Var = this.P;
                if (ec2Var != null) {
                    int[] iArr = new int[2];
                    ec2Var.getLocationOnScreen(iArr);
                    int width = f36Var.getWidth();
                    lr5 lr5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - lr5Var.a) - lr5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = f36Var.getHeight();
                    lr5 lr5Var2 = this.e;
                    this.H = me4.x(((height - lr5Var2.b) - lr5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], f36Var.getHeight() * 0.7f, f36Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((f36Var.getHeight() - this.P.getHeight()) / 2.0f);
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
        u0a u0aVar;
        if (!this.c0) {
            hd hdVar = this.d0;
            if (hdVar != null) {
                hdVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            jh5 jh5Var = this.y;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            bic bicVar = this.x;
            if (bicVar != null) {
                bicVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (u0aVar = this.O) != null && u0aVar.getSeekBarWaveform() != null) {
                i1a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                ec2 ec2Var = seekBarWaveform.n;
                if (ec2Var != null) {
                    ec2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new q0a(this, (byte) 3));
            f36 f36Var = this.b;
            f36Var.invalidate();
            df2 df2Var = this.Z;
            if (df2Var != null) {
                ec2 ec2Var2 = this.P;
                if (ec2Var2 != null) {
                    ec2Var2.Bb = true;
                }
                gl.d3(df2Var);
                this.Z = null;
                xpb xpbVar = new xpb(this.a, null);
                this.d = xpbVar;
                f36Var.addView(xpbVar, que.e(-1, -1, 119));
                xpb xpbVar2 = this.d;
                u0a u0aVar2 = this.O;
                q0a q0aVar = new q0a(this, (byte) 1);
                vpb vpbVar = xpbVar2.a;
                if (vpbVar != null) {
                    vpbVar.b(1.5f, u0aVar2, q0aVar);
                    Choreographer.getInstance().postFrameCallback(xpbVar2.b);
                } else {
                    wpb wpbVar = new wpb(u0aVar2, q0aVar);
                    wpbVar.g = 1.5f;
                    xpbVar2.c.add(wpbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            mt3 mt3Var = this.F;
            if (mt3Var != null) {
                PowerManager.WakeLock wakeLock = mt3Var.h;
                SensorManager sensorManager = mt3Var.a;
                if (mt3Var.n) {
                    Sensor sensor = mt3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(mt3Var, sensor);
                    }
                    Sensor sensor2 = mt3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(mt3Var, sensor2);
                    }
                    Sensor sensor3 = mt3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(mt3Var, sensor3);
                    }
                    sensorManager.unregisterListener(mt3Var, mt3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    mt3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(gl.S1(this.G, 0.0f, this.s));
            this.O.setTranslationY(gl.S1(this.H, this.J, this.s));
            jh5 jh5Var = this.y;
            if (jh5Var != null) {
                jh5Var.setTranslationX(gl.S1(this.G, 0.0f, this.s));
                this.y.setTranslationY(gl.S1(this.H, this.J, this.s));
            }
        }
    }

    @Override
    public final void onBackPressed() {
        y57 y57Var;
        int i;
        int i2;
        hd hdVar = this.d0;
        if (hdVar != null) {
            hdVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (y57Var = this.N) != null && !y57Var.O3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743239;
            } else {
                i = 2131743161;
            }
            String M0 = sc6.M0(i, null);
            hd hdVar2 = alertDialog$Builder.a;
            hdVar2.S = M0;
            if (this.T) {
                i2 = 2131743240;
            } else {
                i2 = 2131743162;
            }
            hdVar2.U = sc6.M0(i2, null);
            alertDialog$Builder.j(sc6.M0(2131751728, null), new s0a(this, (byte) 1));
            alertDialog$Builder.g(sc6.M0(2131751555, null), new s0a(this, (byte) 2));
            this.d0 = hdVar2;
            hdVar2.show();
            TextView textView = (TextView) this.d0.c(-2);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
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
        f36 f36Var = this.b;
        setContentView(f36Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = g11.a;
        attributes.flags = i | (-2013060864);
        gl.g2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        f36Var.setSystemUiVisibility(1284);
        gl.k3(f36Var, !pqb.I.o());
    }

    @Override
    public final void show() {
        if (gl.L1(getContext())) {
            super.show();
            ec2 ec2Var = this.P;
            if (ec2Var != null) {
                ec2Var.setVisibility(4);
            }
            gl.k2(new tw9(this, ec2Var), 14.0f);
            this.X = true;
            a(true, null);
            hm1 hm1Var = this.Y;
            if (hm1Var != null) {
                gl.d3(hm1Var);
                this.Y = null;
            }
            mt3 mt3Var = this.F;
            if (mt3Var != null) {
                PowerManager.WakeLock wakeLock = mt3Var.h;
                SensorManager sensorManager = mt3Var.a;
                if (!mt3Var.n) {
                    Sensor sensor = mt3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(mt3Var, sensor, 30000);
                    }
                    Sensor sensor2 = mt3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(mt3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = mt3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(mt3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(mt3Var, mt3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    mt3Var.n = true;
                }
            }
        }
    }
}
