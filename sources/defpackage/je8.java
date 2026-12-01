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
public final class je8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public je8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        okc okcVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        eh8 eh8Var;
        r41 r41Var;
        a87 a87Var;
        la7 b;
        qh8 qh8Var;
        float f = 1.0f;
        boolean z = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.e();
                photoViewer.o2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (photoViewer2.J1.a()) {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = ve6.M0(2131751362, "DiscardChanges");
                        alertDialog$Builder.a.S = ve6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(ve6.M0(2131747550, "OK"), new pe8(photoViewer2));
                        alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        return;
                    }
                    return;
                }
                photoViewer2.o2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer3.e8 = photoViewer3.g8;
                photoViewer3.O();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                Object obj = photoViewer4.g7.get(photoViewer4.O4);
                if (obj instanceof lr6) {
                    ((lr6) obj).s = photoViewer4.l0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                a87 a87Var2 = photoViewer5.S4;
                if (a87Var2 != null && a87Var2.q4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof ov1) {
                        ((ov1) eVar).X9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        y01.t(context, Uri.parse(str), true, false, false, null, null, false, fg7.s1(photoViewer5.U).l4.J2.f, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.o2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.e9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                photoViewer9.o2(5);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer10.z();
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.e9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof sr6)) {
                    sr6 sr6Var = (sr6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.c(new md7(photoViewer11, x0, sr6Var, time, (byte) 28));
                    return;
                }
                return;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.e9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            ((lj5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final lj5 lj5Var = new lj5(photoViewer12.E, 3);
                        lj5Var.q(true);
                        lj5Var.u(ve6.M0(2131751166, null));
                        lj5Var.h = lj5.a(lj5Var.getText(), lj5Var.getTextPaint());
                        lj5Var.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
                        lj5Var.o(0.0f, 22.0f);
                        lj5Var.r0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                lj5 lj5Var2 = lj5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.e9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(lj5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.e9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(lj5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(lj5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(lj5Var, uxe.e(-1, 200, 83));
                        photoViewer12.i1.add(lj5Var);
                        lj5Var.w();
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
                    if (obj3 instanceof lr6) {
                        ((lr6) obj3).s = photoViewer12.l0();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.e9;
                boolean U0 = photoViewer13.U0();
                boolean z2 = !U0;
                int i5 = photoViewer13.O4;
                if (i5 >= 0 && i5 < photoViewer13.g7.size()) {
                    Object obj4 = photoViewer13.g7.get(photoViewer13.O4);
                    if (obj4 instanceof sr6) {
                        ((sr6) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        vja.e1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        qh8 qh8Var2 = photoViewer13.d;
                        if (qh8Var2 != null) {
                            qh8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                ViewPropertyAnimator animate = photoViewer13.Y7.animate();
                if (photoViewer13.U0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer13.U0() && (okcVar = photoViewer13.G2) != null) {
                    okcVar.f0();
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
                    ((lj5) obj5).f(true);
                }
                final lj5 lj5Var2 = new lj5(photoViewer13.E, 3);
                if (photoViewer13.U0()) {
                    i2 = 2131748582;
                } else {
                    i2 = 2131748581;
                }
                lj5Var2.u(gl.T2(ve6.M0(i2, null)));
                lj5Var2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(6.0f));
                lj5Var2.o(0.0f, 28.0f);
                lj5Var2.r0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        lj5 lj5Var22 = lj5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.e9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(lj5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.e9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(lj5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(lj5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer13.f0.addView(lj5Var2, uxe.e(-1, 200, 83));
                photoViewer13.i1.add(lj5Var2);
                photoViewer13.j1.add(lj5Var2);
                lj5Var2.w();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.e9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.A(true, false);
                    return;
                }
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.e9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.A(true, false);
                    return;
                }
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.e9;
                if (!photoViewer16.B7) {
                    eh8 eh8Var2 = photoViewer16.s5;
                    if (!eh8Var2.R && eh8Var2.o0 != 1 && (i3 = photoViewer16.O4) >= 0 && i3 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        lr6 lr6Var = (lr6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(lr6Var.i);
                        boolean z3 = !isEmpty;
                        eh8 eh8Var3 = photoViewer16.s5;
                        byte b2 = eh8Var3.o0;
                        if (b2 == 0) {
                            eh8Var3.setCancelState(true);
                            l8b l8bVar = photoViewer16.o5;
                            b62 b62Var = new b62(photoViewer16, z3, lr6Var, (byte) 3);
                            l8bVar.getClass();
                            l8bVar.setOnClickListener(new e29(l8bVar, b62Var, (byte) 25));
                            TextView textView = l8bVar.N;
                            textView.setText(ve6.M0(2131745395, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(q53.h).start();
                            ValueAnimator valueAnimator = l8bVar.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            l8bVar.R = l8bVar.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            l8bVar.O = ofFloat;
                            ofFloat.addUpdateListener(new mia(l8bVar, (byte) 16));
                            l8bVar.O.setRepeatCount(-1);
                            l8bVar.O.setRepeatMode(1);
                            l8bVar.O.setDuration(2400L);
                            l8bVar.O.setInterpolator(new LinearInterpolator());
                            l8bVar.O.start();
                            photoViewer16.f0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            eh8Var3.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.o5.g();
                            photoViewer16.f0.invalidate();
                            return;
                        } else {
                            photoViewer16.o5.l();
                            photoViewer16.o5.getThanosEffect();
                            l8b l8bVar2 = photoViewer16.o5;
                            l8bVar2.M = false;
                            l8bVar2.F = null;
                            ImageReceiver imageReceiver = photoViewer16.B4;
                            if (isEmpty || (bitmap = l8bVar2.L) == null) {
                                bitmap = l8bVar2.J;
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
                Drawable[] drawableArr17 = PhotoViewer.e9;
                photoViewer17.u5.m(true, true);
                photoViewer17.v5.m(false, true);
                l8b l8bVar3 = photoViewer17.o5;
                if (l8bVar3 != null) {
                    l8bVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                sg8 sg8Var = photoViewer17.O1;
                if (sg8Var != null) {
                    sg8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.e9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                l8b l8bVar4 = photoViewer18.o5;
                if (l8bVar4 != null) {
                    l8bVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                sg8 sg8Var2 = photoViewer18.O1;
                if (sg8Var2 != null) {
                    sg8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.e9;
                sg8 sg8Var3 = photoViewer19.O1;
                if (sg8Var3 != null) {
                    eec eecVar = sg8Var3.b;
                    if (eecVar.a()) {
                        eecVar.c();
                        return;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((lr6) photoViewer19.g7.get(photoViewer19.O4)).i);
                l8b l8bVar5 = photoViewer19.o5;
                if (l8bVar5 != null && !l8bVar5.H) {
                    l8bVar5.M = false;
                    l8bVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = l8bVar5.L) == null) {
                    bitmap2 = l8bVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                l8b l8bVar6 = photoViewer19.o5;
                if (l8bVar6 == null || !l8bVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.e9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!eh8Var.u0, true);
                    l8b l8bVar7 = photoViewer20.o5;
                    if (!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) {
                        z = false;
                    }
                    l8bVar7.setOutlineVisible(z);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.e9;
                ov1 ov1Var = photoViewer21.k4;
                if (ov1Var != null && (a87Var = ov1Var.H5) != null && a87Var.o5() && !ae2.z(photoViewer21.U, 24, a87.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = la7.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!i2b.R(photoViewer21.U, b.a)) {
                        ov1 ov1Var2 = photoViewer21.k4;
                        if (ov1Var2 != null) {
                            ov1Var2.uc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer21.V1.o()) {
                    hn hnVar = photoViewer21.V1.w;
                    float f2 = -photoViewer21.X1;
                    photoViewer21.X1 = f2;
                    gl.B3(f2, hnVar, null);
                    jx0.APP_ERROR.a();
                    if (!fg7.s1(photoViewer21.U).M3() && fg7.s1(photoViewer21.U).l4.q1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
                        return;
                    }
                    return;
                }
                ov1 ov1Var3 = photoViewer21.k4;
                if (ov1Var3 != null && ov1Var3.V7() && ((r41Var = photoViewer21.k4.Y1) == null || r41Var.L2 == null)) {
                    photoViewer21.i2();
                    return;
                } else {
                    photoViewer21.F1(true, 0, 0, false, false, false);
                    return;
                }
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.e9;
                photoViewer22.a.a(false, true);
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.e9;
                if (photoViewer23.E != null && (qh8Var = photoViewer23.d) != null) {
                    qh8Var.W();
                    photoViewer23.A(true, false);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.e9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.q8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof ojc) {
                                ojc ojcVar = (ojc) textureView;
                                if (ojcVar.getVideoWidth() <= 0 || ojcVar.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr25 = PhotoViewer.e9;
                photoViewer25.L(-90.0f, false, null);
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.e9;
                photoViewer26.K();
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.e9;
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.q8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof ojc) {
                                ojc ojcVar2 = (ojc) textureView2;
                                if (ojcVar2.getVideoWidth() <= 0 || ojcVar2.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr28 = PhotoViewer.e9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.q8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof ojc) {
                                    ojc ojcVar3 = (ojc) textureView3;
                                    if (ojcVar3.getVideoWidth() <= 0 || ojcVar3.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr29 = PhotoViewer.e9;
                if (photoViewer29.o6 == null) {
                    ie8 ie8Var = new ie8(photoViewer29, (byte) 2);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            if (stateOrientation < 0.0f) {
                                stateOrientation += 360.0f;
                            } else {
                                stateOrientation = -(360.0f - stateOrientation);
                            }
                        }
                        photoViewer29.L(stateOrientation, photoViewer29.D1.b.getStateMirror(), ie8Var);
                        return;
                    }
                    ie8Var.run();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.e9;
                if (photoViewer30.t4 == 1) {
                    h53 h53Var = photoViewer30.D1.b;
                    t43 t43Var = h53Var.H;
                    if (t43Var.a.isInProgress() || t43Var.h || h53Var.a.f0) {
                        return;
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                return;
        }
    }
}
