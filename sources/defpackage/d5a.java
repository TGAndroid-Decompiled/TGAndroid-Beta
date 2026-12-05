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
public final class d5a extends Dialog {
    public TextView E;
    public final gv3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public hvb M;
    public e97 N;
    public c5a O;
    public ld2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public m50 W;
    public boolean X;
    public gn1 Y;
    public kg2 Z;
    public final Activity a;
    public final y4a a0;
    public final k66 b;
    public float b0;
    public final b5a c;
    public boolean c0;
    public tub d;
    public qd d0;
    public nu5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public bnc x;
    public ok5 y;

    public d5a(Activity activity) {
        super(activity, 2131755352);
        this.e = nu5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new y4a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        pl.T(getWindow());
        k66 k66Var = new k66((byte) 20, activity, this);
        this.b = k66Var;
        k66Var.setOnClickListener(new z4a(this, (byte) 0));
        b5a b5aVar = new b5a(this, activity);
        this.c = b5aVar;
        b5aVar.setClipToPadding(false);
        k66Var.addView(b5aVar, j0f.e(-1, -1, 119));
        a5a a5aVar = new a5a(this, (byte) 0);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(k66Var, a5aVar);
        if (tla.o0) {
            this.F = new gv3();
        }
    }

    public final void a(boolean z, y4a y4aVar) {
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
        this.e0.addListener(new dx(this, z, y4aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new e49(this, (byte) 24));
        this.f0.addListener(new ki4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(j63Var);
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
            k66 k66Var = this.b;
            if (k66Var.getWidth() > 0) {
                ld2 ld2Var = this.P;
                if (ld2Var != null) {
                    int[] iArr = new int[2];
                    ld2Var.getLocationOnScreen(iArr);
                    int width = k66Var.getWidth();
                    nu5 nu5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - nu5Var.a) - nu5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = k66Var.getHeight();
                    nu5 nu5Var2 = this.e;
                    this.H = tg4.y(((height - nu5Var2.b) - nu5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], k66Var.getHeight() * 0.7f, k66Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((k66Var.getHeight() - this.P.getHeight()) / 2.0f);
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
        c5a c5aVar;
        if (!this.c0) {
            qd qdVar = this.d0;
            if (qdVar != null) {
                qdVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            ok5 ok5Var = this.y;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            bnc bncVar = this.x;
            if (bncVar != null) {
                bncVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (c5aVar = this.O) != null && c5aVar.getSeekBarWaveform() != null) {
                q5a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                ld2 ld2Var = seekBarWaveform.n;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new y4a(this, (byte) 3));
            k66 k66Var = this.b;
            k66Var.invalidate();
            kg2 kg2Var = this.Z;
            if (kg2Var != null) {
                ld2 ld2Var2 = this.P;
                if (ld2Var2 != null) {
                    ld2Var2.Eb = true;
                }
                pl.e3(kg2Var);
                this.Z = null;
                tub tubVar = new tub(this.a, null);
                this.d = tubVar;
                k66Var.addView(tubVar, j0f.e(-1, -1, 119));
                tub tubVar2 = this.d;
                c5a c5aVar2 = this.O;
                y4a y4aVar = new y4a(this, (byte) 1);
                rub rubVar = tubVar2.a;
                if (rubVar != null) {
                    rubVar.b(1.5f, c5aVar2, y4aVar);
                    Choreographer.getInstance().postFrameCallback(tubVar2.b);
                } else {
                    sub subVar = new sub(c5aVar2, y4aVar);
                    subVar.g = 1.5f;
                    tubVar2.c.add(subVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            gv3 gv3Var = this.F;
            if (gv3Var != null) {
                PowerManager.WakeLock wakeLock = gv3Var.h;
                SensorManager sensorManager = gv3Var.a;
                if (gv3Var.n) {
                    Sensor sensor = gv3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(gv3Var, sensor);
                    }
                    Sensor sensor2 = gv3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(gv3Var, sensor2);
                    }
                    Sensor sensor3 = gv3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(gv3Var, sensor3);
                    }
                    sensorManager.unregisterListener(gv3Var, gv3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    gv3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(pl.T1(this.G, 0.0f, this.s));
            this.O.setTranslationY(pl.T1(this.H, this.J, this.s));
            ok5 ok5Var = this.y;
            if (ok5Var != null) {
                ok5Var.setTranslationX(pl.T1(this.G, 0.0f, this.s));
                this.y.setTranslationY(pl.T1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        e97 e97Var;
        int i;
        int i2;
        qd qdVar = this.d0;
        if (qdVar != null) {
            qdVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (e97Var = this.N) != null && !e97Var.P3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743188;
            } else {
                i = 2131743110;
            }
            String M0 = ag6.M0(i, null);
            qd qdVar2 = alertDialog$Builder.a;
            qdVar2.S = M0;
            if (this.T) {
                i2 = 2131743189;
            } else {
                i2 = 2131743111;
            }
            qdVar2.U = ag6.M0(i2, null);
            alertDialog$Builder.j(ag6.M0(2131751728, null), new a5a(this, (byte) 1));
            alertDialog$Builder.g(ag6.M0(2131751555, null), new a5a(this, (byte) 2));
            this.d0 = qdVar2;
            qdVar2.show();
            TextView textView = (TextView) this.d0.c(-2);
            if (textView != null) {
                jwb.X(textView, lvb.q7, null);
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
        k66 k66Var = this.b;
        setContentView(k66Var, layoutParams);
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
        k66Var.setSystemUiVisibility(1284);
        pl.l3(k66Var, !lvb.I.o());
    }

    @Override
    public final void show() {
        if (pl.M1(getContext())) {
            super.show();
            ld2 ld2Var = this.P;
            if (ld2Var != null) {
                ld2Var.setVisibility(4);
            }
            pl.l2(new xx9(this, ld2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            gn1 gn1Var = this.Y;
            if (gn1Var != null) {
                pl.e3(gn1Var);
                this.Y = null;
            }
            gv3 gv3Var = this.F;
            if (gv3Var != null) {
                PowerManager.WakeLock wakeLock = gv3Var.h;
                SensorManager sensorManager = gv3Var.a;
                if (!gv3Var.n) {
                    Sensor sensor = gv3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(gv3Var, sensor, 30000);
                    }
                    Sensor sensor2 = gv3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(gv3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = gv3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(gv3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(gv3Var, gv3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    gv3Var.n = true;
                }
            }
        }
    }
}
