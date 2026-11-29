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
public final class nc8 implements rfc {
    public final byte a;
    public final PhotoViewer b;

    public nc8(PhotoViewer photoViewer, byte b) {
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
                e6b e6bVar = (e6b) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((eq6) photoViewer.g7.get(photoViewer.O4)).i);
                    h6b h6bVar = photoViewer.o5;
                    h6bVar.M = true;
                    h6bVar.F = e6bVar;
                    Bitmap n = photoViewer.B4.n();
                    int i3 = photoViewer.B4.V;
                    e6b e6bVar2 = h6bVar.F;
                    if (e6bVar2 == null) {
                        e = h6bVar.J;
                    } else if (!isEmpty && n != null) {
                        e = h6bVar.f(n);
                    } else {
                        e = e6bVar2.e();
                    }
                    photoViewer.B4.f0(e);
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.s5.post(new hc8(photoViewer, (byte) 6));
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                d41.F(photoViewer.f0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.b2 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.d2);
                if ((photoViewer.M1.I0 instanceof tob) && max > 0) {
                    f = ((hm.q.y - max) - hm.L(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
                } else {
                    f = 0.0f;
                }
                ValueAnimator valueAnimator = photoViewer.y7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.y7 = null;
                }
                if (photoViewer.t4 != 3) {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.Y5, f);
                photoViewer.y7 = ofFloat;
                ofFloat.addUpdateListener(new fc8(photoViewer, (byte) 9));
                photoViewer.y7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.y7;
                r53 r53Var = r53.h;
                valueAnimator2.setInterpolator(r53Var);
                photoViewer.y7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fc8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                pz7 pz7Var = photoViewer.M1.b1;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pz7Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.S0, property, Math.min(0, hm.L(40.0f) + i));
                f7 f7Var = photoViewer.M1.V0;
                Property property2 = View.ALPHA;
                if (max > hm.L(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f7Var, property2, f2);
                kx7 kx7Var = photoViewer.M1.q0;
                if (max > hm.L(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kx7Var, property2, f3);
                px7 px7Var = photoViewer.M1.r0;
                if (max > hm.L(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(px7Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(r53Var);
                animatorSet2.start();
                re8 re8Var = photoViewer.M1;
                ux7 ux7Var = re8Var.k1;
                if (ux7Var != null) {
                    if (re8Var.b2) {
                        ux7Var.a(2131231517);
                    } else if (re8Var.a2) {
                        ux7Var.a(2131231509);
                    } else {
                        ux7Var.a(2131232048);
                    }
                }
                TextView textView = re8Var.o1;
                if (!re8Var.b2 && !re8Var.a2) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                hm.O3(1.0f, textView, z, z2);
                ImageView imageView = re8Var.m1;
                if (!re8Var.b2 && !re8Var.a2) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                hm.O3(1.0f, imageView, z3, z2);
                TextView textView2 = re8Var.q1;
                if (!re8Var.b2 && !re8Var.a2) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                hm.O3(1.0f, textView2, z4, z2);
                TextView textView3 = re8Var.p1;
                if (!re8Var.b2 && !re8Var.a2) {
                    z5 = z2;
                }
                hm.O3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                mic micVar = photoViewer.G2;
                if (micVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    micVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        hm.d3(new hc8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.Y8 = true;
                        photoViewer.q(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    return;
                }
                return;
            case 4:
                lq6 lq6Var = (lq6) obj;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                if (!photoViewer.p5.b.R && (i2 = photoViewer.O4) >= 0 && i2 < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof lq6)) {
                    vf8 vf8Var = photoViewer.p5;
                    kv4 kv4Var = vf8Var.h;
                    if (kv4Var != null) {
                        kv4Var.dismiss();
                        vf8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.c(new l07(photoViewer, lq6Var, (lq6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.x0(), (byte) 20));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof lq6) {
                    ((lq6) obj2).x = num.intValue();
                } else if (obj2 instanceof pq6) {
                    ((pq6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.W1.setTimer(num.intValue());
                return;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.e9;
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, num2.intValue(), 0)));
                nc1 nc1Var = photoViewer.V1.N;
                if (nc1Var != null) {
                    nc1Var.setTranslationY((-num2.intValue()) - hm.L(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof lq6) {
                    ((lq6) obj3).x = num3.intValue();
                } else if (obj3 instanceof pq6) {
                    ((pq6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                nc1 nc1Var2 = photoViewer.W1.N;
                if (nc1Var2 != null) {
                    nc1Var2.setTranslationY(num4.intValue());
                    return;
                }
                return;
            case 9:
                Boolean bool = (Boolean) obj;
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer.u(0, false);
                return;
            default:
                Boolean bool2 = (Boolean) obj;
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.u(0, false);
                return;
        }
    }
}
