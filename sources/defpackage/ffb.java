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
public final class ffb implements View.OnClickListener {
    public final byte a;
    public final vgb b;

    public ffb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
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
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgb vgbVar2 = this.b;
                if (vgbVar2.L1 != null && vgbVar2.E2 == null && vgbVar2.j1 != null) {
                    ValueAnimator valueAnimator = vgbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = vgbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(vgbVar2.n.getWidth(), vgbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        vgbVar2.j1.setAlpha(0.0f);
                        kgb kgbVar = vgbVar2.Y0;
                        if (kgbVar != null) {
                            kgbVar.h0 = true;
                        }
                        zfb zfbVar = vgbVar2.w1;
                        if (zfbVar != null) {
                            zfbVar.y0 = true;
                        }
                        vgbVar2.n.draw(canvas);
                        kgb kgbVar2 = vgbVar2.Y0;
                        if (kgbVar2 != null) {
                            kgbVar2.h0 = false;
                        }
                        zfb zfbVar2 = vgbVar2.w1;
                        if (zfbVar2 != null) {
                            zfbVar2.y0 = false;
                        }
                        vgbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        vgbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        fgb fgbVar = new fgb(vgbVar2, vgbVar2.b, z3, canvas, (vgbVar2.j1.getMeasuredWidth() / 2.0f) + f, (vgbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n, paint, createBitmap, paint2, f, f2);
                        vgbVar2.E2 = fgbVar;
                        fgbVar.setOnTouchListener(new q02((byte) 27));
                        vgbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        vgbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(vgbVar2, (byte) 2));
                        vgbVar2.G2.addListener(new xfb(vgbVar2, (byte) 2));
                        vgbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = vgbVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = vgbVar2.G2;
                        if (z3) {
                            q53Var = q53.i;
                        } else {
                            q53Var = q53.h;
                        }
                        valueAnimator3.setInterpolator(q53Var);
                        vgbVar2.G2.start();
                        vgbVar2.n.addView(vgbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new efb(vgbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vgbVar.l0(-1, false, true);
                return;
            case 2:
                vgbVar.l0(-1, false, true);
                return;
            case 3:
                if (!vgbVar.T1) {
                    vgbVar.L();
                    return;
                }
                return;
            case 4:
                ddb ddbVar = vgbVar.L1;
                if (ddbVar != null && !vgbVar.T1) {
                    ddbVar.Y = !ddbVar.Y;
                    ArrayList arrayList = ddbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((ddb) obj).Y = vgbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(vgbVar.L1.y);
                    ddb ddbVar2 = vgbVar.L1;
                    if (ddbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (vgbVar.h0 == -1) {
                        kj5 kj5Var = vgbVar.l1;
                        if (ddbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744104;
                            } else {
                                i2 = 2131744236;
                            }
                            M0 = ue6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744103;
                            } else {
                                i = 2131744235;
                            }
                            M0 = ue6.M0(i, null);
                        }
                        boolean z4 = vgbVar.l1.W;
                        if (kj5Var.getMeasuredWidth() < 0) {
                            kj5Var.H = M0;
                        } else {
                            gn gnVar = kj5Var.I;
                            if (!ue6.a0 && z4) {
                                z2 = true;
                            }
                            gnVar.t(M0, z2, true);
                        }
                        vgbVar.l1.w();
                    }
                    vgbVar.f0(vgbVar.L1.Y, true);
                    vgbVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = vgbVar.Y0.j();
                vgbVar.Y0.x(-9982, j2);
                ((ck8) vgbVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (vgbVar.C0 != null && !vgbVar.T1) {
                    String B = vgbVar.B();
                    String E = vgbVar.E();
                    if (B != null && !B.equals(E)) {
                        agb agbVar = vgbVar.C0;
                        if (agbVar != null && agbVar.getCameraSession() != null) {
                            if (vgbVar.C0.isFrontface() && !vgbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = vgbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    vgbVar.u2 = indexOf;
                                    fg7.e1().edit().putInt("frontflash", vgbVar.u2).apply();
                                }
                            } else {
                                vgbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        vgbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                agb agbVar2 = vgbVar.C0;
                if (agbVar2 != null && vgbVar.g0 == 0) {
                    agbVar2.toggleDual();
                    vgbVar.G0.setValue(vgbVar.C0.isDual());
                    uyb uybVar = vgbVar.G0;
                    if (vgbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    uybVar.setContentDescription(ue6.M0(i3, null));
                    vgbVar.m1.f(true);
                    fg7.e1().edit().putInt("storydualhint", 2).apply();
                    if (vgbVar.n1.W) {
                        fg7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    vgbVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (vgbVar.g0 == 0 && !vgbVar.b2) {
                    agb agbVar3 = vgbVar.C0;
                    if (agbVar3 != null && agbVar3.isDual()) {
                        vgbVar.C0.toggleDual();
                    }
                    if (!vgbVar.J0.e && !vgbVar.B0.i()) {
                        vgbVar.B0.o(vgbVar.A0);
                        vgbVar.J0.setSelected(vgbVar.A0);
                        vgbVar.H0.a(new em2(vgbVar.A0, false), true);
                        vgbVar.H0.setSelected(true);
                        agb agbVar4 = vgbVar.C0;
                        if (agbVar4 != null) {
                            agbVar4.recordHevc = !vgbVar.B0.i();
                        }
                        fw4 fw4Var = vgbVar.N0;
                        if (fw4Var != null) {
                            fw4Var.setMultipleOnClick(vgbVar.B0.i());
                            vgbVar.N0.setMaxCount(Math.min(10, dm2.b() - vgbVar.B0.getFilledCount()));
                        }
                    }
                    vgbVar.J0.a(!hm2Var.e, true);
                    vgbVar.m0(true);
                    return;
                }
                return;
            case 9:
                vgbVar.B0.o(null);
                vgbVar.B0.b();
                vgbVar.J0.setSelected((dm2) null);
                agb agbVar5 = vgbVar.C0;
                if (agbVar5 != null) {
                    agbVar5.recordHevc = !vgbVar.B0.i();
                }
                vgbVar.J0.a(false, true);
                vgbVar.m0(true);
                fw4 fw4Var2 = vgbVar.N0;
                if (fw4Var2 != null) {
                    fw4Var2.setMultipleOnClick(vgbVar.B0.i());
                    vgbVar.N0.setMaxCount(Math.min(10, dm2.b() - vgbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                vgbVar.k0();
                return;
            case 11:
                agb agbVar6 = vgbVar.C0;
                if (agbVar6 != null && !vgbVar.T1 && !vgbVar.Q1 && agbVar6.isInited() && vgbVar.g0 == 0) {
                    vgbVar.C0.switchCamera();
                    vgbVar.P0.d(180.0f);
                    fg7.e1().edit().putBoolean("stories_camera", vgbVar.C0.isFrontface()).apply();
                    boolean q0 = vgbVar.q0();
                    pm4 pm4Var = vgbVar.s;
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
                vgbVar.k0();
                return;
            case 13:
                ddb ddbVar3 = vgbVar.L1;
                if (ddbVar3 != null) {
                    ddbVar3.f0 = true;
                    ddbVar3.e0 = vgbVar.N1;
                    vgbVar.X();
                    ddb ddbVar4 = vgbVar.L1;
                    if (ddbVar4 != null && !ddbVar4.b0) {
                        gl.e3(new efb(vgbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (vgbVar.t2) {
                    vgbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
