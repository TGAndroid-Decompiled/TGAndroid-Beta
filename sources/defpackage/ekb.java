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
public final class ekb implements View.OnClickListener {
    public final byte a;
    public final nlb b;

    public ekb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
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
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.l0(-1, false, true);
                return;
            case 1:
                nlbVar.l0(-1, false, true);
                return;
            case 2:
                if (!nlbVar.T1) {
                    nlbVar.L();
                    return;
                }
                return;
            case 3:
                whb whbVar = nlbVar.L1;
                if (whbVar != null && !nlbVar.T1) {
                    whbVar.Y = !whbVar.Y;
                    ArrayList arrayList = whbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((whb) obj).Y = nlbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(nlbVar.L1.y);
                    whb whbVar2 = nlbVar.L1;
                    if (whbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (nlbVar.h0 == -1) {
                        sm5 sm5Var = nlbVar.l1;
                        if (whbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744017;
                            } else {
                                i2 = 2131744149;
                            }
                            M0 = fi6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744016;
                            } else {
                                i = 2131744148;
                            }
                            M0 = fi6.M0(i, null);
                        }
                        boolean z3 = nlbVar.l1.W;
                        if (sm5Var.getMeasuredWidth() < 0) {
                            sm5Var.H = M0;
                        } else {
                            io ioVar = sm5Var.I;
                            if (!fi6.a0 && z3) {
                                z2 = true;
                            }
                            ioVar.t(M0, z2, true);
                        }
                        nlbVar.l1.w();
                    }
                    nlbVar.f0(nlbVar.L1.Y, true);
                    nlbVar.Y0.b();
                    return;
                }
                return;
            case 4:
                boolean j2 = nlbVar.Y0.j();
                nlbVar.Y0.x(-9982, j2);
                ((do8) nlbVar.k1.c).a(!j2, true);
                return;
            case 5:
                if (nlbVar.C0 != null && !nlbVar.T1) {
                    String B = nlbVar.B();
                    String E = nlbVar.E();
                    if (B != null && !B.equals(E)) {
                        skb skbVar = nlbVar.C0;
                        if (skbVar != null && skbVar.getCameraSession() != null) {
                            if (nlbVar.C0.isFrontface() && !nlbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = nlbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    nlbVar.u2 = indexOf;
                                    ij7.e1().edit().putInt("frontflash", nlbVar.u2).apply();
                                }
                            } else {
                                nlbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        nlbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                skb skbVar2 = nlbVar.C0;
                if (skbVar2 != null && nlbVar.g0 == 0) {
                    skbVar2.toggleDual();
                    nlbVar.G0.setValue(nlbVar.C0.isDual());
                    p3c p3cVar = nlbVar.G0;
                    if (nlbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    p3cVar.setContentDescription(fi6.M0(i3, null));
                    nlbVar.m1.f(true);
                    ij7.e1().edit().putInt("storydualhint", 2).apply();
                    if (nlbVar.n1.W) {
                        ij7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    nlbVar.n1.f(true);
                    return;
                }
                return;
            case 7:
                if (nlbVar.g0 == 0 && !nlbVar.b2) {
                    skb skbVar3 = nlbVar.C0;
                    if (skbVar3 != null && skbVar3.isDual()) {
                        nlbVar.C0.toggleDual();
                    }
                    if (!nlbVar.J0.e && !nlbVar.B0.i()) {
                        nlbVar.B0.o(nlbVar.A0);
                        nlbVar.J0.setSelected(nlbVar.A0);
                        nlbVar.H0.a(new nn2(nlbVar.A0, false), true);
                        nlbVar.H0.setSelected(true);
                        skb skbVar4 = nlbVar.C0;
                        if (skbVar4 != null) {
                            skbVar4.recordHevc = !nlbVar.B0.i();
                        }
                        fy4 fy4Var = nlbVar.N0;
                        if (fy4Var != null) {
                            fy4Var.setMultipleOnClick(nlbVar.B0.i());
                            nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
                        }
                    }
                    nlbVar.J0.a(!qn2Var.e, true);
                    nlbVar.m0(true);
                    return;
                }
                return;
            case 8:
                nlbVar.B0.o(null);
                nlbVar.B0.b();
                nlbVar.J0.setSelected((mn2) null);
                skb skbVar5 = nlbVar.C0;
                if (skbVar5 != null) {
                    skbVar5.recordHevc = !nlbVar.B0.i();
                }
                nlbVar.J0.a(false, true);
                nlbVar.m0(true);
                fy4 fy4Var2 = nlbVar.N0;
                if (fy4Var2 != null) {
                    fy4Var2.setMultipleOnClick(nlbVar.B0.i());
                    nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 9:
                nlbVar.k0();
                return;
            case 10:
                skb skbVar6 = nlbVar.C0;
                if (skbVar6 != null && !nlbVar.T1 && !nlbVar.Q1 && skbVar6.isInited() && nlbVar.g0 == 0) {
                    nlbVar.C0.switchCamera();
                    nlbVar.P0.d(180.0f);
                    ij7.e1().edit().putBoolean("stories_camera", nlbVar.C0.isFrontface()).apply();
                    boolean q0 = nlbVar.q0();
                    mo4 mo4Var = nlbVar.s;
                    if (q0) {
                        mo4Var.c(null);
                        return;
                    } else {
                        mo4Var.d();
                        return;
                    }
                }
                return;
            case 11:
                nlbVar.k0();
                return;
            case 12:
                whb whbVar3 = nlbVar.L1;
                if (whbVar3 != null) {
                    whbVar3.f0 = true;
                    whbVar3.e0 = nlbVar.N1;
                    nlbVar.X();
                    whb whbVar4 = nlbVar.L1;
                    if (whbVar4 != null && !whbVar4.b0) {
                        bm.g3(new wjb(nlbVar, (byte) 28), 400L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                if (nlbVar.t2) {
                    nlbVar.a0(true);
                    return;
                }
                return;
            default:
                nlb nlbVar2 = this.b;
                if (nlbVar2.L1 != null && nlbVar2.E2 == null && nlbVar2.j1 != null) {
                    ValueAnimator valueAnimator = nlbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z4 = nlbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(nlbVar2.n.getWidth(), nlbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        nlbVar2.j1.setAlpha(0.0f);
                        clb clbVar = nlbVar2.Y0;
                        if (clbVar != null) {
                            clbVar.h0 = true;
                        }
                        rkb rkbVar = nlbVar2.w1;
                        if (rkbVar != null) {
                            rkbVar.j0 = true;
                        }
                        nlbVar2.n.draw(canvas);
                        clb clbVar2 = nlbVar2.Y0;
                        if (clbVar2 != null) {
                            clbVar2.h0 = false;
                        }
                        rkb rkbVar2 = nlbVar2.w1;
                        if (rkbVar2 != null) {
                            rkbVar2.j0 = false;
                        }
                        nlbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        nlbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        xkb xkbVar = new xkb(nlbVar2, nlbVar2.b, z4, canvas, (nlbVar2.j1.getMeasuredWidth() / 2.0f) + f, (nlbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n, paint, createBitmap, paint2, f, f2);
                        nlbVar2.E2 = xkbVar;
                        xkbVar.setOnTouchListener(new y52((byte) 23));
                        nlbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        nlbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(nlbVar2, (byte) 2));
                        nlbVar2.G2.addListener(new pkb(nlbVar2, (byte) 2));
                        nlbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = nlbVar2.G2;
                        if (z4) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = nlbVar2.G2;
                        if (z4) {
                            f73Var = f73.i;
                        } else {
                            f73Var = f73.h;
                        }
                        valueAnimator3.setInterpolator(f73Var);
                        nlbVar2.G2.start();
                        nlbVar2.n.addView(nlbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new wjb(nlbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
