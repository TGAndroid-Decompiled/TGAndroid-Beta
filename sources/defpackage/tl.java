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
public final class tl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public tl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        rre rreVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                yz1 yz1Var = (yz1) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (yz1Var != null) {
                    yz1Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                wf0 wf0Var = (wf0) this.b;
                wf0 wf0Var2 = (wf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wf0Var.setScaleX(floatValue);
                wf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !wf0Var2.getImageReceiver().A()) {
                    wf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                hh0 hh0Var = (hh0) this.b;
                ol1 ol1Var = (ol1) this.c;
                ol1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = hh0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ol1 ol1Var2 = (ol1) obj;
                    if (ol1Var2 != ol1Var) {
                        ol1Var2.f = (int) ((ol1Var2.g / 255.0f) * (255 - ol1Var.f));
                    }
                }
                hh0Var.invalidate();
                return;
            case 3:
                hh0 hh0Var2 = (hh0) this.b;
                jl1 jl1Var = (jl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = hh0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    jl1 jl1Var2 = (jl1) obj2;
                    if (jl1Var2 == jl1Var) {
                        jl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        jl1Var2.d = (int) ((1.0f - floatValue2) * jl1Var2.e);
                    }
                }
                hh0Var2.invalidate();
                return;
            case 4:
                ((lx) this.b).accept(Float.valueOf(((h31) this.c).getTranslationY()));
                return;
            case 5:
                ((e52) this.b).accept(Float.valueOf(((h31) this.c).getTranslationY()));
                return;
            case 6:
                wu1 wu1Var = (wu1) this.b;
                wu1 wu1Var2 = (wu1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var2.Da = floatValue3;
                wu1Var2.fragmentView.invalidate();
                wu1Var2.E0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = pm.M(8.0f) * f2;
                wu1Var.t1.setTranslationY(M);
                wu1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-pm.M(8.0f)) * floatValue3;
                wu1Var2.t1.setTranslationY(f3);
                wu1Var2.t1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                wu1Var.t1.getAvatarImageView().setScaleX(f4);
                wu1Var.t1.getAvatarImageView().setScaleY(f4);
                wu1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                wu1Var2.t1.getAvatarImageView().setScaleX(f5);
                wu1Var2.t1.getAvatarImageView().setScaleY(f5);
                wu1Var2.t1.getAvatarImageView().setAlpha(f2);
                xz1 xz1Var = wu1Var2.f1;
                if (xz1Var != null) {
                    xz1Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                s12 s12Var = (s12) this.b;
                g12 g12Var = (g12) this.c;
                if (s12Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    s12Var.i3.t = floatValue4;
                    g12Var.setTranslationY(-floatValue4);
                    c12 c12Var = s12Var.d;
                    if (c12Var != null) {
                        c12Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((xv3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                s12 s12Var2 = ((s02) this.b).k0;
                s12Var2.l1();
                g12 g12Var2 = s12Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var2.s1;
                if (g12Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                u92 u92Var = (u92) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u92Var.S.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                u92Var.S.setTranslationY(((-rreVar.getHeight()) / 2.0f) * f6);
                u92Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-u92Var.S.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((vl1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((wl1) this.c).invalidate();
                return;
            case 11:
                n53 n53Var = (n53) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    n53.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                n53Var.m.o0.invalidate();
                return;
            case 12:
                ((ad3) this.b).P((rc9) this.c);
                return;
            case 13:
                ii3 ii3Var = (ii3) this.b;
                kpa kpaVar = (kpa) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                kpaVar.setAlpha(f7);
                kpaVar.setTranslationY((-pm.M(5.0f)) * floatValue7);
                ii3Var.H.setAlpha(floatValue7);
                ii3Var.H.setTranslationY(pm.M(5.0f) * f7);
                return;
            case 14:
                ((mj3) this.b).M.j5((il3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                gk4 gk4Var = (gk4) this.b;
                ((am) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) gk4Var.d).size()) {
                    if (!cm5.b) {
                        ((View) ((ArrayList) gk4Var.d).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                mc4 mc4Var = (mc4) this.b;
                HashSet hashSet = (HashSet) this.c;
                mc4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = mc4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    hc4 hc4Var = (hc4) obj3;
                    if (!hashSet.contains(hc4Var.getTag())) {
                        hc4Var.setAlpha(Math.min(1.0f, mc4Var.L * 1.3f));
                    }
                }
                mc4Var.requestLayout();
                return;
            case 17:
                mc4 mc4Var2 = (mc4) this.b;
                ly3 ly3Var = (ly3) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc4Var2.J = floatValue8;
                float C = os2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < mc4Var2.getChildCount()) {
                    mc4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                mc4Var2.requestLayout();
                if (mc4Var2.J * mc4Var2.I < 1.0f) {
                    ly3Var.run();
                    return;
                }
                return;
            case 18:
                uq4 uq4Var = (uq4) this.b;
                int[] iArr = (int[]) this.c;
                uq4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{en2.f(floatValue9, iArr[0], uq4Var.h[0]), en2.f(floatValue9, iArr[1], uq4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                uq4Var.b = linearGradient;
                linearGradient.setLocalMatrix(uq4Var.c);
                paint.setShader(uq4Var.b);
                uq4Var.a.q.put(0, paint);
                uq4Var.g.setColor(en2.f(0.1f, en2.f(floatValue9, iArr[1], uq4Var.h[1]), -1));
                uq4Var.f.setColor(en2.f(0.1f, en2.f(floatValue9, iArr[0], uq4Var.h[0]), -16777216));
                uq4Var.invalidateSelf();
                return;
            case 19:
                jf5 jf5Var = (jf5) this.b;
                jf5Var.getClass();
                ((qe5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                jf5Var.invalidate();
                return;
            case 20:
                bof bofVar = (bof) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                bofVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                fi8 fi8Var = photoViewer.I2;
                if (fi8Var != null) {
                    fi8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((cj8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((bj8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((sq8) ((j68) this.b).c).u2;
                if (view instanceof hc2) {
                    ((hc2) view).B2();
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
                    if (oia.o() > 0) {
                        pm.c4(profileStoriesView);
                        pm.i3(new nv8(profileStoriesView, (byte) 9), 180L);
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
                o89 o89Var = (o89) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    o89Var.setRotationY(90.0f * f8);
                    o89Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    o89Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    o89Var.w0.b(o89Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                o89Var.setRotationY((1.0f - f9) * (-90.0f));
                o89Var.E0 = (f9 * 0.3f) + 0.7f;
                o89Var.invalidate();
                return;
            case 27:
                yq yqVar = (yq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - yqVar.b;
                ((rb9) yqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                yqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((te1) this.b).a = intValue3;
                ((s09) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((bp9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
