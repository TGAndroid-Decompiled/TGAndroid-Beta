package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class gm implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        c5c c5cVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                d32 d32Var = (d32) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (d32Var != null) {
                    d32Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                yg0 yg0Var = (yg0) this.b;
                yg0 yg0Var2 = (yg0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg0Var.setScaleX(floatValue);
                yg0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !yg0Var2.getImageReceiver().A()) {
                    yg0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                ji0 ji0Var = (ji0) this.b;
                xn1 xn1Var = (xn1) this.c;
                xn1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = ji0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xn1 xn1Var2 = (xn1) obj;
                    if (xn1Var2 != xn1Var) {
                        xn1Var2.f = (int) ((xn1Var2.g / 255.0f) * (255 - xn1Var.f));
                    }
                }
                ji0Var.invalidate();
                return;
            case 3:
                ji0 ji0Var2 = (ji0) this.b;
                sn1 sn1Var = (sn1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = ji0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    sn1 sn1Var2 = (sn1) obj2;
                    if (sn1Var2 == sn1Var) {
                        sn1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        sn1Var2.d = (int) ((1.0f - floatValue2) * sn1Var2.e);
                    }
                }
                ji0Var2.invalidate();
                return;
            case 4:
                ((gy) this.b).accept(Float.valueOf(((a51) this.c).getTranslationY()));
                return;
            case 5:
                ((o82) this.b).accept(Float.valueOf(((a51) this.c).getTranslationY()));
                return;
            case 6:
                yx1 yx1Var = (yx1) this.b;
                yx1 yx1Var2 = (yx1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var2.Ca = floatValue3;
                yx1Var2.fragmentView.invalidate();
                yx1Var2.E0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = cn.M(8.0f) * f2;
                yx1Var.t1.setTranslationY(M);
                yx1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-cn.M(8.0f)) * floatValue3;
                yx1Var2.t1.setTranslationY(f3);
                yx1Var2.t1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                yx1Var.t1.getAvatarImageView().setScaleX(f4);
                yx1Var.t1.getAvatarImageView().setScaleY(f4);
                yx1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                yx1Var2.t1.getAvatarImageView().setScaleX(f5);
                yx1Var2.t1.getAvatarImageView().setScaleY(f5);
                yx1Var2.t1.getAvatarImageView().setAlpha(f2);
                c32 c32Var = yx1Var2.f1;
                if (c32Var != null) {
                    c32Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                a52 a52Var = (a52) this.b;
                o42 o42Var = (o42) this.c;
                if (a52Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    a52Var.i3.t = floatValue4;
                    o42Var.setTranslationY(-floatValue4);
                    j42 j42Var = a52Var.d;
                    if (j42Var != null) {
                        j42Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((t04) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                a52 a52Var2 = ((x32) this.b).k0;
                a52Var2.l1();
                o42 o42Var2 = a52Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var2.s1;
                if (o42Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                jd2 jd2Var = (jd2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jd2Var.S.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                jd2Var.S.setTranslationY(((-c5cVar.getHeight()) / 2.0f) * f6);
                jd2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-jd2Var.S.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((eo1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fo1) this.c).invalidate();
                return;
            case 11:
                ga3 ga3Var = (ga3) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    ga3.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                ga3Var.m.o0.invalidate();
                return;
            case 12:
                ((th3) this.b).P((vp9) this.c);
                return;
            case 13:
                dn3 dn3Var = (dn3) this.b;
                p5b p5bVar = (p5b) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                p5bVar.setAlpha(f7);
                p5bVar.setTranslationY((-cn.M(5.0f)) * floatValue7);
                dn3Var.H.setAlpha(floatValue7);
                dn3Var.H.setTranslationY(cn.M(5.0f) * f7);
                return;
            case 14:
                ((ho3) this.b).M.i5((fq3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                vq4 vq4Var = (vq4) this.b;
                ((nm) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) vq4Var.c).size()) {
                    if (!cv5.b) {
                        ((View) ((ArrayList) vq4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                mi4 mi4Var = (mi4) this.b;
                HashSet hashSet = (HashSet) this.c;
                mi4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = mi4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    hi4 hi4Var = (hi4) obj3;
                    if (!hashSet.contains(hi4Var.getTag())) {
                        hi4Var.setAlpha(Math.min(1.0f, mi4Var.L * 1.3f));
                    }
                }
                mi4Var.requestLayout();
                return;
            case 17:
                mi4 mi4Var2 = (mi4) this.b;
                j34 j34Var = (j34) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi4Var2.J = floatValue8;
                float C = ax2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < mi4Var2.getChildCount()) {
                    mi4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                mi4Var2.requestLayout();
                if (mi4Var2.J * mi4Var2.I < 1.0f) {
                    j34Var.run();
                    return;
                }
                return;
            case 18:
                mx4 mx4Var = (mx4) this.b;
                int[] iArr = (int[]) this.c;
                mx4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{or2.f(floatValue9, iArr[0], mx4Var.h[0]), or2.f(floatValue9, iArr[1], mx4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                mx4Var.b = linearGradient;
                linearGradient.setLocalMatrix(mx4Var.c);
                paint.setShader(mx4Var.b);
                mx4Var.a.q.put(0, paint);
                mx4Var.g.setColor(or2.f(0.1f, or2.f(floatValue9, iArr[1], mx4Var.h[1]), -1));
                mx4Var.f.setColor(or2.f(0.1f, or2.f(floatValue9, iArr[0], mx4Var.h[0]), -16777216));
                mx4Var.invalidateSelf();
                return;
            case 19:
                zn5 zn5Var = (zn5) this.b;
                zn5Var.getClass();
                ((ym5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                zn5Var.invalidate();
                return;
            case 20:
                m2d m2dVar = (m2d) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                m2dVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                xt8 xt8Var = photoViewer.I2;
                if (xt8Var != null) {
                    xt8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((su8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ru8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((n29) ((fh8) this.b).c).u2;
                if (view instanceof eg2) {
                    ((eg2) view).y2();
                    return;
                } else {
                    view.invalidate();
                    return;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.w0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (yxa.o() > 0) {
                        cn.b4(profileStoriesView);
                        cn.h3(new h99(profileStoriesView, (byte) 7), 180L);
                    }
                }
                profileStoriesView.d0 = Math.max(1.0f, floatValue10);
                profileStoriesView.invalidate();
                return;
            case 25:
                ((TextView) this.b).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((TextView) this.c).setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                nl9 nl9Var = (nl9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    nl9Var.setRotationY(90.0f * f8);
                    nl9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    nl9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nl9Var.w0.b(nl9Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                nl9Var.setRotationY((1.0f - f9) * (-90.0f));
                nl9Var.E0 = (f9 * 0.3f) + 0.7f;
                nl9Var.invalidate();
                return;
            case 27:
                lr lrVar = (lr) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - lrVar.b;
                ((uo9) lrVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                lrVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((wg1) this.b).a = intValue3;
                ((jk9) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((p2a) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
