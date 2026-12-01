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
public final class bfb implements View.OnClickListener {
    public final byte a;
    public final rgb b;

    public bfb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        q53 q53Var;
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        hm2 hm2Var;
        byte b = this.a;
        boolean z2 = false;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgb rgbVar2 = this.b;
                if (rgbVar2.L1 != null && rgbVar2.E2 == null && rgbVar2.j1 != null) {
                    ValueAnimator valueAnimator = rgbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = rgbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(rgbVar2.n.getWidth(), rgbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rgbVar2.j1.setAlpha(0.0f);
                        ggb ggbVar = rgbVar2.Y0;
                        if (ggbVar != null) {
                            ggbVar.h0 = true;
                        }
                        vfb vfbVar = rgbVar2.w1;
                        if (vfbVar != null) {
                            vfbVar.y0 = true;
                        }
                        rgbVar2.n.draw(canvas);
                        ggb ggbVar2 = rgbVar2.Y0;
                        if (ggbVar2 != null) {
                            ggbVar2.h0 = false;
                        }
                        vfb vfbVar2 = rgbVar2.w1;
                        if (vfbVar2 != null) {
                            vfbVar2.y0 = false;
                        }
                        rgbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        rgbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        bgb bgbVar = new bgb(rgbVar2, rgbVar2.b, z3, canvas, (rgbVar2.j1.getMeasuredWidth() / 2.0f) + f, (rgbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n, paint, createBitmap, paint2, f, f2);
                        rgbVar2.E2 = bgbVar;
                        bgbVar.setOnTouchListener(new q02((byte) 27));
                        rgbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        rgbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(rgbVar2, (byte) 2));
                        rgbVar2.G2.addListener(new tfb(rgbVar2, (byte) 2));
                        rgbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = rgbVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = rgbVar2.G2;
                        if (z3) {
                            q53Var = q53.i;
                        } else {
                            q53Var = q53.h;
                        }
                        valueAnimator3.setInterpolator(q53Var);
                        rgbVar2.G2.start();
                        rgbVar2.n.addView(rgbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new afb(rgbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rgbVar.l0(-1, false, true);
                return;
            case 2:
                rgbVar.l0(-1, false, true);
                return;
            case 3:
                if (!rgbVar.T1) {
                    rgbVar.L();
                    return;
                }
                return;
            case 4:
                zcb zcbVar = rgbVar.L1;
                if (zcbVar != null && !rgbVar.T1) {
                    zcbVar.Y = !zcbVar.Y;
                    ArrayList arrayList = zcbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((zcb) obj).Y = rgbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(rgbVar.L1.y);
                    zcb zcbVar2 = rgbVar.L1;
                    if (zcbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (rgbVar.h0 == -1) {
                        kj5 kj5Var = rgbVar.l1;
                        if (zcbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744106;
                            } else {
                                i2 = 2131744238;
                            }
                            M0 = ue6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744105;
                            } else {
                                i = 2131744237;
                            }
                            M0 = ue6.M0(i, null);
                        }
                        boolean z4 = rgbVar.l1.W;
                        if (kj5Var.getMeasuredWidth() < 0) {
                            kj5Var.H = M0;
                        } else {
                            gn gnVar = kj5Var.I;
                            if (!ue6.a0 && z4) {
                                z2 = true;
                            }
                            gnVar.t(M0, z2, true);
                        }
                        rgbVar.l1.w();
                    }
                    rgbVar.f0(rgbVar.L1.Y, true);
                    rgbVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = rgbVar.Y0.j();
                rgbVar.Y0.x(-9982, j2);
                ((yj8) rgbVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (rgbVar.C0 != null && !rgbVar.T1) {
                    String B = rgbVar.B();
                    String E = rgbVar.E();
                    if (B != null && !B.equals(E)) {
                        wfb wfbVar = rgbVar.C0;
                        if (wfbVar != null && wfbVar.getCameraSession() != null) {
                            if (rgbVar.C0.isFrontface() && !rgbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = rgbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    rgbVar.u2 = indexOf;
                                    fg7.e1().edit().putInt("frontflash", rgbVar.u2).apply();
                                }
                            } else {
                                rgbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        rgbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                wfb wfbVar2 = rgbVar.C0;
                if (wfbVar2 != null && rgbVar.g0 == 0) {
                    wfbVar2.toggleDual();
                    rgbVar.G0.setValue(rgbVar.C0.isDual());
                    pyb pybVar = rgbVar.G0;
                    if (rgbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    pybVar.setContentDescription(ue6.M0(i3, null));
                    rgbVar.m1.f(true);
                    fg7.e1().edit().putInt("storydualhint", 2).apply();
                    if (rgbVar.n1.W) {
                        fg7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    rgbVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (rgbVar.g0 == 0 && !rgbVar.b2) {
                    wfb wfbVar3 = rgbVar.C0;
                    if (wfbVar3 != null && wfbVar3.isDual()) {
                        rgbVar.C0.toggleDual();
                    }
                    if (!rgbVar.J0.e && !rgbVar.B0.i()) {
                        rgbVar.B0.o(rgbVar.A0);
                        rgbVar.J0.setSelected(rgbVar.A0);
                        rgbVar.H0.a(new em2(rgbVar.A0, false), true);
                        rgbVar.H0.setSelected(true);
                        wfb wfbVar4 = rgbVar.C0;
                        if (wfbVar4 != null) {
                            wfbVar4.recordHevc = !rgbVar.B0.i();
                        }
                        fw4 fw4Var = rgbVar.N0;
                        if (fw4Var != null) {
                            fw4Var.setMultipleOnClick(rgbVar.B0.i());
                            rgbVar.N0.setMaxCount(Math.min(10, dm2.b() - rgbVar.B0.getFilledCount()));
                        }
                    }
                    rgbVar.J0.a(!hm2Var.e, true);
                    rgbVar.m0(true);
                    return;
                }
                return;
            case 9:
                rgbVar.B0.o(null);
                rgbVar.B0.b();
                rgbVar.J0.setSelected((dm2) null);
                wfb wfbVar5 = rgbVar.C0;
                if (wfbVar5 != null) {
                    wfbVar5.recordHevc = !rgbVar.B0.i();
                }
                rgbVar.J0.a(false, true);
                rgbVar.m0(true);
                fw4 fw4Var2 = rgbVar.N0;
                if (fw4Var2 != null) {
                    fw4Var2.setMultipleOnClick(rgbVar.B0.i());
                    rgbVar.N0.setMaxCount(Math.min(10, dm2.b() - rgbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                rgbVar.k0();
                return;
            case 11:
                wfb wfbVar6 = rgbVar.C0;
                if (wfbVar6 != null && !rgbVar.T1 && !rgbVar.Q1 && wfbVar6.isInited() && rgbVar.g0 == 0) {
                    rgbVar.C0.switchCamera();
                    rgbVar.P0.d(180.0f);
                    fg7.e1().edit().putBoolean("stories_camera", rgbVar.C0.isFrontface()).apply();
                    boolean q0 = rgbVar.q0();
                    pm4 pm4Var = rgbVar.s;
                    if (q0) {
                        pm4Var.c(null);
                        return;
                    } else {
                        pm4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                rgbVar.k0();
                return;
            case 13:
                zcb zcbVar3 = rgbVar.L1;
                if (zcbVar3 != null) {
                    zcbVar3.f0 = true;
                    zcbVar3.e0 = rgbVar.N1;
                    rgbVar.X();
                    zcb zcbVar4 = rgbVar.L1;
                    if (zcbVar4 != null && !zcbVar4.b0) {
                        gl.e3(new afb(rgbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (rgbVar.t2) {
                    rgbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
