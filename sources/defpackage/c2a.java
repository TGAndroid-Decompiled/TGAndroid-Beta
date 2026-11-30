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
public final class c2a extends Dialog {
    public TextView E;
    public final qt3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public trb M;
    public a77 N;
    public b2a O;
    public fc2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public o40 W;
    public boolean X;
    public hm1 Y;
    public ef2 Z;
    public final Activity a;
    public final x1a a0;
    public final i46 b;
    public float b0;
    public final a2a c;
    public boolean c0;
    public frb d;
    public id d0;
    public os5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public jjc x;
    public ni5 y;

    public c2a(Activity activity) {
        super(activity, 2131755352);
        this.e = os5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new x1a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        hl.T(getWindow());
        i46 i46Var = new i46((byte) 20, activity, this);
        this.b = i46Var;
        i46Var.setOnClickListener(new y1a(this, (byte) 0));
        a2a a2aVar = new a2a(this, activity);
        this.c = a2aVar;
        a2aVar.setClipToPadding(false);
        i46Var.addView(a2aVar, rwe.e(-1, -1, 119));
        z1a z1aVar = new z1a(this, (byte) 0);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(i46Var, z1aVar);
        if (qia.p0) {
            this.F = new qt3();
        }
    }

    public final void a(boolean z, x1a x1aVar) {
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
        this.e0.addListener(new qw(this, z, x1aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        v43 v43Var = v43.h;
        valueAnimator3.setInterpolator(v43Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new q79(this, (byte) 16));
        this.f0.addListener(new jg4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(v43Var);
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
            i46 i46Var = this.b;
            if (i46Var.getWidth() > 0) {
                fc2 fc2Var = this.P;
                if (fc2Var != null) {
                    int[] iArr = new int[2];
                    fc2Var.getLocationOnScreen(iArr);
                    int width = i46Var.getWidth();
                    os5 os5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - os5Var.a) - os5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = i46Var.getHeight();
                    os5 os5Var2 = this.e;
                    this.H = se4.y(((height - os5Var2.b) - os5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], i46Var.getHeight() * 0.7f, i46Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((i46Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = hl.S1(0.0f, i, 0.78f);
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
        b2a b2aVar;
        if (!this.c0) {
            id idVar = this.d0;
            if (idVar != null) {
                idVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            ni5 ni5Var = this.y;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            jjc jjcVar = this.x;
            if (jjcVar != null) {
                jjcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (b2aVar = this.O) != null && b2aVar.getSeekBarWaveform() != null) {
                p2a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                fc2 fc2Var = seekBarWaveform.n;
                if (fc2Var != null) {
                    fc2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new x1a(this, (byte) 3));
            i46 i46Var = this.b;
            i46Var.invalidate();
            ef2 ef2Var = this.Z;
            if (ef2Var != null) {
                fc2 fc2Var2 = this.P;
                if (fc2Var2 != null) {
                    fc2Var2.Bb = true;
                }
                hl.d3(ef2Var);
                this.Z = null;
                frb frbVar = new frb(this.a, null);
                this.d = frbVar;
                i46Var.addView(frbVar, rwe.e(-1, -1, 119));
                frb frbVar2 = this.d;
                b2a b2aVar2 = this.O;
                x1a x1aVar = new x1a(this, (byte) 1);
                drb drbVar = frbVar2.a;
                if (drbVar != null) {
                    drbVar.b(1.5f, b2aVar2, x1aVar);
                    Choreographer.getInstance().postFrameCallback(frbVar2.b);
                } else {
                    erb erbVar = new erb(b2aVar2, x1aVar);
                    erbVar.g = 1.5f;
                    frbVar2.c.add(erbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            qt3 qt3Var = this.F;
            if (qt3Var != null) {
                PowerManager.WakeLock wakeLock = qt3Var.h;
                SensorManager sensorManager = qt3Var.a;
                if (qt3Var.n) {
                    Sensor sensor = qt3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(qt3Var, sensor);
                    }
                    Sensor sensor2 = qt3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(qt3Var, sensor2);
                    }
                    Sensor sensor3 = qt3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(qt3Var, sensor3);
                    }
                    sensorManager.unregisterListener(qt3Var, qt3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    qt3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(hl.S1(this.G, 0.0f, this.s));
            this.O.setTranslationY(hl.S1(this.H, this.J, this.s));
            ni5 ni5Var = this.y;
            if (ni5Var != null) {
                ni5Var.setTranslationX(hl.S1(this.G, 0.0f, this.s));
                this.y.setTranslationY(hl.S1(this.H, this.J, this.s));
            }
        }
    }

    @Override
    public final void onBackPressed() {
        a77 a77Var;
        int i;
        int i2;
        id idVar = this.d0;
        if (idVar != null) {
            idVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (a77Var = this.N) != null && !a77Var.O3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743239;
            } else {
                i = 2131743161;
            }
            String M0 = xd6.M0(i, null);
            id idVar2 = alertDialog$Builder.a;
            idVar2.S = M0;
            if (this.T) {
                i2 = 2131743240;
            } else {
                i2 = 2131743162;
            }
            idVar2.U = xd6.M0(i2, null);
            alertDialog$Builder.j(xd6.M0(2131751728, null), new z1a(this, (byte) 1));
            alertDialog$Builder.g(xd6.M0(2131751555, null), new z1a(this, (byte) 2));
            this.d0 = idVar2;
            idVar2.show();
            TextView textView = (TextView) this.d0.c(-2);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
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
        i46 i46Var = this.b;
        setContentView(i46Var, layoutParams);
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
        hl.g2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        i46Var.setSystemUiVisibility(1284);
        hl.k3(i46Var, !xrb.I.o());
    }

    @Override
    public final void show() {
        if (hl.L1(getContext())) {
            super.show();
            fc2 fc2Var = this.P;
            if (fc2Var != null) {
                fc2Var.setVisibility(4);
            }
            hl.k2(new wu9(this, fc2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            hm1 hm1Var = this.Y;
            if (hm1Var != null) {
                hl.d3(hm1Var);
                this.Y = null;
            }
            qt3 qt3Var = this.F;
            if (qt3Var != null) {
                PowerManager.WakeLock wakeLock = qt3Var.h;
                SensorManager sensorManager = qt3Var.a;
                if (!qt3Var.n) {
                    Sensor sensor = qt3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(qt3Var, sensor, 30000);
                    }
                    Sensor sensor2 = qt3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(qt3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = qt3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(qt3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(qt3Var, qt3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    qt3Var.n = true;
                }
            }
        }
    }
}
