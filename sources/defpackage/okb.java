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
public final class okb implements View.OnClickListener {
    public final byte a;
    public final xlb b;

    public okb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        qn2 qn2Var;
        long j;
        f73 f73Var;
        byte b = this.a;
        boolean z2 = false;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.l0(-1, false, true);
                return;
            case 1:
                xlbVar.l0(-1, false, true);
                return;
            case 2:
                if (!xlbVar.T1) {
                    xlbVar.L();
                    return;
                }
                return;
            case 3:
                gib gibVar = xlbVar.L1;
                if (gibVar != null && !xlbVar.T1) {
                    gibVar.Y = !gibVar.Y;
                    ArrayList arrayList = gibVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((gib) obj).Y = xlbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(xlbVar.L1.y);
                    gib gibVar2 = xlbVar.L1;
                    if (gibVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (xlbVar.h0 == -1) {
                        vm5 vm5Var = xlbVar.l1;
                        if (gibVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744017;
                            } else {
                                i2 = 2131744149;
                            }
                            M0 = ii6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744016;
                            } else {
                                i = 2131744148;
                            }
                            M0 = ii6.M0(i, null);
                        }
                        boolean z3 = xlbVar.l1.W;
                        if (vm5Var.getMeasuredWidth() < 0) {
                            vm5Var.H = M0;
                        } else {
                            io ioVar = vm5Var.I;
                            if (!ii6.a0 && z3) {
                                z2 = true;
                            }
                            ioVar.t(M0, z2, true);
                        }
                        xlbVar.l1.w();
                    }
                    xlbVar.f0(xlbVar.L1.Y, true);
                    xlbVar.Y0.b();
                    return;
                }
                return;
            case 4:
                boolean j2 = xlbVar.Y0.j();
                xlbVar.Y0.x(-9982, j2);
                ((ho8) xlbVar.k1.c).a(!j2, true);
                return;
            case 5:
                if (xlbVar.C0 != null && !xlbVar.T1) {
                    String B = xlbVar.B();
                    String E = xlbVar.E();
                    if (B != null && !B.equals(E)) {
                        clb clbVar = xlbVar.C0;
                        if (clbVar != null && clbVar.getCameraSession() != null) {
                            if (xlbVar.C0.isFrontface() && !xlbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = xlbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    xlbVar.u2 = indexOf;
                                    mj7.e1().edit().putInt("frontflash", xlbVar.u2).apply();
                                }
                            } else {
                                xlbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        xlbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                clb clbVar2 = xlbVar.C0;
                if (clbVar2 != null && xlbVar.g0 == 0) {
                    clbVar2.toggleDual();
                    xlbVar.G0.setValue(xlbVar.C0.isDual());
                    y3c y3cVar = xlbVar.G0;
                    if (xlbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    y3cVar.setContentDescription(ii6.M0(i3, null));
                    xlbVar.m1.f(true);
                    mj7.e1().edit().putInt("storydualhint", 2).apply();
                    if (xlbVar.n1.W) {
                        mj7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    xlbVar.n1.f(true);
                    return;
                }
                return;
            case 7:
                if (xlbVar.g0 == 0 && !xlbVar.b2) {
                    clb clbVar3 = xlbVar.C0;
                    if (clbVar3 != null && clbVar3.isDual()) {
                        xlbVar.C0.toggleDual();
                    }
                    if (!xlbVar.J0.e && !xlbVar.B0.i()) {
                        xlbVar.B0.o(xlbVar.A0);
                        xlbVar.J0.setSelected(xlbVar.A0);
                        xlbVar.H0.a(new nn2(xlbVar.A0, false), true);
                        xlbVar.H0.setSelected(true);
                        clb clbVar4 = xlbVar.C0;
                        if (clbVar4 != null) {
                            clbVar4.recordHevc = !xlbVar.B0.i();
                        }
                        iy4 iy4Var = xlbVar.N0;
                        if (iy4Var != null) {
                            iy4Var.setMultipleOnClick(xlbVar.B0.i());
                            xlbVar.N0.setMaxCount(Math.min(10, mn2.b() - xlbVar.B0.getFilledCount()));
                        }
                    }
                    xlbVar.J0.a(!qn2Var.e, true);
                    xlbVar.m0(true);
                    return;
                }
                return;
            case 8:
                xlbVar.B0.o(null);
                xlbVar.B0.b();
                xlbVar.J0.setSelected((mn2) null);
                clb clbVar5 = xlbVar.C0;
                if (clbVar5 != null) {
                    clbVar5.recordHevc = !xlbVar.B0.i();
                }
                xlbVar.J0.a(false, true);
                xlbVar.m0(true);
                iy4 iy4Var2 = xlbVar.N0;
                if (iy4Var2 != null) {
                    iy4Var2.setMultipleOnClick(xlbVar.B0.i());
                    xlbVar.N0.setMaxCount(Math.min(10, mn2.b() - xlbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 9:
                xlbVar.k0();
                return;
            case 10:
                clb clbVar6 = xlbVar.C0;
                if (clbVar6 != null && !xlbVar.T1 && !xlbVar.Q1 && clbVar6.isInited() && xlbVar.g0 == 0) {
                    xlbVar.C0.switchCamera();
                    xlbVar.P0.d(180.0f);
                    mj7.e1().edit().putBoolean("stories_camera", xlbVar.C0.isFrontface()).apply();
                    boolean q0 = xlbVar.q0();
                    po4 po4Var = xlbVar.s;
                    if (q0) {
                        po4Var.c(null);
                        return;
                    } else {
                        po4Var.d();
                        return;
                    }
                }
                return;
            case 11:
                xlbVar.k0();
                return;
            case 12:
                gib gibVar3 = xlbVar.L1;
                if (gibVar3 != null) {
                    gibVar3.f0 = true;
                    gibVar3.e0 = xlbVar.N1;
                    xlbVar.X();
                    gib gibVar4 = xlbVar.L1;
                    if (gibVar4 != null && !gibVar4.b0) {
                        bm.g3(new gkb(xlbVar, (byte) 28), 400L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (xlbVar.t2) {
                    xlbVar.a0(true);
                    return;
                }
                return;
            default:
                xlb xlbVar2 = this.b;
                if (xlbVar2.L1 != null && xlbVar2.E2 == null && xlbVar2.j1 != null) {
                    ValueAnimator valueAnimator = xlbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = xlbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(xlbVar2.n.getWidth(), xlbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xlbVar2.j1.setAlpha(0.0f);
                        mlb mlbVar = xlbVar2.Y0;
                        if (mlbVar != null) {
                            mlbVar.h0 = true;
                        }
                        blb blbVar = xlbVar2.w1;
                        if (blbVar != null) {
                            blbVar.j0 = true;
                        }
                        xlbVar2.n.draw(canvas);
                        mlb mlbVar2 = xlbVar2.Y0;
                        if (mlbVar2 != null) {
                            mlbVar2.h0 = false;
                        }
                        blb blbVar2 = xlbVar2.w1;
                        if (blbVar2 != null) {
                            blbVar2.j0 = false;
                        }
                        xlbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xlbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hlb hlbVar = new hlb(xlbVar2, xlbVar2.b, z4, canvas, (xlbVar2.j1.getMeasuredWidth() / 2.0f) + f, (xlbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n, paint, createBitmap, paint2, f, f2);
                        xlbVar2.E2 = hlbVar;
                        hlbVar.setOnTouchListener(new y52((byte) 23));
                        xlbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xlbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xlbVar2, (byte) 2));
                        xlbVar2.G2.addListener(new zkb(xlbVar2, (byte) 2));
                        xlbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = xlbVar2.G2;
                        if (z4) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = xlbVar2.G2;
                        if (z4) {
                            f73Var = f73.i;
                        } else {
                            f73Var = f73.h;
                        }
                        valueAnimator3.setInterpolator(f73Var);
                        xlbVar2.G2.start();
                        xlbVar2.n.addView(xlbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new gkb(xlbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
