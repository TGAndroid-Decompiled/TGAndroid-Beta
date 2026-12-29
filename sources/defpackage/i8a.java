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
public final class i8a extends Dialog {
    public TextView H;
    public final sw3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public ule P;
    public dc7 Q;
    public h8a R;
    public pd2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public px9 X;
    public float Y;
    public float Z;
    public final Activity a;
    public r60 a0;
    public final tx5 b;
    public boolean b0;
    public final g8a c;
    public rn1 c0;
    public hle d;
    public og2 d0;
    public ex5 e;
    public final c8a e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public ze h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public yff x;
    public an5 y;

    public i8a(Activity activity) {
        super(activity, 2131755352);
        this.e = ex5.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.e0 = new c8a(this, (byte) 0);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        nm.T(getWindow());
        tx5 tx5Var = new tx5((byte) 23, activity, this);
        this.b = tx5Var;
        tx5Var.setOnClickListener(new d8a(this, (byte) 0));
        g8a g8aVar = new g8a(this, activity);
        this.c = g8aVar;
        g8aVar.setClipToPadding(false);
        tx5Var.addView(g8aVar, euh.e(-1, -1, 119));
        e8a e8aVar = new e8a(this, (byte) 0);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(tx5Var, e8aVar);
        if (apa.n0) {
            this.I = new sw3();
        }
    }

