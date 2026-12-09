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
public final class qib implements View.OnClickListener {
    public final byte a;
    public final gkb b;

    public qib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        t63 t63Var;
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        en2 en2Var;
        byte b = this.a;
        boolean z2 = false;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkb gkbVar2 = this.b;
                if (gkbVar2.L1 != null && gkbVar2.E2 == null && gkbVar2.j1 != null) {
                    ValueAnimator valueAnimator = gkbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = gkbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(gkbVar2.n.getWidth(), gkbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        gkbVar2.j1.setAlpha(0.0f);
                        vjb vjbVar = gkbVar2.Y0;
                        if (vjbVar != null) {
                            vjbVar.h0 = true;
                        }
                        kjb kjbVar = gkbVar2.w1;
                        if (kjbVar != null) {
                            kjbVar.i0 = true;
                        }
                        gkbVar2.n.draw(canvas);
                        vjb vjbVar2 = gkbVar2.Y0;
                        if (vjbVar2 != null) {
                            vjbVar2.h0 = false;
                        }
                        kjb kjbVar2 = gkbVar2.w1;
                        if (kjbVar2 != null) {
                            kjbVar2.i0 = false;
                        }
                        gkbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        gkbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        qjb qjbVar = new qjb(gkbVar2, gkbVar2.b, z3, canvas, (gkbVar2.j1.getMeasuredWidth() / 2.0f) + f, (gkbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n, paint, createBitmap, paint2, f, f2);
                        gkbVar2.E2 = qjbVar;
                        qjbVar.setOnTouchListener(new m12((byte) 27));
                        gkbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        gkbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new si1(gkbVar2, (byte) 2));
                        gkbVar2.G2.addListener(new ijb(gkbVar2, (byte) 2));
                        gkbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = gkbVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = gkbVar2.G2;
                        if (z3) {
                            t63Var = t63.i;
                        } else {
                            t63Var = t63.h;
                        }
                        valueAnimator3.setInterpolator(t63Var);
                        gkbVar2.G2.start();
                        gkbVar2.n.addView(gkbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new pib(gkbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gkbVar.l0(-1, false, true);
                return;
            case 2:
                gkbVar.l0(-1, false, true);
                return;
            case 3:
                if (!gkbVar.T1) {
                    gkbVar.L();
                    return;
                }
                return;
            case 4:
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null && !gkbVar.T1) {
                    pgbVar.Y = !pgbVar.Y;
                    ArrayList arrayList = pgbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((pgb) obj).Y = gkbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(gkbVar.L1.y);
                    pgb pgbVar2 = gkbVar.L1;
                    if (pgbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (gkbVar.h0 == -1) {
                        yl5 yl5Var = gkbVar.l1;
                        if (pgbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744047;
                            } else {
                                i2 = 2131744179;
                            }
                            M0 = kh6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744046;
                            } else {
                                i = 2131744178;
                            }
                            M0 = kh6.M0(i, null);
                        }
                        boolean z4 = gkbVar.l1.W;
                        if (yl5Var.getMeasuredWidth() < 0) {
                            yl5Var.H = M0;
                        } else {
                            ho hoVar = yl5Var.I;
                            if (!kh6.a0 && z4) {
                                z2 = true;
                            }
                            hoVar.t(M0, z2, true);
                        }
                        gkbVar.l1.w();
                    }
                    gkbVar.f0(gkbVar.L1.Y, true);
                    gkbVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = gkbVar.Y0.j();
                gkbVar.Y0.x(-9982, j2);
                ((nn8) gkbVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (gkbVar.C0 != null && !gkbVar.T1) {
                    String B = gkbVar.B();
                    String E = gkbVar.E();
                    if (B != null && !B.equals(E)) {
                        ljb ljbVar = gkbVar.C0;
                        if (ljbVar != null && ljbVar.getCameraSession() != null) {
                            if (gkbVar.C0.isFrontface() && !gkbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = gkbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    gkbVar.u2 = indexOf;
                                    xi7.e1().edit().putInt("frontflash", gkbVar.u2).apply();
                                }
                            } else {
                                gkbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        gkbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ljb ljbVar2 = gkbVar.C0;
                if (ljbVar2 != null && gkbVar.g0 == 0) {
                    ljbVar2.toggleDual();
                    gkbVar.G0.setValue(gkbVar.C0.isDual());
                    d2c d2cVar = gkbVar.G0;
                    if (gkbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    d2cVar.setContentDescription(kh6.M0(i3, null));
                    gkbVar.m1.f(true);
                    xi7.e1().edit().putInt("storydualhint", 2).apply();
                    if (gkbVar.n1.W) {
                        xi7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    gkbVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (gkbVar.g0 == 0 && !gkbVar.b2) {
                    ljb ljbVar3 = gkbVar.C0;
                    if (ljbVar3 != null && ljbVar3.isDual()) {
                        gkbVar.C0.toggleDual();
                    }
                    if (!gkbVar.J0.e && !gkbVar.B0.i()) {
                        gkbVar.B0.o(gkbVar.A0);
                        gkbVar.J0.setSelected(gkbVar.A0);
                        gkbVar.H0.a(new bn2(gkbVar.A0, false), true);
                        gkbVar.H0.setSelected(true);
                        ljb ljbVar4 = gkbVar.C0;
                        if (ljbVar4 != null) {
                            ljbVar4.recordHevc = !gkbVar.B0.i();
                        }
                        tx4 tx4Var = gkbVar.N0;
                        if (tx4Var != null) {
                            tx4Var.setMultipleOnClick(gkbVar.B0.i());
                            gkbVar.N0.setMaxCount(Math.min(10, an2.b() - gkbVar.B0.getFilledCount()));
                        }
                    }
                    gkbVar.J0.a(!en2Var.e, true);
                    gkbVar.m0(true);
                    return;
                }
                return;
            case 9:
                gkbVar.B0.o(null);
                gkbVar.B0.b();
                gkbVar.J0.setSelected((an2) null);
                ljb ljbVar5 = gkbVar.C0;
                if (ljbVar5 != null) {
                    ljbVar5.recordHevc = !gkbVar.B0.i();
                }
                gkbVar.J0.a(false, true);
                gkbVar.m0(true);
                tx4 tx4Var2 = gkbVar.N0;
                if (tx4Var2 != null) {
                    tx4Var2.setMultipleOnClick(gkbVar.B0.i());
                    gkbVar.N0.setMaxCount(Math.min(10, an2.b() - gkbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                gkbVar.k0();
                return;
            case 11:
                ljb ljbVar6 = gkbVar.C0;
                if (ljbVar6 != null && !gkbVar.T1 && !gkbVar.Q1 && ljbVar6.isInited() && gkbVar.g0 == 0) {
                    gkbVar.C0.switchCamera();
                    gkbVar.P0.d(180.0f);
                    xi7.e1().edit().putBoolean("stories_camera", gkbVar.C0.isFrontface()).apply();
                    boolean q0 = gkbVar.q0();
                    zn4 zn4Var = gkbVar.s;
                    if (q0) {
                        zn4Var.c(null);
                        return;
                    } else {
                        zn4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                gkbVar.k0();
                return;
            case 13:
                pgb pgbVar3 = gkbVar.L1;
                if (pgbVar3 != null) {
                    pgbVar3.f0 = true;
                    pgbVar3.e0 = gkbVar.N1;
                    gkbVar.X();
                    pgb pgbVar4 = gkbVar.L1;
                    if (pgbVar4 != null && !pgbVar4.b0) {
                        bm.g3(new pib(gkbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (gkbVar.t2) {
                    gkbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
