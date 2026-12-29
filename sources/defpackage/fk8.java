package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class fk8 implements ubf {
    public final byte a;
    public final PhotoViewer b;

    public fk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void a(Object obj) {
        Bitmap e;
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        String[] strArr;
        byte b = this.a;
        boolean z5 = true;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                cdb cdbVar = (cdb) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((uv6) photoViewer.j7.get(photoViewer.R4)).i);
                    fdb fdbVar = photoViewer.r5;
                    fdbVar.P = true;
                    fdbVar.I = cdbVar;
                    Bitmap m = photoViewer.E4.m();
                    int i3 = photoViewer.E4.Y;
                    cdb cdbVar2 = fdbVar.I;
                    if (cdbVar2 == null) {
                        e = fdbVar.M;
                    } else if (!isEmpty && m != null) {
                        e = fdbVar.f(m);
                    } else {
                        e = cdbVar2.e();
                    }
                    photoViewer.E4.d0(e);
                    photoViewer.v5.setUndoCutState(true);
                    photoViewer.l2(true, true);
                    photoViewer.v5.post(new zj8(photoViewer, (byte) 8));
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                v41.F(photoViewer.i0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.P1.Q1 = photoViewer.O1.c();
                photoViewer.i0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.P1.S1);
                if ((photoViewer.P1.w0 instanceof pje) && max > 0) {
                    f = ((nm.q.y - max) - nm.M(80.0f)) - photoViewer.P1.getSelectedEntityBottom();
                } else {
                    f = 0.0f;
                }
                ValueAnimator valueAnimator = photoViewer.G7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.G7 = null;
                }
                if (photoViewer.w4 != 3) {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.b6, f);
                photoViewer.G7 = ofFloat;
                ofFloat.addUpdateListener(new xj8(photoViewer, (byte) 9));
                photoViewer.G7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.G7;
                i63 i63Var = i63.h;
                valueAnimator2.setInterpolator(i63Var);
                photoViewer.G7.start();
                AnimatorSet animatorSet = photoViewer.N1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new xj8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.N1 = animatorSet2;
                t78 t78Var = photoViewer.P1.P0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(t78Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.P1.G0, property, Math.min(0, nm.M(40.0f) + i));
                f7 f7Var = photoViewer.P1.J0;
                Property property2 = View.ALPHA;
                if (max > nm.M(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f7Var, property2, f2);
                q58 q58Var = photoViewer.P1.e0;
                if (max > nm.M(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(q58Var, property2, f3);
                u58 u58Var = photoViewer.P1.f0;
                if (max > nm.M(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(u58Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(i63Var);
                animatorSet2.start();
                jm8 jm8Var = photoViewer.P1;
                z58 z58Var = jm8Var.Y0;
                if (z58Var != null) {
                    if (jm8Var.Q1) {
                        z58Var.a(2131231522);
                    } else if (jm8Var.P1) {
                        z58Var.a(2131231514);
                    } else {
                        z58Var.a(2131232057);
                    }
                }
                TextView textView = jm8Var.d1;
                if (!jm8Var.Q1 && !jm8Var.P1) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                nm.T3(1.0f, textView, z, z2);
                ImageView imageView = jm8Var.a1;
                if (!jm8Var.Q1 && !jm8Var.P1) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                nm.T3(1.0f, imageView, z3, z2);
                TextView textView2 = jm8Var.f1;
                if (!jm8Var.Q1 && !jm8Var.P1) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                nm.T3(1.0f, textView2, z4, z2);
                TextView textView3 = jm8Var.e1;
                if (!jm8Var.Q1 && !jm8Var.P1) {
                    z5 = z2;
                }
                nm.T3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                yff yffVar = photoViewer.J2;
                if (yffVar != null && photoViewer.F2 != null) {
                    if (photoViewer.O3) {
                        photoViewer.J3 = (byte) 2;
                    }
                    yffVar.z0(null);
                    photoViewer.J2.z0(photoViewer.F2);
                    photoViewer.F2.setVisibility(0);
                    photoViewer.I3 = false;
                    photoViewer.i0.invalidate();
                    if (photoViewer.J2.c0()) {
                        nm.i3(new zj8(photoViewer, (byte) 20), 500L);
                    } else {
                        photoViewer.g9 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    return;
                }
                return;
            case 4:
                bw6 bw6Var = (bw6) obj;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                if (!photoViewer.s5.b.U && (i2 = photoViewer.R4) >= 0 && i2 < photoViewer.j7.size() && (photoViewer.j7.get(photoViewer.R4) instanceof bw6)) {
                    mn8 mn8Var = photoViewer.s5;
                    lz4 lz4Var = mn8Var.h;
                    if (lz4Var != null) {
                        lz4Var.dismiss();
                        mn8Var.h = null;
                    }
                    photoViewer.s5.b.setLoading(true);
                    Utilities.e.b(new f57(photoViewer, bw6Var, (bw6) photoViewer.j7.get(photoViewer.R4), PhotoViewer.y0(), (byte) 23));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                Object obj2 = photoViewer.j7.get(photoViewer.R4);
                if (obj2 instanceof bw6) {
                    ((bw6) obj2).x = num.intValue();
                } else if (obj2 instanceof fw6) {
                    ((fw6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Z1.setTimer(num.intValue());
                return;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.m9;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, num2.intValue(), 0)));
                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, num2.intValue(), 0)));
                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, num2.intValue(), 0)));
                bd1 bd1Var = photoViewer.Y1.Q;
                if (bd1Var != null) {
                    bd1Var.setTranslationY((-num2.intValue()) - nm.M(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                Object obj3 = photoViewer.j7.get(photoViewer.R4);
                if (obj3 instanceof bw6) {
                    ((bw6) obj3).x = num3.intValue();
                } else if (obj3 instanceof fw6) {
                    ((fw6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Y1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                bd1 bd1Var2 = photoViewer.Z1.Q;
                if (bd1Var2 != null) {
                    bd1Var2.setTranslationY(num4.intValue());
                    return;
                }
                return;
            case 9:
                Boolean bool = (Boolean) obj;
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer.v(0, false);
                return;
            case 10:
                Boolean bool2 = (Boolean) obj;
                Drawable[] drawableArr11 = PhotoViewer.m9;
                photoViewer.v(0, false);
                return;
            default:
                String str = (String) obj;
                Drawable[] drawableArr12 = PhotoViewer.m9;
                photoViewer.s0.p();
                bgf bgfVar = photoViewer.o7;
                if (bgfVar != null) {
                    String d = bgf.d();
                    bgfVar.c();
                    bgf.i(str);
                    bgfVar.a(true);
                    uhb uhbVar = bgfVar.b;
                    if (uhbVar != null && str != null && (strArr = bgfVar.i) != null) {
                        bgfVar.j.h = new p1b(bgfVar, strArr, d, uhbVar, (byte) 28);
                    }
                    bgfVar.a.a();
                    return;
                }
                return;
        }
    }
}
