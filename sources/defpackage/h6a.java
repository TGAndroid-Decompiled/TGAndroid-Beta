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
public final class h6a extends Dialog {
    public TextView E;
    public final ov3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public iwb M;
    public pa7 N;
    public g6a O;
    public vd2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public w50 W;
    public boolean X;
    public rn1 Y;
    public tg2 Z;
    public final Activity a;
    public final c6a a0;
    public final i46 b;
    public float b0;
    public final f6a c;
    public boolean c0;
    public vvb d;
    public de d0;
    public yv5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public doc x;
    public yl5 y;

    public h6a(Activity activity) {
        super(activity, 2131755352);
        this.e = yv5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        this.a0 = new c6a(this, (byte) 0);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        bm.T(getWindow());
        i46 i46Var = new i46((byte) 21, activity, this);
        this.b = i46Var;
        i46Var.setOnClickListener(new d6a(this, (byte) 0));
        f6a f6aVar = new f6a(this, activity);
        this.c = f6aVar;
        f6aVar.setClipToPadding(false);
        i46Var.addView(f6aVar, k1f.e(-1, -1, 119));
        e6a e6aVar = new e6a(this, (byte) 0);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(i46Var, e6aVar);
        if (bna.o0) {
            this.F = new ov3();
        }
    }

    public final void a(boolean z, c6a c6aVar) {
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
        ofFloat.addUpdateListener(new l30((byte) 8, this, z));
        this.e0.addListener(new nx(this, z, c6aVar, (byte) 12));
        if (!z && this.Z == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.e0;
        t63 t63Var = t63.h;
        valueAnimator3.setInterpolator(t63Var);
        this.e0.setDuration(j);
        this.e0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new f09(this, (byte) 28));
        this.f0.addListener(new si4((byte) 29, this, z));
        this.f0.setDuration(((float) j) * 1.5f);
        this.f0.setInterpolator(t63Var);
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
                vd2 vd2Var = this.P;
                if (vd2Var != null) {
                    int[] iArr = new int[2];
                    vd2Var.getLocationOnScreen(iArr);
                    int width = i46Var.getWidth();
                    yv5 yv5Var = this.e;
                    this.G = (iArr[0] - this.e.a) - ((((width - yv5Var.a) - yv5Var.c) - this.P.getWidth()) / 2.0f);
                    int height = i46Var.getHeight();
                    yv5 yv5Var2 = this.e;
                    this.H = bh4.x(((height - yv5Var2.b) - yv5Var2.d) - this.P.getHeight(), this.L, 2.0f, iArr[1] - this.e.b);
                    if (!this.K) {
                        this.K = true;
                        float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], i46Var.getHeight() * 0.7f, i46Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((i46Var.getHeight() - this.P.getHeight()) / 2.0f);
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
        g6a g6aVar;
        if (!this.c0) {
            de deVar = this.d0;
            if (deVar != null) {
                deVar.dismiss();
                this.d0 = null;
            }
            this.c0 = true;
            yl5 yl5Var = this.y;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            doc docVar = this.x;
            if (docVar != null) {
                docVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.T && (g6aVar = this.O) != null && g6aVar.getSeekBarWaveform() != null) {
                u6a seekBarWaveform = this.O.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                vd2 vd2Var = seekBarWaveform.n;
                if (vd2Var != null) {
                    vd2Var.invalidate();
                }
            }
            this.I = false;
            d();
            a(false, new c6a(this, (byte) 3));
            i46 i46Var = this.b;
            i46Var.invalidate();
            tg2 tg2Var = this.Z;
            if (tg2Var != null) {
                vd2 vd2Var2 = this.P;
                if (vd2Var2 != null) {
                    vd2Var2.Db = true;
                }
                bm.f3(tg2Var);
                this.Z = null;
                vvb vvbVar = new vvb(this.a, null);
                this.d = vvbVar;
                i46Var.addView(vvbVar, k1f.e(-1, -1, 119));
                vvb vvbVar2 = this.d;
                g6a g6aVar2 = this.O;
                c6a c6aVar = new c6a(this, (byte) 1);
                tvb tvbVar = vvbVar2.a;
                if (tvbVar != null) {
                    tvbVar.b(1.5f, g6aVar2, c6aVar);
                    Choreographer.getInstance().postFrameCallback(vvbVar2.b);
                } else {
                    uvb uvbVar = new uvb(g6aVar2, c6aVar);
                    uvbVar.g = 1.5f;
                    vvbVar2.c.add(uvbVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            ov3 ov3Var = this.F;
            if (ov3Var != null) {
                PowerManager.WakeLock wakeLock = ov3Var.h;
                SensorManager sensorManager = ov3Var.a;
                if (ov3Var.n) {
                    Sensor sensor = ov3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(ov3Var, sensor);
                    }
                    Sensor sensor2 = ov3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(ov3Var, sensor2);
                    }
                    Sensor sensor3 = ov3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(ov3Var, sensor3);
                    }
                    sensorManager.unregisterListener(ov3Var, ov3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    ov3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(bm.U1(this.G, 0.0f, this.s));
            this.O.setTranslationY(bm.U1(this.H, this.J, this.s));
            yl5 yl5Var = this.y;
            if (yl5Var != null) {
                yl5Var.setTranslationX(bm.U1(this.G, 0.0f, this.s));
                this.y.setTranslationY(bm.U1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        pa7 pa7Var;
        int i;
        int i2;
        de deVar = this.d0;
        if (deVar != null) {
            deVar.dismiss();
            this.d0 = null;
        } else if (!this.c0 && (pa7Var = this.N) != null && !pa7Var.P3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
            if (this.T) {
                i = 2131743180;
            } else {
                i = 2131743102;
            }
            String M0 = kh6.M0(i, null);
            de deVar2 = alertDialog$Builder.a;
            deVar2.S = M0;
            if (this.T) {
                i2 = 2131743181;
            } else {
                i2 = 2131743103;
            }
            deVar2.U = kh6.M0(i2, null);
            alertDialog$Builder.j(kh6.M0(2131751729, null), new e6a(this, (byte) 1));
            alertDialog$Builder.g(kh6.M0(2131751556, null), new e6a(this, (byte) 2));
            this.d0 = deVar2;
            deVar2.show();
            TextView textView = (TextView) this.d0.d(-2);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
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
        boolean z = o21.a;
        attributes.flags = i | (-2013060864);
        bm.i2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        i46Var.setSystemUiVisibility(1284);
        bm.m3(i46Var, !nwb.I.o());
    }

    @Override
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            vd2 vd2Var = this.P;
            if (vd2Var != null) {
                vd2Var.setVisibility(4);
            }
            bm.m2(new jp9(this, vd2Var, (byte) 3), 14.0f);
            this.X = true;
            a(true, null);
            rn1 rn1Var = this.Y;
            if (rn1Var != null) {
                bm.f3(rn1Var);
                this.Y = null;
            }
            ov3 ov3Var = this.F;
            if (ov3Var != null) {
                PowerManager.WakeLock wakeLock = ov3Var.h;
                SensorManager sensorManager = ov3Var.a;
                if (!ov3Var.n) {
                    Sensor sensor = ov3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(ov3Var, sensor, 30000);
                    }
                    Sensor sensor2 = ov3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(ov3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = ov3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(ov3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(ov3Var, ov3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    ov3Var.n = true;
                }
            }
        }
    }
}
