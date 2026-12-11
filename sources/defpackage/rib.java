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
public final class rib implements View.OnClickListener {
    public final byte a;
    public final bkb b;

    public rib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        en2 en2Var;
        long j;
        r63 r63Var;
        byte b = this.a;
        boolean z2 = false;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.l0(-1, false, true);
                return;
            case 1:
                bkbVar.l0(-1, false, true);
                return;
            case 2:
                if (!bkbVar.T1) {
                    bkbVar.L();
                    return;
                }
                return;
            case 3:
                kgb kgbVar = bkbVar.L1;
                if (kgbVar != null && !bkbVar.T1) {
                    kgbVar.Y = !kgbVar.Y;
                    ArrayList arrayList = kgbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((kgb) obj).Y = bkbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(bkbVar.L1.y);
                    kgb kgbVar2 = bkbVar.L1;
                    if (kgbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (bkbVar.h0 == -1) {
                        xl5 xl5Var = bkbVar.l1;
                        if (kgbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744033;
                            } else {
                                i2 = 2131744165;
                            }
                            M0 = jh6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744032;
                            } else {
                                i = 2131744164;
                            }
                            M0 = jh6.M0(i, null);
                        }
                        boolean z3 = bkbVar.l1.W;
                        if (xl5Var.getMeasuredWidth() < 0) {
                            xl5Var.H = M0;
                        } else {
                            ho hoVar = xl5Var.I;
                            if (!jh6.a0 && z3) {
                                z2 = true;
                            }
                            hoVar.t(M0, z2, true);
                        }
                        bkbVar.l1.w();
                    }
                    bkbVar.f0(bkbVar.L1.Y, true);
                    bkbVar.Y0.b();
                    return;
                }
                return;
            case 4:
                boolean j2 = bkbVar.Y0.j();
                bkbVar.Y0.x(-9982, j2);
                ((dn8) bkbVar.k1.c).a(!j2, true);
                return;
            case 5:
                if (bkbVar.C0 != null && !bkbVar.T1) {
                    String B = bkbVar.B();
                    String E = bkbVar.E();
                    if (B != null && !B.equals(E)) {
                        gjb gjbVar = bkbVar.C0;
                        if (gjbVar != null && gjbVar.getCameraSession() != null) {
                            if (bkbVar.C0.isFrontface() && !bkbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = bkbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    bkbVar.u2 = indexOf;
                                    li7.e1().edit().putInt("frontflash", bkbVar.u2).apply();
                                }
                            } else {
                                bkbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        bkbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gjb gjbVar2 = bkbVar.C0;
                if (gjbVar2 != null && bkbVar.g0 == 0) {
                    gjbVar2.toggleDual();
                    bkbVar.G0.setValue(bkbVar.C0.isDual());
                    x1c x1cVar = bkbVar.G0;
                    if (bkbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    x1cVar.setContentDescription(jh6.M0(i3, null));
                    bkbVar.m1.f(true);
                    li7.e1().edit().putInt("storydualhint", 2).apply();
                    if (bkbVar.n1.W) {
                        li7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    bkbVar.n1.f(true);
                    return;
                }
                return;
            case 7:
                if (bkbVar.g0 == 0 && !bkbVar.b2) {
                    gjb gjbVar3 = bkbVar.C0;
                    if (gjbVar3 != null && gjbVar3.isDual()) {
                        bkbVar.C0.toggleDual();
                    }
                    if (!bkbVar.J0.e && !bkbVar.B0.i()) {
                        bkbVar.B0.o(bkbVar.A0);
                        bkbVar.J0.setSelected(bkbVar.A0);
                        bkbVar.H0.a(new bn2(bkbVar.A0, false), true);
                        bkbVar.H0.setSelected(true);
                        gjb gjbVar4 = bkbVar.C0;
                        if (gjbVar4 != null) {
                            gjbVar4.recordHevc = !bkbVar.B0.i();
                        }
                        rx4 rx4Var = bkbVar.N0;
                        if (rx4Var != null) {
                            rx4Var.setMultipleOnClick(bkbVar.B0.i());
                            bkbVar.N0.setMaxCount(Math.min(10, an2.b() - bkbVar.B0.getFilledCount()));
                        }
                    }
                    bkbVar.J0.a(!en2Var.e, true);
                    bkbVar.m0(true);
                    return;
                }
                return;
            case 8:
                bkbVar.B0.o(null);
                bkbVar.B0.b();
                bkbVar.J0.setSelected((an2) null);
                gjb gjbVar5 = bkbVar.C0;
                if (gjbVar5 != null) {
                    gjbVar5.recordHevc = !bkbVar.B0.i();
                }
                bkbVar.J0.a(false, true);
                bkbVar.m0(true);
                rx4 rx4Var2 = bkbVar.N0;
                if (rx4Var2 != null) {
                    rx4Var2.setMultipleOnClick(bkbVar.B0.i());
                    bkbVar.N0.setMaxCount(Math.min(10, an2.b() - bkbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 9:
                bkbVar.k0();
                return;
            case 10:
                gjb gjbVar6 = bkbVar.C0;
                if (gjbVar6 != null && !bkbVar.T1 && !bkbVar.Q1 && gjbVar6.isInited() && bkbVar.g0 == 0) {
                    bkbVar.C0.switchCamera();
                    bkbVar.P0.d(180.0f);
                    li7.e1().edit().putBoolean("stories_camera", bkbVar.C0.isFrontface()).apply();
                    boolean q0 = bkbVar.q0();
                    yn4 yn4Var = bkbVar.s;
                    if (q0) {
                        yn4Var.c(null);
                        return;
                    } else {
                        yn4Var.d();
                        return;
                    }
                }
                return;
            case 11:
                bkbVar.k0();
                return;
            case 12:
                kgb kgbVar3 = bkbVar.L1;
                if (kgbVar3 != null) {
                    kgbVar3.f0 = true;
                    kgbVar3.e0 = bkbVar.N1;
                    bkbVar.X();
                    kgb kgbVar4 = bkbVar.L1;
                    if (kgbVar4 != null && !kgbVar4.b0) {
                        am.g3(new jib(bkbVar, (byte) 28), 400L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (bkbVar.t2) {
                    bkbVar.a0(true);
                    return;
                }
                return;
            default:
                bkb bkbVar2 = this.b;
                if (bkbVar2.L1 != null && bkbVar2.E2 == null && bkbVar2.j1 != null) {
                    ValueAnimator valueAnimator = bkbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = bkbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(bkbVar2.n.getWidth(), bkbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bkbVar2.j1.setAlpha(0.0f);
                        qjb qjbVar = bkbVar2.Y0;
                        if (qjbVar != null) {
                            qjbVar.h0 = true;
                        }
                        fjb fjbVar = bkbVar2.w1;
                        if (fjbVar != null) {
                            fjbVar.i0 = true;
                        }
                        bkbVar2.n.draw(canvas);
                        qjb qjbVar2 = bkbVar2.Y0;
                        if (qjbVar2 != null) {
                            qjbVar2.h0 = false;
                        }
                        fjb fjbVar2 = bkbVar2.w1;
                        if (fjbVar2 != null) {
                            fjbVar2.i0 = false;
                        }
                        bkbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bkbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ljb ljbVar = new ljb(bkbVar2, bkbVar2.b, z4, canvas, (bkbVar2.j1.getMeasuredWidth() / 2.0f) + f, (bkbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n, paint, createBitmap, paint2, f, f2);
                        bkbVar2.E2 = ljbVar;
                        ljbVar.setOnTouchListener(new y52((byte) 23));
                        bkbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bkbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(bkbVar2, (byte) 2));
                        bkbVar2.G2.addListener(new djb(bkbVar2, (byte) 2));
                        bkbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = bkbVar2.G2;
                        if (z4) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = bkbVar2.G2;
                        if (z4) {
                            r63Var = r63.i;
                        } else {
                            r63Var = r63.h;
                        }
                        valueAnimator3.setInterpolator(r63Var);
                        bkbVar2.G2.start();
                        bkbVar2.n.addView(bkbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new jib(bkbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