    public final void a(boolean z, c8a c8aVar) {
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
        ofFloat.addUpdateListener(new e40(this, z, (byte) 8));
        this.i0.addListener(new yx(this, z, c8aVar, (byte) 12));
        if (!z && this.d0 == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.i0;
        i63 i63Var = i63.h;
        valueAnimator3.setInterpolator(i63Var);
        this.i0.setDuration(j);
        this.i0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new f8a(this, (byte) 0));
        this.j0.addListener(new wl4(this, z, (byte) 27));
        this.j0.setDuration(((float) j) * 1.5f);
        this.j0.setInterpolator(i63Var);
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
            tx5 tx5Var = this.b;
            if (tx5Var.getWidth() > 0) {
                pd2 pd2Var = this.S;
                if (pd2Var != null) {
                    int[] iArr = new int[2];
                    pd2Var.getLocationOnScreen(iArr);
                    int width = tx5Var.getWidth();
                    ex5 ex5Var = this.e;
                    this.J = (iArr[0] - this.e.a) - ((((width - ex5Var.a) - ex5Var.c) - this.S.getWidth()) / 2.0f);
                    int height = tx5Var.getHeight();
                    ex5 ex5Var2 = this.e;
                    this.K = sh4.y(((height - ex5Var2.b) - ex5Var2.d) - this.S.getHeight(), this.O, 2.0f, iArr[1] - this.e.b);
                    if (!this.N) {
                        this.N = true;
                        float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], tx5Var.getHeight() * 0.7f, tx5Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((tx5Var.getHeight() - this.S.getHeight()) / 2.0f);
                        this.M = i;
                        if (this.W) {
                            this.M = 0.0f;
                        } else {
                            this.M = nm.V1(0.0f, i, 0.78f);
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
        h8a h8aVar;
        if (!this.g0) {
            ze zeVar = this.h0;
            if (zeVar != null) {
                zeVar.dismiss();
                this.h0 = null;
            }
            this.g0 = true;
            an5 an5Var = this.y;
            if (an5Var != null) {
                an5Var.f(true);
            }
            yff yffVar = this.x;
            if (yffVar != null) {
                yffVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.W && (h8aVar = this.R) != null && h8aVar.getSeekBarWaveform() != null) {
                z8a seekBarWaveform = this.R.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                pd2 pd2Var = seekBarWaveform.n;
                if (pd2Var != null) {
                    pd2Var.invalidate();
                }
            }
            this.L = false;
            d();
            a(false, new c8a(this, (byte) 3));
            tx5 tx5Var = this.b;
            tx5Var.invalidate();
            og2 og2Var = this.d0;
            if (og2Var != null) {
                pd2 pd2Var2 = this.S;
                if (pd2Var2 != null) {
                    pd2Var2.bc = true;
                }
                nm.h3(og2Var);
                this.d0 = null;
                hle hleVar = new hle(this.a, null);
                this.d = hleVar;
                tx5Var.addView(hleVar, euh.e(-1, -1, 119));
                hle hleVar2 = this.d;
                h8a h8aVar2 = this.R;
                c8a c8aVar = new c8a(this, (byte) 1);
                fle fleVar = hleVar2.a;
                if (fleVar != null) {
                    fleVar.b(1.5f, h8aVar2, c8aVar);
                    Choreographer.getInstance().postFrameCallback(hleVar2.b);
                } else {
                    gle gleVar = new gle(h8aVar2, c8aVar);
                    gleVar.g = 1.5f;
                    hleVar2.c.add(gleVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            sw3 sw3Var = this.I;
            if (sw3Var != null) {
                PowerManager.WakeLock wakeLock = sw3Var.h;
                SensorManager sensorManager = sw3Var.a;
                if (sw3Var.n) {
                    Sensor sensor = sw3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(sw3Var, sensor);
                    }
                    Sensor sensor2 = sw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(sw3Var, sensor2);
                    }
                    Sensor sensor3 = sw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(sw3Var, sensor3);
                    }
                    sensorManager.unregisterListener(sw3Var, sw3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    sw3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(nm.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(nm.V1(this.K, this.M, this.s));
            an5 an5Var = this.y;
            if (an5Var != null) {
                an5Var.setTranslationX(nm.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(nm.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        dc7 dc7Var;
        int i;
        int i2;
        ze zeVar = this.h0;
        if (zeVar != null) {
            zeVar.dismiss();
            this.h0 = null;
        } else if (!this.g0 && (dc7Var = this.Q) != null && !dc7Var.c4()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
            if (this.W) {
                i = 2131743007;
            } else {
                i = 2131742928;
            }
            String M0 = fj6.M0(i, null);
            ze zeVar2 = alertDialog$Builder.a;
            zeVar2.V = M0;
            if (this.W) {
                i2 = 2131743008;
            } else {
                i2 = 2131742929;
            }
            zeVar2.X = fj6.M0(i2, null);
            alertDialog$Builder.j(fj6.M0(2131751694, null), new e8a(this, (byte) 1));
            alertDialog$Builder.g(fj6.M0(2131751521, null), new e8a(this, (byte) 2));
            this.h0 = zeVar2;
            zeVar2.show();
            TextView textView = (TextView) this.h0.d(-2);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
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
        tx5 tx5Var = this.b;
        setContentView(tx5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = z21.a;
        attributes.flags = i | (-2013060864);
        nm.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        tx5Var.setSystemUiVisibility(1284);
        nm.o3(tx5Var, !yle.I.o());
    }

    @Override
    public final void show() {
        if (nm.O1(getContext())) {
            super.show();
            pd2 pd2Var = this.S;
            if (pd2Var != null) {
                pd2Var.setVisibility(4);
            }
            nm.n2(new yn9(this, pd2Var, (byte) 6), 14.0f);
            this.b0 = true;
            a(true, null);
            rn1 rn1Var = this.c0;
            if (rn1Var != null) {
                nm.h3(rn1Var);
                this.c0 = null;
            }
            sw3 sw3Var = this.I;
            if (sw3Var != null) {
                PowerManager.WakeLock wakeLock = sw3Var.h;
                SensorManager sensorManager = sw3Var.a;
                if (!sw3Var.n) {
                    Sensor sensor = sw3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(sw3Var, sensor, 30000);
                    }
                    Sensor sensor2 = sw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(sw3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = sw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(sw3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(sw3Var, sw3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    sw3Var.n = true;
                }
            }
        }
    }
}
