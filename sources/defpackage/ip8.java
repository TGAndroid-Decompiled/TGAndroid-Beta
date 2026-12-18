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
public final class ip8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public ip8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        b0d b0dVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        ds8 ds8Var;
        f61 f61Var;
        ug7 ug7Var;
        ij7 b;
        ps8 ps8Var;
        float f = 1.0f;
        boolean z = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.e();
                photoViewer.o2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (photoViewer2.M1.a()) {
                    Activity activity = photoViewer2.H;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.z2, activity);
                        alertDialog$Builder.a.X = on6.M0(2131751364, "DiscardChanges");
                        alertDialog$Builder.a.V = on6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(on6.M0(2131747437, "OK"), new op8(photoViewer2));
                        alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        return;
                    }
                    return;
                }
                photoViewer2.o2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer3.i8 = photoViewer3.k8;
                photoViewer3.N();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                Object obj = photoViewer4.j7.get(photoViewer4.R4);
                if (obj instanceof i07) {
                    ((i07) obj).s = photoViewer4.k0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ug7 ug7Var2 = photoViewer5.V4;
                if (ug7Var2 != null && ug7Var2.v4()) {
                    e eVar = photoViewer5.o4;
                    if (eVar instanceof zw1) {
                        ((zw1) eVar).ca(photoViewer5.V4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str = photoViewer5.V4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.L1;
                        if (context == null) {
                            context = photoViewer5.I;
                        }
                        l21.t(context, Uri.parse(str), true, false, false, null, null, false, ep7.s1(photoViewer5.X).q4.K2.f, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer6.x5.m(false, true);
                photoViewer6.y5.m(false, true);
                photoViewer6.o2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer7.x5.m(false, true);
                photoViewer7.y5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                photoViewer9.o2(5);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer10.z();
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                if (!photoViewer11.s5.b.U && (i = photoViewer11.R4) >= 0 && i < photoViewer11.j7.size() && (photoViewer11.j7.get(photoViewer11.R4) instanceof p07)) {
                    p07 p07Var = (p07) photoViewer11.j7.get(photoViewer11.R4);
                    long time = photoViewer11.s5.getTime();
                    String w0 = PhotoViewer.w0();
                    photoViewer11.s5.b.setLoading(true);
                    Utilities.e.b(new jm7(photoViewer11, w0, p07Var, time, (byte) 28));
                    return;
                }
                return;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.i9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.l1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            ((pr5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final pr5 pr5Var = new pr5(photoViewer12.H, 3);
                        pr5Var.r(true);
                        pr5Var.v(on6.M0(2131751168, null));
                        pr5Var.h = pr5.a(pr5Var.getText(), pr5Var.getTextPaint());
                        pr5Var.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
                        pr5Var.p(0.0f, 22.0f);
                        pr5Var.u0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                pr5 pr5Var2 = pr5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.i9;
                                        ArrayList arrayList2 = photoViewer13.l1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(pr5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.i9;
                                        ArrayList arrayList3 = photoViewer13.l1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(pr5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.m1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(pr5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer12.l1 == null) {
                            photoViewer12.l1 = new ArrayList();
                        }
                        photoViewer12.i0.addView(pr5Var, zdf.e(-1, 200, 83));
                        photoViewer12.l1.add(pr5Var);
                        pr5Var.x();
                    }
                    photoViewer12.J2();
                    photoViewer12.P2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.R0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            return;
                        }
                    }
                    Object obj3 = photoViewer12.j7.get(photoViewer12.R4);
                    if (obj3 instanceof i07) {
                        ((i07) obj3).s = photoViewer12.k0();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.i9;
                boolean U0 = photoViewer13.U0();
                boolean z2 = !U0;
                int i5 = photoViewer13.R4;
                if (i5 >= 0 && i5 < photoViewer13.j7.size()) {
                    Object obj4 = photoViewer13.j7.get(photoViewer13.R4);
                    if (obj4 instanceof p07) {
                        ((p07) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        hwa.e1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        ps8 ps8Var2 = photoViewer13.d;
                        if (ps8Var2 != null) {
                            ps8Var2.m();
                        }
                    }
                }
                photoViewer13.j1.a(!photoViewer13.U0(), true);
                ViewPropertyAnimator animate = photoViewer13.c8.animate();
                if (photoViewer13.U0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer13.U0() && (b0dVar = photoViewer13.J2) != null) {
                    b0dVar.f0();
                }
                photoViewer13.i0.invalidate();
                if (photoViewer13.l1 == null) {
                    photoViewer13.l1 = new ArrayList();
                }
                if (photoViewer13.m1 == null) {
                    photoViewer13.m1 = new ArrayList();
                }
                ArrayList arrayList2 = photoViewer13.l1;
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj5 = arrayList2.get(i6);
                    i6++;
                    ((pr5) obj5).f(true);
                }
                final pr5 pr5Var2 = new pr5(photoViewer13.H, 3);
                if (photoViewer13.U0()) {
                    i2 = 2131748518;
                } else {
                    i2 = 2131748517;
                }
                pr5Var2.v(cm.V2(on6.M0(i2, null)));
                pr5Var2.setPadding(cm.M(6.0f), 0, cm.M(6.0f), cm.M(6.0f));
                pr5Var2.p(0.0f, 28.0f);
                pr5Var2.u0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        pr5 pr5Var22 = pr5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.i9;
                                ArrayList arrayList22 = photoViewer132.l1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(pr5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.i9;
                                ArrayList arrayList3 = photoViewer132.l1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(pr5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.m1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(pr5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer13.i0.addView(pr5Var2, zdf.e(-1, 200, 83));
                photoViewer13.l1.add(pr5Var2);
                photoViewer13.m1.add(pr5Var2);
                pr5Var2.x();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.i9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.A(true, false);
                    return;
                }
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.i9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.A(true, false);
                    return;
                }
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.i9;
                if (!photoViewer16.F7) {
                    ds8 ds8Var2 = photoViewer16.v5;
                    if (!ds8Var2.U && ds8Var2.r0 != 1 && (i3 = photoViewer16.R4) >= 0 && i3 < photoViewer16.j7.size() && !photoViewer16.r5.c0) {
                        i07 i07Var = (i07) photoViewer16.j7.get(photoViewer16.R4);
                        boolean isEmpty = TextUtils.isEmpty(i07Var.i);
                        boolean z3 = !isEmpty;
                        ds8 ds8Var3 = photoViewer16.v5;
                        byte b2 = ds8Var3.r0;
                        if (b2 == 0) {
                            ds8Var3.setCancelState(true);
                            dlb dlbVar = photoViewer16.r5;
                            w72 w72Var = new w72(photoViewer16, z3, i07Var, (byte) 3);
                            dlbVar.getClass();
                            dlbVar.setOnClickListener(new g59(dlbVar, w72Var, (byte) 26));
                            TextView textView = dlbVar.Q;
                            textView.setText(on6.M0(2131745273, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(i83.h).start();
                            ValueAnimator valueAnimator = dlbVar.R;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            dlbVar.U = dlbVar.V;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            dlbVar.R = ofFloat;
                            ofFloat.addUpdateListener(new vha(dlbVar, (byte) 24));
                            dlbVar.R.setRepeatCount(-1);
                            dlbVar.R.setRepeatMode(1);
                            dlbVar.R.setDuration(2400L);
                            dlbVar.R.setInterpolator(new LinearInterpolator());
                            dlbVar.R.start();
                            photoViewer16.i0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            ds8Var3.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.r5.g();
                            photoViewer16.i0.invalidate();
                            return;
                        } else {
                            photoViewer16.r5.l();
                            photoViewer16.r5.getThanosEffect();
                            dlb dlbVar2 = photoViewer16.r5;
                            dlbVar2.P = false;
                            dlbVar2.I = null;
                            ImageReceiver imageReceiver = photoViewer16.E4;
                            if (isEmpty || (bitmap = dlbVar2.O) == null) {
                                bitmap = dlbVar2.M;
                            }
                            imageReceiver.e0(bitmap);
                            photoViewer16.v5.setCutOutState(true);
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
                Drawable[] drawableArr17 = PhotoViewer.i9;
                photoViewer17.x5.m(true, true);
                photoViewer17.y5.m(false, true);
                dlb dlbVar3 = photoViewer17.r5;
                if (dlbVar3 != null) {
                    dlbVar3.setOutlineVisible(false);
                }
                photoViewer17.Q1 = true;
                rr8 rr8Var = photoViewer17.R1;
                if (rr8Var != null) {
                    rr8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.i9;
                photoViewer18.x5.m(false, true);
                photoViewer18.y5.m(true, true);
                dlb dlbVar4 = photoViewer18.r5;
                if (dlbVar4 != null) {
                    dlbVar4.setOutlineVisible(false);
                }
                photoViewer18.Q1 = false;
                rr8 rr8Var2 = photoViewer18.R1;
                if (rr8Var2 != null) {
                    rr8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.i9;
                rr8 rr8Var3 = photoViewer19.R1;
                if (rr8Var3 != null) {
                    zrc zrcVar = rr8Var3.b;
                    if (zrcVar.a()) {
                        zrcVar.c();
                        return;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.r5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((i07) photoViewer19.j7.get(photoViewer19.R4)).i);
                dlb dlbVar5 = photoViewer19.r5;
                if (dlbVar5 != null && !dlbVar5.K) {
                    dlbVar5.P = false;
                    dlbVar5.I = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.E4;
                if (isEmpty2 || (bitmap2 = dlbVar5.O) == null) {
                    bitmap2 = dlbVar5.M;
                }
                imageReceiver2.e0(bitmap2);
                dlb dlbVar6 = photoViewer19.r5;
                if (dlbVar6 == null || !dlbVar6.K) {
                    photoViewer19.v5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.i9;
                if (photoViewer20.r5 != null) {
                    photoViewer20.A5.m(!ds8Var.x0, true);
                    dlb dlbVar7 = photoViewer20.r5;
                    if (!photoViewer20.A5.x0 || photoViewer20.x5.x0 || photoViewer20.y5.x0) {
                        z = false;
                    }
                    dlbVar7.setOutlineVisible(z);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.i9;
                zw1 zw1Var = photoViewer21.n4;
                if (zw1Var != null && (ug7Var = zw1Var.K5) != null && ug7Var.w5() && !dg2.z(photoViewer21.X, 24, ug7.B0(photoViewer21.n4.K5.k))) {
                    if (photoViewer21.o4 == null || (b = photoViewer21.n4.B5) == null) {
                        b = ij7.b(photoViewer21.n4.K5.k.suggested_post);
                    }
                    if (!afb.R(photoViewer21.X, b.a)) {
                        zw1 zw1Var2 = photoViewer21.n4;
                        if (zw1Var2 != null) {
                            zw1Var2.Cc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer21.Y1.o()) {
                    ko koVar = photoViewer21.Y1.w;
                    float f2 = -photoViewer21.a2;
                    photoViewer21.a2 = f2;
                    cm.D3(f2, koVar, null);
                    uy0.APP_ERROR.a();
                    if (!ep7.s1(photoViewer21.X).N3() && ep7.s1(photoViewer21.X).q4.r1.f() > photoViewer21.Y1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.i0);
                        return;
                    }
                    return;
                }
                zw1 zw1Var3 = photoViewer21.n4;
                if (zw1Var3 != null && zw1Var3.a8() && ((f61Var = photoViewer21.n4.b2) == null || f61Var.O2 == null)) {
                    photoViewer21.i2();
                    return;
                } else {
                    photoViewer21.F1(true, 0, 0, false, false, false);
                    return;
                }
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.i9;
                photoViewer22.a.a(false, true);
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.i9;
                if (photoViewer23.H != null && (ps8Var = photoViewer23.d) != null) {
                    ps8Var.W();
                    photoViewer23.A(true, false);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.i9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.v1) {
                        if (photoViewer24.u8) {
                            TextureView textureView = photoViewer24.F2;
                            if (textureView instanceof xxc) {
                                xxc xxcVar = (xxc) textureView;
                                if (xxcVar.getVideoWidth() <= 0 || xxcVar.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr25 = PhotoViewer.i9;
                photoViewer25.J(-90.0f, false, null);
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.i9;
                photoViewer26.I();
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.i9;
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.v1) {
                        if (photoViewer27.u8) {
                            TextureView textureView2 = photoViewer27.F2;
                            if (textureView2 instanceof xxc) {
                                xxc xxcVar2 = (xxc) textureView2;
                                if (xxcVar2.getVideoWidth() <= 0 || xxcVar2.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr28 = PhotoViewer.i9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.v1) {
                            if (photoViewer28.u8) {
                                TextureView textureView3 = photoViewer28.F2;
                                if (textureView3 instanceof xxc) {
                                    xxc xxcVar3 = (xxc) textureView3;
                                    if (xxcVar3.getVideoWidth() <= 0 || xxcVar3.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr29 = PhotoViewer.i9;
                if (photoViewer29.r6 == null) {
                    hp8 hp8Var = new hp8(photoViewer29, (byte) 2);
                    if (!photoViewer29.M2) {
                        float stateOrientation = photoViewer29.U2 - photoViewer29.G1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            if (stateOrientation < 0.0f) {
                                stateOrientation += 360.0f;
                            } else {
                                stateOrientation = -(360.0f - stateOrientation);
                            }
                        }
                        photoViewer29.J(stateOrientation, photoViewer29.G1.b.getStateMirror(), hp8Var);
                        return;
                    }
                    hp8Var.run();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.i9;
                if (photoViewer30.w4 == 1) {
                    z73 z73Var = photoViewer30.G1.b;
                    l73 l73Var = z73Var.K;
                    if (l73Var.a.isInProgress() || l73Var.h || z73Var.a.i0) {
                        return;
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                return;
        }
    }
}
