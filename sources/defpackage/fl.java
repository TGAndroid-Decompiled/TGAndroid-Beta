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
public final class fl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public fl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gtb gtbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                h12 h12Var = (h12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (h12Var != null) {
                    h12Var.b.d.invalidate();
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
                dm1 dm1Var = (dm1) this.c;
                dm1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = xg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dm1 dm1Var2 = (dm1) obj;
                    if (dm1Var2 != dm1Var) {
                        dm1Var2.f = (int) ((dm1Var2.g / 255.0f) * (255 - dm1Var.f));
                    }
                }
                xg0Var.invalidate();
                return;
            case 3:
                xg0 xg0Var2 = (xg0) this.b;
                yl1 yl1Var = (yl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = xg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    yl1 yl1Var2 = (yl1) obj2;
                    if (yl1Var2 == yl1Var) {
                        yl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        yl1Var2.d = (int) ((1.0f - floatValue2) * yl1Var2.e);
                    }
                }
                xg0Var2.invalidate();
                return;
            case 4:
                ((dx) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                return;
            case 5:
                ((s62) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                return;
            case 6:
                kw1 kw1Var = (kw1) this.b;
                kw1 kw1Var2 = (kw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var2.ta = floatValue3;
                kw1Var2.fragmentView.invalidate();
                kw1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = bm.M(8.0f) * f2;
                kw1Var.p1.setTranslationY(M);
                kw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-bm.M(8.0f)) * floatValue3;
                kw1Var2.p1.setTranslationY(f3);
                kw1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                kw1Var.p1.getAvatarImageView().setScaleX(f4);
                kw1Var.p1.getAvatarImageView().setScaleY(f4);
                kw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                kw1Var2.p1.getAvatarImageView().setScaleX(f5);
                kw1Var2.p1.getAvatarImageView().setScaleY(f5);
                kw1Var2.p1.getAvatarImageView().setAlpha(f2);
                g12 g12Var = kw1Var2.b1;
                if (g12Var != null) {
                    g12Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                f32 f32Var = (f32) this.b;
                t22 t22Var = (t22) this.c;
                if (f32Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    f32Var.f3.t = floatValue4;
                    t22Var.setTranslationY(-floatValue4);
                    o22 o22Var = f32Var.d;
                    if (o22Var != null) {
                        o22Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((jw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                f32 f32Var2 = ((c22) this.b).h0;
                f32Var2.l1();
                t22 t22Var2 = f32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var2.p1;
                if (t22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                eb2 eb2Var = (eb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eb2Var.O.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                eb2Var.O.setTranslationY(((-gtbVar.getHeight()) / 2.0f) * f6);
                eb2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-eb2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((om1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((pm1) this.c).invalidate();
                return;
            case 11:
                n73 n73Var = (n73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    n73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                n73Var.m.l0.invalidate();
                return;
            case 12:
                ((je3) this.b).P((ig9) this.c);
                return;
            case 13:
                yi3 yi3Var = (yi3) this.b;
                qua quaVar = (qua) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                quaVar.setAlpha(f7);
                quaVar.setTranslationY((-bm.M(5.0f)) * floatValue7);
                yi3Var.E.setAlpha(floatValue7);
                yi3Var.E.setTranslationY(bm.M(5.0f) * f7);
                return;
            case 14:
                ((ck3) this.b).M.a5((am3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                hl4 hl4Var = (hl4) this.b;
                ((ml) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) hl4Var.c).size()) {
                    if (!eo5.b) {
                        ((View) ((ArrayList) hl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                fd4 fd4Var = (fd4) this.b;
                HashSet hashSet = (HashSet) this.c;
                fd4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = fd4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    ad4 ad4Var = (ad4) obj3;
                    if (!hashSet.contains(ad4Var.getTag())) {
                        ad4Var.setAlpha(Math.min(1.0f, fd4Var.I * 1.3f));
                    }
                }
                fd4Var.requestLayout();
                return;
            case 17:
                fd4 fd4Var2 = (fd4) this.b;
                i04 i04Var = (i04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd4Var2.G = floatValue8;
                float B = lu2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < fd4Var2.getChildCount()) {
                    fd4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                fd4Var2.requestLayout();
                if (fd4Var2.G * fd4Var2.F < 1.0f) {
                    i04Var.run();
                    return;
                }
                return;
            case 18:
                yr4 yr4Var = (yr4) this.b;
                int[] iArr = (int[]) this.c;
                yr4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{vo2.f(floatValue9, iArr[0], yr4Var.h[0]), vo2.f(floatValue9, iArr[1], yr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                yr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(yr4Var.c);
                paint.setShader(yr4Var.b);
                yr4Var.a.r.put(0, paint);
                yr4Var.g.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[1], yr4Var.h[1]), -1));
                yr4Var.f.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[0], yr4Var.h[0]), -16777216));
                yr4Var.invalidateSelf();
                return;
            case 19:
                zg5 zg5Var = (zg5) this.b;
                zg5Var.getClass();
                ((yf5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                zg5Var.invalidate();
                return;
            case 20:
                doc docVar = (doc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                docVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                yk8 yk8Var = photoViewer.F2;
                if (yk8Var != null) {
                    yk8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((tl8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((sl8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((lt8) ((qj8) this.b).c).r2;
                if (view instanceof vd2) {
                    ((vd2) view).q2();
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
                    if (bna.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new o39(profileStoriesView, (byte) 1), 180L);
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
                zb9 zb9Var = (zb9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    zb9Var.setRotationY(90.0f * f8);
                    zb9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    zb9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    zb9Var.t0.b(zb9Var.A0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                zb9Var.setRotationY((1.0f - f9) * (-90.0f));
                zb9Var.B0 = (f9 * 0.3f) + 0.7f;
                zb9Var.invalidate();
                return;
            case 27:
                jq jqVar = (jq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jqVar.b;
                ((hf9) jqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((df1) this.b).a = intValue3;
                ((qj9) this.c).b(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((xs9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
