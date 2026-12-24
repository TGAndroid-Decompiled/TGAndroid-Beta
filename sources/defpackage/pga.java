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
public final class pga extends Dialog {
    public TextView H;
    public final yz3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public h8c P;
    public fi7 Q;
    public oga R;
    public eg2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public l5a X;
    public float Y;
    public float Z;
    public final Activity a;
    public i70 a0;
    public final if6 b;
    public boolean b0;
    public final nga c;
    public hp1 c0;
    public t7c d;
    public ij2 d0;
    public b36 e;
    public final kga e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public ef h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public m2d x;
    public ws5 y;

    public pga(Activity activity) {
        super(activity, 2131755352);
        this.e = b36.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.e0 = new kga(this, (byte) 0);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        cn.T(getWindow());
        if6 if6Var = new if6((byte) 20, activity, this);
        this.b = if6Var;
        if6Var.setOnClickListener(new lga(this, (byte) 0));
        nga ngaVar = new nga(this, activity);
        this.c = ngaVar;
        ngaVar.setClipToPadding(false);
        if6Var.addView(ngaVar, mgf.e(-1, -1, 119));
        mga mgaVar = new mga(this, (byte) 0);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(if6Var, mgaVar);
        if (yxa.n0) {
            this.I = new yz3();
        }
    }

    public final void a(boolean z, kga kgaVar) {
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
        ofFloat.addUpdateListener(new v40((byte) 8, this, z));
        this.i0.addListener(new qy(this, z, kgaVar, (byte) 12));
        if (!z && this.d0 == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.i0;
        m93 m93Var = m93.h;
        valueAnimator3.setInterpolator(m93Var);
        this.i0.setDuration(j);
        this.i0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new f99(this, (byte) 29));
        this.j0.addListener(new yp4((byte) 28, this, z));
        this.j0.setDuration(((float) j) * 1.5f);
        this.j0.setInterpolator(m93Var);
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
            if6 if6Var = this.b;
            if (if6Var.getWidth() > 0) {
                eg2 eg2Var = this.S;
                if (eg2Var != null) {
                    int[] iArr = new int[2];
                    eg2Var.getLocationOnScreen(iArr);
                    int width = if6Var.getWidth();
                    b36 b36Var = this.e;
                    this.J = (iArr[0] - this.e.a) - ((((width - b36Var.a) - b36Var.c) - this.S.getWidth()) / 2.0f);
                    int height = if6Var.getHeight();
                    b36 b36Var2 = this.e;
                    this.K = rl4.y(((height - b36Var2.b) - b36Var2.d) - this.S.getHeight(), this.O, 2.0f, iArr[1] - this.e.b);
                    if (!this.N) {
                        this.N = true;
                        float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], if6Var.getHeight() * 0.7f, if6Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((if6Var.getHeight() - this.S.getHeight()) / 2.0f);
                        this.M = i;
                        if (this.W) {
                            this.M = 0.0f;
                        } else {
                            this.M = cn.V1(0.0f, i, 0.78f);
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
        oga ogaVar;
        if (!this.g0) {
            ef efVar = this.h0;
            if (efVar != null) {
                efVar.dismiss();
                this.h0 = null;
            }
            this.g0 = true;
            ws5 ws5Var = this.y;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            m2d m2dVar = this.x;
            if (m2dVar != null) {
                m2dVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.W && (ogaVar = this.R) != null && ogaVar.getSeekBarWaveform() != null) {
                gha seekBarWaveform = this.R.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                eg2 eg2Var = seekBarWaveform.n;
                if (eg2Var != null) {
                    eg2Var.invalidate();
                }
            }
            this.L = false;
            d();
            a(false, new kga(this, (byte) 3));
            if6 if6Var = this.b;
            if6Var.invalidate();
            ij2 ij2Var = this.d0;
            if (ij2Var != null) {
                eg2 eg2Var2 = this.S;
                if (eg2Var2 != null) {
                    eg2Var2.Nb = true;
                }
                cn.g3(ij2Var);
                this.d0 = null;
                t7c t7cVar = new t7c(this.a, null);
                this.d = t7cVar;
                if6Var.addView(t7cVar, mgf.e(-1, -1, 119));
                t7c t7cVar2 = this.d;
                oga ogaVar2 = this.R;
                kga kgaVar = new kga(this, (byte) 1);
                r7c r7cVar = t7cVar2.a;
                if (r7cVar != null) {
                    r7cVar.b(1.5f, ogaVar2, kgaVar);
                    Choreographer.getInstance().postFrameCallback(t7cVar2.b);
                } else {
                    s7c s7cVar = new s7c(ogaVar2, kgaVar);
                    s7cVar.g = 1.5f;
                    t7cVar2.c.add(s7cVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            yz3 yz3Var = this.I;
            if (yz3Var != null) {
                PowerManager.WakeLock wakeLock = yz3Var.h;
                SensorManager sensorManager = yz3Var.a;
                if (yz3Var.n) {
                    Sensor sensor = yz3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(yz3Var, sensor);
                    }
                    Sensor sensor2 = yz3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(yz3Var, sensor2);
                    }
                    Sensor sensor3 = yz3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(yz3Var, sensor3);
                    }
                    sensorManager.unregisterListener(yz3Var, yz3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    yz3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(cn.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(cn.V1(this.K, this.M, this.s));
            ws5 ws5Var = this.y;
            if (ws5Var != null) {
                ws5Var.setTranslationX(cn.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(cn.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        fi7 fi7Var;
        int i;
        int i2;
        ef efVar = this.h0;
        if (efVar != null) {
            efVar.dismiss();
            this.h0 = null;
        } else if (!this.g0 && (fi7Var = this.Q) != null && !fi7Var.a4()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
            if (this.W) {
                i = 2131743038;
            } else {
                i = 2131742960;
            }
            String M0 = xo6.M0(i, null);
            ef efVar2 = alertDialog$Builder.a;
            efVar2.V = M0;
            if (this.W) {
                i2 = 2131743039;
            } else {
                i2 = 2131742961;
            }
            efVar2.X = xo6.M0(i2, null);
            alertDialog$Builder.j(xo6.M0(2131751694, null), new mga(this, (byte) 1));
            alertDialog$Builder.g(xo6.M0(2131751521, null), new mga(this, (byte) 2));
            this.h0 = efVar2;
            efVar2.show();
            TextView textView = (TextView) this.h0.d(-2);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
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
        if6 if6Var = this.b;
        setContentView(if6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = g41.a;
        attributes.flags = i | (-2013060864);
        cn.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        if6Var.setSystemUiVisibility(1284);
        cn.n3(if6Var, !l8c.I.o());
    }

    @Override
    public final void show() {
        if (cn.O1(getContext())) {
            super.show();
            eg2 eg2Var = this.S;
            if (eg2Var != null) {
                eg2Var.setVisibility(4);
            }
            cn.n2(new vh9(this, eg2Var, (byte) 8), 14.0f);
            this.b0 = true;
            a(true, null);
            hp1 hp1Var = this.c0;
            if (hp1Var != null) {
                cn.g3(hp1Var);
                this.c0 = null;
            }
            yz3 yz3Var = this.I;
            if (yz3Var != null) {
                PowerManager.WakeLock wakeLock = yz3Var.h;
                SensorManager sensorManager = yz3Var.a;
                if (!yz3Var.n) {
                    Sensor sensor = yz3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(yz3Var, sensor, 30000);
                    }
                    Sensor sensor2 = yz3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(yz3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = yz3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(yz3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(yz3Var, yz3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    yz3Var.n = true;
                }
            }
        }
    }
}
