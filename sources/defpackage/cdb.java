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
public final class cdb implements View.OnClickListener {
    public final byte a;
    public final seb b;

    public cdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        r53 r53Var;
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        lm2 lm2Var;
        byte b = this.a;
        boolean z2 = false;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                seb sebVar2 = this.b;
                if (sebVar2.L1 != null && sebVar2.E2 == null && sebVar2.j1 != null) {
                    ValueAnimator valueAnimator = sebVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = sebVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(sebVar2.n.getWidth(), sebVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sebVar2.j1.setAlpha(0.0f);
                        heb hebVar = sebVar2.Y0;
                        if (hebVar != null) {
                            hebVar.h0 = true;
                        }
                        wdb wdbVar = sebVar2.w1;
                        if (wdbVar != null) {
                            wdbVar.y0 = true;
                        }
                        sebVar2.n.draw(canvas);
                        heb hebVar2 = sebVar2.Y0;
                        if (hebVar2 != null) {
                            hebVar2.h0 = false;
                        }
                        wdb wdbVar2 = sebVar2.w1;
                        if (wdbVar2 != null) {
                            wdbVar2.y0 = false;
                        }
                        sebVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sebVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ceb cebVar = new ceb(sebVar2, sebVar2.b, z3, canvas, (sebVar2.j1.getMeasuredWidth() / 2.0f) + f, (sebVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n, paint, createBitmap, paint2, f, f2);
                        sebVar2.E2 = cebVar;
                        cebVar.setOnTouchListener(new a12((byte) 27));
                        sebVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sebVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(sebVar2, (byte) 2));
                        sebVar2.G2.addListener(new udb(sebVar2, (byte) 2));
                        sebVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = sebVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = sebVar2.G2;
                        if (z3) {
                            r53Var = r53.i;
                        } else {
                            r53Var = r53.h;
                        }
                        valueAnimator3.setInterpolator(r53Var);
                        sebVar2.G2.start();
                        sebVar2.n.addView(sebVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new bdb(sebVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                sebVar.l0(-1, false, true);
                return;
            case 2:
                sebVar.l0(-1, false, true);
                return;
            case 3:
                if (!sebVar.T1) {
                    sebVar.L();
                    return;
                }
                return;
            case 4:
                zab zabVar = sebVar.L1;
                if (zabVar != null && !sebVar.T1) {
                    zabVar.Y = !zabVar.Y;
                    ArrayList arrayList = zabVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((zab) obj).Y = sebVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(sebVar.L1.y);
                    zab zabVar2 = sebVar.L1;
                    if (zabVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (sebVar.h0 == -1) {
                        ei5 ei5Var = sebVar.l1;
                        if (zabVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744082;
                            } else {
                                i2 = 2131744214;
                            }
                            M0 = nd6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744081;
                            } else {
                                i = 2131744213;
                            }
                            M0 = nd6.M0(i, null);
                        }
                        boolean z4 = sebVar.l1.W;
                        if (ei5Var.getMeasuredWidth() < 0) {
                            ei5Var.H = M0;
                        } else {
                            io ioVar = ei5Var.I;
                            if (!nd6.a0 && z4) {
                                z2 = true;
                            }
                            ioVar.t(M0, z2, true);
                        }
                        sebVar.l1.w();
                    }
                    sebVar.f0(sebVar.L1.Y, true);
                    sebVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = sebVar.Y0.j();
                sebVar.Y0.x(-9982, j2);
                ((xh8) sebVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (sebVar.C0 != null && !sebVar.T1) {
                    String B = sebVar.B();
                    String E = sebVar.E();
                    if (B != null && !B.equals(E)) {
                        xdb xdbVar = sebVar.C0;
                        if (xdbVar != null && xdbVar.getCameraSession() != null) {
                            if (sebVar.C0.isFrontface() && !sebVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = sebVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    sebVar.u2 = indexOf;
                                    ye7.f1().edit().putInt("frontflash", sebVar.u2).apply();
                                }
                            } else {
                                sebVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        sebVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                xdb xdbVar2 = sebVar.C0;
                if (xdbVar2 != null && sebVar.g0 == 0) {
                    xdbVar2.toggleDual();
                    sebVar.G0.setValue(sebVar.C0.isDual());
                    pwb pwbVar = sebVar.G0;
                    if (sebVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    pwbVar.setContentDescription(nd6.M0(i3, null));
                    sebVar.m1.f(true);
                    ye7.f1().edit().putInt("storydualhint", 2).apply();
                    if (sebVar.n1.W) {
                        ye7.f1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    sebVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (sebVar.g0 == 0 && !sebVar.b2) {
                    xdb xdbVar3 = sebVar.C0;
                    if (xdbVar3 != null && xdbVar3.isDual()) {
                        sebVar.C0.toggleDual();
                    }
                    if (!sebVar.J0.e && !sebVar.B0.i()) {
                        sebVar.B0.o(sebVar.A0);
                        sebVar.J0.setSelected(sebVar.A0);
                        sebVar.H0.a(new im2(sebVar.A0, false), true);
                        sebVar.H0.setSelected(true);
                        xdb xdbVar4 = sebVar.C0;
                        if (xdbVar4 != null) {
                            xdbVar4.recordHevc = !sebVar.B0.i();
                        }
                        jv4 jv4Var = sebVar.N0;
                        if (jv4Var != null) {
                            jv4Var.setMultipleOnClick(sebVar.B0.i());
                            sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                        }
                    }
                    sebVar.J0.a(!lm2Var.e, true);
                    sebVar.m0(true);
                    return;
                }
                return;
            case 9:
                sebVar.B0.o(null);
                sebVar.B0.b();
                sebVar.J0.setSelected((hm2) null);
                xdb xdbVar5 = sebVar.C0;
                if (xdbVar5 != null) {
                    xdbVar5.recordHevc = !sebVar.B0.i();
                }
                sebVar.J0.a(false, true);
                sebVar.m0(true);
                jv4 jv4Var2 = sebVar.N0;
                if (jv4Var2 != null) {
                    jv4Var2.setMultipleOnClick(sebVar.B0.i());
                    sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                sebVar.k0();
                return;
            case 11:
                xdb xdbVar6 = sebVar.C0;
                if (xdbVar6 != null && !sebVar.T1 && !sebVar.Q1 && xdbVar6.isInited() && sebVar.g0 == 0) {
                    sebVar.C0.switchCamera();
                    sebVar.P0.d(180.0f);
                    ye7.f1().edit().putBoolean("stories_camera", sebVar.C0.isFrontface()).apply();
                    boolean q0 = sebVar.q0();
                    vl4 vl4Var = sebVar.s;
                    if (q0) {
                        vl4Var.c(null);
                        return;
                    } else {
                        vl4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                sebVar.k0();
                return;
            case 13:
                zab zabVar3 = sebVar.L1;
                if (zabVar3 != null) {
                    zabVar3.f0 = true;
                    zabVar3.e0 = sebVar.N1;
                    sebVar.X();
                    zab zabVar4 = sebVar.L1;
                    if (zabVar4 != null && !zabVar4.b0) {
                        hm.d3(new bdb(sebVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (sebVar.t2) {
                    sebVar.a0(true);
                    return;
                }
                return;
        }
    }
}
