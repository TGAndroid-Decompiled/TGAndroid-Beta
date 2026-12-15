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
public final class d7a extends Dialog {
    public TextView E;
    public final aw3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public rxb M;
    public xa7 N;
    public c7a O;
    public yd2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public x50 W;
    public boolean X;
    public nn1 Y;
    public bh2 Z;
    public final Activity a;
    public final y6a a0;
    public final q86 b;
    public float b0;
    public final b7a c;
    public boolean c0;
    public exb d;
    public de d0;
    public sw5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public mpc x;
    public sm5 y;

    public d7a(Activity activity) {
        super(activity, 2131755352);
        this.e = sw5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new y6a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        bm.T(getWindow());
        q86 q86Var = new q86((byte) 20, activity, this);
        this.b = q86Var;
        q86Var.setOnClickListener(new z6a(this, (byte) 0));
        b7a b7aVar = new b7a(this, activity);
        this.c = b7aVar;
        b7aVar.setClipToPadding(false);
        q86Var.addView(b7aVar, x2f.e(-1, -1, 119));
        a7a a7aVar = new a7a(this, (byte) 0);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(q86Var, a7aVar);
        if (doa.o0) {
            this.F = new aw3();
        }
    }

    public final void a(boolean z, y6a y6aVar) {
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
        ofFloat.addUpdateListener(new k30((byte) 8, this, z));
        this.e0.addListener(new nx(this, z, y6aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        f73 f73Var = f73.h;
        valueAnimator3.setInterpolator(f73Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new b29(this, (byte) 27));
        this.f0.addListener(new dj4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(f73Var);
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
            q86 q86Var = this.b;
            if (q86Var.getWidth() > 0) {
                yd2 yd2Var = this.P;
                if (yd2Var != null) {
                    int[] iArr = new int[2];
                    yd2Var.getLocationOnScreen(iArr);
                    int width = q86Var.getWidth();
                    sw5 sw5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - sw5Var.a) - sw5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = q86Var.getHeight();
                    sw5 sw5Var2 = this.e;
                    this.H = go4.w(((height - sw5Var2.b) - sw5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], q86Var.getHeight() * 0.7f, q86Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((q86Var.getHeight() - this.P.getHeight()) / 2.0f);
                        this.J = i;
                        if (this.T) {
                            this.J = 0.0f;
                        } else {
                            this.J = bm.U1(0.0f, i, 0.78f);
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
        c7a c7aVar;
        if (!this.c0) {
            de deVar = this.d0;
            if (deVar != null) {
                deVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            sm5 sm5Var = this.y;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            mpc mpcVar = this.x;
            if (mpcVar != null) {
                mpcVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (c7aVar = this.O) != null && c7aVar.getSeekBarWaveform() != null) {
                s7a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                yd2 yd2Var = seekBarWaveform.n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new y6a(this, (byte) 3));
            q86 q86Var = this.b;
            q86Var.invalidate();
            bh2 bh2Var = this.Z;
            if (bh2Var != null) {
                yd2 yd2Var2 = this.P;
                if (yd2Var2 != null) {
                    yd2Var2.Gb = true;
                }
                bm.f3(bh2Var);
                this.Z = null;
                exb exbVar = new exb(this.a, null);
                this.d = exbVar;
                q86Var.addView(exbVar, x2f.e(-1, -1, 119));
                exb exbVar2 = this.d;
                c7a c7aVar2 = this.O;
                y6a y6aVar = new y6a(this, (byte) 1);
                cxb cxbVar = exbVar2.a;
                if (cxbVar != null) {
                    cxbVar.b(1.5f, c7aVar2, y6aVar);
                    Choreographer.getInstance().postFrameCallback(exbVar2.b);
                } else {
                    dxb dxbVar = new dxb(c7aVar2, y6aVar);
                    dxbVar.g = 1.5f;
                    exbVar2.c.add(dxbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            aw3 aw3Var = this.F;
            if (aw3Var != null) {
                PowerManager.WakeLock wakeLock = aw3Var.h;
                SensorManager sensorManager = aw3Var.a;
                if (aw3Var.n) {
                    Sensor sensor = aw3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(aw3Var, sensor);
                    }
                    Sensor sensor2 = aw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(aw3Var, sensor2);
                    }
                    Sensor sensor3 = aw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(aw3Var, sensor3);
                    }
                    sensorManager.unregisterListener(aw3Var, aw3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    aw3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(bm.U1(this.G, 0.0f, this.s));
            this.O.setTranslationY(bm.U1(this.H, this.J, this.s));
            sm5 sm5Var = this.y;
            if (sm5Var != null) {
                sm5Var.setTranslationX(bm.U1(this.G, 0.0f, this.s));
                this.y.setTranslationY(bm.U1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        xa7 xa7Var;
        int i;
        int i2;
        de deVar = this.d0;
        if (deVar != null) {
            deVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (xa7Var = this.N) != null && !xa7Var.Q3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743150;
            } else {
                i = 2131743072;
            }
            String M0 = fi6.M0(i, null);
            de deVar2 = alertDialog$Builder.a;
            deVar2.S = M0;
            if (this.T) {
                i2 = 2131743151;
            } else {
                i2 = 2131743073;
            }
            deVar2.U = fi6.M0(i2, null);
            alertDialog$Builder.j(fi6.M0(2131751730, null), new a7a(this, (byte) 1));
            alertDialog$Builder.g(fi6.M0(2131751557, null), new a7a(this, (byte) 2));
            this.d0 = deVar2;
            deVar2.show();
            TextView textView = (TextView) this.d0.d(-2);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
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
        q86 q86Var = this.b;
        setContentView(q86Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = o21.a;
        attributes.flags = i | (-2013060864);
        bm.i2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        q86Var.setSystemUiVisibility(1284);
        bm.m3(q86Var, !vxb.I.o());
    }

    @Override
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            yd2 yd2Var = this.P;
            if (yd2Var != null) {
                yd2Var.setVisibility(4);
            }
            bm.m2(new qo9(this, yd2Var, (byte) 5), 14.0f);
            this.X = true;
            a(true, null);
            nn1 nn1Var = this.Y;
            if (nn1Var != null) {
                bm.f3(nn1Var);
                this.Y = null;
            }
            aw3 aw3Var = this.F;
            if (aw3Var != null) {
                PowerManager.WakeLock wakeLock = aw3Var.h;
                SensorManager sensorManager = aw3Var.a;
                if (!aw3Var.n) {
                    Sensor sensor = aw3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(aw3Var, sensor, 30000);
                    }
                    Sensor sensor2 = aw3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(aw3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = aw3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(aw3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(aw3Var, aw3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    aw3Var.n = true;
                }
            }
        }
    }
}
