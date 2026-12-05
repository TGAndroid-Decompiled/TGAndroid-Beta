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
public final class shb implements View.OnClickListener {
    public final byte a;
    public final bjb b;

    public shb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        vm2 vm2Var;
        long j;
        j63 j63Var;
        byte b = this.a;
        boolean z2 = false;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.l0(-1, false, true);
                return;
            case 1:
                bjbVar.l0(-1, false, true);
                return;
            case 2:
                if (!bjbVar.T1) {
                    bjbVar.L();
                    return;
                }
                return;
            case 3:
                lfb lfbVar = bjbVar.L1;
                if (lfbVar != null && !bjbVar.T1) {
                    lfbVar.Y = !lfbVar.Y;
                    ArrayList arrayList = lfbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((lfb) obj).Y = bjbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(bjbVar.L1.y);
                    lfb lfbVar2 = bjbVar.L1;
                    if (lfbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (bjbVar.h0 == -1) {
                        ok5 ok5Var = bjbVar.l1;
                        if (lfbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744055;
                            } else {
                                i2 = 2131744187;
                            }
                            M0 = ag6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744054;
                            } else {
                                i = 2131744186;
                            }
                            M0 = ag6.M0(i, null);
                        }
                        boolean z3 = bjbVar.l1.W;
                        if (ok5Var.getMeasuredWidth() < 0) {
                            ok5Var.H = M0;
                        } else {
                            un unVar = ok5Var.I;
                            if (!ag6.a0 && z3) {
                                z2 = true;
                            }
                            unVar.t(M0, z2, true);
                        }
                        bjbVar.l1.w();
                    }
                    bjbVar.f0(bjbVar.L1.Y, true);
                    bjbVar.Y0.b();
                    return;
                }
                return;
            case 4:
                boolean j2 = bjbVar.Y0.j();
                bjbVar.Y0.x(-9982, j2);
                ((zl8) bjbVar.k1.c).a(!j2, true);
                return;
            case 5:
                if (bjbVar.C0 != null && !bjbVar.T1) {
                    String B = bjbVar.B();
                    String E = bjbVar.E();
                    if (B != null && !B.equals(E)) {
                        gib gibVar = bjbVar.C0;
                        if (gibVar != null && gibVar.getCameraSession() != null) {
                            if (bjbVar.C0.isFrontface() && !bjbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = bjbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    bjbVar.u2 = indexOf;
                                    kh7.e1().edit().putInt("frontflash", bjbVar.u2).apply();
                                }
                            } else {
                                bjbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        bjbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gib gibVar2 = bjbVar.C0;
                if (gibVar2 != null && bjbVar.g0 == 0) {
                    gibVar2.toggleDual();
                    bjbVar.G0.setValue(bjbVar.C0.isDual());
                    c1c c1cVar = bjbVar.G0;
                    if (bjbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    c1cVar.setContentDescription(ag6.M0(i3, null));
                    bjbVar.m1.f(true);
                    kh7.e1().edit().putInt("storydualhint", 2).apply();
                    if (bjbVar.n1.W) {
                        kh7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    bjbVar.n1.f(true);
                    return;
                }
                return;
            case 7:
                if (bjbVar.g0 == 0 && !bjbVar.b2) {
                    gib gibVar3 = bjbVar.C0;
                    if (gibVar3 != null && gibVar3.isDual()) {
                        bjbVar.C0.toggleDual();
                    }
                    if (!bjbVar.J0.e && !bjbVar.B0.i()) {
                        bjbVar.B0.o(bjbVar.A0);
                        bjbVar.J0.setSelected(bjbVar.A0);
                        bjbVar.H0.a(new sm2(bjbVar.A0, false), true);
                        bjbVar.H0.setSelected(true);
                        gib gibVar4 = bjbVar.C0;
                        if (gibVar4 != null) {
                            gibVar4.recordHevc = !bjbVar.B0.i();
                        }
                        jx4 jx4Var = bjbVar.N0;
                        if (jx4Var != null) {
                            jx4Var.setMultipleOnClick(bjbVar.B0.i());
                            bjbVar.N0.setMaxCount(Math.min(10, rm2.b() - bjbVar.B0.getFilledCount()));
                        }
                    }
                    bjbVar.J0.a(!vm2Var.e, true);
                    bjbVar.m0(true);
                    return;
                }
                return;
            case 8:
                bjbVar.B0.o(null);
                bjbVar.B0.b();
                bjbVar.J0.setSelected((rm2) null);
                gib gibVar5 = bjbVar.C0;
                if (gibVar5 != null) {
                    gibVar5.recordHevc = !bjbVar.B0.i();
                }
                bjbVar.J0.a(false, true);
                bjbVar.m0(true);
                jx4 jx4Var2 = bjbVar.N0;
                if (jx4Var2 != null) {
                    jx4Var2.setMultipleOnClick(bjbVar.B0.i());
                    bjbVar.N0.setMaxCount(Math.min(10, rm2.b() - bjbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 9:
                bjbVar.k0();
                return;
            case 10:
                gib gibVar6 = bjbVar.C0;
                if (gibVar6 != null && !bjbVar.T1 && !bjbVar.Q1 && gibVar6.isInited() && bjbVar.g0 == 0) {
                    bjbVar.C0.switchCamera();
                    bjbVar.P0.d(180.0f);
                    kh7.e1().edit().putBoolean("stories_camera", bjbVar.C0.isFrontface()).apply();
                    boolean q0 = bjbVar.q0();
                    tn4 tn4Var = bjbVar.s;
                    if (q0) {
                        tn4Var.c(null);
                        return;
                    } else {
                        tn4Var.d();
                        return;
                    }
                }
                return;
            case 11:
                bjbVar.k0();
                return;
            case 12:
                lfb lfbVar3 = bjbVar.L1;
                if (lfbVar3 != null) {
                    lfbVar3.f0 = true;
                    lfbVar3.e0 = bjbVar.N1;
                    bjbVar.X();
                    lfb lfbVar4 = bjbVar.L1;
                    if (lfbVar4 != null && !lfbVar4.b0) {
                        pl.f3(new khb(bjbVar, (byte) 28), 400L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (bjbVar.t2) {
                    bjbVar.a0(true);
                    return;
                }
                return;
            default:
                bjb bjbVar2 = this.b;
                if (bjbVar2.L1 != null && bjbVar2.E2 == null && bjbVar2.j1 != null) {
                    ValueAnimator valueAnimator = bjbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = bjbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(bjbVar2.n.getWidth(), bjbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bjbVar2.j1.setAlpha(0.0f);
                        qib qibVar = bjbVar2.Y0;
                        if (qibVar != null) {
                            qibVar.h0 = true;
                        }
                        fib fibVar = bjbVar2.w1;
                        if (fibVar != null) {
                            fibVar.C0 = true;
                        }
                        bjbVar2.n.draw(canvas);
                        qib qibVar2 = bjbVar2.Y0;
                        if (qibVar2 != null) {
                            qibVar2.h0 = false;
                        }
                        fib fibVar2 = bjbVar2.w1;
                        if (fibVar2 != null) {
                            fibVar2.C0 = false;
                        }
                        bjbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bjbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        lib libVar = new lib(bjbVar2, bjbVar2.b, z4, canvas, (bjbVar2.j1.getMeasuredWidth() / 2.0f) + f, (bjbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n, paint, createBitmap, paint2, f, f2);
                        bjbVar2.E2 = libVar;
                        libVar.setOnTouchListener(new d12((byte) 27));
                        bjbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bjbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(bjbVar2, (byte) 2));
                        bjbVar2.G2.addListener(new dib(bjbVar2, (byte) 2));
                        bjbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = bjbVar2.G2;
                        if (z4) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = bjbVar2.G2;
                        if (z4) {
                            j63Var = j63.i;
                        } else {
                            j63Var = j63.h;
                        }
                        valueAnimator3.setInterpolator(j63Var);
                        bjbVar2.G2.start();
                        bjbVar2.n.addView(bjbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new khb(bjbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
