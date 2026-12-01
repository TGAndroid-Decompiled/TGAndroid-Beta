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
public final class le8 implements phc {
    public final byte a;
    public final PhotoViewer b;

    public le8(PhotoViewer photoViewer, byte b) {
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
                f8b f8bVar = (f8b) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((kr6) photoViewer.g7.get(photoViewer.O4)).i);
                    i8b i8bVar = photoViewer.o5;
                    i8bVar.M = true;
                    i8bVar.F = f8bVar;
                    Bitmap n = photoViewer.B4.n();
                    int i3 = photoViewer.B4.V;
                    f8b f8bVar2 = i8bVar.F;
                    if (f8bVar2 == null) {
                        e = i8bVar.J;
                    } else if (!isEmpty && n != null) {
                        e = i8bVar.f(n);
                    } else {
                        e = f8bVar2.e();
                    }
                    photoViewer.B4.f0(e);
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.s5.post(new fe8(photoViewer, (byte) 6));
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                p31.F(photoViewer.f0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.b2 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.d2);
                if ((photoViewer.M1.I0 instanceof sqb) && max > 0) {
                    f = ((gl.q.y - max) - gl.M(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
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
                ofFloat.addUpdateListener(new de8(photoViewer, (byte) 9));
                photoViewer.y7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.y7;
                q53 q53Var = q53.h;
                valueAnimator2.setInterpolator(q53Var);
                photoViewer.y7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new de8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                l18 l18Var = photoViewer.M1.b1;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l18Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.S0, property, Math.min(0, gl.M(40.0f) + i));
                f7 f7Var = photoViewer.M1.V0;
                Property property2 = View.ALPHA;
                if (max > gl.M(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f7Var, property2, f2);
                hz7 hz7Var = photoViewer.M1.q0;
                if (max > gl.M(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(hz7Var, property2, f3);
                mz7 mz7Var = photoViewer.M1.r0;
                if (max > gl.M(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(mz7Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(q53Var);
                animatorSet2.start();
                qg8 qg8Var = photoViewer.M1;
                rz7 rz7Var = qg8Var.k1;
                if (rz7Var != null) {
                    if (qg8Var.b2) {
                        rz7Var.a(2131231519);
                    } else if (qg8Var.a2) {
                        rz7Var.a(2131231511);
                    } else {
                        rz7Var.a(2131232050);
                    }
                }
                TextView textView = qg8Var.o1;
                if (!qg8Var.b2 && !qg8Var.a2) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                gl.P3(1.0f, textView, z, z2);
                ImageView imageView = qg8Var.m1;
                if (!qg8Var.b2 && !qg8Var.a2) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                gl.P3(1.0f, imageView, z3, z2);
                TextView textView2 = qg8Var.q1;
                if (!qg8Var.b2 && !qg8Var.a2) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                gl.P3(1.0f, textView2, z4, z2);
                TextView textView3 = qg8Var.p1;
                if (!qg8Var.b2 && !qg8Var.a2) {
                    z5 = z2;
                }
                gl.P3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                lkc lkcVar = photoViewer.G2;
                if (lkcVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    lkcVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        gl.e3(new fe8(photoViewer, (byte) 17), 500L);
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
                rr6 rr6Var = (rr6) obj;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                if (!photoViewer.p5.b.R && (i2 = photoViewer.O4) >= 0 && i2 < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof rr6)) {
                    uh8 uh8Var = photoViewer.p5;
                    gw4 gw4Var = uh8Var.h;
                    if (gw4Var != null) {
                        gw4Var.dismiss();
                        uh8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.c(new r17(photoViewer, rr6Var, (rr6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.x0(), (byte) 21));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof rr6) {
                    ((rr6) obj2).x = num.intValue();
                } else if (obj2 instanceof vr6) {
                    ((vr6) obj2).x = num.intValue();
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * m00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-m00.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-m00.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-m00.d(46.0f, num2.intValue(), 0)));
                zb1 zb1Var = photoViewer.V1.N;
                if (zb1Var != null) {
                    zb1Var.setTranslationY((-num2.intValue()) - gl.M(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof rr6) {
                    ((rr6) obj3).x = num3.intValue();
                } else if (obj3 instanceof vr6) {
                    ((vr6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                zb1 zb1Var2 = photoViewer.W1.N;
                if (zb1Var2 != null) {
                    zb1Var2.setTranslationY(num4.intValue());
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
