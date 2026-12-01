package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lfb implements View.OnClickListener {
    public final byte a;
    public final ugb b;

    public lfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        hm2 hm2Var;
        long j;
        q53 q53Var;
        byte b = this.a;
        boolean z2 = false;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.l0(-1, false, true);
                return;
            case 1:
                ugbVar.l0(-1, false, true);
                return;
            case 2:
                if (!ugbVar.T1) {
                    ugbVar.L();
                    return;
                }
                return;
            case 3:
                cdb cdbVar = ugbVar.L1;
                if (cdbVar != null && !ugbVar.T1) {
                    cdbVar.Y = !cdbVar.Y;
                    ArrayList arrayList = cdbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((cdb) obj).Y = ugbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(ugbVar.L1.y);
                    cdb cdbVar2 = ugbVar.L1;
                    if (cdbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ugbVar.h0 == -1) {
                        lj5 lj5Var = ugbVar.l1;
                        if (cdbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744106;
                            } else {
                                i2 = 2131744238;
                            }
                            M0 = ve6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744105;
                            } else {
                                i = 2131744237;
                            }
                            M0 = ve6.M0(i, null);
                        }
                        boolean z3 = ugbVar.l1.W;
                        if (lj5Var.getMeasuredWidth() < 0) {
                            lj5Var.H = M0;
                        } else {
                            gn gnVar = lj5Var.I;
                            if (!ve6.a0 && z3) {
                                z2 = true;
                            }
                            gnVar.t(M0, z2, true);
                        }
                        ugbVar.l1.w();
                    }
                    ugbVar.f0(ugbVar.L1.Y, true);
                    ugbVar.Y0.b();
                    return;
                }
                return;
            case 4:
                boolean j2 = ugbVar.Y0.j();
                ugbVar.Y0.x(-9982, j2);
                ((ak8) ugbVar.k1.c).a(!j2, true);
                return;
            case 5:
                if (ugbVar.C0 != null && !ugbVar.T1) {
                    String B = ugbVar.B();
                    String E = ugbVar.E();
                    if (B != null && !B.equals(E)) {
                        zfb zfbVar = ugbVar.C0;
                        if (zfbVar != null && zfbVar.getCameraSession() != null) {
                            if (ugbVar.C0.isFrontface() && !ugbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = ugbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    ugbVar.u2 = indexOf;
                                    fg7.e1().edit().putInt("frontflash", ugbVar.u2).apply();
                                }
                            } else {
                                ugbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        ugbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                zfb zfbVar2 = ugbVar.C0;
                if (zfbVar2 != null && ugbVar.g0 == 0) {
                    zfbVar2.toggleDual();
                    ugbVar.G0.setValue(ugbVar.C0.isDual());
                    syb sybVar = ugbVar.G0;
                    if (ugbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    sybVar.setContentDescription(ve6.M0(i3, null));
                    ugbVar.m1.f(true);
                    fg7.e1().edit().putInt("storydualhint", 2).apply();
                    if (ugbVar.n1.W) {
                        fg7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    ugbVar.n1.f(true);
                    return;
                }
                return;
            case 7:
                if (ugbVar.g0 == 0 && !ugbVar.b2) {
                    zfb zfbVar3 = ugbVar.C0;
                    if (zfbVar3 != null && zfbVar3.isDual()) {
                        ugbVar.C0.toggleDual();
                    }
                    if (!ugbVar.J0.e && !ugbVar.B0.i()) {
                        ugbVar.B0.o(ugbVar.A0);
                        ugbVar.J0.setSelected(ugbVar.A0);
                        ugbVar.H0.a(new em2(ugbVar.A0, false), true);
                        ugbVar.H0.setSelected(true);
                        zfb zfbVar4 = ugbVar.C0;
                        if (zfbVar4 != null) {
                            zfbVar4.recordHevc = !ugbVar.B0.i();
                        }
                        gw4 gw4Var = ugbVar.N0;
                        if (gw4Var != null) {
                            gw4Var.setMultipleOnClick(ugbVar.B0.i());
                            ugbVar.N0.setMaxCount(Math.min(10, dm2.b() - ugbVar.B0.getFilledCount()));
                        }
                    }
                    ugbVar.J0.a(!hm2Var.e, true);
                    ugbVar.m0(true);
                    return;
                }
                return;
            case 8:
                ugbVar.B0.o(null);
                ugbVar.B0.b();
                ugbVar.J0.setSelected((dm2) null);
                zfb zfbVar5 = ugbVar.C0;
                if (zfbVar5 != null) {
                    zfbVar5.recordHevc = !ugbVar.B0.i();
                }
                ugbVar.J0.a(false, true);
                ugbVar.m0(true);
                gw4 gw4Var2 = ugbVar.N0;
                if (gw4Var2 != null) {
                    gw4Var2.setMultipleOnClick(ugbVar.B0.i());
                    ugbVar.N0.setMaxCount(Math.min(10, dm2.b() - ugbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 9:
                ugbVar.k0();
                return;
            case 10:
                zfb zfbVar6 = ugbVar.C0;
                if (zfbVar6 != null && !ugbVar.T1 && !ugbVar.Q1 && zfbVar6.isInited() && ugbVar.g0 == 0) {
                    ugbVar.C0.switchCamera();
                    ugbVar.P0.d(180.0f);
                    fg7.e1().edit().putBoolean("stories_camera", ugbVar.C0.isFrontface()).apply();
                    boolean q0 = ugbVar.q0();
                    qm4 qm4Var = ugbVar.s;
                    if (q0) {
                        qm4Var.c(null);
                        return;
                    } else {
                        qm4Var.d();
                        return;
                    }
                }
                return;
            case 11:
                ugbVar.k0();
                return;
            case 12:
                cdb cdbVar3 = ugbVar.L1;
                if (cdbVar3 != null) {
                    cdbVar3.f0 = true;
                    cdbVar3.e0 = ugbVar.N1;
                    ugbVar.X();
                    cdb cdbVar4 = ugbVar.L1;
                    if (cdbVar4 != null && !cdbVar4.b0) {
                        gl.e3(new dfb(ugbVar, (byte) 28), 400L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (ugbVar.t2) {
                    ugbVar.a0(true);
                    return;
                }
                return;
            default:
                ugb ugbVar2 = this.b;
                if (ugbVar2.L1 != null && ugbVar2.E2 == null && ugbVar2.j1 != null) {
                    ValueAnimator valueAnimator = ugbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = ugbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(ugbVar2.n.getWidth(), ugbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ugbVar2.j1.setAlpha(0.0f);
                        jgb jgbVar = ugbVar2.Y0;
                        if (jgbVar != null) {
                            jgbVar.h0 = true;
                        }
                        yfb yfbVar = ugbVar2.w1;
                        if (yfbVar != null) {
                            yfbVar.y0 = true;
                        }
                        ugbVar2.n.draw(canvas);
                        jgb jgbVar2 = ugbVar2.Y0;
                        if (jgbVar2 != null) {
                            jgbVar2.h0 = false;
                        }
                        yfb yfbVar2 = ugbVar2.w1;
                        if (yfbVar2 != null) {
                            yfbVar2.y0 = false;
                        }
                        ugbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ugbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        egb egbVar = new egb(ugbVar2, ugbVar2.b, z4, canvas, (ugbVar2.j1.getMeasuredWidth() / 2.0f) + f, (ugbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n, paint, createBitmap, paint2, f, f2);
                        ugbVar2.E2 = egbVar;
                        egbVar.setOnTouchListener(new q02((byte) 27));
                        ugbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ugbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(ugbVar2, (byte) 2));
                        ugbVar2.G2.addListener(new wfb(ugbVar2, (byte) 2));
                        ugbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = ugbVar2.G2;
                        if (z4) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = ugbVar2.G2;
                        if (z4) {
                            q53Var = q53.i;
                        } else {
                            q53Var = q53.h;
                        }
                        valueAnimator3.setInterpolator(q53Var);
                        ugbVar2.G2.start();
                        ugbVar2.n.addView(ugbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new dfb(ugbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
