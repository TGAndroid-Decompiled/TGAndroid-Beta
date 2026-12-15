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
public final class qkb implements View.OnClickListener {
    public final byte a;
    public final zlb b;

    public qkb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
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
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.l0(-1, false, true);
                return;
            case 1:
                zlbVar.l0(-1, false, true);
                return;
            case 2:
                if (!zlbVar.T1) {
                    zlbVar.L();
                    return;
                }
                return;
            case 3:
                iib iibVar = zlbVar.L1;
                if (iibVar != null && !zlbVar.T1) {
                    iibVar.Y = !iibVar.Y;
                    ArrayList arrayList = iibVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((iib) obj).Y = zlbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(zlbVar.L1.y);
                    iib iibVar2 = zlbVar.L1;
                    if (iibVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zlbVar.h0 == -1) {
                        xm5 xm5Var = zlbVar.l1;
                        if (iibVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744017;
                            } else {
                                i2 = 2131744149;
                            }
                            M0 = ki6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744016;
                            } else {
                                i = 2131744148;
                            }
                            M0 = ki6.M0(i, null);
                        }
                        boolean z3 = zlbVar.l1.W;
                        if (xm5Var.getMeasuredWidth() < 0) {
                            xm5Var.H = M0;
                        } else {
                            io ioVar = xm5Var.I;
                            if (!ki6.a0 && z3) {
                                z2 = true;
                            }
                            ioVar.t(M0, z2, true);
                        }
                        zlbVar.l1.w();
                    }
                    zlbVar.f0(zlbVar.L1.Y, true);
                    zlbVar.Y0.b();
                    return;
                }
                return;
            case 4:
                boolean j2 = zlbVar.Y0.j();
                zlbVar.Y0.x(-9982, j2);
                ((jo8) zlbVar.k1.c).a(!j2, true);
                return;
            case 5:
                if (zlbVar.C0 != null && !zlbVar.T1) {
                    String B = zlbVar.B();
                    String E = zlbVar.E();
                    if (B != null && !B.equals(E)) {
                        elb elbVar = zlbVar.C0;
                        if (elbVar != null && elbVar.getCameraSession() != null) {
                            if (zlbVar.C0.isFrontface() && !zlbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = zlbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    zlbVar.u2 = indexOf;
                                    oj7.e1().edit().putInt("frontflash", zlbVar.u2).apply();
                                }
                            } else {
                                zlbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        zlbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                elb elbVar2 = zlbVar.C0;
                if (elbVar2 != null && zlbVar.g0 == 0) {
                    elbVar2.toggleDual();
                    zlbVar.G0.setValue(zlbVar.C0.isDual());
                    a4c a4cVar = zlbVar.G0;
                    if (zlbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    a4cVar.setContentDescription(ki6.M0(i3, null));
                    zlbVar.m1.f(true);
                    oj7.e1().edit().putInt("storydualhint", 2).apply();
                    if (zlbVar.n1.W) {
                        oj7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    zlbVar.n1.f(true);
                    return;
                }
                return;
            case 7:
                if (zlbVar.g0 == 0 && !zlbVar.b2) {
                    elb elbVar3 = zlbVar.C0;
                    if (elbVar3 != null && elbVar3.isDual()) {
                        zlbVar.C0.toggleDual();
                    }
                    if (!zlbVar.J0.e && !zlbVar.B0.i()) {
                        zlbVar.B0.o(zlbVar.A0);
                        zlbVar.J0.setSelected(zlbVar.A0);
                        zlbVar.H0.a(new nn2(zlbVar.A0, false), true);
                        zlbVar.H0.setSelected(true);
                        elb elbVar4 = zlbVar.C0;
                        if (elbVar4 != null) {
                            elbVar4.recordHevc = !zlbVar.B0.i();
                        }
                        ky4 ky4Var = zlbVar.N0;
                        if (ky4Var != null) {
                            ky4Var.setMultipleOnClick(zlbVar.B0.i());
                            zlbVar.N0.setMaxCount(Math.min(10, mn2.b() - zlbVar.B0.getFilledCount()));
                        }
                    }
                    zlbVar.J0.a(!qn2Var.e, true);
                    zlbVar.m0(true);
                    return;
                }
                return;
            case 8:
                zlbVar.B0.o(null);
                zlbVar.B0.b();
                zlbVar.J0.setSelected((mn2) null);
                elb elbVar5 = zlbVar.C0;
                if (elbVar5 != null) {
                    elbVar5.recordHevc = !zlbVar.B0.i();
                }
                zlbVar.J0.a(false, true);
                zlbVar.m0(true);
                ky4 ky4Var2 = zlbVar.N0;
                if (ky4Var2 != null) {
                    ky4Var2.setMultipleOnClick(zlbVar.B0.i());
                    zlbVar.N0.setMaxCount(Math.min(10, mn2.b() - zlbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 9:
                zlbVar.k0();
                return;
            case 10:
                elb elbVar6 = zlbVar.C0;
                if (elbVar6 != null && !zlbVar.T1 && !zlbVar.Q1 && elbVar6.isInited() && zlbVar.g0 == 0) {
                    zlbVar.C0.switchCamera();
                    zlbVar.P0.d(180.0f);
                    oj7.e1().edit().putBoolean("stories_camera", zlbVar.C0.isFrontface()).apply();
                    boolean q0 = zlbVar.q0();
                    po4 po4Var = zlbVar.s;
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
                zlbVar.k0();
                return;
            case 12:
                iib iibVar3 = zlbVar.L1;
                if (iibVar3 != null) {
                    iibVar3.f0 = true;
                    iibVar3.e0 = zlbVar.N1;
                    zlbVar.X();
                    iib iibVar4 = zlbVar.L1;
                    if (iibVar4 != null && !iibVar4.b0) {
                        bm.g3(new ikb(zlbVar, (byte) 28), 400L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (zlbVar.t2) {
                    zlbVar.a0(true);
                    return;
                }
                return;
            default:
                zlb zlbVar2 = this.b;
                if (zlbVar2.L1 != null && zlbVar2.E2 == null && zlbVar2.j1 != null) {
                    ValueAnimator valueAnimator = zlbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = zlbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(zlbVar2.n.getWidth(), zlbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        zlbVar2.j1.setAlpha(0.0f);
                        olb olbVar = zlbVar2.Y0;
                        if (olbVar != null) {
                            olbVar.h0 = true;
                        }
                        dlb dlbVar = zlbVar2.w1;
                        if (dlbVar != null) {
                            dlbVar.j0 = true;
                        }
                        zlbVar2.n.draw(canvas);
                        olb olbVar2 = zlbVar2.Y0;
                        if (olbVar2 != null) {
                            olbVar2.h0 = false;
                        }
                        dlb dlbVar2 = zlbVar2.w1;
                        if (dlbVar2 != null) {
                            dlbVar2.j0 = false;
                        }
                        zlbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        zlbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        jlb jlbVar = new jlb(zlbVar2, zlbVar2.b, z4, canvas, (zlbVar2.j1.getMeasuredWidth() / 2.0f) + f, (zlbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n, paint, createBitmap, paint2, f, f2);
                        zlbVar2.E2 = jlbVar;
                        jlbVar.setOnTouchListener(new y52((byte) 23));
                        zlbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        zlbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(zlbVar2, (byte) 2));
                        zlbVar2.G2.addListener(new blb(zlbVar2, (byte) 2));
                        zlbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = zlbVar2.G2;
                        if (z4) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = zlbVar2.G2;
                        if (z4) {
                            f73Var = f73.i;
                        } else {
                            f73Var = f73.h;
                        }
                        valueAnimator3.setInterpolator(f73Var);
                        zlbVar2.G2.start();
                        zlbVar2.n.addView(zlbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new ikb(zlbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
