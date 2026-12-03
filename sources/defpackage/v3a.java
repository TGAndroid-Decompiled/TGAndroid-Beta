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
public final class v3a extends Dialog {
    public TextView E;
    public final fv3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public stb M;
    public u87 N;
    public u3a O;
    public md2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public m50 W;
    public boolean X;
    public hn1 Y;
    public lg2 Z;
    public final Activity a;
    public final q3a a0;
    public final b66 b;
    public float b0;
    public final t3a c;
    public boolean c0;
    public ftb d;
    public qd d0;
    public gu5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public mlc x;
    public gk5 y;

    public v3a(Activity activity) {
        super(activity, 2131755352);
        this.e = gu5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new q3a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        pl.T(getWindow());
        b66 b66Var = new b66((byte) 20, activity, this);
        this.b = b66Var;
        b66Var.setOnClickListener(new r3a(this, (byte) 0));
        t3a t3aVar = new t3a(this, activity);
        this.c = t3aVar;
        t3aVar.setClipToPadding(false);
        b66Var.addView(t3aVar, sye.e(-1, -1, 119));
        s3a s3aVar = new s3a(this, (byte) 0);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(b66Var, s3aVar);
        if (mka.o0) {
            this.F = new fv3();
        }
    }

    public final void a(boolean z, q3a q3aVar) {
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
        ofFloat.addUpdateListener(new b30((byte) 8, this, z));
        this.e0.addListener(new dx(this, z, q3aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        k63 k63Var = k63.h;
        valueAnimator3.setInterpolator(k63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new p89(this, (byte) 20));
        this.f0.addListener(new ai4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(k63Var);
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
            b66 b66Var = this.b;
            if (b66Var.getWidth() > 0) {
                md2 md2Var = this.P;
                if (md2Var != null) {
                    int[] iArr = new int[2];
                    md2Var.getLocationOnScreen(iArr);
                    int width = b66Var.getWidth();
                    gu5 gu5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - gu5Var.a) - gu5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = b66Var.getHeight();
                    gu5 gu5Var2 = this.e;
                    this.H = en4.w(((height - gu5Var2.b) - gu5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], b66Var.getHeight() * 0.7f, b66Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((b66Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = pl.T1(0.0f, i, 0.78f);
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
        u3a u3aVar;
        if (!this.c0) {
            qd qdVar = this.d0;
            if (qdVar != null) {
                qdVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            gk5 gk5Var = this.y;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            mlc mlcVar = this.x;
            if (mlcVar != null) {
                mlcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (u3aVar = this.O) != null && u3aVar.getSeekBarWaveform() != null) {
                i4a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                md2 md2Var = seekBarWaveform.n;
                if (md2Var != null) {
                    md2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new q3a(this, (byte) 3));
            b66 b66Var = this.b;
            b66Var.invalidate();
            lg2 lg2Var = this.Z;
            if (lg2Var != null) {
                md2 md2Var2 = this.P;
                if (md2Var2 != null) {
                    md2Var2.Eb = true;
                }
                pl.e3(lg2Var);
                this.Z = null;
                ftb ftbVar = new ftb(this.a, null);
                this.d = ftbVar;
                b66Var.addView(ftbVar, sye.e(-1, -1, 119));
                ftb ftbVar2 = this.d;
                u3a u3aVar2 = this.O;
                q3a q3aVar = new q3a(this, (byte) 1);
                dtb dtbVar = ftbVar2.a;
                if (dtbVar != null) {
                    dtbVar.b(1.5f, u3aVar2, q3aVar);
                    Choreographer.getInstance().postFrameCallback(ftbVar2.b);
                } else {
                    etb etbVar = new etb(u3aVar2, q3aVar);
                    etbVar.g = 1.5f;
                    ftbVar2.c.add(etbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            fv3 fv3Var = this.F;
            if (fv3Var != null) {
                PowerManager.WakeLock wakeLock = fv3Var.h;
                SensorManager sensorManager = fv3Var.a;
                if (fv3Var.n) {
                    Sensor sensor = fv3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(fv3Var, sensor);
                    }
                    Sensor sensor2 = fv3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(fv3Var, sensor2);
                    }
                    Sensor sensor3 = fv3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(fv3Var, sensor3);
                    }
                    sensorManager.unregisterListener(fv3Var, fv3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    fv3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(pl.T1(this.G, 0.0f, this.s));
            this.O.setTranslationY(pl.T1(this.H, this.J, this.s));
            gk5 gk5Var = this.y;
            if (gk5Var != null) {
                gk5Var.setTranslationX(pl.T1(this.G, 0.0f, this.s));
                this.y.setTranslationY(pl.T1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        u87 u87Var;
        int i;
        int i2;
        qd qdVar = this.d0;
        if (qdVar != null) {
            qdVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (u87Var = this.N) != null && !u87Var.P3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743230;
            } else {
                i = 2131743152;
            }
            String M0 = qf6.M0(i, null);
            qd qdVar2 = alertDialog$Builder.a;
            qdVar2.S = M0;
            if (this.T) {
                i2 = 2131743231;
            } else {
                i2 = 2131743153;
            }
            qdVar2.U = qf6.M0(i2, null);
            alertDialog$Builder.j(qf6.M0(2131751728, null), new s3a(this, (byte) 1));
            alertDialog$Builder.g(qf6.M0(2131751555, null), new s3a(this, (byte) 2));
            this.d0 = qdVar2;
            qdVar2.show();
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
        b66 b66Var = this.b;
        setContentView(b66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = e21.a;
        attributes.flags = i | (-2013060864);
        pl.h2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        b66Var.setSystemUiVisibility(1284);
        pl.l3(b66Var, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (pl.M1(getContext())) {
            super.show();
            md2 md2Var = this.P;
            if (md2Var != null) {
                md2Var.setVisibility(4);
            }
            pl.l2(new pw9(this, md2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            hn1 hn1Var = this.Y;
            if (hn1Var != null) {
                pl.e3(hn1Var);
                this.Y = null;
            }
            fv3 fv3Var = this.F;
            if (fv3Var != null) {
                PowerManager.WakeLock wakeLock = fv3Var.h;
                SensorManager sensorManager = fv3Var.a;
                if (!fv3Var.n) {
                    Sensor sensor = fv3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(fv3Var, sensor, 30000);
                    }
                    Sensor sensor2 = fv3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(fv3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = fv3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(fv3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(fv3Var, fv3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    fv3Var.n = true;
                }
            }
        }
    }
}
