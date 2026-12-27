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
public final class em implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public em(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hod hodVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                w22 w22Var = (w22) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (w22Var != null) {
                    w22Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                vg0 vg0Var = (vg0) this.b;
                vg0 vg0Var2 = (vg0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg0Var.setScaleX(floatValue);
                vg0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !vg0Var2.getImageReceiver().A()) {
                    vg0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                gi0 gi0Var = (gi0) this.b;
                rn1 rn1Var = (rn1) this.c;
                rn1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = gi0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    rn1 rn1Var2 = (rn1) obj;
                    if (rn1Var2 != rn1Var) {
                        rn1Var2.f = (int) ((rn1Var2.g / 255.0f) * (255 - rn1Var.f));
                    }
                }
                gi0Var.invalidate();
                return;
            case 3:
                gi0 gi0Var2 = (gi0) this.b;
                mn1 mn1Var = (mn1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = gi0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    mn1 mn1Var2 = (mn1) obj2;
                    if (mn1Var2 == mn1Var) {
                        mn1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        mn1Var2.d = (int) ((1.0f - floatValue2) * mn1Var2.e);
                    }
                }
                gi0Var2.invalidate();
                return;
            case 4:
                ((ey) this.b).accept(Float.valueOf(((u41) this.c).getTranslationY()));
                return;
            case 5:
                ((h82) this.b).accept(Float.valueOf(((u41) this.c).getTranslationY()));
                return;
            case 6:
                rx1 rx1Var = (rx1) this.b;
                rx1 rx1Var2 = (rx1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var2.Da = floatValue3;
                rx1Var2.fragmentView.invalidate();
                rx1Var2.E0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = an.M(8.0f) * f2;
                rx1Var.t1.setTranslationY(M);
                rx1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-an.M(8.0f)) * floatValue3;
                rx1Var2.t1.setTranslationY(f3);
                rx1Var2.t1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                rx1Var.t1.getAvatarImageView().setScaleX(f4);
                rx1Var.t1.getAvatarImageView().setScaleY(f4);
                rx1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                rx1Var2.t1.getAvatarImageView().setScaleX(f5);
                rx1Var2.t1.getAvatarImageView().setScaleY(f5);
                rx1Var2.t1.getAvatarImageView().setAlpha(f2);
                v22 v22Var = rx1Var2.f1;
                if (v22Var != null) {
                    v22Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                t42 t42Var = (t42) this.b;
                h42 h42Var = (h42) this.c;
                if (t42Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    t42Var.i3.t = floatValue4;
                    h42Var.setTranslationY(-floatValue4);
                    c42 c42Var = t42Var.d;
                    if (c42Var != null) {
                        c42Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((o04) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                t42 t42Var2 = ((q32) this.b).k0;
                t42Var2.l1();
                h42 h42Var2 = t42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var2.s1;
                if (h42Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                cd2 cd2Var = (cd2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cd2Var.S.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                cd2Var.S.setTranslationY(((-hodVar.getHeight()) / 2.0f) * f6);
                cd2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-cd2Var.S.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((yn1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((zn1) this.c).invalidate();
                return;
            case 11:
                x93 x93Var = (x93) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    x93.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                x93Var.m.o0.invalidate();
                return;
            case 12:
                ((lh3) this.b).P((pp9) this.c);
                return;
            case 13:
                wm3 wm3Var = (wm3) this.b;
                i5b i5bVar = (i5b) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                i5bVar.setAlpha(f7);
                i5bVar.setTranslationY((-an.M(5.0f)) * floatValue7);
                wm3Var.H.setAlpha(floatValue7);
                wm3Var.H.setTranslationY(an.M(5.0f) * f7);
                return;
            case 14:
                ((ao3) this.b).M.i5((yp3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                mq4 mq4Var = (mq4) this.b;
                ((lm) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) mq4Var.c).size()) {
                    if (!tu5.b) {
                        ((View) ((ArrayList) mq4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                fi4 fi4Var = (fi4) this.b;
                HashSet hashSet = (HashSet) this.c;
                fi4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = fi4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    ai4 ai4Var = (ai4) obj3;
                    if (!hashSet.contains(ai4Var.getTag())) {
                        ai4Var.setAlpha(Math.min(1.0f, fi4Var.L * 1.3f));
                    }
                }
                fi4Var.requestLayout();
                return;
            case 17:
                fi4 fi4Var2 = (fi4) this.b;
                e34 e34Var = (e34) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi4Var2.J = floatValue8;
                float C = sw2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < fi4Var2.getChildCount()) {
                    fi4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                fi4Var2.requestLayout();
                if (fi4Var2.J * fi4Var2.I < 1.0f) {
                    e34Var.run();
                    return;
                }
                return;
            case 18:
                gx4 gx4Var = (gx4) this.b;
                int[] iArr = (int[]) this.c;
                gx4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{gr2.f(floatValue9, iArr[0], gx4Var.h[0]), gr2.f(floatValue9, iArr[1], gx4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                gx4Var.b = linearGradient;
                linearGradient.setLocalMatrix(gx4Var.c);
                paint.setShader(gx4Var.b);
                gx4Var.a.q.put(0, paint);
                gx4Var.g.setColor(gr2.f(0.1f, gr2.f(floatValue9, iArr[1], gx4Var.h[1]), -1));
                gx4Var.f.setColor(gr2.f(0.1f, gr2.f(floatValue9, iArr[0], gx4Var.h[0]), -16777216));
                gx4Var.invalidateSelf();
                return;
            case 19:
                qn5 qn5Var = (qn5) this.b;
                qn5Var.getClass();
                ((pm5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                qn5Var.invalidate();
                return;
            case 20:
                rle rleVar = (rle) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                rleVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                tt8 tt8Var = photoViewer.I2;
                if (tt8Var != null) {
                    tt8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((ou8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((nu8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((j29) ((ah8) this.b).c).u2;
                if (view instanceof wf2) {
                    ((wf2) view).z2();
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
                    if (pxa.o() > 0) {
                        an.c4(profileStoriesView);
                        an.i3(new d99(profileStoriesView, (byte) 7), 180L);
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
                hl9 hl9Var = (hl9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    hl9Var.setRotationY(90.0f * f8);
                    hl9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    hl9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hl9Var.w0.b(hl9Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                hl9Var.setRotationY((1.0f - f9) * (-90.0f));
                hl9Var.E0 = (f9 * 0.3f) + 0.7f;
                hl9Var.invalidate();
                return;
            case 27:
                jr jrVar = (jr) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jrVar.b;
                ((oo9) jrVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jrVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((qg1) this.b).a = intValue3;
                ((ui9) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((i2a) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
