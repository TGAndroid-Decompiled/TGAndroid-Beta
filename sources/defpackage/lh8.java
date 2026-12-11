package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class lh8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public lh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        tnc tncVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        hk8 hk8Var;
        o51 o51Var;
        ca7 ca7Var;
        pc7 b;
        uk8 uk8Var;
        float f = 1.0f;
        boolean z = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.e();
                photoViewer.o2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (photoViewer2.J1.a()) {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = jh6.M0(2131751364, "DiscardChanges");
                        alertDialog$Builder.a.S = jh6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(jh6.M0(2131747489, "OK"), new rh8(photoViewer2));
                        alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        return;
                    }
                    return;
                }
                photoViewer2.o2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer3.f8 = photoViewer3.h8;
                photoViewer3.O();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                Object obj = photoViewer4.g7.get(photoViewer4.O4);
                if (obj instanceof ot6) {
                    ((ot6) obj).s = photoViewer4.l0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ca7 ca7Var2 = photoViewer5.S4;
                if (ca7Var2 != null && ca7Var2.r4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof hw1) {
                        ((hw1) eVar).Z9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.I1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        v11.t(context, Uri.parse(str), true, false, false, null, null, false, li7.s1(photoViewer5.U).n4.K2.f, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.o2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.f9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.f9;
                photoViewer9.o2(5);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.f9;
                photoViewer10.z();
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.f9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof vt6)) {
                    vt6 vt6Var = (vt6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.b(new rf7(photoViewer11, x0, vt6Var, time, (byte) 28));
                    return;
                }
                return;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.f9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            ((xl5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final xl5 xl5Var = new xl5(photoViewer12.E, 3);
                        xl5Var.q(true);
                        xl5Var.u(jh6.M0(2131751168, null));
                        xl5Var.h = xl5.a(xl5Var.getText(), xl5Var.getTextPaint());
                        xl5Var.setPadding(am.M(6.0f), 0, am.M(6.0f), 0);
                        xl5Var.o(0.0f, 22.0f);
                        xl5Var.r0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                xl5 xl5Var2 = xl5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.f9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(xl5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.f9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(xl5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(xl5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(xl5Var, b1f.e(-1, 200, 83));
                        photoViewer12.i1.add(xl5Var);
                        xl5Var.w();
                    }
                    photoViewer12.J2();
                    photoViewer12.P2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.O0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            return;
                        }
                    }
                    Object obj3 = photoViewer12.g7.get(photoViewer12.O4);
                    if (obj3 instanceof ot6) {
                        ((ot6) obj3).s = photoViewer12.l0();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.f9;
                boolean U0 = photoViewer13.U0();
                boolean z2 = !U0;
                int i5 = photoViewer13.O4;
                if (i5 >= 0 && i5 < photoViewer13.g7.size()) {
                    Object obj4 = photoViewer13.g7.get(photoViewer13.O4);
                    if (obj4 instanceof vt6) {
                        ((vt6) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        uma.d1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        uk8 uk8Var2 = photoViewer13.d;
                        if (uk8Var2 != null) {
                            uk8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                ViewPropertyAnimator animate = photoViewer13.Z7.animate();
                if (photoViewer13.U0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer13.U0() && (tncVar = photoViewer13.G2) != null) {
                    tncVar.f0();
                }
                photoViewer13.f0.invalidate();
                if (photoViewer13.i1 == null) {
                    photoViewer13.i1 = new ArrayList();
                }
                if (photoViewer13.j1 == null) {
                    photoViewer13.j1 = new ArrayList();
                }
                ArrayList arrayList2 = photoViewer13.i1;
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj5 = arrayList2.get(i6);
                    i6++;
                    ((xl5) obj5).f(true);
                }
                final xl5 xl5Var2 = new xl5(photoViewer13.E, 3);
                if (photoViewer13.U0()) {
                    i2 = 2131748563;
                } else {
                    i2 = 2131748562;
                }
                xl5Var2.u(am.V2(jh6.M0(i2, null)));
                xl5Var2.setPadding(am.M(6.0f), 0, am.M(6.0f), am.M(6.0f));
                xl5Var2.o(0.0f, 28.0f);
                xl5Var2.r0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        xl5 xl5Var22 = xl5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.f9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(xl5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.f9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(xl5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(xl5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer13.f0.addView(xl5Var2, b1f.e(-1, 200, 83));
                photoViewer13.i1.add(xl5Var2);
                photoViewer13.j1.add(xl5Var2);
                xl5Var2.w();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.f9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.A(true, false);
                    return;
                }
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.f9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.A(true, false);
                    return;
                }
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.f9;
                if (!photoViewer16.C7) {
                    hk8 hk8Var2 = photoViewer16.s5;
                    if (!hk8Var2.R && hk8Var2.o0 != 1 && (i3 = photoViewer16.O4) >= 0 && i3 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        ot6 ot6Var = (ot6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(ot6Var.i);
                        boolean z3 = !isEmpty;
                        hk8 hk8Var3 = photoViewer16.s5;
                        byte b2 = hk8Var3.o0;
                        if (b2 == 0) {
                            hk8Var3.setCancelState(true);
                            sbb sbbVar = photoViewer16.o5;
                            u62 u62Var = new u62(photoViewer16, z3, ot6Var, (byte) 3);
                            sbbVar.getClass();
                            sbbVar.setOnClickListener(new gx8(sbbVar, u62Var, (byte) 27));
                            TextView textView = sbbVar.N;
                            textView.setText(jh6.M0(2131745325, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(r63.h).start();
                            ValueAnimator valueAnimator = sbbVar.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            sbbVar.R = sbbVar.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            sbbVar.O = ofFloat;
                            ofFloat.addUpdateListener(new oaa(sbbVar, (byte) 22));
                            sbbVar.O.setRepeatCount(-1);
                            sbbVar.O.setRepeatMode(1);
                            sbbVar.O.setDuration(2400L);
                            sbbVar.O.setInterpolator(new LinearInterpolator());
                            sbbVar.O.start();
                            photoViewer16.f0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            hk8Var3.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.o5.g();
                            photoViewer16.f0.invalidate();
                            return;
                        } else {
                            photoViewer16.o5.l();
                            photoViewer16.o5.getThanosEffect();
                            sbb sbbVar2 = photoViewer16.o5;
                            sbbVar2.M = false;
                            sbbVar2.F = null;
                            ImageReceiver imageReceiver = photoViewer16.B4;
                            if (isEmpty || (bitmap = sbbVar2.L) == null) {
                                bitmap = sbbVar2.J;
                            }
                            imageReceiver.f0(bitmap);
                            photoViewer16.s5.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.e();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.f9;
                photoViewer17.u5.m(true, true);
                photoViewer17.v5.m(false, true);
                sbb sbbVar3 = photoViewer17.o5;
                if (sbbVar3 != null) {
                    sbbVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                uj8 uj8Var = photoViewer17.O1;
                if (uj8Var != null) {
                    uj8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.f9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                sbb sbbVar4 = photoViewer18.o5;
                if (sbbVar4 != null) {
                    sbbVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                uj8 uj8Var2 = photoViewer18.O1;
                if (uj8Var2 != null) {
                    uj8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.f9;
                uj8 uj8Var3 = photoViewer19.O1;
                if (uj8Var3 != null) {
                    ghc ghcVar = uj8Var3.b;
                    if (ghcVar.a()) {
                        ghcVar.c();
                        return;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((ot6) photoViewer19.g7.get(photoViewer19.O4)).i);
                sbb sbbVar5 = photoViewer19.o5;
                if (sbbVar5 != null && !sbbVar5.H) {
                    sbbVar5.M = false;
                    sbbVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = sbbVar5.L) == null) {
                    bitmap2 = sbbVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                sbb sbbVar6 = photoViewer19.o5;
                if (sbbVar6 == null || !sbbVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.f9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!hk8Var.u0, true);
                    sbb sbbVar7 = photoViewer20.o5;
                    if (!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) {
                        z = false;
                    }
                    sbbVar7.setOutlineVisible(z);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.f9;
                hw1 hw1Var = photoViewer21.k4;
                if (hw1Var != null && (ca7Var = hw1Var.H5) != null && ca7Var.r5() && !ve2.z(photoViewer21.U, 24, ca7.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = pc7.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!o5b.R(photoViewer21.U, b.a)) {
                        hw1 hw1Var2 = photoViewer21.k4;
                        if (hw1Var2 != null) {
                            hw1Var2.yc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer21.V1.o()) {
                    io ioVar = photoViewer21.V1.w;
                    float f2 = -photoViewer21.X1;
                    photoViewer21.X1 = f2;
                    am.D3(f2, ioVar, null);
                    gy0.APP_ERROR.a();
                    if (!li7.s1(photoViewer21.U).N3() && li7.s1(photoViewer21.U).n4.r1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
                        return;
                    }
                    return;
                }
                hw1 hw1Var3 = photoViewer21.k4;
                if (hw1Var3 != null && hw1Var3.X7() && ((o51Var = photoViewer21.k4.Y1) == null || o51Var.L2 == null)) {
                    photoViewer21.i2();
                    return;
                } else {
                    photoViewer21.F1(true, 0, 0, false, false, false);
                    return;
                }
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.f9;
                photoViewer22.a.a(false, true);
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.f9;
                if (photoViewer23.E != null && (uk8Var = photoViewer23.d) != null) {
                    uk8Var.W();
                    photoViewer23.A(true, false);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.f9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.r8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof smc) {
                                smc smcVar = (smc) textureView;
                                if (smcVar.getVideoWidth() <= 0 || smcVar.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer24.o2(1);
                    return;
                }
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.f9;
                photoViewer25.L(-90.0f, false, null);
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.f9;
                photoViewer26.K();
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.f9;
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.r8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof smc) {
                                smc smcVar2 = (smc) textureView2;
                                if (smcVar2.getVideoWidth() <= 0 || smcVar2.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer27.o2(3);
                    return;
                }
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.f9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.r8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof smc) {
                                    smc smcVar3 = (smc) textureView3;
                                    if (smcVar3.getVideoWidth() <= 0 || smcVar3.getVideoHeight() <= 0) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        photoViewer28.o2(2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.f9;
                if (photoViewer29.o6 == null) {
                    kh8 kh8Var = new kh8(photoViewer29, (byte) 2);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            if (stateOrientation < 0.0f) {
                                stateOrientation += 360.0f;
                            } else {
                                stateOrientation = -(360.0f - stateOrientation);
                            }
                        }
                        photoViewer29.L(stateOrientation, photoViewer29.D1.b.getStateMirror(), kh8Var);
                        return;
                    }
                    kh8Var.run();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.f9;
                if (photoViewer30.t4 == 1) {
                    i63 i63Var = photoViewer30.D1.b;
                    u53 u53Var = i63Var.H;
                    if (u53Var.a.isInProgress() || u53Var.h || i63Var.a.f0) {
                        return;
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                return;
        }
    }
}
