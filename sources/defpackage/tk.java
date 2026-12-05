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
public final class tk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public tk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        dsb dsbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                y02 y02Var = (y02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (y02Var != null) {
                    y02Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                bf0 bf0Var = (bf0) this.b;
                bf0 bf0Var2 = (bf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf0Var.setScaleX(floatValue);
                bf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !bf0Var2.getImageReceiver().B()) {
                    bf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                ng0 ng0Var = (ng0) this.b;
                sl1 sl1Var = (sl1) this.c;
                sl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = ng0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sl1 sl1Var2 = (sl1) obj;
                    if (sl1Var2 != sl1Var) {
                        sl1Var2.f = (int) ((sl1Var2.g / 255.0f) * (255 - sl1Var.f));
                    }
                }
                ng0Var.invalidate();
                return;
            case 3:
                ng0 ng0Var2 = (ng0) this.b;
                nl1 nl1Var = (nl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = ng0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    nl1 nl1Var2 = (nl1) obj2;
                    if (nl1Var2 == nl1Var) {
                        nl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        nl1Var2.d = (int) ((1.0f - floatValue2) * nl1Var2.e);
                    }
                }
                ng0Var2.invalidate();
                return;
            case 4:
                ((tw) this.b).accept(Float.valueOf(((y21) this.c).getTranslationY()));
                return;
            case 5:
                ((j62) this.b).accept(Float.valueOf(((y21) this.c).getTranslationY()));
                return;
            case 6:
                bw1 bw1Var = (bw1) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var2.ta = floatValue3;
                bw1Var2.fragmentView.invalidate();
                bw1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = pl.M(8.0f) * f2;
                bw1Var.p1.setTranslationY(M);
                bw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-pl.M(8.0f)) * floatValue3;
                bw1Var2.p1.setTranslationY(f3);
                bw1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                bw1Var.p1.getAvatarImageView().setScaleX(f4);
                bw1Var.p1.getAvatarImageView().setScaleY(f4);
                bw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                bw1Var2.p1.getAvatarImageView().setScaleX(f5);
                bw1Var2.p1.getAvatarImageView().setScaleY(f5);
                bw1Var2.p1.getAvatarImageView().setAlpha(f2);
                x02 x02Var = bw1Var2.b1;
                if (x02Var != null) {
                    x02Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                w22 w22Var = (w22) this.b;
                k22 k22Var = (k22) this.c;
                if (w22Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    w22Var.f3.t = floatValue4;
                    k22Var.setTranslationY(-floatValue4);
                    f22 f22Var = w22Var.d;
                    if (f22Var != null) {
                        f22Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((bw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                w22 w22Var2 = ((t12) this.b).h0;
                w22Var2.l1();
                k22 k22Var2 = w22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var2.p1;
                if (k22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.t();
                    return;
                }
                return;
            case 9:
                ua2 ua2Var = (ua2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ua2Var.O.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                ua2Var.O.setTranslationY(((-dsbVar.getHeight()) / 2.0f) * f6);
                ua2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ua2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((dm1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((em1) this.c).invalidate();
                return;
            case 11:
                d73 d73Var = (d73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    d73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                d73Var.m.l0.invalidate();
                return;
            case 12:
                ((yd3) this.b).P((ue9) this.c);
                return;
            case 13:
                mi3 mi3Var = (mi3) this.b;
                gta gtaVar = (gta) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                gtaVar.setAlpha(f7);
                gtaVar.setTranslationY((-pl.M(5.0f)) * floatValue7);
                mi3Var.E.setAlpha(floatValue7);
                mi3Var.E.setTranslationY(pl.M(5.0f) * f7);
                return;
            case 14:
                ((sj3) this.b).M.a5((ql3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                bl4 bl4Var = (bl4) this.b;
                ((al) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) bl4Var.c).size()) {
                    if (!um5.b) {
                        ((View) ((ArrayList) bl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                xc4 xc4Var = (xc4) this.b;
                HashSet hashSet = (HashSet) this.c;
                xc4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = xc4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    sc4 sc4Var = (sc4) obj3;
                    if (!hashSet.contains(sc4Var.getTag())) {
                        sc4Var.setAlpha(Math.min(1.0f, xc4Var.I * 1.3f));
                    }
                }
                xc4Var.requestLayout();
                return;
            case 17:
                xc4 xc4Var2 = (xc4) this.b;
                d24 d24Var = (d24) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc4Var2.G = floatValue8;
                float B = zt2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < xc4Var2.getChildCount()) {
                    xc4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                xc4Var2.requestLayout();
                if (xc4Var2.G * xc4Var2.F < 1.0f) {
                    d24Var.run();
                    return;
                }
                return;
            case 18:
                qr4 qr4Var = (qr4) this.b;
                int[] iArr = (int[]) this.c;
                qr4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{mo2.f(floatValue9, iArr[0], qr4Var.h[0]), mo2.f(floatValue9, iArr[1], qr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                qr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(qr4Var.c);
                paint.setShader(qr4Var.b);
                qr4Var.a.r.put(0, paint);
                qr4Var.g.setColor(mo2.f(0.1f, mo2.f(floatValue9, iArr[1], qr4Var.h[1]), -1));
                qr4Var.f.setColor(mo2.f(0.1f, mo2.f(floatValue9, iArr[0], qr4Var.h[0]), -16777216));
                qr4Var.invalidateSelf();
                return;
            case 19:
                pf5 pf5Var = (pf5) this.b;
                pf5Var.getClass();
                ((ne5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                pf5Var.invalidate();
                return;
            case 20:
                bnc bncVar = (bnc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                bncVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                jj8 jj8Var = photoViewer.F2;
                if (jj8Var != null) {
                    jj8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((fk8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ek8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((zr8) ((ik8) this.b).c).r2;
                if (view instanceof ld2) {
                    ((ld2) view).r2();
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
                    if (tla.o() > 0) {
                        pl.Y3(profileStoriesView);
                        pl.f3(new vj8(profileStoriesView, (byte) 26), 180L);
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
                ka9 ka9Var = (ka9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    ka9Var.setRotationY(90.0f * f8);
                    ka9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    ka9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ka9Var.t0.b(ka9Var.A0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                ka9Var.setRotationY((1.0f - f9) * (-90.0f));
                ka9Var.B0 = (f9 * 0.3f) + 0.7f;
                ka9Var.invalidate();
                return;
            case 27:
                xp xpVar = (xp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - xpVar.b;
                ((td9) xpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                xpVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((te1) this.b).a = intValue3;
                ((pl9) this.c).l(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((rr9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
