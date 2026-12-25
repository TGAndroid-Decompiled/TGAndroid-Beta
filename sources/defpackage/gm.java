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
        w3c w3cVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                b32 b32Var = (b32) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (b32Var != null) {
                    b32Var.b.d.invalidate();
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
                vn1 vn1Var = (vn1) this.c;
                vn1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = ji0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    vn1 vn1Var2 = (vn1) obj;
                    if (vn1Var2 != vn1Var) {
                        vn1Var2.f = (int) ((vn1Var2.g / 255.0f) * (255 - vn1Var.f));
                    }
                }
                ji0Var.invalidate();
                return;
            case 3:
                ji0 ji0Var2 = (ji0) this.b;
                qn1 qn1Var = (qn1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = ji0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    qn1 qn1Var2 = (qn1) obj2;
                    if (qn1Var2 == qn1Var) {
                        qn1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        qn1Var2.d = (int) ((1.0f - floatValue2) * qn1Var2.e);
                    }
                }
                ji0Var2.invalidate();
                return;
            case 4:
                ((gy) this.b).accept(Float.valueOf(((y41) this.c).getTranslationY()));
                return;
            case 5:
                ((m82) this.b).accept(Float.valueOf(((y41) this.c).getTranslationY()));
                return;
            case 6:
                wx1 wx1Var = (wx1) this.b;
                wx1 wx1Var2 = (wx1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var2.Ca = floatValue3;
                wx1Var2.fragmentView.invalidate();
                wx1Var2.E0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = cn.M(8.0f) * f2;
                wx1Var.t1.setTranslationY(M);
                wx1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-cn.M(8.0f)) * floatValue3;
                wx1Var2.t1.setTranslationY(f3);
                wx1Var2.t1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                wx1Var.t1.getAvatarImageView().setScaleX(f4);
                wx1Var.t1.getAvatarImageView().setScaleY(f4);
                wx1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                wx1Var2.t1.getAvatarImageView().setScaleX(f5);
                wx1Var2.t1.getAvatarImageView().setScaleY(f5);
                wx1Var2.t1.getAvatarImageView().setAlpha(f2);
                a32 a32Var = wx1Var2.f1;
                if (a32Var != null) {
                    a32Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                y42 y42Var = (y42) this.b;
                m42 m42Var = (m42) this.c;
                if (y42Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    y42Var.i3.t = floatValue4;
                    m42Var.setTranslationY(-floatValue4);
                    h42 h42Var = y42Var.d;
                    if (h42Var != null) {
                        h42Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((r04) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                y42 y42Var2 = ((v32) this.b).k0;
                y42Var2.l1();
                m42 m42Var2 = y42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var2.s1;
                if (m42Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                id2 id2Var = (id2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                id2Var.S.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                id2Var.S.setTranslationY(((-w3cVar.getHeight()) / 2.0f) * f6);
                id2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-id2Var.S.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((co1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((do1) this.c).invalidate();
                return;
            case 11:
                ea3 ea3Var = (ea3) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    ea3.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                ea3Var.m.o0.invalidate();
                return;
            case 12:
                ((rh3) this.b).P((vo9) this.c);
                return;
            case 13:
                bn3 bn3Var = (bn3) this.b;
                q4b q4bVar = (q4b) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                q4bVar.setAlpha(f7);
                q4bVar.setTranslationY((-cn.M(5.0f)) * floatValue7);
                bn3Var.H.setAlpha(floatValue7);
                bn3Var.H.setTranslationY(cn.M(5.0f) * f7);
                return;
            case 14:
                ((fo3) this.b).M.i5((dq3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                tq4 tq4Var = (tq4) this.b;
                ((nm) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) tq4Var.c).size()) {
                    if (!yu5.b) {
                        ((View) ((ArrayList) tq4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                ki4 ki4Var = (ki4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ki4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ki4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    fi4 fi4Var = (fi4) obj3;
                    if (!hashSet.contains(fi4Var.getTag())) {
                        fi4Var.setAlpha(Math.min(1.0f, ki4Var.L * 1.3f));
                    }
                }
                ki4Var.requestLayout();
                return;
            case 17:
                ki4 ki4Var2 = (ki4) this.b;
                h34 h34Var = (h34) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki4Var2.J = floatValue8;
                float C = yw2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ki4Var2.getChildCount()) {
                    ki4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                ki4Var2.requestLayout();
                if (ki4Var2.J * ki4Var2.I < 1.0f) {
                    h34Var.run();
                    return;
                }
                return;
            case 18:
                kx4 kx4Var = (kx4) this.b;
                int[] iArr = (int[]) this.c;
                kx4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{mr2.f(floatValue9, iArr[0], kx4Var.h[0]), mr2.f(floatValue9, iArr[1], kx4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                kx4Var.b = linearGradient;
                linearGradient.setLocalMatrix(kx4Var.c);
                paint.setShader(kx4Var.b);
                kx4Var.a.q.put(0, paint);
                kx4Var.g.setColor(mr2.f(0.1f, mr2.f(floatValue9, iArr[1], kx4Var.h[1]), -1));
                kx4Var.f.setColor(mr2.f(0.1f, mr2.f(floatValue9, iArr[0], kx4Var.h[0]), -16777216));
                kx4Var.invalidateSelf();
                return;
            case 19:
                vn5 vn5Var = (vn5) this.b;
                vn5Var.getClass();
                ((um5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vn5Var.invalidate();
                return;
            case 20:
                a1d a1dVar = (a1d) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                a1dVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                xs8 xs8Var = photoViewer.I2;
                if (xs8Var != null) {
                    xs8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((st8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((rt8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((n19) ((fg8) this.b).c).u2;
                if (view instanceof dg2) {
                    ((dg2) view).y2();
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
                    if (xwa.o() > 0) {
                        cn.b4(profileStoriesView);
                        cn.h3(new s69(profileStoriesView, (byte) 9), 180L);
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
                nk9 nk9Var = (nk9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    nk9Var.setRotationY(90.0f * f8);
                    nk9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    nk9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nk9Var.w0.b(nk9Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                nk9Var.setRotationY((1.0f - f9) * (-90.0f));
                nk9Var.E0 = (f9 * 0.3f) + 0.7f;
                nk9Var.invalidate();
                return;
            case 27:
                lr lrVar = (lr) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - lrVar.b;
                ((un9) lrVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                lrVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((ug1) this.b).a = intValue3;
                ((zj9) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((o1a) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
