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
public final class ni8 implements d8f {
    public final byte a;
    public final PhotoViewer b;

    public ni8(PhotoViewer photoViewer, byte b) {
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
        byte b = this.a;
        boolean z5 = true;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                jbb jbbVar = (jbb) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((ou6) photoViewer.j7.get(photoViewer.R4)).i);
                    mbb mbbVar = photoViewer.r5;
                    mbbVar.P = true;
                    mbbVar.I = jbbVar;
                    Bitmap m = photoViewer.E4.m();
                    int i3 = photoViewer.E4.Y;
                    jbb jbbVar2 = mbbVar.I;
                    if (jbbVar2 == null) {
                        e = mbbVar.M;
                    } else if (!isEmpty && m != null) {
                        e = mbbVar.f(m);
                    } else {
                        e = jbbVar2.e();
                    }
                    photoViewer.E4.d0(e);
                    photoViewer.v5.setUndoCutState(true);
                    photoViewer.l2(true, true);
                    photoViewer.v5.post(new hi8(photoViewer, (byte) 6));
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                u41.F(photoViewer.i0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.P1.Q1 = photoViewer.O1.c();
                photoViewer.i0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.P1.S1);
                if ((photoViewer.P1.w0 instanceof tge) && max > 0) {
                    f = ((nm.q.y - max) - nm.M(80.0f)) - photoViewer.P1.getSelectedEntityBottom();
                } else {
                    f = 0.0f;
                }
                ValueAnimator valueAnimator = photoViewer.C7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.C7 = null;
                }
                if (photoViewer.w4 != 3) {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.b6, f);
                photoViewer.C7 = ofFloat;
                ofFloat.addUpdateListener(new fi8(photoViewer, (byte) 9));
                photoViewer.C7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.C7;
                h63 h63Var = h63.h;
                valueAnimator2.setInterpolator(h63Var);
                photoViewer.C7.start();
                AnimatorSet animatorSet = photoViewer.N1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fi8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.N1 = animatorSet2;
                b68 b68Var = photoViewer.P1.P0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(b68Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.P1.G0, property, Math.min(0, nm.M(40.0f) + i));
                f7 f7Var = photoViewer.P1.J0;
                Property property2 = View.ALPHA;
                if (max > nm.M(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f7Var, property2, f2);
                x38 x38Var = photoViewer.P1.e0;
                if (max > nm.M(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(x38Var, property2, f3);
                b48 b48Var = photoViewer.P1.f0;
                if (max > nm.M(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(b48Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(h63Var);
                animatorSet2.start();
                rk8 rk8Var = photoViewer.P1;
                g48 g48Var = rk8Var.Y0;
                if (g48Var != null) {
                    if (rk8Var.Q1) {
                        g48Var.a(2131231522);
                    } else if (rk8Var.P1) {
                        g48Var.a(2131231514);
                    } else {
                        g48Var.a(2131232057);
                    }
                }
                TextView textView = rk8Var.d1;
                if (!rk8Var.Q1 && !rk8Var.P1) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                nm.T3(1.0f, textView, z, z2);
                ImageView imageView = rk8Var.a1;
                if (!rk8Var.Q1 && !rk8Var.P1) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                nm.T3(1.0f, imageView, z3, z2);
                TextView textView2 = rk8Var.f1;
                if (!rk8Var.Q1 && !rk8Var.P1) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                nm.T3(1.0f, textView2, z4, z2);
                TextView textView3 = rk8Var.e1;
                if (!rk8Var.Q1 && !rk8Var.P1) {
                    z5 = z2;
                }
                nm.T3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                ccf ccfVar = photoViewer.J2;
                if (ccfVar != null && photoViewer.F2 != null) {
                    if (photoViewer.O3) {
                        photoViewer.J3 = (byte) 2;
                    }
                    ccfVar.z0(null);
                    photoViewer.J2.z0(photoViewer.F2);
                    photoViewer.F2.setVisibility(0);
                    photoViewer.I3 = false;
                    photoViewer.i0.invalidate();
                    if (photoViewer.J2.c0()) {
                        nm.i3(new hi8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.c9 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    return;
                }
                return;
            case 4:
                uu6 uu6Var = (uu6) obj;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                if (!photoViewer.s5.b.U && (i2 = photoViewer.R4) >= 0 && i2 < photoViewer.j7.size() && (photoViewer.j7.get(photoViewer.R4) instanceof uu6)) {
                    ul8 ul8Var = photoViewer.s5;
                    kz4 kz4Var = ul8Var.h;
                    if (kz4Var != null) {
                        kz4Var.dismiss();
                        ul8Var.h = null;
                    }
                    photoViewer.s5.b.setLoading(true);
                    Utilities.e.b(new t47(photoViewer, uu6Var, (uu6) photoViewer.j7.get(photoViewer.R4), PhotoViewer.y0(), (byte) 21));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                Object obj2 = photoViewer.j7.get(photoViewer.R4);
                if (obj2 instanceof uu6) {
                    ((uu6) obj2).x = num.intValue();
                } else if (obj2 instanceof yu6) {
                    ((yu6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Z1.setTimer(num.intValue());
                return;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, num2.intValue(), 0)));
                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, num2.intValue(), 0)));
                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, num2.intValue(), 0)));
                ad1 ad1Var = photoViewer.Y1.Q;
                if (ad1Var != null) {
                    ad1Var.setTranslationY((-num2.intValue()) - nm.M(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                Object obj3 = photoViewer.j7.get(photoViewer.R4);
                if (obj3 instanceof uu6) {
                    ((uu6) obj3).x = num3.intValue();
                } else if (obj3 instanceof yu6) {
                    ((yu6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Y1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                ad1 ad1Var2 = photoViewer.Z1.Q;
                if (ad1Var2 != null) {
                    ad1Var2.setTranslationY(num4.intValue());
                    return;
                }
                return;
            case 9:
                Boolean bool = (Boolean) obj;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer.v(0, false);
                return;
            default:
                Boolean bool2 = (Boolean) obj;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                photoViewer.v(0, false);
                return;
        }
    }
}
