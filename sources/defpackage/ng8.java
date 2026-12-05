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
public final class ng8 implements fkc {
    public final byte a;
    public final PhotoViewer b;

    public ng8(PhotoViewer photoViewer, byte b) {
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
                pab pabVar = (pab) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((ps6) photoViewer.g7.get(photoViewer.O4)).i);
                    sab sabVar = photoViewer.o5;
                    sabVar.M = true;
                    sabVar.F = pabVar;
                    Bitmap n = photoViewer.B4.n();
                    int i3 = photoViewer.B4.V;
                    pab pabVar2 = sabVar.F;
                    if (pabVar2 == null) {
                        e = sabVar.J;
                    } else if (!isEmpty && n != null) {
                        e = sabVar.f(n);
                    } else {
                        e = pabVar2.e();
                    }
                    photoViewer.B4.f0(e);
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.s5.post(new hg8(photoViewer, (byte) 6));
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                c41.F(photoViewer.f0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.f2 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.h2);
                if ((photoViewer.M1.M0 instanceof dtb) && max > 0) {
                    f = ((pl.q.y - max) - pl.M(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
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
                ofFloat.addUpdateListener(new fg8(photoViewer, (byte) 9));
                photoViewer.y7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.y7;
                j63 j63Var = j63.h;
                valueAnimator2.setInterpolator(j63Var);
                photoViewer.y7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fg8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                m38 m38Var = photoViewer.M1.f1;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m38Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.W0, property, Math.min(0, pl.M(40.0f) + i));
                g7 g7Var = photoViewer.M1.Z0;
                Property property2 = View.ALPHA;
                if (max > pl.M(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(g7Var, property2, f2);
                i18 i18Var = photoViewer.M1.u0;
                if (max > pl.M(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(i18Var, property2, f3);
                n18 n18Var = photoViewer.M1.v0;
                if (max > pl.M(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(n18Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(j63Var);
                animatorSet2.start();
                ri8 ri8Var = photoViewer.M1;
                s18 s18Var = ri8Var.o1;
                if (s18Var != null) {
                    if (ri8Var.f2) {
                        s18Var.a(2131231519);
                    } else if (ri8Var.e2) {
                        s18Var.a(2131231511);
                    } else {
                        s18Var.a(2131232050);
                    }
                }
                TextView textView = ri8Var.s1;
                if (!ri8Var.f2 && !ri8Var.e2) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                pl.Q3(1.0f, textView, z, z2);
                ImageView imageView = ri8Var.q1;
                if (!ri8Var.f2 && !ri8Var.e2) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                pl.Q3(1.0f, imageView, z3, z2);
                TextView textView2 = ri8Var.u1;
                if (!ri8Var.f2 && !ri8Var.e2) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                pl.Q3(1.0f, textView2, z4, z2);
                TextView textView3 = ri8Var.t1;
                if (!ri8Var.f2 && !ri8Var.e2) {
                    z5 = z2;
                }
                pl.Q3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                bnc bncVar = photoViewer.G2;
                if (bncVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    bncVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        pl.f3(new hg8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.Y8 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    return;
                }
                return;
            case 4:
                ws6 ws6Var = (ws6) obj;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                if (!photoViewer.p5.b.R && (i2 = photoViewer.O4) >= 0 && i2 < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof ws6)) {
                    wj8 wj8Var = photoViewer.p5;
                    kx4 kx4Var = wj8Var.h;
                    if (kx4Var != null) {
                        kx4Var.dismiss();
                        wj8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.b(new w27(photoViewer, ws6Var, (ws6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.x0(), (byte) 21));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof ws6) {
                    ((ws6) obj2).x = num.intValue();
                } else if (obj2 instanceof at6) {
                    ((at6) obj2).x = num.intValue();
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * a10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-a10.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-a10.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-a10.d(46.0f, num2.intValue(), 0)));
                mc1 mc1Var = photoViewer.V1.N;
                if (mc1Var != null) {
                    mc1Var.setTranslationY((-num2.intValue()) - pl.M(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof ws6) {
                    ((ws6) obj3).x = num3.intValue();
                } else if (obj3 instanceof at6) {
                    ((at6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                mc1 mc1Var2 = photoViewer.W1.N;
                if (mc1Var2 != null) {
                    mc1Var2.setTranslationY(num4.intValue());
                    return;
                }
                return;
            case 9:
                Boolean bool = (Boolean) obj;
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer.v(0, false);
                return;
            default:
                Boolean bool2 = (Boolean) obj;
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.v(0, false);
                return;
        }
    }
}
