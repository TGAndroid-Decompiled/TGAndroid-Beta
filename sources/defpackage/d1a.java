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
public final class d1a extends Dialog {
    public TextView E;
    public final lu3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public wqb M;
    public s67 N;
    public c1a O;
    public bd2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public o50 W;
    public boolean X;
    public fn1 Y;
    public ag2 Z;
    public final Activity a;
    public final y0a a0;
    public final a46 b;
    public float b0;
    public final b1a c;
    public boolean c0;
    public iqb d;
    public ie d0;
    public gs5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public mic x;
    public ei5 y;

    public d1a(Activity activity) {
        super(activity, 2131755352);
        this.e = gs5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new y0a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        hm.S(getWindow());
        a46 a46Var = new a46((byte) 20, activity, this);
        this.b = a46Var;
        a46Var.setOnClickListener(new z0a(this, (byte) 0));
        b1a b1aVar = new b1a(this, activity);
        this.c = b1aVar;
        b1aVar.setClipToPadding(false);
        a46Var.addView(b1aVar, dve.e(-1, -1, 119));
        a1a a1aVar = new a1a(this, (byte) 0);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(a46Var, a1aVar);
        if (rha.p0) {
            this.F = new lu3();
        }
    }

    public final void a(boolean z, y0a y0aVar) {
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
        ofFloat.addUpdateListener(new d30((byte) 8, this, z));
        this.e0.addListener(new qx(this, z, y0aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        r53 r53Var = r53.h;
        valueAnimator3.setInterpolator(r53Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new o69(this, (byte) 18));
        this.f0.addListener(new kg4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(r53Var);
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
            a46 a46Var = this.b;
            if (a46Var.getWidth() > 0) {
                bd2 bd2Var = this.P;
                if (bd2Var != null) {
                    int[] iArr = new int[2];
                    bd2Var.getLocationOnScreen(iArr);
                    int width = a46Var.getWidth();
                    gs5 gs5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - gs5Var.a) - gs5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = a46Var.getHeight();
                    gs5 gs5Var2 = this.e;
                    this.H = te4.x(((height - gs5Var2.b) - gs5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], a46Var.getHeight() * 0.7f, a46Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((a46Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = hm.R1(0.0f, i, 0.78f);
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
        c1a c1aVar;
        if (!this.c0) {
            ie ieVar = this.d0;
            if (ieVar != null) {
                ieVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            ei5 ei5Var = this.y;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            mic micVar = this.x;
            if (micVar != null) {
                micVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (c1aVar = this.O) != null && c1aVar.getSeekBarWaveform() != null) {
                q1a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                bd2 bd2Var = seekBarWaveform.n;
                if (bd2Var != null) {
                    bd2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new y0a(this, (byte) 3));
            a46 a46Var = this.b;
            a46Var.invalidate();
            ag2 ag2Var = this.Z;
            if (ag2Var != null) {
                bd2 bd2Var2 = this.P;
                if (bd2Var2 != null) {
                    bd2Var2.Bb = true;
                }
                hm.c3(ag2Var);
                this.Z = null;
                iqb iqbVar = new iqb(this.a, null);
                this.d = iqbVar;
                a46Var.addView(iqbVar, dve.e(-1, -1, 119));
                iqb iqbVar2 = this.d;
                c1a c1aVar2 = this.O;
                y0a y0aVar = new y0a(this, (byte) 1);
                gqb gqbVar = iqbVar2.a;
                if (gqbVar != null) {
                    gqbVar.b(1.5f, c1aVar2, y0aVar);
                    Choreographer.getInstance().postFrameCallback(iqbVar2.b);
                } else {
                    hqb hqbVar = new hqb(c1aVar2, y0aVar);
                    hqbVar.g = 1.5f;
                    iqbVar2.c.add(hqbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            lu3 lu3Var = this.F;
            if (lu3Var != null) {
                PowerManager.WakeLock wakeLock = lu3Var.h;
                SensorManager sensorManager = lu3Var.a;
                if (lu3Var.n) {
                    Sensor sensor = lu3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(lu3Var, sensor);
                    }
                    Sensor sensor2 = lu3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(lu3Var, sensor2);
                    }
                    Sensor sensor3 = lu3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(lu3Var, sensor3);
                    }
                    sensorManager.unregisterListener(lu3Var, lu3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    lu3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(hm.R1(this.G, 0.0f, this.s));
            this.O.setTranslationY(hm.R1(this.H, this.J, this.s));
            ei5 ei5Var = this.y;
            if (ei5Var != null) {
                ei5Var.setTranslationX(hm.R1(this.G, 0.0f, this.s));
                this.y.setTranslationY(hm.R1(this.H, this.J, this.s));
            }
        }
    }

    @Override
    public final void onBackPressed() {
        s67 s67Var;
        int i;
        int i2;
        ie ieVar = this.d0;
        if (ieVar != null) {
            ieVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (s67Var = this.N) != null && !s67Var.O3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743215;
            } else {
                i = 2131743137;
            }
            String M0 = nd6.M0(i, null);
            ie ieVar2 = alertDialog$Builder.a;
            ieVar2.S = M0;
            if (this.T) {
                i2 = 2131743216;
            } else {
                i2 = 2131743138;
            }
            ieVar2.U = nd6.M0(i2, null);
            alertDialog$Builder.j(nd6.M0(2131751704, null), new a1a(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131751531, null), new a1a(this, (byte) 2));
            this.d0 = ieVar2;
            ieVar2.show();
            TextView textView = (TextView) this.d0.c(-2);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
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
        a46 a46Var = this.b;
        setContentView(a46Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = f21.a;
        attributes.flags = i | (-2013060864);
        hm.f2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        a46Var.setSystemUiVisibility(1284);
        hm.j3(a46Var, !brb.I.o());
    }

    @Override
    public final void show() {
        if (hm.K1(getContext())) {
            super.show();
            bd2 bd2Var = this.P;
            if (bd2Var != null) {
                bd2Var.setVisibility(4);
            }
            hm.j2(new xt9(this, bd2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            fn1 fn1Var = this.Y;
            if (fn1Var != null) {
                hm.c3(fn1Var);
                this.Y = null;
            }
            lu3 lu3Var = this.F;
            if (lu3Var != null) {
                PowerManager.WakeLock wakeLock = lu3Var.h;
                SensorManager sensorManager = lu3Var.a;
                if (!lu3Var.n) {
                    Sensor sensor = lu3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(lu3Var, sensor, 30000);
                    }
                    Sensor sensor2 = lu3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(lu3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = lu3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(lu3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(lu3Var, lu3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    lu3Var.n = true;
                }
            }
        }
    }
}
