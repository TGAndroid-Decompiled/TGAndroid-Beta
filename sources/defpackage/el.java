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
public final class el implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public el(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        btb btbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                e12 e12Var = (e12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (e12Var != null) {
                    e12Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                lf0 lf0Var = (lf0) this.b;
                lf0 lf0Var2 = (lf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf0Var.setScaleX(floatValue);
                lf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !lf0Var2.getImageReceiver().B()) {
                    lf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                xg0 xg0Var = (xg0) this.b;
                am1 am1Var = (am1) this.c;
                am1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = xg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    am1 am1Var2 = (am1) obj;
                    if (am1Var2 != am1Var) {
                        am1Var2.f = (int) ((am1Var2.g / 255.0f) * (255 - am1Var.f));
                    }
                }
                xg0Var.invalidate();
                return;
            case 3:
                xg0 xg0Var2 = (xg0) this.b;
                vl1 vl1Var = (vl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = xg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    vl1 vl1Var2 = (vl1) obj2;
                    if (vl1Var2 == vl1Var) {
                        vl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        vl1Var2.d = (int) ((1.0f - floatValue2) * vl1Var2.e);
                    }
                }
                xg0Var2.invalidate();
                return;
            case 4:
                ((cx) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                return;
            case 5:
                ((p62) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                return;
            case 6:
                hw1 hw1Var = (hw1) this.b;
                hw1 hw1Var2 = (hw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var2.xa = floatValue3;
                hw1Var2.fragmentView.invalidate();
                hw1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = am.M(8.0f) * f2;
                hw1Var.p1.setTranslationY(M);
                hw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-am.M(8.0f)) * floatValue3;
                hw1Var2.p1.setTranslationY(f3);
                hw1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                hw1Var.p1.getAvatarImageView().setScaleX(f4);
                hw1Var.p1.getAvatarImageView().setScaleY(f4);
                hw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                hw1Var2.p1.getAvatarImageView().setScaleX(f5);
                hw1Var2.p1.getAvatarImageView().setScaleY(f5);
                hw1Var2.p1.getAvatarImageView().setAlpha(f2);
                d12 d12Var = hw1Var2.b1;
                if (d12Var != null) {
                    d12Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                b32 b32Var = (b32) this.b;
                p22 p22Var = (p22) this.c;
                if (b32Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    b32Var.f3.t = floatValue4;
                    p22Var.setTranslationY(-floatValue4);
                    k22 k22Var = b32Var.d;
                    if (k22Var != null) {
                        k22Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((hw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                b32 b32Var2 = ((y12) this.b).h0;
                b32Var2.l1();
                p22 p22Var2 = b32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var2.p1;
                if (p22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                cb2 cb2Var = (cb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cb2Var.O.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                cb2Var.O.setTranslationY(((-btbVar.getHeight()) / 2.0f) * f6);
                cb2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-cb2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((lm1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((mm1) this.c).invalidate();
                return;
            case 11:
                l73 l73Var = (l73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    l73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                l73Var.m.l0.invalidate();
                return;
            case 12:
                ((he3) this.b).P((zf9) this.c);
                return;
            case 13:
                xi3 xi3Var = (xi3) this.b;
                kua kuaVar = (kua) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                kuaVar.setAlpha(f7);
                kuaVar.setTranslationY((-am.M(5.0f)) * floatValue7);
                xi3Var.E.setAlpha(floatValue7);
                xi3Var.E.setTranslationY(am.M(5.0f) * f7);
                return;
            case 14:
                ((bk3) this.b).M.b5((zl3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                hl4 hl4Var = (hl4) this.b;
                ((ll) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) hl4Var.c).size()) {
                    if (!do5.b) {
                        ((View) ((ArrayList) hl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                ed4 ed4Var = (ed4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ed4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ed4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    zc4 zc4Var = (zc4) obj3;
                    if (!hashSet.contains(zc4Var.getTag())) {
                        zc4Var.setAlpha(Math.min(1.0f, ed4Var.I * 1.3f));
                    }
                }
                ed4Var.requestLayout();
                return;
            case 17:
                ed4 ed4Var2 = (ed4) this.b;
                g04 g04Var = (g04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed4Var2.G = floatValue8;
                float B = ku2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ed4Var2.getChildCount()) {
                    ed4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                ed4Var2.requestLayout();
                if (ed4Var2.G * ed4Var2.F < 1.0f) {
                    g04Var.run();
                    return;
                }
                return;
            case 18:
                wr4 wr4Var = (wr4) this.b;
                int[] iArr = (int[]) this.c;
                wr4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{vo2.f(floatValue9, iArr[0], wr4Var.h[0]), vo2.f(floatValue9, iArr[1], wr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                wr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(wr4Var.c);
                paint.setShader(wr4Var.b);
                wr4Var.a.r.put(0, paint);
                wr4Var.g.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[1], wr4Var.h[1]), -1));
                wr4Var.f.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[0], wr4Var.h[0]), -16777216));
                wr4Var.invalidateSelf();
                return;
            case 19:
                zg5 zg5Var = (zg5) this.b;
                zg5Var.getClass();
                ((yf5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                zg5Var.invalidate();
                return;
            case 20:
                tnc tncVar = (tnc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                tncVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                pk8 pk8Var = photoViewer.F2;
                if (pk8Var != null) {
                    pk8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((kl8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((jl8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((bt8) ((hj8) this.b).c).r2;
                if (view instanceof td2) {
                    ((td2) view).t2();
                    return;
                } else {
                    view.invalidate();
                    return;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (uma.o() > 0) {
                        am.Z3(profileStoriesView);
                        am.g3(new ok8(profileStoriesView, (byte) 29), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue10);
                profileStoriesView.invalidate();
                return;
            case 25:
                ((TextView) this.b).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((TextView) this.c).setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                qb9 qb9Var = (qb9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    qb9Var.setRotationY(90.0f * f8);
                    qb9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    qb9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    qb9Var.t0.b(qb9Var.A0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                qb9Var.setRotationY((1.0f - f9) * (-90.0f));
                qb9Var.B0 = (f9 * 0.3f) + 0.7f;
                qb9Var.invalidate();
                return;
            case 27:
                jq jqVar = (jq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jqVar.b;
                ((ye9) jqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((cf1) this.b).a = intValue3;
                ((hj9) this.c).b(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((qs9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
