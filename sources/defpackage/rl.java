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
public final class rl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public rl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        pie pieVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                c12 c12Var = (c12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (c12Var != null) {
                    c12Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                cg0 cg0Var = (cg0) this.b;
                cg0 cg0Var2 = (cg0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cg0Var.setScaleX(floatValue);
                cg0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !cg0Var2.getImageReceiver().A()) {
                    cg0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                nh0 nh0Var = (nh0) this.b;
                hm1 hm1Var = (hm1) this.c;
                hm1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = nh0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hm1 hm1Var2 = (hm1) obj;
                    if (hm1Var2 != hm1Var) {
                        hm1Var2.f = (int) ((hm1Var2.g / 255.0f) * (255 - hm1Var.f));
                    }
                }
                nh0Var.invalidate();
                return;
            case 3:
                nh0 nh0Var2 = (nh0) this.b;
                cm1 cm1Var = (cm1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = nh0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    cm1 cm1Var2 = (cm1) obj2;
                    if (cm1Var2 == cm1Var) {
                        cm1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        cm1Var2.d = (int) ((1.0f - floatValue2) * cm1Var2.e);
                    }
                }
                nh0Var2.invalidate();
                return;
            case 4:
                ((px) this.b).accept(Float.valueOf(((t31) this.c).getTranslationY()));
                return;
            case 5:
                ((i62) this.b).accept(Float.valueOf(((t31) this.c).getTranslationY()));
                return;
            case 6:
                yv1 yv1Var = (yv1) this.b;
                yv1 yv1Var2 = (yv1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var2.Da = floatValue3;
                yv1Var2.fragmentView.invalidate();
                yv1Var2.E0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = nm.M(8.0f) * f2;
                yv1Var.t1.setTranslationY(M);
                yv1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-nm.M(8.0f)) * floatValue3;
                yv1Var2.t1.setTranslationY(f3);
                yv1Var2.t1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                yv1Var.t1.getAvatarImageView().setScaleX(f4);
                yv1Var.t1.getAvatarImageView().setScaleY(f4);
                yv1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                yv1Var2.t1.getAvatarImageView().setScaleX(f5);
                yv1Var2.t1.getAvatarImageView().setScaleY(f5);
                yv1Var2.t1.getAvatarImageView().setAlpha(f2);
                b12 b12Var = yv1Var2.f1;
                if (b12Var != null) {
                    b12Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                w22 w22Var = (w22) this.b;
                k22 k22Var = (k22) this.c;
                if (w22Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    w22Var.i3.t = floatValue4;
                    k22Var.setTranslationY(-floatValue4);
                    g22 g22Var = w22Var.d;
                    if (g22Var != null) {
                        g22Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((ox3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                w22 w22Var2 = ((w12) this.b).k0;
                w22Var2.l1();
                k22 k22Var2 = w22Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var2.s1;
                if (k22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                bb2 bb2Var = (bb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bb2Var.S.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                bb2Var.S.setTranslationY(((-pieVar.getHeight()) / 2.0f) * f6);
                bb2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-bb2Var.S.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((om1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((pm1) this.c).invalidate();
                return;
            case 11:
                c73 c73Var = (c73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    c73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                c73Var.m.o0.invalidate();
                return;
            case 12:
                ((re3) this.b).P((ci9) this.c);
                return;
            case 13:
                zj3 zj3Var = (zj3) this.b;
                bwa bwaVar = (bwa) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                bwaVar.setAlpha(f7);
                bwaVar.setTranslationY((-nm.M(5.0f)) * floatValue7);
                zj3Var.H.setAlpha(floatValue7);
                zj3Var.H.setTranslationY(nm.M(5.0f) * f7);
                return;
            case 14:
                ((dl3) this.b).M.i5((zm3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                tm4 tm4Var = (tm4) this.b;
                ((yl) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) tm4Var.d).size()) {
                    if (!gp5.b) {
                        ((View) ((ArrayList) tm4Var.d).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                ne4 ne4Var = (ne4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ne4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ne4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    ie4 ie4Var = (ie4) obj3;
                    if (!hashSet.contains(ie4Var.getTag())) {
                        ie4Var.setAlpha(Math.min(1.0f, ne4Var.L * 1.3f));
                    }
                }
                ne4Var.requestLayout();
                return;
            case 17:
                ne4 ne4Var2 = (ne4) this.b;
                c04 c04Var = (c04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne4Var2.J = floatValue8;
                float C = eu2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ne4Var2.getChildCount()) {
                    ne4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                ne4Var2.requestLayout();
                if (ne4Var2.J * ne4Var2.I < 1.0f) {
                    c04Var.run();
                    return;
                }
                return;
            case 18:
                it4 it4Var = (it4) this.b;
                int[] iArr = (int[]) this.c;
                it4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{so2.f(floatValue9, iArr[0], it4Var.h[0]), so2.f(floatValue9, iArr[1], it4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                it4Var.b = linearGradient;
                linearGradient.setLocalMatrix(it4Var.c);
                paint.setShader(it4Var.b);
                it4Var.a.q.put(0, paint);
                it4Var.g.setColor(so2.f(0.1f, so2.f(floatValue9, iArr[1], it4Var.h[1]), -1));
                it4Var.f.setColor(so2.f(0.1f, so2.f(floatValue9, iArr[0], it4Var.h[0]), -16777216));
                it4Var.invalidateSelf();
                return;
            case 19:
                hi5 hi5Var = (hi5) this.b;
                hi5Var.getClass();
                ((nh5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hi5Var.invalidate();
                return;
            case 20:
                yff yffVar = (yff) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                yffVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                an8 an8Var = photoViewer.I2;
                if (an8Var != null) {
                    an8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((wn8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((vn8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((pv8) ((wa8) this.b).c).u2;
                if (view instanceof pd2) {
                    ((pd2) view).B2();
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
                    if (apa.o() > 0) {
                        nm.c4(profileStoriesView);
                        nm.i3(new gz8(profileStoriesView, (byte) 12), 180L);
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
                zd9 zd9Var = (zd9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    zd9Var.setRotationY(90.0f * f8);
                    zd9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    zd9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    zd9Var.w0.b(zd9Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                zd9Var.setRotationY((1.0f - f9) * (-90.0f));
                zd9Var.E0 = (f9 * 0.3f) + 0.7f;
                zd9Var.invalidate();
                return;
            case 27:
                wq wqVar = (wq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - wqVar.b;
                ((ch9) wqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                wqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((if1) this.b).a = intValue3;
                ((o79) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((tu9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
