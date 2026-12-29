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
public final class ckb implements View.OnClickListener {
    public final byte a;
    public final rlb b;

    public ckb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        i63 i63Var;
        int i;
        String M0;
        int i2;
        int i3;
        zm2 zm2Var;
        byte b = this.a;
        boolean z = false;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlb rlbVar2 = this.b;
                if (rlbVar2.O1 != null && rlbVar2.H2 == null && rlbVar2.m1 != null) {
                    ValueAnimator valueAnimator = rlbVar2.J2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z2 = rlbVar2.O1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(rlbVar2.n.getWidth(), rlbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rlbVar2.m1.setAlpha(0.0f);
                        hlb hlbVar = rlbVar2.b1;
                        if (hlbVar != null) {
                            hlbVar.k0 = true;
                        }
                        wkb wkbVar = rlbVar2.z1;
                        if (wkbVar != null) {
                            wkbVar.m0 = true;
                        }
                        rlbVar2.n.draw(canvas);
                        hlb hlbVar2 = rlbVar2.b1;
                        if (hlbVar2 != null) {
                            hlbVar2.k0 = false;
                        }
                        wkb wkbVar2 = rlbVar2.z1;
                        if (wkbVar2 != null) {
                            wkbVar2.m0 = false;
                        }
                        rlbVar2.m1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        rlbVar2.m1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        clb clbVar = new clb(rlbVar2, rlbVar2.b, z2, canvas, (rlbVar2.m1.getMeasuredWidth() / 2.0f) + f, (rlbVar2.m1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n, paint, createBitmap, paint2, f, f2);
                        rlbVar2.H2 = clbVar;
                        clbVar.setOnTouchListener(new r52((byte) 23));
                        rlbVar2.I2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        rlbVar2.J2 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(rlbVar2, (byte) 2));
                        rlbVar2.J2.addListener(new ukb(rlbVar2, (byte) 2));
                        rlbVar2.J2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = rlbVar2.J2;
                        if (z2) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = rlbVar2.J2;
                        if (z2) {
                            i63Var = i63.i;
                        } else {
                            i63Var = i63.h;
                        }
                        valueAnimator3.setInterpolator(i63Var);
                        rlbVar2.J2.start();
                        rlbVar2.n.addView(rlbVar2.H2, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new bkb(rlbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rlbVar.l0(-1, false, true);
                return;
            case 2:
                rlbVar.l0(-1, false, true);
                return;
            case 3:
                if (!rlbVar.W1) {
                    rlbVar.L();
                    return;
                }
                return;
            case 4:
                fib fibVar = rlbVar.O1;
                if (fibVar != null && !rlbVar.W1) {
                    fibVar.Y = !fibVar.Y;
                    ArrayList arrayList = fibVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((fib) obj).Y = rlbVar.O1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(rlbVar.O1.y);
                    fib fibVar2 = rlbVar.O1;
                    if (fibVar2.o0 != null) {
                        z = true;
                    }
                    if (rlbVar.k0 == -1) {
                        an5 an5Var = rlbVar.o1;
                        if (fibVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131743876;
                            } else {
                                i2 = 2131744008;
                            }
                            M0 = fj6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131743875;
                            } else {
                                i = 2131744007;
                            }
                            M0 = fj6.M0(i, null);
                        }
                        an5Var.w(M0, rlbVar.o1.c0);
                        rlbVar.o1.y();
                    }
                    rlbVar.f0(rlbVar.O1.Y, true);
                    rlbVar.b1.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = rlbVar.b1.j();
                rlbVar.b1.x(-9982, j2);
                ((pp8) rlbVar.n1.c).a(!j2, true);
                return;
            case 6:
                if (rlbVar.F0 != null && !rlbVar.W1) {
                    String B = rlbVar.B();
                    String E = rlbVar.E();
                    if (B != null && !B.equals(E)) {
                        xkb xkbVar = rlbVar.F0;
                        if (xkbVar != null && xkbVar.getCameraSession() != null) {
                            if (rlbVar.F0.isFrontface() && !rlbVar.F0.getCameraSession().hasFlashModes()) {
                                int indexOf = rlbVar.y2.indexOf(E);
                                if (indexOf >= 0) {
                                    rlbVar.x2 = indexOf;
                                    mk7.g1().edit().putInt("frontflash", rlbVar.x2).apply();
                                }
                            } else {
                                rlbVar.F0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        rlbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                xkb xkbVar2 = rlbVar.F0;
                if (xkbVar2 != null && rlbVar.j0 == 0) {
                    xkbVar2.toggleDual();
                    rlbVar.J0.setValue(rlbVar.F0.isDual());
                    tre treVar = rlbVar.J0;
                    if (rlbVar.F0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    treVar.setContentDescription(fj6.M0(i3, null));
                    rlbVar.p1.f(true);
                    mk7.g1().edit().putInt("storydualhint", 2).apply();
                    if (rlbVar.q1.c0) {
                        mk7.g1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    rlbVar.q1.f(true);
                    return;
                }
                return;
            case 8:
                if (rlbVar.j0 == 0 && !rlbVar.e2) {
                    xkb xkbVar3 = rlbVar.F0;
                    if (xkbVar3 != null && xkbVar3.isDual()) {
                        rlbVar.F0.toggleDual();
                    }
                    if (!rlbVar.M0.e && !rlbVar.E0.i()) {
                        rlbVar.E0.o(rlbVar.D0);
                        rlbVar.M0.setSelected(rlbVar.D0);
                        rlbVar.K0.a(new wm2(rlbVar.D0, false), true);
                        rlbVar.K0.setSelected(true);
                        xkb xkbVar4 = rlbVar.F0;
                        if (xkbVar4 != null) {
                            xkbVar4.recordHevc = !rlbVar.E0.i();
                        }
                        kz4 kz4Var = rlbVar.Q0;
                        if (kz4Var != null) {
                            kz4Var.setMultipleOnClick(rlbVar.E0.i());
                            rlbVar.Q0.setMaxCount(Math.min(10, vm2.b() - rlbVar.E0.getFilledCount()));
                        }
                    }
                    rlbVar.M0.a(!zm2Var.e, true);
                    rlbVar.m0(true);
                    return;
                }
                return;
            case 9:
                rlbVar.E0.o(null);
                rlbVar.E0.b();
                rlbVar.M0.setSelected((vm2) null);
                xkb xkbVar5 = rlbVar.F0;
                if (xkbVar5 != null) {
                    xkbVar5.recordHevc = !rlbVar.E0.i();
                }
                rlbVar.M0.a(false, true);
                rlbVar.m0(true);
                kz4 kz4Var2 = rlbVar.Q0;
                if (kz4Var2 != null) {
                    kz4Var2.setMultipleOnClick(rlbVar.E0.i());
                    rlbVar.Q0.setMaxCount(Math.min(10, vm2.b() - rlbVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                rlbVar.k0();
                return;
            case 11:
                xkb xkbVar6 = rlbVar.F0;
                if (xkbVar6 != null && !rlbVar.W1 && !rlbVar.T1 && xkbVar6.isInited() && rlbVar.j0 == 0) {
                    rlbVar.F0.switchCamera();
                    rlbVar.S0.d(180.0f);
                    mk7.g1().edit().putBoolean("stories_camera", rlbVar.F0.isFrontface()).apply();
                    boolean q0 = rlbVar.q0();
                    jp4 jp4Var = rlbVar.s;
                    if (q0) {
                        jp4Var.c(null);
                        return;
                    } else {
                        jp4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                rlbVar.k0();
                return;
            case 13:
                fib fibVar3 = rlbVar.O1;
                if (fibVar3 != null) {
                    fibVar3.f0 = true;
                    fibVar3.e0 = rlbVar.Q1;
                    rlbVar.X();
                    fib fibVar4 = rlbVar.O1;
                    if (fibVar4 != null && !fibVar4.b0) {
                        nm.i3(new bkb(rlbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (rlbVar.w2) {
                    rlbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
