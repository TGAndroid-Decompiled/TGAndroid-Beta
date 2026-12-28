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
public final class n6a extends Dialog {
    public TextView H;
    public final rw3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public wie P;
    public xa7 Q;
    public m6a R;
    public od2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public vv9 X;
    public float Y;
    public float Z;
    public final Activity a;
    public r60 a0;
    public final sx5 b;
    public boolean b0;
    public final l6a c;
    public qn1 c0;
    public jie d;
    public ng2 d0;
    public dx5 e;
    public final h6a e0;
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
    public ccf x;
    public ym5 y;

    public n6a(Activity activity) {
        super(activity, 2131755352);
        this.e = dx5.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.e0 = new h6a(this, (byte) 0);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        nm.T(getWindow());
        sx5 sx5Var = new sx5((byte) 23, activity, this);
        this.b = sx5Var;
        sx5Var.setOnClickListener(new i6a(this, (byte) 0));
        l6a l6aVar = new l6a(this, activity);
        this.c = l6aVar;
        l6aVar.setClipToPadding(false);
        sx5Var.addView(l6aVar, nqh.e(-1, -1, 119));
        j6a j6aVar = new j6a(this, (byte) 0);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sx5Var, j6aVar);
        if (fna.n0) {
            this.I = new rw3();
        }
    }

    public final void a(boolean z, h6a h6aVar) {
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
        this.i0.addListener(new yx(this, z, h6aVar, (byte) 12));
        if (!z && this.d0 == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.i0;
        h63 h63Var = h63.h;
        valueAnimator3.setInterpolator(h63Var);
        this.i0.setDuration(j);
        this.i0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new k6a(this, (byte) 0));
        this.j0.addListener(new vl4(this, z, (byte) 27));
        this.j0.setDuration(((float) j) * 1.5f);
        this.j0.setInterpolator(h63Var);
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
            sx5 sx5Var = this.b;
            if (sx5Var.getWidth() > 0) {
                od2 od2Var = this.S;
                if (od2Var != null) {
                    int[] iArr = new int[2];
                    od2Var.getLocationOnScreen(iArr);
                    int width = sx5Var.getWidth();
                    dx5 dx5Var = this.e;
                    this.J = (iArr[0] - this.e.a) - ((((width - dx5Var.a) - dx5Var.c) - this.S.getWidth()) / 2.0f);
                    int height = sx5Var.getHeight();
                    dx5 dx5Var2 = this.e;
                    this.K = rh4.y(((height - dx5Var2.b) - dx5Var2.d) - this.S.getHeight(), this.O, 2.0f, iArr[1] - this.e.b);
                    if (!this.N) {
                        this.N = true;
                        float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], sx5Var.getHeight() * 0.7f, sx5Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((sx5Var.getHeight() - this.S.getHeight()) / 2.0f);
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
        m6a m6aVar;
        if (!this.g0) {
            ze zeVar = this.h0;
            if (zeVar != null) {
                zeVar.dismiss();
                this.h0 = null;
            }
            this.g0 = true;
            ym5 ym5Var = this.y;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ccf ccfVar = this.x;
            if (ccfVar != null) {
                ccfVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.W && (m6aVar = this.R) != null && m6aVar.getSeekBarWaveform() != null) {
                d7a seekBarWaveform = this.R.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                od2 od2Var = seekBarWaveform.n;
                if (od2Var != null) {
                    od2Var.invalidate();
                }
            }
            this.L = false;
            d();
            a(false, new h6a(this, (byte) 3));
            sx5 sx5Var = this.b;
            sx5Var.invalidate();
            ng2 ng2Var = this.d0;
            if (ng2Var != null) {
                od2 od2Var2 = this.S;
                if (od2Var2 != null) {
                    od2Var2.Nb = true;
                }
                nm.h3(ng2Var);
                this.d0 = null;
                jie jieVar = new jie(this.a, null);
                this.d = jieVar;
                sx5Var.addView(jieVar, nqh.e(-1, -1, 119));
                jie jieVar2 = this.d;
                m6a m6aVar2 = this.R;
                h6a h6aVar = new h6a(this, (byte) 1);
                hie hieVar = jieVar2.a;
                if (hieVar != null) {
                    hieVar.b(1.5f, m6aVar2, h6aVar);
                    Choreographer.getInstance().postFrameCallback(jieVar2.b);
                } else {
                    iie iieVar = new iie(m6aVar2, h6aVar);
                    iieVar.g = 1.5f;
                    jieVar2.c.add(iieVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            rw3 rw3Var = this.I;
            if (rw3Var != null) {
                PowerManager.WakeLock wakeLock = rw3Var.h;
                SensorManager sensorManager = rw3Var.a;
                if (rw3Var.n) {
                    Sensor sensor = rw3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(rw3Var, sensor);
                    }
                    Sensor sensor2 = rw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(rw3Var, sensor2);
                    }
                    Sensor sensor3 = rw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(rw3Var, sensor3);
                    }
                    sensorManager.unregisterListener(rw3Var, rw3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    rw3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(nm.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(nm.V1(this.K, this.M, this.s));
            ym5 ym5Var = this.y;
            if (ym5Var != null) {
                ym5Var.setTranslationX(nm.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(nm.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        xa7 xa7Var;
        int i;
        int i2;
        ze zeVar = this.h0;
        if (zeVar != null) {
            zeVar.dismiss();
            this.h0 = null;
        } else if (!this.g0 && (xa7Var = this.Q) != null && !xa7Var.b4()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
            if (this.W) {
                i = 2131743041;
            } else {
                i = 2131742963;
            }
            String M0 = ki6.M0(i, null);
            ze zeVar2 = alertDialog$Builder.a;
            zeVar2.V = M0;
            if (this.W) {
                i2 = 2131743042;
            } else {
                i2 = 2131742964;
            }
            zeVar2.X = ki6.M0(i2, null);
            alertDialog$Builder.j(ki6.M0(2131751694, null), new j6a(this, (byte) 1));
            alertDialog$Builder.g(ki6.M0(2131751521, null), new j6a(this, (byte) 2));
            this.h0 = zeVar2;
            zeVar2.show();
            TextView textView = (TextView) this.h0.d(-2);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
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
        sx5 sx5Var = this.b;
        setContentView(sx5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = y21.a;
        attributes.flags = i | (-2013060864);
        nm.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        sx5Var.setSystemUiVisibility(1284);
        nm.o3(sx5Var, !aje.I.o());
    }

    @Override
    public final void show() {
        if (nm.O1(getContext())) {
            super.show();
            od2 od2Var = this.S;
            if (od2Var != null) {
                od2Var.setVisibility(4);
            }
            nm.n2(new jl9(this, od2Var, (byte) 7), 14.0f);
            this.b0 = true;
            a(true, null);
            qn1 qn1Var = this.c0;
            if (qn1Var != null) {
                nm.h3(qn1Var);
                this.c0 = null;
            }
            rw3 rw3Var = this.I;
            if (rw3Var != null) {
                PowerManager.WakeLock wakeLock = rw3Var.h;
                SensorManager sensorManager = rw3Var.a;
                if (!rw3Var.n) {
                    Sensor sensor = rw3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(rw3Var, sensor, 30000);
                    }
                    Sensor sensor2 = rw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(rw3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = rw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(rw3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(rw3Var, rw3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    rw3Var.n = true;
                }
            }
        }
    }
}
