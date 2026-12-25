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
public final class qfa extends Dialog {
    public TextView H;
    public final wz3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public z6c P;
    public qh7 Q;
    public pfa R;
    public dg2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public k4a X;
    public float Y;
    public float Z;
    public final Activity a;
    public i70 a0;
    public final ff6 b;
    public boolean b0;
    public final ofa c;
    public fp1 c0;
    public m6c d;
    public gj2 d0;
    public x26 e;
    public final kfa e0;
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
    public a1d x;
    public ss5 y;

    public qfa(Activity activity) {
        super(activity, 2131755352);
        this.e = x26.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.e0 = new kfa(this, (byte) 0);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        cn.T(getWindow());
        ff6 ff6Var = new ff6((byte) 20, activity, this);
        this.b = ff6Var;
        ff6Var.setOnClickListener(new lfa(this, (byte) 0));
        ofa ofaVar = new ofa(this, activity);
        this.c = ofaVar;
        ofaVar.setClipToPadding(false);
        ff6Var.addView(ofaVar, eff.e(-1, -1, 119));
        mfa mfaVar = new mfa(this, (byte) 0);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ff6Var, mfaVar);
        if (xwa.n0) {
            this.I = new wz3();
        }
    }

    public final void a(boolean z, kfa kfaVar) {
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
        this.i0.addListener(new qy(this, z, kfaVar, (byte) 12));
        if (!z && this.d0 == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.i0;
        k93 k93Var = k93.h;
        valueAnimator3.setInterpolator(k93Var);
        this.i0.setDuration(j);
        this.i0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new nfa(this, (byte) 0));
        this.j0.addListener(new wp4((byte) 28, this, z));
        this.j0.setDuration(((float) j) * 1.5f);
        this.j0.setInterpolator(k93Var);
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
            ff6 ff6Var = this.b;
            if (ff6Var.getWidth() > 0) {
                dg2 dg2Var = this.S;
                if (dg2Var != null) {
                    int[] iArr = new int[2];
                    dg2Var.getLocationOnScreen(iArr);
                    int width = ff6Var.getWidth();
                    x26 x26Var = this.e;
                    this.J = (iArr[0] - this.e.a) - ((((width - x26Var.a) - x26Var.c) - this.S.getWidth()) / 2.0f);
                    int height = ff6Var.getHeight();
                    x26 x26Var2 = this.e;
                    this.K = pl4.y(((height - x26Var2.b) - x26Var2.d) - this.S.getHeight(), this.O, 2.0f, iArr[1] - this.e.b);
                    if (!this.N) {
                        this.N = true;
                        float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], ff6Var.getHeight() * 0.7f, ff6Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((ff6Var.getHeight() - this.S.getHeight()) / 2.0f);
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
        pfa pfaVar;
        if (!this.g0) {
            ef efVar = this.h0;
            if (efVar != null) {
                efVar.dismiss();
                this.h0 = null;
            }
            this.g0 = true;
            ss5 ss5Var = this.y;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            a1d a1dVar = this.x;
            if (a1dVar != null) {
                a1dVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.W && (pfaVar = this.R) != null && pfaVar.getSeekBarWaveform() != null) {
                gga seekBarWaveform = this.R.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                dg2 dg2Var = seekBarWaveform.n;
                if (dg2Var != null) {
                    dg2Var.invalidate();
                }
            }
            this.L = false;
            d();
            a(false, new kfa(this, (byte) 3));
            ff6 ff6Var = this.b;
            ff6Var.invalidate();
            gj2 gj2Var = this.d0;
            if (gj2Var != null) {
                dg2 dg2Var2 = this.S;
                if (dg2Var2 != null) {
                    dg2Var2.Nb = true;
                }
                cn.g3(gj2Var);
                this.d0 = null;
                m6c m6cVar = new m6c(this.a, null);
                this.d = m6cVar;
                ff6Var.addView(m6cVar, eff.e(-1, -1, 119));
                m6c m6cVar2 = this.d;
                pfa pfaVar2 = this.R;
                kfa kfaVar = new kfa(this, (byte) 1);
                k6c k6cVar = m6cVar2.a;
                if (k6cVar != null) {
                    k6cVar.b(1.5f, pfaVar2, kfaVar);
                    Choreographer.getInstance().postFrameCallback(m6cVar2.b);
                } else {
                    l6c l6cVar = new l6c(pfaVar2, kfaVar);
                    l6cVar.g = 1.5f;
                    m6cVar2.c.add(l6cVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            wz3 wz3Var = this.I;
            if (wz3Var != null) {
                PowerManager.WakeLock wakeLock = wz3Var.h;
                SensorManager sensorManager = wz3Var.a;
                if (wz3Var.n) {
                    Sensor sensor = wz3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(wz3Var, sensor);
                    }
                    Sensor sensor2 = wz3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(wz3Var, sensor2);
                    }
                    Sensor sensor3 = wz3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(wz3Var, sensor3);
                    }
                    sensorManager.unregisterListener(wz3Var, wz3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    wz3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(cn.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(cn.V1(this.K, this.M, this.s));
            ss5 ss5Var = this.y;
            if (ss5Var != null) {
                ss5Var.setTranslationX(cn.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(cn.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        qh7 qh7Var;
        int i;
        int i2;
        ef efVar = this.h0;
        if (efVar != null) {
            efVar.dismiss();
            this.h0 = null;
        } else if (!this.g0 && (qh7Var = this.Q) != null && !qh7Var.a4()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
            if (this.W) {
                i = 2131743041;
            } else {
                i = 2131742963;
            }
            String M0 = uo6.M0(i, null);
            ef efVar2 = alertDialog$Builder.a;
            efVar2.V = M0;
            if (this.W) {
                i2 = 2131743042;
            } else {
                i2 = 2131742964;
            }
            efVar2.X = uo6.M0(i2, null);
            alertDialog$Builder.j(uo6.M0(2131751694, null), new mfa(this, (byte) 1));
            alertDialog$Builder.g(uo6.M0(2131751521, null), new mfa(this, (byte) 2));
            this.h0 = efVar2;
            efVar2.show();
            TextView textView = (TextView) this.h0.d(-2);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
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
        ff6 ff6Var = this.b;
        setContentView(ff6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = e41.a;
        attributes.flags = i | (-2013060864);
        cn.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        ff6Var.setSystemUiVisibility(1284);
        cn.n3(ff6Var, !d7c.I.o());
    }

    @Override
    public final void show() {
        if (cn.O1(getContext())) {
            super.show();
            dg2 dg2Var = this.S;
            if (dg2Var != null) {
                dg2Var.setVisibility(4);
            }
            cn.n2(new ut9(this, dg2Var, (byte) 7), 14.0f);
            this.b0 = true;
            a(true, null);
            fp1 fp1Var = this.c0;
            if (fp1Var != null) {
                cn.g3(fp1Var);
                this.c0 = null;
            }
            wz3 wz3Var = this.I;
            if (wz3Var != null) {
                PowerManager.WakeLock wakeLock = wz3Var.h;
                SensorManager sensorManager = wz3Var.a;
                if (!wz3Var.n) {
                    Sensor sensor = wz3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(wz3Var, sensor, 30000);
                    }
                    Sensor sensor2 = wz3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(wz3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = wz3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(wz3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(wz3Var, wz3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    wz3Var.n = true;
                }
            }
        }
    }
}
