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
public final class uhb implements View.OnClickListener {
    public final byte a;
    public final kjb b;

    public uhb(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        n63 n63Var;
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        zm2 zm2Var;
        byte b = this.a;
        boolean z2 = false;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjb kjbVar2 = this.b;
                if (kjbVar2.L1 != null && kjbVar2.E2 == null && kjbVar2.j1 != null) {
                    ValueAnimator valueAnimator = kjbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = kjbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(kjbVar2.n.getWidth(), kjbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        kjbVar2.j1.setAlpha(0.0f);
                        zib zibVar = kjbVar2.Y0;
                        if (zibVar != null) {
                            zibVar.h0 = true;
                        }
                        oib oibVar = kjbVar2.w1;
                        if (oibVar != null) {
                            oibVar.i0 = true;
                        }
                        kjbVar2.n.draw(canvas);
                        zib zibVar2 = kjbVar2.Y0;
                        if (zibVar2 != null) {
                            zibVar2.h0 = false;
                        }
                        oib oibVar2 = kjbVar2.w1;
                        if (oibVar2 != null) {
                            oibVar2.i0 = false;
                        }
                        kjbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        kjbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uib uibVar = new uib(kjbVar2, kjbVar2.b, z3, canvas, (kjbVar2.j1.getMeasuredWidth() / 2.0f) + f, (kjbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n, paint, createBitmap, paint2, f, f2);
                        kjbVar2.E2 = uibVar;
                        uibVar.setOnTouchListener(new i12((byte) 27));
                        kjbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        kjbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(kjbVar2, (byte) 2));
                        kjbVar2.G2.addListener(new mib(kjbVar2, (byte) 2));
                        kjbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = kjbVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = kjbVar2.G2;
                        if (z3) {
                            n63Var = n63.i;
                        } else {
                            n63Var = n63.h;
                        }
                        valueAnimator3.setInterpolator(n63Var);
                        kjbVar2.G2.start();
                        kjbVar2.n.addView(kjbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new thb(kjbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kjbVar.l0(-1, false, true);
                return;
            case 2:
                kjbVar.l0(-1, false, true);
                return;
            case 3:
                if (!kjbVar.T1) {
                    kjbVar.L();
                    return;
                }
                return;
            case 4:
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null && !kjbVar.T1) {
                    ufbVar.Y = !ufbVar.Y;
                    ArrayList arrayList = ufbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((ufb) obj).Y = kjbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(kjbVar.L1.y);
                    ufb ufbVar2 = kjbVar.L1;
                    if (ufbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (kjbVar.h0 == -1) {
                        uk5 uk5Var = kjbVar.l1;
                        if (ufbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744056;
                            } else {
                                i2 = 2131744188;
                            }
                            M0 = fg6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744055;
                            } else {
                                i = 2131744187;
                            }
                            M0 = fg6.M0(i, null);
                        }
                        boolean z4 = kjbVar.l1.W;
                        if (uk5Var.getMeasuredWidth() < 0) {
                            uk5Var.H = M0;
                        } else {
                            zn znVar = uk5Var.I;
                            if (!fg6.a0 && z4) {
                                z2 = true;
                            }
                            znVar.t(M0, z2, true);
                        }
                        kjbVar.l1.w();
                    }
                    kjbVar.f0(kjbVar.L1.Y, true);
                    kjbVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = kjbVar.Y0.j();
                kjbVar.Y0.x(-9982, j2);
                ((gm8) kjbVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (kjbVar.C0 != null && !kjbVar.T1) {
                    String B = kjbVar.B();
                    String E = kjbVar.E();
                    if (B != null && !B.equals(E)) {
                        pib pibVar = kjbVar.C0;
                        if (pibVar != null && pibVar.getCameraSession() != null) {
                            if (kjbVar.C0.isFrontface() && !kjbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = kjbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    kjbVar.u2 = indexOf;
                                    qh7.e1().edit().putInt("frontflash", kjbVar.u2).apply();
                                }
                            } else {
                                kjbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        kjbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                pib pibVar2 = kjbVar.C0;
                if (pibVar2 != null && kjbVar.g0 == 0) {
                    pibVar2.toggleDual();
                    kjbVar.G0.setValue(kjbVar.C0.isDual());
                    j1c j1cVar = kjbVar.G0;
                    if (kjbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    j1cVar.setContentDescription(fg6.M0(i3, null));
                    kjbVar.m1.f(true);
                    qh7.e1().edit().putInt("storydualhint", 2).apply();
                    if (kjbVar.n1.W) {
                        qh7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    kjbVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (kjbVar.g0 == 0 && !kjbVar.b2) {
                    pib pibVar3 = kjbVar.C0;
                    if (pibVar3 != null && pibVar3.isDual()) {
                        kjbVar.C0.toggleDual();
                    }
                    if (!kjbVar.J0.e && !kjbVar.B0.i()) {
                        kjbVar.B0.o(kjbVar.A0);
                        kjbVar.J0.setSelected(kjbVar.A0);
                        kjbVar.H0.a(new wm2(kjbVar.A0, false), true);
                        kjbVar.H0.setSelected(true);
                        pib pibVar4 = kjbVar.C0;
                        if (pibVar4 != null) {
                            pibVar4.recordHevc = !kjbVar.B0.i();
                        }
                        px4 px4Var = kjbVar.N0;
                        if (px4Var != null) {
                            px4Var.setMultipleOnClick(kjbVar.B0.i());
                            kjbVar.N0.setMaxCount(Math.min(10, vm2.b() - kjbVar.B0.getFilledCount()));
                        }
                    }
                    kjbVar.J0.a(!zm2Var.e, true);
                    kjbVar.m0(true);
                    return;
                }
                return;
            case 9:
                kjbVar.B0.o(null);
                kjbVar.B0.b();
                kjbVar.J0.setSelected((vm2) null);
                pib pibVar5 = kjbVar.C0;
                if (pibVar5 != null) {
                    pibVar5.recordHevc = !kjbVar.B0.i();
                }
                kjbVar.J0.a(false, true);
                kjbVar.m0(true);
                px4 px4Var2 = kjbVar.N0;
                if (px4Var2 != null) {
                    px4Var2.setMultipleOnClick(kjbVar.B0.i());
                    kjbVar.N0.setMaxCount(Math.min(10, vm2.b() - kjbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                kjbVar.k0();
                return;
            case 11:
                pib pibVar6 = kjbVar.C0;
                if (pibVar6 != null && !kjbVar.T1 && !kjbVar.Q1 && pibVar6.isInited() && kjbVar.g0 == 0) {
                    kjbVar.C0.switchCamera();
                    kjbVar.P0.d(180.0f);
                    qh7.e1().edit().putBoolean("stories_camera", kjbVar.C0.isFrontface()).apply();
                    boolean q0 = kjbVar.q0();
                    un4 un4Var = kjbVar.s;
                    if (q0) {
                        un4Var.c(null);
                        return;
                    } else {
                        un4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                kjbVar.k0();
                return;
            case 13:
                ufb ufbVar3 = kjbVar.L1;
                if (ufbVar3 != null) {
                    ufbVar3.f0 = true;
                    ufbVar3.e0 = kjbVar.N1;
                    kjbVar.X();
                    ufb ufbVar4 = kjbVar.L1;
                    if (ufbVar4 != null && !ufbVar4.b0) {
                        ul.f3(new thb(kjbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (kjbVar.t2) {
                    kjbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
