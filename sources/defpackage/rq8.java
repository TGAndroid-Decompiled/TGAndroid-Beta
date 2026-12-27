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
public final class rq8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public rq8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        rle rleVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        mt8 mt8Var;
        z61 z61Var;
        vh7 vh7Var;
        kk7 b;
        yt8 yt8Var;
        float f = 1.0f;
        boolean z = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.e();
                photoViewer.p2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (photoViewer2.M1.a()) {
                    Activity activity = photoViewer2.H;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.z2, activity);
                        alertDialog$Builder.a.X = qo6.M0(2131751328, "DiscardChanges");
                        alertDialog$Builder.a.V = qo6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(qo6.M0(2131747396, "OK"), new xq8(photoViewer2));
                        alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                        photoViewer2.c2(alertDialog$Builder);
                        return;
                    }
                    return;
                }
                photoViewer2.p2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer3.i8 = photoViewer3.k8;
                photoViewer3.N();
                photoViewer3.i2(false);
                photoViewer3.y1(2);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                Object obj = photoViewer4.j7.get(photoViewer4.R4);
                if (obj instanceof m17) {
                    ((m17) obj).s = photoViewer4.m0();
                }
                photoViewer4.i2(false);
                photoViewer4.y1(2);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                vh7 vh7Var2 = photoViewer5.V4;
                if (vh7Var2 != null && vh7Var2.C4()) {
                    e eVar = photoViewer5.o4;
                    if (eVar instanceof rx1) {
                        ((rx1) eVar).ja(photoViewer5.V4, false, true);
                    }
                    photoViewer5.B(true, false);
                    String str = photoViewer5.V4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = photoViewer5.I;
                        }
                        g31.t(context, Uri.parse(str), true, false, false, null, null, false, kq7.w1(photoViewer5.X).r4.R2.f, false, false);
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
                photoViewer6.p2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer7.x5.m(false, true);
                photoViewer7.y5.m(false, true);
                photoViewer7.e();
                photoViewer7.p2(0);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer8.G1(false, 0, 0, false, false, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                photoViewer9.p2(5);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer10.z();
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                if (!photoViewer11.s5.b.U && (i = photoViewer11.R4) >= 0 && i < photoViewer11.j7.size() && (photoViewer11.j7.get(photoViewer11.R4) instanceof t17)) {
                    t17 t17Var = (t17) photoViewer11.j7.get(photoViewer11.R4);
                    long time = photoViewer11.s5.getTime();
                    String y0 = PhotoViewer.y0();
                    photoViewer11.s5.b.setLoading(true);
                    Utilities.e.b(new sn7(photoViewer11, y0, t17Var, time, (byte) 28));
                    return;
                }
                return;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.i9;
                if (!photoViewer12.L0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.l1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            ((ns5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final ns5 ns5Var = new ns5(photoViewer12.H, 3);
                        ns5Var.r(true);
                        ns5Var.v(qo6.M0(2131751132, null));
                        ns5Var.h = ns5.a(ns5Var.getText(), ns5Var.getTextPaint());
                        ns5Var.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
                        ns5Var.p(0.0f, 22.0f);
                        ns5Var.u0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                ns5 ns5Var2 = ns5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.i9;
                                        ArrayList arrayList2 = photoViewer13.l1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(ns5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.i9;
                                        ArrayList arrayList3 = photoViewer13.l1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(ns5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.m1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(ns5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer12.l1 == null) {
                            photoViewer12.l1 = new ArrayList();
                        }
                        photoViewer12.i0.addView(ns5Var, tzg.e(-1, 200, 83));
                        photoViewer12.l1.add(ns5Var);
                        ns5Var.y();
                    }
                    photoViewer12.K2();
                    photoViewer12.Q2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.R0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            return;
                        }
                    }
                    Object obj3 = photoViewer12.j7.get(photoViewer12.R4);
                    if (obj3 instanceof m17) {
                        ((m17) obj3).s = photoViewer12.m0();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.i9;
                boolean V0 = photoViewer13.V0();
                boolean z2 = !V0;
                int i5 = photoViewer13.R4;
                if (i5 >= 0 && i5 < photoViewer13.j7.size()) {
                    Object obj4 = photoViewer13.j7.get(photoViewer13.R4);
                    if (obj4 instanceof t17) {
                        ((t17) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        pxa.e1 = V0;
                        edit.putBoolean("photoLiveDefault", V0).apply();
                        yt8 yt8Var2 = photoViewer13.d;
                        if (yt8Var2 != null) {
                            yt8Var2.m();
                        }
                    }
                }
                photoViewer13.j1.a(!photoViewer13.V0(), true);
                ViewPropertyAnimator animate = photoViewer13.c8.animate();
                if (photoViewer13.V0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer13.V0() && (rleVar = photoViewer13.J2) != null) {
                    rleVar.f0();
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
                    ((ns5) obj5).f(true);
                }
                final ns5 ns5Var2 = new ns5(photoViewer13.H, 3);
                if (photoViewer13.V0()) {
                    i2 = 2131748475;
                } else {
                    i2 = 2131748474;
                }
                ns5Var2.v(an.X2(qo6.M0(i2, null)));
                ns5Var2.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(6.0f));
                ns5Var2.p(0.0f, 28.0f);
                ns5Var2.u0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ns5 ns5Var22 = ns5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.i9;
                                ArrayList arrayList22 = photoViewer132.l1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(ns5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.i9;
                                ArrayList arrayList3 = photoViewer132.l1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(ns5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.m1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(ns5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer13.i0.addView(ns5Var2, tzg.e(-1, 200, 83));
                photoViewer13.l1.add(ns5Var2);
                photoViewer13.m1.add(ns5Var2);
                ns5Var2.y();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.i9;
                if (photoViewer14.d != null && !photoViewer14.L0()) {
                    photoViewer14.d.n();
                    photoViewer14.B(true, false);
                    return;
                }
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.i9;
                if (photoViewer15.d != null && !photoViewer15.L0()) {
                    photoViewer15.d.n();
                    photoViewer15.B(true, false);
                    return;
                }
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.i9;
                if (!photoViewer16.F7) {
                    mt8 mt8Var2 = photoViewer16.v5;
                    if (!mt8Var2.U && mt8Var2.r0 != 1 && (i3 = photoViewer16.R4) >= 0 && i3 < photoViewer16.j7.size() && !photoViewer16.r5.c0) {
                        m17 m17Var = (m17) photoViewer16.j7.get(photoViewer16.R4);
                        boolean isEmpty = TextUtils.isEmpty(m17Var.i);
                        boolean z3 = !isEmpty;
                        mt8 mt8Var3 = photoViewer16.v5;
                        byte b2 = mt8Var3.r0;
                        if (b2 == 0) {
                            mt8Var3.setCancelState(true);
                            umb umbVar = photoViewer16.r5;
                            m82 m82Var = new m82(photoViewer16, z3, m17Var, (byte) 3);
                            umbVar.getClass();
                            umbVar.setOnClickListener(new n69(umbVar, m82Var, (byte) 26));
                            TextView textView = umbVar.Q;
                            textView.setText(qo6.M0(2131745231, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(d93.h).start();
                            ValueAnimator valueAnimator = umbVar.R;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            umbVar.U = umbVar.V;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            umbVar.R = ofFloat;
                            ofFloat.addUpdateListener(new fga(umbVar, (byte) 26));
                            umbVar.R.setRepeatCount(-1);
                            umbVar.R.setRepeatMode(1);
                            umbVar.R.setDuration(2400L);
                            umbVar.R.setInterpolator(new LinearInterpolator());
                            umbVar.R.start();
                            photoViewer16.i0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            mt8Var3.setCutOutState(true);
                            photoViewer16.h2(false, true);
                            photoViewer16.r5.g();
                            photoViewer16.i0.invalidate();
                            return;
                        } else {
                            photoViewer16.r5.l();
                            photoViewer16.r5.getThanosEffect();
                            umb umbVar2 = photoViewer16.r5;
                            umbVar2.P = false;
                            umbVar2.I = null;
                            ImageReceiver imageReceiver = photoViewer16.E4;
                            if (isEmpty || (bitmap = umbVar2.O) == null) {
                                bitmap = umbVar2.M;
                            }
                            imageReceiver.e0(bitmap);
                            photoViewer16.v5.setCutOutState(true);
                            photoViewer16.h2(false, true);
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
                umb umbVar3 = photoViewer17.r5;
                if (umbVar3 != null) {
                    umbVar3.setOutlineVisible(false);
                }
                photoViewer17.Q1 = true;
                at8 at8Var = photoViewer17.R1;
                if (at8Var != null) {
                    at8Var.setEraser(true);
                }
                photoViewer17.p2(4);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.i9;
                photoViewer18.x5.m(false, true);
                photoViewer18.y5.m(true, true);
                umb umbVar4 = photoViewer18.r5;
                if (umbVar4 != null) {
                    umbVar4.setOutlineVisible(false);
                }
                photoViewer18.Q1 = false;
                at8 at8Var2 = photoViewer18.R1;
                if (at8Var2 != null) {
                    at8Var2.setEraser(false);
                }
                photoViewer18.p2(4);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.i9;
                at8 at8Var3 = photoViewer19.R1;
                if (at8Var3 != null) {
                    lde ldeVar = at8Var3.b;
                    if (ldeVar.a()) {
                        ldeVar.c();
                        return;
                    }
                }
                photoViewer19.p2(0);
                photoViewer19.r5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((m17) photoViewer19.j7.get(photoViewer19.R4)).i);
                umb umbVar5 = photoViewer19.r5;
                if (umbVar5 != null && !umbVar5.K) {
                    umbVar5.P = false;
                    umbVar5.I = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.E4;
                if (isEmpty2 || (bitmap2 = umbVar5.O) == null) {
                    bitmap2 = umbVar5.M;
                }
                imageReceiver2.e0(bitmap2);
                umb umbVar6 = photoViewer19.r5;
                if (umbVar6 == null || !umbVar6.K) {
                    photoViewer19.v5.setCutOutState(true);
                }
                photoViewer19.l2(true, true);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.i9;
                if (photoViewer20.r5 != null) {
                    photoViewer20.A5.m(!mt8Var.x0, true);
                    umb umbVar7 = photoViewer20.r5;
                    if (!photoViewer20.A5.x0 || photoViewer20.x5.x0 || photoViewer20.y5.x0) {
                        z = false;
                    }
                    umbVar7.setOutlineVisible(z);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.i9;
                rx1 rx1Var = photoViewer21.n4;
                if (rx1Var != null && (vh7Var = rx1Var.M5) != null && vh7Var.D5() && !yg2.z(photoViewer21.X, 24, vh7.E0(photoViewer21.n4.M5.k))) {
                    if (photoViewer21.o4 == null || (b = photoViewer21.n4.D5) == null) {
                        b = kk7.b(photoViewer21.n4.M5.k.suggested_post);
                    }
                    if (!sgb.R(photoViewer21.X, b.a)) {
                        rx1 rx1Var2 = photoViewer21.n4;
                        if (rx1Var2 != null) {
                            rx1Var2.Lc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer21.Y1.o()) {
                    ip ipVar = photoViewer21.Y1.w;
                    float f2 = -photoViewer21.a2;
                    photoViewer21.a2 = f2;
                    an.F3(f2, ipVar, null);
                    oz0.APP_ERROR.a();
                    if (!kq7.w1(photoViewer21.X).T3() && kq7.w1(photoViewer21.X).r4.y1.f() > photoViewer21.Y1.getCodePointCount()) {
                        photoViewer21.d2(photoViewer21.i0);
                        return;
                    }
                    return;
                }
                rx1 rx1Var3 = photoViewer21.n4;
                if (rx1Var3 != null && rx1Var3.f8() && ((z61Var = photoViewer21.n4.c2) == null || z61Var.O2 == null)) {
                    photoViewer21.j2();
                    return;
                } else {
                    photoViewer21.G1(true, 0, 0, false, false, false);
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
                if (photoViewer23.H != null && (yt8Var = photoViewer23.d) != null) {
                    yt8Var.W();
                    photoViewer23.B(true, false);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.i9;
                photoViewer24.m();
                if (!photoViewer24.L0()) {
                    if (photoViewer24.v1) {
                        if (photoViewer24.u8) {
                            TextureView textureView = photoViewer24.F2;
                            if (textureView instanceof oje) {
                                oje ojeVar = (oje) textureView;
                                if (ojeVar.getVideoWidth() <= 0 || ojeVar.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer24.p2(1);
                    return;
                }
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.i9;
                photoViewer25.K(-90.0f, false, null);
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.i9;
                photoViewer26.J();
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.i9;
                photoViewer27.m();
                if (!photoViewer27.L0()) {
                    if (photoViewer27.v1) {
                        if (photoViewer27.u8) {
                            TextureView textureView2 = photoViewer27.F2;
                            if (textureView2 instanceof oje) {
                                oje ojeVar2 = (oje) textureView2;
                                if (ojeVar2.getVideoWidth() <= 0 || ojeVar2.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer27.p2(3);
                    return;
                }
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.i9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.m();
                    if (!photoViewer28.L0()) {
                        if (photoViewer28.v1) {
                            if (photoViewer28.u8) {
                                TextureView textureView3 = photoViewer28.F2;
                                if (textureView3 instanceof oje) {
                                    oje ojeVar3 = (oje) textureView3;
                                    if (ojeVar3.getVideoWidth() <= 0 || ojeVar3.getVideoHeight() <= 0) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        photoViewer28.p2(2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.i9;
                if (photoViewer29.r6 == null) {
                    qq8 qq8Var = new qq8(photoViewer29, (byte) 2);
                    if (!photoViewer29.M2) {
                        float stateOrientation = photoViewer29.U2 - photoViewer29.G1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            if (stateOrientation < 0.0f) {
                                stateOrientation += 360.0f;
                            } else {
                                stateOrientation = -(360.0f - stateOrientation);
                            }
                        }
                        photoViewer29.K(stateOrientation, photoViewer29.G1.b.getStateMirror(), qq8Var);
                        return;
                    }
                    qq8Var.run();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.i9;
                if (photoViewer30.w4 == 1) {
                    u83 u83Var = photoViewer30.G1.b;
                    g83 g83Var = u83Var.K;
                    if (g83Var.a.isInProgress() || g83Var.h || u83Var.a.i0) {
                        return;
                    }
                }
                photoViewer30.e();
                photoViewer30.p2(0);
                return;
        }
    }
}
