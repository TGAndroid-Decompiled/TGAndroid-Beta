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
public final class iga extends Dialog {
    public TextView H;
    public final sz3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public krd P;
    public vh7 Q;
    public hga R;
    public wf2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public d5a X;
    public float Y;
    public float Z;
    public final Activity a;
    public g70 a0;
    public final af6 b;
    public boolean b0;
    public final gga c;
    public bp1 c0;
    public xqd d;
    public zi2 d0;
    public t26 e;
    public final cga e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public df h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public rle x;
    public ns5 y;

    public iga(Activity activity) {
        super(activity, 2131755352);
        this.e = t26.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.e0 = new cga(this, (byte) 0);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        an.T(getWindow());
        af6 af6Var = new af6((byte) 20, activity, this);
        this.b = af6Var;
        af6Var.setOnClickListener(new dga(this, (byte) 0));
        gga ggaVar = new gga(this, activity);
        this.c = ggaVar;
        ggaVar.setClipToPadding(false);
        af6Var.addView(ggaVar, tzg.e(-1, -1, 119));
        ega egaVar = new ega(this, (byte) 0);
        WeakHashMap weakHashMap = sne.a;
        kne.i(af6Var, egaVar);
        if (pxa.n0) {
            this.I = new sz3();
        }
    }

    public final void a(boolean z, cga cgaVar) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.j0;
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
        this.i0 = ofFloat;
        ofFloat.addUpdateListener(new t40((byte) 8, this, z));
        this.i0.addListener(new oy(this, z, cgaVar, (byte) 12));
        if (!z && this.d0 == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.i0;
        d93 d93Var = d93.h;
        valueAnimator3.setInterpolator(d93Var);
        this.i0.setDuration(j);
        this.i0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new fga(this, (byte) 0));
        this.j0.addListener(new pp4((byte) 27, this, z));
        this.j0.setDuration(((float) j) * 1.5f);
        this.j0.setInterpolator(d93Var);
        this.j0.start();
    }

    public final void b() {
        super.dismiss();
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        if (!this.L) {
            af6 af6Var = this.b;
            if (af6Var.getWidth() > 0) {
                wf2 wf2Var = this.S;
                if (wf2Var != null) {
                    int[] iArr = new int[2];
                    wf2Var.getLocationOnScreen(iArr);
                    int width = af6Var.getWidth();
                    t26 t26Var = this.e;
                    this.J = (iArr[0] - this.e.a) - ((((width - t26Var.a) - t26Var.c) - this.S.getWidth()) / 2.0f);
                    int height = af6Var.getHeight();
                    t26 t26Var2 = this.e;
                    this.K = kl4.y(((height - t26Var2.b) - t26Var2.d) - this.S.getHeight(), this.O, 2.0f, iArr[1] - this.e.b);
                    if (!this.N) {
                        this.N = true;
                        float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], af6Var.getHeight() * 0.7f, af6Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((af6Var.getHeight() - this.S.getHeight()) / 2.0f);
                        this.M = i;
                        if (this.W) {
                            this.M = 0.0f;
                        } else {
                            this.M = an.V1(0.0f, i, 0.78f);
                        }
                    }
                    e();
                } else {
                    this.K = 0.0f;
                    this.J = 0.0f;
                }
                this.L = true;
            }
        }
    }

    @Override
    public final void dismiss() {
        hga hgaVar;
        if (!this.g0) {
            df dfVar = this.h0;
            if (dfVar != null) {
                dfVar.dismiss();
                this.h0 = null;
            }
            this.g0 = true;
            ns5 ns5Var = this.y;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            rle rleVar = this.x;
            if (rleVar != null) {
                rleVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.W && (hgaVar = this.R) != null && hgaVar.getSeekBarWaveform() != null) {
                yga seekBarWaveform = this.R.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                wf2 wf2Var = seekBarWaveform.n;
                if (wf2Var != null) {
                    wf2Var.invalidate();
                }
            }
            this.L = false;
            d();
            a(false, new cga(this, (byte) 3));
            af6 af6Var = this.b;
            af6Var.invalidate();
            zi2 zi2Var = this.d0;
            if (zi2Var != null) {
                wf2 wf2Var2 = this.S;
                if (wf2Var2 != null) {
                    wf2Var2.Nb = true;
                }
                an.h3(zi2Var);
                this.d0 = null;
                xqd xqdVar = new xqd(this.a, null);
                this.d = xqdVar;
                af6Var.addView(xqdVar, tzg.e(-1, -1, 119));
                xqd xqdVar2 = this.d;
                hga hgaVar2 = this.R;
                cga cgaVar = new cga(this, (byte) 1);
                vqd vqdVar = xqdVar2.a;
                if (vqdVar != null) {
                    vqdVar.b(1.5f, hgaVar2, cgaVar);
                    Choreographer.getInstance().postFrameCallback(xqdVar2.b);
                } else {
                    wqd wqdVar = new wqd(hgaVar2, cgaVar);
                    wqdVar.g = 1.5f;
                    xqdVar2.c.add(wqdVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            sz3 sz3Var = this.I;
            if (sz3Var != null) {
                PowerManager.WakeLock wakeLock = sz3Var.h;
                SensorManager sensorManager = sz3Var.a;
                if (sz3Var.n) {
                    Sensor sensor = sz3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(sz3Var, sensor);
                    }
                    Sensor sensor2 = sz3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(sz3Var, sensor2);
                    }
                    Sensor sensor3 = sz3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(sz3Var, sensor3);
                    }
                    sensorManager.unregisterListener(sz3Var, sz3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    sz3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(an.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(an.V1(this.K, this.M, this.s));
            ns5 ns5Var = this.y;
            if (ns5Var != null) {
                ns5Var.setTranslationX(an.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(an.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        vh7 vh7Var;
        int i;
        int i2;
        df dfVar = this.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            this.h0 = null;
        } else if (!this.g0 && (vh7Var = this.Q) != null && !vh7Var.a4()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
            if (this.W) {
                i = 2131743041;
            } else {
                i = 2131742963;
            }
            String M0 = qo6.M0(i, null);
            df dfVar2 = alertDialog$Builder.a;
            dfVar2.V = M0;
            if (this.W) {
                i2 = 2131743042;
            } else {
                i2 = 2131742964;
            }
            dfVar2.X = qo6.M0(i2, null);
            alertDialog$Builder.j(qo6.M0(2131751694, null), new ega(this, (byte) 1));
            alertDialog$Builder.g(qo6.M0(2131751521, null), new ega(this, (byte) 2));
            this.h0 = dfVar2;
            dfVar2.show();
            TextView textView = (TextView) this.h0.d(-2);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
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
        af6 af6Var = this.b;
        setContentView(af6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = a41.a;
        attributes.flags = i | (-2013060864);
        an.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        af6Var.setSystemUiVisibility(1284);
        an.o3(af6Var, !ord.I.o());
    }

    @Override
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            wf2 wf2Var = this.S;
            if (wf2Var != null) {
                wf2Var.setVisibility(4);
            }
            an.n2(new pu9(this, wf2Var, (byte) 7), 14.0f);
            this.b0 = true;
            a(true, null);
            bp1 bp1Var = this.c0;
            if (bp1Var != null) {
                an.h3(bp1Var);
                this.c0 = null;
            }
            sz3 sz3Var = this.I;
            if (sz3Var != null) {
                PowerManager.WakeLock wakeLock = sz3Var.h;
                SensorManager sensorManager = sz3Var.a;
                if (!sz3Var.n) {
                    Sensor sensor = sz3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(sz3Var, sensor, 30000);
                    }
                    Sensor sensor2 = sz3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(sz3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = sz3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(sz3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(sz3Var, sz3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    sz3Var.n = true;
                }
            }
        }
    }
}
