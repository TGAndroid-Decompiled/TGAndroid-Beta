package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
public final class df8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public df8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        qab qabVar;
        String C;
        String C2;
        boolean z;
        String H0;
        int i;
        int i2;
        bof bofVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        zh8 zh8Var;
        l51 l51Var;
        z77 z77Var;
        ha7 b;
        ki8 ki8Var;
        float f = 1.0f;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.e();
                photoViewer.p2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (photoViewer2.M1.a()) {
                    Activity activity = photoViewer2.H;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.z2, activity);
                        alertDialog$Builder.a.X = rf6.M0(2131751328, "DiscardChanges");
                        alertDialog$Builder.a.V = rf6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(rf6.M0(2131747363, "OK"), new lf8(photoViewer2));
                        alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                        photoViewer2.c2(alertDialog$Builder);
                        return;
                    }
                    return;
                }
                photoViewer2.p2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                dof dofVar = photoViewer3.o7;
                if (dofVar != null && dofVar.d && LocalTranslate.h() && (qabVar = dofVar.b) != null && qabVar.C() != null) {
                    rlf rlfVar = photoViewer3.v7;
                    qab qabVar2 = photoViewer3.o7.b;
                    if (qabVar2 == null) {
                        C = null;
                    } else {
                        C = qabVar2.C();
                    }
                    dof dofVar2 = photoViewer3.o7;
                    dofVar2.getClass();
                    String d = dof.d();
                    qab qabVar3 = dofVar2.b;
                    if (qabVar3 == null) {
                        C2 = null;
                    } else {
                        C2 = qabVar3.C();
                    }
                    if (d == null || d.equals(C2)) {
                        d = null;
                    }
                    rlfVar.a = C;
                    ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) rlfVar.f;
                    cf6.q();
                    LinearLayout linearLayout = (LinearLayout) rlfVar.c;
                    linearLayout.removeAllViews();
                    LinearLayout linearLayout2 = (LinearLayout) rlfVar.d;
                    linearLayout2.removeAllViews();
                    mk3 mk3Var = (mk3) rlfVar.e;
                    mk3Var.scrollTo(0, 0);
                    ArrayList arrayList = (ArrayList) rlfVar.i;
                    arrayList.clear();
                    ArrayList arrayList2 = (ArrayList) rlfVar.j;
                    arrayList2.clear();
                    c8 a = rlfVar.a(linearLayout, rf6.M0(2131743002, null));
                    if (d == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a.d(-328966, -328966);
                    int i4 = 268435455;
                    a.setSelectorColor(268435455);
                    a.setChecked(z);
                    if (C == null) {
                        H0 = null;
                    } else {
                        H0 = paf.H0(C, null, null);
                    }
                    if (H0 != null) {
                        a.setSubtext(paf.A0(H0));
                        TextView textView = a.b;
                        if (textView != null) {
                            textView.setPadding(0, 0, 0, 0);
                            a.setSubtextColor(-1711276033);
                        }
                    }
                    a.setOnClickListener(new p4f(rlfVar, (byte) 4));
                    FrameLayout frameLayout = new FrameLayout(contextThemeWrapper);
                    frameLayout.setMinimumWidth(pm.M(196.0f));
                    frameLayout.setBackgroundColor(-15198184);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, pm.M(8.0f));
                    if (rf6.a0) {
                        layoutParams.gravity = 5;
                    }
                    linearLayout.addView(frameLayout, layoutParams);
                    linearLayout.addView(mk3Var, new LinearLayout.LayoutParams(-1, -2));
                    String[] l0 = ute.l0(contextThemeWrapper, zhf.w0);
                    int length = l0.length;
                    int i5 = 0;
                    while (i5 < length) {
                        String str = l0[i5];
                        if (!str.equals(C)) {
                            String A0 = paf.A0(paf.H0(str, null, null));
                            c8 a2 = rlfVar.a(linearLayout2, A0);
                            paf.O0(a2, str, A0);
                            boolean equals = str.equals(d);
                            a2.d(-328966, -328966);
                            a2.setSelectorColor(i4);
                            a2.setChecked(equals);
                            a2.setOnClickListener(new kpe(rlfVar, str, (byte) 15));
                            arrayList.add(a2);
                            arrayList2.add(str);
                        }
                        i5++;
                        i4 = 268435455;
                    }
                    rlfVar.c();
                    photoViewer3.u7.b();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                Activity activity2 = photoViewer4.H;
                if (activity2 != null) {
                    photoViewer4.c4 = false;
                    photoViewer4.b4 = (byte) 1;
                    if (photoViewer4.a4 == -10) {
                        photoViewer4.a4 = activity2.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer4.H.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity3 = photoViewer4.H;
                    if (rotation == 3) {
                        activity3.setRequestedOrientation(8);
                    } else {
                        activity3.setRequestedOrientation(0);
                    }
                    photoViewer4.u2(false, false);
                    return;
                }
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                z77 z77Var2 = photoViewer5.V4;
                if (z77Var2 != null && z77Var2.E4()) {
                    e eVar = photoViewer5.o4;
                    if (eVar instanceof wu1) {
                        ((wu1) eVar).ja(photoViewer5.V4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str2 = photoViewer5.V4.T0;
                    if (str2 != null) {
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = photoViewer5.I;
                        }
                        j4h.t(context, Uri.parse(str2), true, false, false, null, null, false, gg7.w1(photoViewer5.X).r4.S2.f, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer6.m8 = photoViewer6.o8;
                photoViewer6.M();
                photoViewer6.i2(false);
                photoViewer6.y1(2);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.m9;
                photoViewer7.x5.m(false, true);
                photoViewer7.y5.m(false, true);
                photoViewer7.p2(0);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                photoViewer8.x5.m(false, true);
                photoViewer8.y5.m(false, true);
                photoViewer8.e();
                photoViewer8.p2(0);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                Object obj = photoViewer9.j7.get(photoViewer9.R4);
                if (obj instanceof xr6) {
                    ((xr6) obj).s = photoViewer9.k0();
                }
                photoViewer9.i2(false);
                photoViewer9.y1(2);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer10.G1(false, 0, 0, false, false, false);
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.m9;
                photoViewer11.z();
                return;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.m9;
                photoViewer12.p2(5);
                return;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.m9;
                if (!photoViewer13.s5.b.U && (i = photoViewer13.R4) >= 0 && i < photoViewer13.j7.size() && (photoViewer13.j7.get(photoViewer13.R4) instanceof ds6)) {
                    ds6 ds6Var = (ds6) photoViewer13.j7.get(photoViewer13.R4);
                    long time = photoViewer13.s5.getTime();
                    String w0 = PhotoViewer.w0();
                    photoViewer13.s5.b.setLoading(true);
                    Utilities.e.b(new dd7(photoViewer13, w0, ds6Var, time, (byte) 28));
                    return;
                }
                return;
            case 13:
                final PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.m9;
                if (!photoViewer14.K0()) {
                    photoViewer14.r = !photoViewer14.r;
                    ArrayList arrayList3 = photoViewer14.l1;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList3.get(i6);
                            i6++;
                            ((wj5) obj2).f(true);
                        }
                    }
                    if (photoViewer14.r) {
                        final wj5 wj5Var = new wj5(photoViewer14.H, 3);
                        wj5Var.r(true);
                        wj5Var.v(rf6.M0(2131751132, null));
                        wj5Var.h = wj5.a(wj5Var.getText(), wj5Var.getTextPaint());
                        wj5Var.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
                        wj5Var.p(0.0f, 22.0f);
                        wj5Var.u0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                wj5 wj5Var2 = wj5Var;
                                PhotoViewer photoViewer15 = photoViewer14;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr15 = PhotoViewer.m9;
                                        ArrayList arrayList4 = photoViewer15.l1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(wj5Var2);
                                        }
                                        ArrayList arrayList5 = photoViewer15.m1;
                                        if (arrayList5 != null) {
                                            arrayList5.remove(wj5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr16 = PhotoViewer.m9;
                                        ArrayList arrayList6 = photoViewer15.l1;
                                        if (arrayList6 != null) {
                                            arrayList6.remove(wj5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer14.l1 == null) {
                            photoViewer14.l1 = new ArrayList();
                        }
                        photoViewer14.i0.addView(wj5Var, g2i.e(-1, 200, 83));
                        photoViewer14.l1.add(wj5Var);
                        wj5Var.y();
                    }
                    photoViewer14.L2();
                    photoViewer14.R2();
                    if (photoViewer14.r) {
                        CheckBox checkBox = photoViewer14.R0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            return;
                        }
                    }
                    Object obj3 = photoViewer14.j7.get(photoViewer14.R4);
                    if (obj3 instanceof xr6) {
                        ((xr6) obj3).s = photoViewer14.k0();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                final PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.m9;
                boolean U0 = photoViewer15.U0();
                boolean z3 = !U0;
                int i7 = photoViewer15.R4;
                if (i7 >= 0 && i7 < photoViewer15.j7.size()) {
                    Object obj4 = photoViewer15.j7.get(photoViewer15.R4);
                    if (obj4 instanceof ds6) {
                        ((ds6) obj4).O = Boolean.valueOf(z3);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        oia.e1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        ki8 ki8Var2 = photoViewer15.d;
                        if (ki8Var2 != null) {
                            ki8Var2.m();
                        }
                    }
                }
                photoViewer15.j1.a(!photoViewer15.U0(), true);
                ViewPropertyAnimator animate = photoViewer15.g8.animate();
                if (photoViewer15.U0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer15.U0() && (bofVar = photoViewer15.J2) != null) {
                    bofVar.f0();
                }
                photoViewer15.i0.invalidate();
                if (photoViewer15.l1 == null) {
                    photoViewer15.l1 = new ArrayList();
                }
                if (photoViewer15.m1 == null) {
                    photoViewer15.m1 = new ArrayList();
                }
                ArrayList arrayList4 = photoViewer15.l1;
                int size2 = arrayList4.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj5 = arrayList4.get(i8);
                    i8++;
                    ((wj5) obj5).f(true);
                }
                final wj5 wj5Var2 = new wj5(photoViewer15.H, 3);
                if (photoViewer15.U0()) {
                    i2 = 2131748472;
                } else {
                    i2 = 2131748471;
                }
                wj5Var2.v(pm.X2(rf6.M0(i2, null)));
                wj5Var2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), pm.M(6.0f));
                wj5Var2.p(0.0f, 28.0f);
                wj5Var2.u0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        wj5 wj5Var22 = wj5Var2;
                        PhotoViewer photoViewer152 = photoViewer15;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr152 = PhotoViewer.m9;
                                ArrayList arrayList42 = photoViewer152.l1;
                                if (arrayList42 != null) {
                                    arrayList42.remove(wj5Var22);
                                }
                                ArrayList arrayList5 = photoViewer152.m1;
                                if (arrayList5 != null) {
                                    arrayList5.remove(wj5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr16 = PhotoViewer.m9;
                                ArrayList arrayList6 = photoViewer152.l1;
                                if (arrayList6 != null) {
                                    arrayList6.remove(wj5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer15.i0.addView(wj5Var2, g2i.e(-1, 200, 83));
                photoViewer15.l1.add(wj5Var2);
                photoViewer15.m1.add(wj5Var2);
                wj5Var2.y();
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.m9;
                if (photoViewer16.d != null && !photoViewer16.K0()) {
                    photoViewer16.d.n();
                    photoViewer16.A(true, false);
                    return;
                }
                return;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.m9;
                if (photoViewer17.d != null && !photoViewer17.K0()) {
                    photoViewer17.d.n();
                    photoViewer17.A(true, false);
                    return;
                }
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.m9;
                if (!photoViewer18.J7) {
                    zh8 zh8Var2 = photoViewer18.v5;
                    if (!zh8Var2.U && zh8Var2.r0 != 1 && (i3 = photoViewer18.R4) >= 0 && i3 < photoViewer18.j7.size() && !photoViewer18.r5.c0) {
                        xr6 xr6Var = (xr6) photoViewer18.j7.get(photoViewer18.R4);
                        boolean isEmpty = TextUtils.isEmpty(xr6Var.i);
                        boolean z4 = !isEmpty;
                        zh8 zh8Var3 = photoViewer18.v5;
                        byte b2 = zh8Var3.r0;
                        if (b2 == 0) {
                            zh8Var3.setCancelState(true);
                            e6b e6bVar = photoViewer18.r5;
                            j52 j52Var = new j52(photoViewer18, z4, xr6Var, (byte) 3);
                            e6bVar.getClass();
                            e6bVar.setOnClickListener(new su8(e6bVar, j52Var, (byte) 25));
                            TextView textView2 = e6bVar.Q;
                            textView2.setText(rf6.M0(2131745198, null));
                            textView2.animate().cancel();
                            textView2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(t43.h).start();
                            ValueAnimator valueAnimator = e6bVar.R;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            e6bVar.U = e6bVar.V;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            e6bVar.R = ofFloat;
                            ofFloat.addUpdateListener(new f2a(e6bVar, (byte) 26));
                            e6bVar.R.setRepeatCount(-1);
                            e6bVar.R.setRepeatMode(1);
                            e6bVar.R.setDuration(2400L);
                            e6bVar.R.setInterpolator(new LinearInterpolator());
                            e6bVar.R.start();
                            photoViewer18.i0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            zh8Var3.setCutOutState(true);
                            photoViewer18.h2(false, true);
                            photoViewer18.r5.g();
                            photoViewer18.i0.invalidate();
                            return;
                        } else {
                            photoViewer18.r5.l();
                            photoViewer18.r5.getThanosEffect();
                            e6b e6bVar2 = photoViewer18.r5;
                            e6bVar2.P = false;
                            e6bVar2.I = null;
                            ImageReceiver imageReceiver = photoViewer18.E4;
                            if (isEmpty || (bitmap = e6bVar2.O) == null) {
                                bitmap = e6bVar2.M;
                            }
                            imageReceiver.d0(bitmap);
                            photoViewer18.v5.setCutOutState(true);
                            photoViewer18.h2(false, true);
                            photoViewer18.e();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.m9;
                photoViewer19.x5.m(true, true);
                photoViewer19.y5.m(false, true);
                e6b e6bVar3 = photoViewer19.r5;
                if (e6bVar3 != null) {
                    e6bVar3.setOutlineVisible(false);
                }
                photoViewer19.Q1 = true;
                nh8 nh8Var = photoViewer19.R1;
                if (nh8Var != null) {
                    nh8Var.setEraser(true);
                }
                photoViewer19.p2(4);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.m9;
                photoViewer20.x5.m(false, true);
                photoViewer20.y5.m(true, true);
                e6b e6bVar4 = photoViewer20.r5;
                if (e6bVar4 != null) {
                    e6bVar4.setOutlineVisible(false);
                }
                photoViewer20.Q1 = false;
                nh8 nh8Var2 = photoViewer20.R1;
                if (nh8Var2 != null) {
                    nh8Var2.setEraser(false);
                }
                photoViewer20.p2(4);
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.m9;
                nh8 nh8Var3 = photoViewer21.R1;
                if (nh8Var3 != null) {
                    zff zffVar = nh8Var3.b;
                    if (zffVar.a()) {
                        zffVar.c();
                        return;
                    }
                }
                photoViewer21.p2(0);
                photoViewer21.r5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((xr6) photoViewer21.j7.get(photoViewer21.R4)).i);
                e6b e6bVar5 = photoViewer21.r5;
                if (e6bVar5 != null && !e6bVar5.K) {
                    e6bVar5.P = false;
                    e6bVar5.I = null;
                }
                ImageReceiver imageReceiver2 = photoViewer21.E4;
                if (isEmpty2 || (bitmap2 = e6bVar5.O) == null) {
                    bitmap2 = e6bVar5.M;
                }
                imageReceiver2.d0(bitmap2);
                e6b e6bVar6 = photoViewer21.r5;
                if (e6bVar6 == null || !e6bVar6.K) {
                    photoViewer21.v5.setCutOutState(true);
                }
                photoViewer21.l2(true, true);
                return;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.m9;
                if (photoViewer22.r5 != null) {
                    photoViewer22.A5.m(!zh8Var.x0, true);
                    e6b e6bVar7 = photoViewer22.r5;
                    if (!photoViewer22.A5.x0 || photoViewer22.x5.x0 || photoViewer22.y5.x0) {
                        z2 = false;
                    }
                    e6bVar7.setOutlineVisible(z2);
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.m9;
                wu1 wu1Var = photoViewer23.n4;
                if (wu1Var != null && (z77Var = wu1Var.M5) != null && z77Var.F5() && !gd2.z(photoViewer23.X, 24, z77.E0(photoViewer23.n4.M5.k))) {
                    if (photoViewer23.o4 == null || (b = photoViewer23.n4.D5) == null) {
                        b = ha7.b(photoViewer23.n4.M5.k.suggested_post);
                    }
                    if (!l0b.R(photoViewer23.X, b.a)) {
                        wu1 wu1Var2 = photoViewer23.n4;
                        if (wu1Var2 != null) {
                            wu1Var2.Nc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer23.Y1.o()) {
                    xo xoVar = photoViewer23.Y1.w;
                    float f2 = -photoViewer23.a2;
                    photoViewer23.a2 = f2;
                    pm.F3(f2, xoVar, null);
                    dy0.APP_ERROR.a();
                    if (!gg7.w1(photoViewer23.X).R3() && gg7.w1(photoViewer23.X).r4.z1.f() > photoViewer23.Y1.getCodePointCount()) {
                        photoViewer23.d2(photoViewer23.i0);
                        return;
                    }
                    return;
                }
                wu1 wu1Var3 = photoViewer23.n4;
                if (wu1Var3 != null && wu1Var3.f8() && ((l51Var = photoViewer23.n4.c2) == null || l51Var.O2 == null)) {
                    photoViewer23.j2();
                    return;
                } else {
                    photoViewer23.G1(true, 0, 0, false, false, false);
                    return;
                }
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.m9;
                photoViewer24.a.a(false, true);
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.m9;
                if (photoViewer25.H != null && (ki8Var = photoViewer25.d) != null) {
                    ki8Var.W();
                    photoViewer25.A(true, false);
                    return;
                }
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.m9;
                photoViewer26.m();
                if (!photoViewer26.K0()) {
                    if (photoViewer26.v1) {
                        if (photoViewer26.y8) {
                            TextureView textureView = photoViewer26.F2;
                            if (textureView instanceof xlf) {
                                xlf xlfVar = (xlf) textureView;
                                if (xlfVar.getVideoWidth() <= 0 || xlfVar.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer26.p2(1);
                    return;
                }
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.m9;
                photoViewer27.J(-90.0f, false, null);
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.m9;
                photoViewer28.I();
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.m9;
                photoViewer29.m();
                if (!photoViewer29.K0()) {
                    if (photoViewer29.v1) {
                        if (photoViewer29.y8) {
                            TextureView textureView2 = photoViewer29.F2;
                            if (textureView2 instanceof xlf) {
                                xlf xlfVar2 = (xlf) textureView2;
                                if (xlfVar2.getVideoWidth() <= 0 || xlfVar2.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer29.p2(3);
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.m9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer30.m();
                    if (!photoViewer30.K0()) {
                        if (photoViewer30.v1) {
                            if (photoViewer30.y8) {
                                TextureView textureView3 = photoViewer30.F2;
                                if (textureView3 instanceof xlf) {
                                    xlf xlfVar3 = (xlf) textureView3;
                                    if (xlfVar3.getVideoWidth() <= 0 || xlfVar3.getVideoHeight() <= 0) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        photoViewer30.p2(2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
