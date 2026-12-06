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
public final class pg8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public pg8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        inc incVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        kj8 kj8Var;
        j51 j51Var;
        k97 k97Var;
        wb7 b;
        wj8 wj8Var;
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
                        alertDialog$Builder.a.U = fg6.M0(2131751363, "DiscardChanges");
                        alertDialog$Builder.a.S = fg6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(fg6.M0(2131747506, "OK"), new vg8(photoViewer2));
                        alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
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
                if (obj instanceof vs6) {
                    ((vs6) obj).s = photoViewer4.l0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                k97 k97Var2 = photoViewer5.S4;
                if (k97Var2 != null && k97Var2.r4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof gw1) {
                        ((gw1) eVar).Y9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.B(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        q11.t(context, Uri.parse(str), true, false, false, null, null, false, qh7.s1(photoViewer5.U).n4.L2.f, false, false);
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
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof ct6)) {
                    ct6 ct6Var = (ct6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.b(new ye7(photoViewer11, x0, ct6Var, time, (byte) 28));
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
                            ((uk5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final uk5 uk5Var = new uk5(photoViewer12.E, 3);
                        uk5Var.q(true);
                        uk5Var.u(fg6.M0(2131751167, null));
                        uk5Var.h = uk5.a(uk5Var.getText(), uk5Var.getTextPaint());
                        uk5Var.setPadding(ul.M(6.0f), 0, ul.M(6.0f), 0);
                        uk5Var.o(0.0f, 22.0f);
                        uk5Var.r0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                uk5 uk5Var2 = uk5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.e9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(uk5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.e9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(uk5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(uk5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(uk5Var, n0f.e(-1, 200, 83));
                        photoViewer12.i1.add(uk5Var);
                        uk5Var.w();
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
                    if (obj3 instanceof vs6) {
                        ((vs6) obj3).s = photoViewer12.l0();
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
                    if (obj4 instanceof ct6) {
                        ((ct6) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        fma.d1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        wj8 wj8Var2 = photoViewer13.d;
                        if (wj8Var2 != null) {
                            wj8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                ViewPropertyAnimator animate = photoViewer13.Y7.animate();
                if (photoViewer13.U0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer13.U0() && (incVar = photoViewer13.G2) != null) {
                    incVar.f0();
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
                    ((uk5) obj5).f(true);
                }
                final uk5 uk5Var2 = new uk5(photoViewer13.E, 3);
                if (photoViewer13.U0()) {
                    i2 = 2131748580;
                } else {
                    i2 = 2131748579;
                }
                uk5Var2.u(ul.U2(fg6.M0(i2, null)));
                uk5Var2.setPadding(ul.M(6.0f), 0, ul.M(6.0f), ul.M(6.0f));
                uk5Var2.o(0.0f, 28.0f);
                uk5Var2.r0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uk5 uk5Var22 = uk5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.e9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(uk5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.e9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(uk5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(uk5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer13.f0.addView(uk5Var2, n0f.e(-1, 200, 83));
                photoViewer13.i1.add(uk5Var2);
                photoViewer13.j1.add(uk5Var2);
                uk5Var2.w();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.e9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.B(true, false);
                    return;
                }
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.e9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.B(true, false);
                    return;
                }
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.e9;
                if (!photoViewer16.B7) {
                    kj8 kj8Var2 = photoViewer16.s5;
                    if (!kj8Var2.R && kj8Var2.o0 != 1 && (i3 = photoViewer16.O4) >= 0 && i3 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        vs6 vs6Var = (vs6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(vs6Var.i);
                        boolean z3 = !isEmpty;
                        kj8 kj8Var3 = photoViewer16.s5;
                        byte b2 = kj8Var3.o0;
                        if (b2 == 0) {
                            kj8Var3.setCancelState(true);
                            bbb bbbVar = photoViewer16.o5;
                            t62 t62Var = new t62(photoViewer16, z3, vs6Var, (byte) 3);
                            bbbVar.getClass();
                            bbbVar.setOnClickListener(new x39(bbbVar, t62Var, (byte) 26));
                            TextView textView = bbbVar.N;
                            textView.setText(fg6.M0(2131745348, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(n63.h).start();
                            ValueAnimator valueAnimator = bbbVar.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            bbbVar.R = bbbVar.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            bbbVar.O = ofFloat;
                            ofFloat.addUpdateListener(new dba(bbbVar, (byte) 20));
                            bbbVar.O.setRepeatCount(-1);
                            bbbVar.O.setRepeatMode(1);
                            bbbVar.O.setDuration(2400L);
                            bbbVar.O.setInterpolator(new LinearInterpolator());
                            bbbVar.O.start();
                            photoViewer16.f0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            kj8Var3.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.o5.g();
                            photoViewer16.f0.invalidate();
                            return;
                        } else {
                            photoViewer16.o5.l();
                            photoViewer16.o5.getThanosEffect();
                            bbb bbbVar2 = photoViewer16.o5;
                            bbbVar2.M = false;
                            bbbVar2.F = null;
                            ImageReceiver imageReceiver = photoViewer16.B4;
                            if (isEmpty || (bitmap = bbbVar2.L) == null) {
                                bitmap = bbbVar2.J;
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
                bbb bbbVar3 = photoViewer17.o5;
                if (bbbVar3 != null) {
                    bbbVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                yi8 yi8Var = photoViewer17.O1;
                if (yi8Var != null) {
                    yi8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.e9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                bbb bbbVar4 = photoViewer18.o5;
                if (bbbVar4 != null) {
                    bbbVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                yi8 yi8Var2 = photoViewer18.O1;
                if (yi8Var2 != null) {
                    yi8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.e9;
                yi8 yi8Var3 = photoViewer19.O1;
                if (yi8Var3 != null) {
                    xgc xgcVar = yi8Var3.b;
                    if (xgcVar.a()) {
                        xgcVar.c();
                        return;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((vs6) photoViewer19.g7.get(photoViewer19.O4)).i);
                bbb bbbVar5 = photoViewer19.o5;
                if (bbbVar5 != null && !bbbVar5.H) {
                    bbbVar5.M = false;
                    bbbVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = bbbVar5.L) == null) {
                    bitmap2 = bbbVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                bbb bbbVar6 = photoViewer19.o5;
                if (bbbVar6 == null || !bbbVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.e9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!kj8Var.u0, true);
                    bbb bbbVar7 = photoViewer20.o5;
                    if (!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) {
                        z = false;
                    }
                    bbbVar7.setOutlineVisible(z);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.e9;
                gw1 gw1Var = photoViewer21.k4;
                if (gw1Var != null && (k97Var = gw1Var.H5) != null && k97Var.q5() && !se2.z(photoViewer21.U, 24, k97.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = wb7.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!x4b.R(photoViewer21.U, b.a)) {
                        gw1 gw1Var2 = photoViewer21.k4;
                        if (gw1Var2 != null) {
                            gw1Var2.xc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer21.V1.o()) {
                    ao aoVar = photoViewer21.V1.w;
                    float f2 = -photoViewer21.X1;
                    photoViewer21.X1 = f2;
                    ul.C3(f2, aoVar, null);
                    by0.APP_ERROR.a();
                    if (!qh7.s1(photoViewer21.U).N3() && qh7.s1(photoViewer21.U).n4.s1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
                        return;
                    }
                    return;
                }
                gw1 gw1Var3 = photoViewer21.k4;
                if (gw1Var3 != null && gw1Var3.W7() && ((j51Var = photoViewer21.k4.Y1) == null || j51Var.L2 == null)) {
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
                if (photoViewer23.E != null && (wj8Var = photoViewer23.d) != null) {
                    wj8Var.W();
                    photoViewer23.B(true, false);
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
                            if (textureView instanceof hmc) {
                                hmc hmcVar = (hmc) textureView;
                                if (hmcVar.getVideoWidth() <= 0 || hmcVar.getVideoHeight() <= 0) {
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
                            if (textureView2 instanceof hmc) {
                                hmc hmcVar2 = (hmc) textureView2;
                                if (hmcVar2.getVideoWidth() <= 0 || hmcVar2.getVideoHeight() <= 0) {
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
                                if (textureView3 instanceof hmc) {
                                    hmc hmcVar3 = (hmc) textureView3;
                                    if (hmcVar3.getVideoWidth() <= 0 || hmcVar3.getVideoHeight() <= 0) {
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
                    og8 og8Var = new og8(photoViewer29, (byte) 2);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            if (stateOrientation < 0.0f) {
                                stateOrientation += 360.0f;
                            } else {
                                stateOrientation = -(360.0f - stateOrientation);
                            }
                        }
                        photoViewer29.L(stateOrientation, photoViewer29.D1.b.getStateMirror(), og8Var);
                        return;
                    }
                    og8Var.run();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.e9;
                if (photoViewer30.t4 == 1) {
                    e63 e63Var = photoViewer30.D1.b;
                    q53 q53Var = e63Var.H;
                    if (q53Var.a.isInProgress() || q53Var.h || e63Var.a.f0) {
                        return;
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                return;
        }
    }
}
