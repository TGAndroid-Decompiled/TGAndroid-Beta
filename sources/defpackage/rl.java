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
        tfe tfeVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                b12 b12Var = (b12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (b12Var != null) {
                    b12Var.b.d.invalidate();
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
                gm1 gm1Var = (gm1) this.c;
                gm1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = nh0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gm1 gm1Var2 = (gm1) obj;
                    if (gm1Var2 != gm1Var) {
                        gm1Var2.f = (int) ((gm1Var2.g / 255.0f) * (255 - gm1Var.f));
                    }
                }
                nh0Var.invalidate();
                return;
            case 3:
                nh0 nh0Var2 = (nh0) this.b;
                bm1 bm1Var = (bm1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = nh0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    bm1 bm1Var2 = (bm1) obj2;
                    if (bm1Var2 == bm1Var) {
                        bm1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        bm1Var2.d = (int) ((1.0f - floatValue2) * bm1Var2.e);
                    }
                }
                nh0Var2.invalidate();
                return;
            case 4:
                ((px) this.b).accept(Float.valueOf(((s31) this.c).getTranslationY()));
                return;
            case 5:
                ((h62) this.b).accept(Float.valueOf(((s31) this.c).getTranslationY()));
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
                a12 a12Var = yv1Var2.f1;
                if (a12Var != null) {
                    a12Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                v22 v22Var = (v22) this.b;
                j22 j22Var = (j22) this.c;
                if (v22Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    v22Var.i3.t = floatValue4;
                    j22Var.setTranslationY(-floatValue4);
                    f22 f22Var = v22Var.d;
                    if (f22Var != null) {
                        f22Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((nx3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                v22 v22Var2 = ((v12) this.b).k0;
                v22Var2.l1();
                j22 j22Var2 = v22Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var2.s1;
                if (j22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                ab2 ab2Var = (ab2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ab2Var.S.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                ab2Var.S.setTranslationY(((-tfeVar.getHeight()) / 2.0f) * f6);
                ab2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ab2Var.S.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((nm1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((om1) this.c).invalidate();
                return;
            case 11:
                b73 b73Var = (b73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    b73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                b73Var.m.o0.invalidate();
                return;
            case 12:
                ((qe3) this.b).P((kg9) this.c);
                return;
            case 13:
                yj3 yj3Var = (yj3) this.b;
                hua huaVar = (hua) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                huaVar.setAlpha(f7);
                huaVar.setTranslationY((-nm.M(5.0f)) * floatValue7);
                yj3Var.H.setAlpha(floatValue7);
                yj3Var.H.setTranslationY(nm.M(5.0f) * f7);
                return;
            case 14:
                ((cl3) this.b).M.i5((ym3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                sm4 sm4Var = (sm4) this.b;
                ((yl) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) sm4Var.d).size()) {
                    if (!ep5.b) {
                        ((View) ((ArrayList) sm4Var.d).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                me4 me4Var = (me4) this.b;
                HashSet hashSet = (HashSet) this.c;
                me4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = me4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    he4 he4Var = (he4) obj3;
                    if (!hashSet.contains(he4Var.getTag())) {
                        he4Var.setAlpha(Math.min(1.0f, me4Var.L * 1.3f));
                    }
                }
                me4Var.requestLayout();
                return;
            case 17:
                me4 me4Var2 = (me4) this.b;
                b04 b04Var = (b04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me4Var2.J = floatValue8;
                float C = du2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < me4Var2.getChildCount()) {
                    me4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                me4Var2.requestLayout();
                if (me4Var2.J * me4Var2.I < 1.0f) {
                    b04Var.run();
                    return;
                }
                return;
            case 18:
                ht4 ht4Var = (ht4) this.b;
                int[] iArr = (int[]) this.c;
                ht4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{ro2.f(floatValue9, iArr[0], ht4Var.h[0]), ro2.f(floatValue9, iArr[1], ht4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                ht4Var.b = linearGradient;
                linearGradient.setLocalMatrix(ht4Var.c);
                paint.setShader(ht4Var.b);
                ht4Var.a.q.put(0, paint);
                ht4Var.g.setColor(ro2.f(0.1f, ro2.f(floatValue9, iArr[1], ht4Var.h[1]), -1));
                ht4Var.f.setColor(ro2.f(0.1f, ro2.f(floatValue9, iArr[0], ht4Var.h[0]), -16777216));
                ht4Var.invalidateSelf();
                return;
            case 19:
                fi5 fi5Var = (fi5) this.b;
                fi5Var.getClass();
                ((lh5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                fi5Var.invalidate();
                return;
            case 20:
                ccf ccfVar = (ccf) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (((MediaController) this.b).b0 != 1) {
                    f = 1.0f;
                }
                ccfVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                il8 il8Var = photoViewer.I2;
                if (il8Var != null) {
                    il8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((em8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((dm8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((xt8) ((e98) this.b).c).u2;
                if (view instanceof od2) {
                    ((od2) view).z2();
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
                    if (fna.o() > 0) {
                        nm.c4(profileStoriesView);
                        nm.i3(new qy8(profileStoriesView, (byte) 10), 180L);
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
                hc9 hc9Var = (hc9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    hc9Var.setRotationY(90.0f * f8);
                    hc9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    hc9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hc9Var.w0.b(hc9Var.D0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                hc9Var.setRotationY((1.0f - f9) * (-90.0f));
                hc9Var.E0 = (f9 * 0.3f) + 0.7f;
                hc9Var.invalidate();
                return;
            case 27:
                wq wqVar = (wq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - wqVar.b;
                ((kf9) wqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                wqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((hf1) this.b).a = intValue3;
                ((tb9) this.c).a(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((bt9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
