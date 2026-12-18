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
public final class np8 implements yvc {
    public final byte a;
    public final PhotoViewer b;

    public np8(PhotoViewer photoViewer, byte b) {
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
                alb albVar = (alb) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((i07) photoViewer.j7.get(photoViewer.R4)).i);
                    dlb dlbVar = photoViewer.r5;
                    dlbVar.P = true;
                    dlbVar.I = albVar;
                    Bitmap m = photoViewer.E4.m();
                    int i3 = photoViewer.E4.Y;
                    alb albVar2 = dlbVar.I;
                    if (albVar2 == null) {
                        e = dlbVar.M;
                    } else if (!isEmpty && m != null) {
                        e = dlbVar.f(m);
                    } else {
                        e = albVar2.e();
                    }
                    photoViewer.E4.e0(e);
                    photoViewer.v5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.v5.post(new hp8(photoViewer, (byte) 6));
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                d51.F(photoViewer.i0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.P1.P1 = photoViewer.O1.c();
                photoViewer.i0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.P1.R1);
                if ((photoViewer.P1.w0 instanceof b4c) && max > 0) {
                    f = ((cm.q.y - max) - cm.M(80.0f)) - photoViewer.P1.getSelectedEntityBottom();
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
                ofFloat.addUpdateListener(new fp8(photoViewer, (byte) 9));
                photoViewer.C7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.C7;
                i83 i83Var = i83.h;
                valueAnimator2.setInterpolator(i83Var);
                photoViewer.C7.start();
                AnimatorSet animatorSet = photoViewer.N1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fp8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.N1 = animatorSet2;
                lc8 lc8Var = photoViewer.P1.P0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(lc8Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.P1.G0, property, Math.min(0, cm.M(40.0f) + i));
                h7 h7Var = photoViewer.P1.J0;
                Property property2 = View.ALPHA;
                if (max > cm.M(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h7Var, property2, f2);
                fa8 fa8Var = photoViewer.P1.e0;
                if (max > cm.M(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(fa8Var, property2, f3);
                ka8 ka8Var = photoViewer.P1.f0;
                if (max > cm.M(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(ka8Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(i83Var);
                animatorSet2.start();
                sr8 sr8Var = photoViewer.P1;
                pa8 pa8Var = sr8Var.Y0;
                if (pa8Var != null) {
                    if (sr8Var.P1) {
                        pa8Var.a(2131231521);
                    } else if (sr8Var.O1) {
                        pa8Var.a(2131231513);
                    } else {
                        pa8Var.a(2131232056);
                    }
                }
                TextView textView = sr8Var.c1;
                if (!sr8Var.P1 && !sr8Var.O1) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                cm.R3(1.0f, textView, z, z2);
                ImageView imageView = sr8Var.a1;
                if (!sr8Var.P1 && !sr8Var.O1) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                cm.R3(1.0f, imageView, z3, z2);
                TextView textView2 = sr8Var.e1;
                if (!sr8Var.P1 && !sr8Var.O1) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                cm.R3(1.0f, textView2, z4, z2);
                TextView textView3 = sr8Var.d1;
                if (!sr8Var.P1 && !sr8Var.O1) {
                    z5 = z2;
                }
                cm.R3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                b0d b0dVar = photoViewer.J2;
                if (b0dVar != null && photoViewer.F2 != null) {
                    if (photoViewer.O3) {
                        photoViewer.J3 = (byte) 2;
                    }
                    b0dVar.z0(null);
                    photoViewer.J2.z0(photoViewer.F2);
                    photoViewer.F2.setVisibility(0);
                    photoViewer.I3 = false;
                    photoViewer.i0.invalidate();
                    if (photoViewer.J2.c0()) {
                        cm.g3(new hp8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.c9 = true;
                        photoViewer.q(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    return;
                }
                return;
            case 4:
                p07 p07Var = (p07) obj;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                if (!photoViewer.s5.b.U && (i2 = photoViewer.R4) >= 0 && i2 < photoViewer.j7.size() && (photoViewer.j7.get(photoViewer.R4) instanceof p07)) {
                    ws8 ws8Var = photoViewer.s5;
                    m25 m25Var = ws8Var.h;
                    if (m25Var != null) {
                        m25Var.dismiss();
                        ws8Var.h = null;
                    }
                    photoViewer.s5.b.setLoading(true);
                    Utilities.e.b(new j37(photoViewer, p07Var, (p07) photoViewer.j7.get(photoViewer.R4), PhotoViewer.w0()));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                Object obj2 = photoViewer.j7.get(photoViewer.R4);
                if (obj2 instanceof p07) {
                    ((p07) obj2).x = num.intValue();
                } else if (obj2 instanceof t07) {
                    ((t07) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.V1();
                }
                photoViewer.Z1.setTimer(num.intValue());
                return;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, num2.intValue(), 0)));
                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, num2.intValue(), 0)));
                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, num2.intValue(), 0)));
                qd1 qd1Var = photoViewer.Y1.Q;
                if (qd1Var != null) {
                    qd1Var.setTranslationY((-num2.intValue()) - cm.M(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                Object obj3 = photoViewer.j7.get(photoViewer.R4);
                if (obj3 instanceof p07) {
                    ((p07) obj3).x = num3.intValue();
                } else if (obj3 instanceof t07) {
                    ((t07) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.V1();
                }
                photoViewer.Y1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                qd1 qd1Var2 = photoViewer.Z1.Q;
                if (qd1Var2 != null) {
                    qd1Var2.setTranslationY(num4.intValue());
                    return;
                }
                return;
            case 9:
                Boolean bool = (Boolean) obj;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer.u(0, false);
                return;
            default:
                Boolean bool2 = (Boolean) obj;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                photoViewer.u(0, false);
                return;
        }
    }
}
