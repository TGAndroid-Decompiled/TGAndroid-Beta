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
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class ll implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ll(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        tnb tnbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                w02 w02Var = (w02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (w02Var != null) {
                    o22 o22Var = w02Var.b;
                    o22Var.G0 = -1;
                    o22Var.H0 = intValue;
                    o22Var.b.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                df0 df0Var = (df0) this.b;
                df0 df0Var2 = (df0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                df0Var.setScaleX(floatValue);
                df0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !df0Var2.getImageReceiver().B()) {
                    df0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                pg0 pg0Var = (pg0) this.b;
                rl1 rl1Var = (rl1) this.c;
                rl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = pg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    rl1 rl1Var2 = (rl1) obj;
                    if (rl1Var2 != rl1Var) {
                        rl1Var2.f = (int) ((rl1Var2.g / 255.0f) * (255 - rl1Var.f));
                    }
                }
                pg0Var.invalidate();
                return;
            case 3:
                pg0 pg0Var2 = (pg0) this.b;
                ml1 ml1Var = (ml1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = pg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ml1 ml1Var2 = (ml1) obj2;
                    if (ml1Var2 == ml1Var) {
                        ml1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        ml1Var2.d = (int) ((1.0f - floatValue2) * ml1Var2.e);
                    }
                }
                pg0Var2.invalidate();
                return;
            case 4:
                ((gx) this.b).accept(Float.valueOf(((z21) this.c).getTranslationY()));
                return;
            case 5:
                ((z52) this.b).accept(Float.valueOf(((z21) this.c).getTranslationY()));
                return;
            case 6:
                zv1 zv1Var = (zv1) this.b;
                zv1 zv1Var2 = (zv1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var2.sa = floatValue3;
                zv1Var2.fragmentView.invalidate();
                zv1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float L = hm.L(8.0f) * f2;
                zv1Var.p1.setTranslationY(L);
                zv1Var.p1.getAvatarImageView().setTranslationY(-L);
                float f3 = (-hm.L(8.0f)) * floatValue3;
                zv1Var2.p1.setTranslationY(f3);
                zv1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                zv1Var.p1.getAvatarImageView().setScaleX(f4);
                zv1Var.p1.getAvatarImageView().setScaleY(f4);
                zv1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                zv1Var2.p1.getAvatarImageView().setScaleX(f5);
                zv1Var2.p1.getAvatarImageView().setScaleY(f5);
                zv1Var2.p1.getAvatarImageView().setAlpha(f2);
                v02 v02Var = zv1Var2.b1;
                if (v02Var != null) {
                    v02Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                ((gv3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                o22 o22Var2 = ((q12) this.b).d0;
                o22Var2.F1();
                g22 g22Var = o22Var2.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var2.d2;
                if (g22Var == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.m(o22Var2.i4);
                    return;
                }
                return;
            case 8:
                ja2 ja2Var = (ja2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ja2Var.O.setAlpha(floatValue4);
                float f6 = 1.0f - floatValue4;
                ja2Var.O.setTranslationY(((-tnbVar.getHeight()) / 2.0f) * f6);
                ja2Var.O.setScaleY((floatValue4 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ja2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 9:
                ((cm1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((dm1) this.c).invalidate();
                return;
            case 10:
                l63 l63Var = (l63) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    l63.g((View) arrayList4.get(i), floatValue5);
                    i++;
                }
                l63Var.m.l0.invalidate();
                return;
            case 11:
                ((hd3) this.b).P((xa9) this.c);
                return;
            case 12:
                xh3 xh3Var = (xh3) this.b;
                yoa yoaVar = (yoa) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue6;
                yoaVar.setAlpha(f7);
                yoaVar.setTranslationY((-hm.L(5.0f)) * floatValue6);
                xh3Var.E.setAlpha(floatValue6);
                xh3Var.E.setTranslationY(hm.L(5.0f) * f7);
                return;
            case 13:
                ((bj3) this.b).M.a5((al3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 14:
                bj4 bj4Var = (bj4) this.b;
                ((sl) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) bj4Var.c).size()) {
                    if (!lk5.b) {
                        ((View) ((ArrayList) bj4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 15:
                rp4 rp4Var = (rp4) this.b;
                int[] iArr = (int[]) this.c;
                rp4Var.getClass();
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{co2.f(floatValue7, iArr[0], rp4Var.h[0]), co2.f(floatValue7, iArr[1], rp4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                rp4Var.b = linearGradient;
                linearGradient.setLocalMatrix(rp4Var.c);
                paint.setShader(rp4Var.b);
                rp4Var.a.r.put(0, paint);
                rp4Var.g.setColor(co2.f(0.1f, co2.f(floatValue7, iArr[1], rp4Var.h[1]), -1));
                rp4Var.f.setColor(co2.f(0.1f, co2.f(floatValue7, iArr[0], rp4Var.h[0]), -16777216));
                rp4Var.invalidateSelf();
                return;
            case 16:
                gd5 gd5Var = (gd5) this.b;
                gd5Var.getClass();
                ((ec5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gd5Var.invalidate();
                return;
            case 17:
                mic micVar = (mic) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                micVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                jf8 jf8Var = photoViewer.F2;
                if (jf8Var != null) {
                    jf8Var.invalidateOutline();
                    return;
                }
                return;
            case 19:
                ((eg8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((dg8) this.b).invalidate();
                return;
            case 20:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((wn8) ((gg8) this.b).c).v2;
                if (view instanceof bd2) {
                    ((bd2) view).r2();
                    return;
                } else {
                    view.invalidate();
                    return;
                }
            case 21:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue8 > 0.2f) {
                    zArr[0] = true;
                    if (rha.o() > 0) {
                        hm.W3(profileStoriesView);
                        hm.d3(new aj8(profileStoriesView, (byte) 19), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue8);
                profileStoriesView.invalidate();
                return;
            case 22:
                ((TextView) this.b).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((TextView) this.c).setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                i69 i69Var = (i69) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue9 < 0.5f) {
                    float f8 = floatValue9 / 0.5f;
                    i69Var.setRotationY(90.0f * f8);
                    i69Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    i69Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    i69Var.t0.b(i69Var.A0, false);
                }
                float f9 = (floatValue9 - 0.5f) / 0.5f;
                i69Var.setRotationY((1.0f - f9) * (-90.0f));
                i69Var.B0 = (f9 * 0.3f) + 0.7f;
                i69Var.invalidate();
                return;
            case 24:
                kq kqVar = (kq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - kqVar.b;
                ((u99) kqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                kqVar.b = intValue2;
                return;
            case 25:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((se1) this.b).a = intValue3;
                ((y89) this.c).a(intValue3);
                return;
            case 26:
                View view2 = (View) this.c;
                ((vn9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 27:
                y7b y7bVar = (y7b) this.b;
                c55[] c55VarArr = (c55[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < c55VarArr.length) {
                    y7bVar.c[i] = (y7bVar.d[i] * floatValue10) + ((1.0f - floatValue10) * y7bVar.e[i]);
                    i++;
                }
                y7bVar.invalidate();
                return;
            case 28:
                kib kibVar = (kib) this.b;
                kibVar.getClass();
                ((jib) this.c).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kibVar.i();
                return;
            default:
                ((View) ((x4d) ((et8) this.b).b).d.getParent()).invalidate();
                return;
        }
    }
}
