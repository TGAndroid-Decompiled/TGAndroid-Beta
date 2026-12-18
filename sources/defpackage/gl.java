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
public final class gl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        b3c b3cVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                g22 g22Var = (g22) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (g22Var != null) {
                    g22Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                xf0 xf0Var = (xf0) this.b;
                xf0 xf0Var2 = (xf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf0Var.setScaleX(floatValue);
                xf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !xf0Var2.getImageReceiver().A()) {
                    xf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                ih0 ih0Var = (ih0) this.b;
                zm1 zm1Var = (zm1) this.c;
                zm1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = ih0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zm1 zm1Var2 = (zm1) obj;
                    if (zm1Var2 != zm1Var) {
                        zm1Var2.f = (int) ((zm1Var2.g / 255.0f) * (255 - zm1Var.f));
                    }
                }
                ih0Var.invalidate();
                return;
            case 3:
                ih0 ih0Var2 = (ih0) this.b;
                um1 um1Var = (um1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = ih0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    um1 um1Var2 = (um1) obj2;
                    if (um1Var2 == um1Var) {
                        um1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        um1Var2.d = (int) ((1.0f - floatValue2) * um1Var2.e);
                    }
                }
                ih0Var2.invalidate();
                return;
            case 4:
                ((fx) this.b).accept(Float.valueOf(((a41) this.c).getTranslationY()));
                return;
            case 5:
                ((r72) this.b).accept(Float.valueOf(((a41) this.c).getTranslationY()));
                return;
            case 6:
                zw1 zw1Var = (zw1) this.b;
                zw1 zw1Var2 = (zw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var2.Aa = floatValue3;
                zw1Var2.fragmentView.invalidate();
                zw1Var2.D0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = cm.M(8.0f) * f2;
                zw1Var.s1.setTranslationY(M);
                zw1Var.s1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-cm.M(8.0f)) * floatValue3;
                zw1Var2.s1.setTranslationY(f3);
                zw1Var2.s1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                zw1Var.s1.getAvatarImageView().setScaleX(f4);
                zw1Var.s1.getAvatarImageView().setScaleY(f4);
                zw1Var.s1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                zw1Var2.s1.getAvatarImageView().setScaleX(f5);
                zw1Var2.s1.getAvatarImageView().setScaleY(f5);
                zw1Var2.s1.getAvatarImageView().setAlpha(f2);
                f22 f22Var = zw1Var2.e1;
                if (f22Var != null) {
                    f22Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                d42 d42Var = (d42) this.b;
                r32 r32Var = (r32) this.c;
                if (d42Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    d42Var.i3.t = floatValue4;
                    r32Var.setTranslationY(-floatValue4);
                    m32 m32Var = d42Var.d;
                    if (m32Var != null) {
                        m32Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((lz3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                d42 d42Var2 = ((a32) this.b).k0;
                d42Var2.l1();
                r32 r32Var2 = d42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var2.s1;
                if (r32Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                ic2 ic2Var = (ic2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic2Var.R.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                ic2Var.R.setTranslationY(((-b3cVar.getHeight()) / 2.0f) * f6);
                ic2Var.R.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ic2Var.R.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((gn1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((hn1) this.c).invalidate();
                return;
            case 11:
                c93 c93Var = (c93) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    c93.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                c93Var.m.o0.invalidate();
                return;
            case 12:
                ((pg3) this.b).P((co9) this.c);
                return;
            case 13:
                yl3 yl3Var = (yl3) this.b;
                t3b t3bVar = (t3b) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                t3bVar.setAlpha(f7);
                t3bVar.setTranslationY((-cm.M(5.0f)) * floatValue7);
                yl3Var.H.setAlpha(floatValue7);
                yl3Var.H.setTranslationY(cm.M(5.0f) * f7);
                return;
            case 14:
                ((cn3) this.b).M.i5((ap3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                pp4 pp4Var = (pp4) this.b;
                ((nl) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) pp4Var.c).size()) {
                    if (!vt5.b) {
                        ((View) ((ArrayList) pp4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                ih4 ih4Var = (ih4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ih4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ih4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    dh4 dh4Var = (dh4) obj3;
                    if (!hashSet.contains(dh4Var.getTag())) {
                        dh4Var.setAlpha(Math.min(1.0f, ih4Var.L * 1.3f));
                    }
                }
                ih4Var.requestLayout();
                return;
            case 17:
                ih4 ih4Var2 = (ih4) this.b;
                s34 s34Var = (s34) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var2.J = floatValue8;
                float C = xv2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ih4Var2.getChildCount()) {
                    ih4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                ih4Var2.requestLayout();
                if (ih4Var2.J * ih4Var2.I < 1.0f) {
                    s34Var.run();
                    return;
                }
                return;
            case 18:
                iw4 iw4Var = (iw4) this.b;
                int[] iArr = (int[]) this.c;
                iw4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{lq2.f(floatValue9, iArr[0], iw4Var.h[0]), lq2.f(floatValue9, iArr[1], iw4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                iw4Var.b = linearGradient;
                linearGradient.setLocalMatrix(iw4Var.c);
                paint.setShader(iw4Var.b);
                iw4Var.a.q.put(0, paint);
                iw4Var.g.setColor(lq2.f(0.1f, lq2.f(floatValue9, iArr[1], iw4Var.h[1]), -1));
                iw4Var.f.setColor(lq2.f(0.1f, lq2.f(floatValue9, iArr[0], iw4Var.h[0]), -16777216));
                iw4Var.invalidateSelf();
                return;
            case 19:
                sm5 sm5Var = (sm5) this.b;
                sm5Var.getClass();
                ((rl5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sm5Var.invalidate();
                return;
            case 20:
                b0d b0dVar = (b0d) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                b0dVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                ks8 ks8Var = photoViewer.I2;
                if (ks8Var != null) {
                    ks8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((ft8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((et8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((z09) ((sf8) this.b).c).u2;
                if (view instanceof bf2) {
                    ((bf2) view).t2();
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
                    if (hwa.o() > 0) {
                        cm.Z3(profileStoriesView);
                        cm.g3(new bb9(profileStoriesView, (byte) 2), 180L);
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
                tj9 tj9Var = (tj9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    tj9Var.setRotationY(90.0f * f8);
                    tj9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    tj9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    tj9Var.w0.b(tj9Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                tj9Var.setRotationY((1.0f - f9) * (-90.0f));
                tj9Var.E0 = (f9 * 0.3f) + 0.7f;
                tj9Var.invalidate();
                return;
            case 27:
                lq lqVar = (lq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - lqVar.b;
                ((bn9) lqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                lqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((xf1) this.b).a = intValue3;
                ((dp9) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((z0a) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
