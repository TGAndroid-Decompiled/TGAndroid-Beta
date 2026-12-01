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
public final class kk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public kk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vpb vpbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                l02 l02Var = (l02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (l02Var != null) {
                    l02Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                ne0 ne0Var = (ne0) this.b;
                ne0 ne0Var2 = (ne0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne0Var.setScaleX(floatValue);
                ne0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !ne0Var2.getImageReceiver().B()) {
                    ne0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                zf0 zf0Var = (zf0) this.b;
                fl1 fl1Var = (fl1) this.c;
                fl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = zf0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fl1 fl1Var2 = (fl1) obj;
                    if (fl1Var2 != fl1Var) {
                        fl1Var2.f = (int) ((fl1Var2.g / 255.0f) * (255 - fl1Var.f));
                    }
                }
                zf0Var.invalidate();
                return;
            case 3:
                zf0 zf0Var2 = (zf0) this.b;
                al1 al1Var = (al1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = zf0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    al1 al1Var2 = (al1) obj2;
                    if (al1Var2 == al1Var) {
                        al1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        al1Var2.d = (int) ((1.0f - floatValue2) * al1Var2.e);
                    }
                }
                zf0Var2.invalidate();
                return;
            case 4:
                ((fw) this.b).accept(Float.valueOf(((l21) this.c).getTranslationY()));
                return;
            case 5:
                ((w52) this.b).accept(Float.valueOf(((l21) this.c).getTranslationY()));
                return;
            case 6:
                ov1 ov1Var = (ov1) this.b;
                ov1 ov1Var2 = (ov1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var2.ta = floatValue3;
                ov1Var2.fragmentView.invalidate();
                ov1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = gl.M(8.0f) * f2;
                ov1Var.p1.setTranslationY(M);
                ov1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-gl.M(8.0f)) * floatValue3;
                ov1Var2.p1.setTranslationY(f3);
                ov1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                ov1Var.p1.getAvatarImageView().setScaleX(f4);
                ov1Var.p1.getAvatarImageView().setScaleY(f4);
                ov1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                ov1Var2.p1.getAvatarImageView().setScaleX(f5);
                ov1Var2.p1.getAvatarImageView().setScaleY(f5);
                ov1Var2.p1.getAvatarImageView().setAlpha(f2);
                k02 k02Var = ov1Var2.b1;
                if (k02Var != null) {
                    k02Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                j22 j22Var = (j22) this.b;
                x12 x12Var = (x12) this.c;
                if (j22Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    j22Var.f3.t = floatValue4;
                    x12Var.setTranslationY(-floatValue4);
                    s12 s12Var = j22Var.d;
                    if (s12Var != null) {
                        s12Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((gv3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                j22 j22Var2 = ((g12) this.b).h0;
                j22Var2.l1();
                x12 x12Var2 = j22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var2.p1;
                if (x12Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.t();
                    return;
                }
                return;
            case 9:
                ha2 ha2Var = (ha2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha2Var.O.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                ha2Var.O.setTranslationY(((-vpbVar.getHeight()) / 2.0f) * f6);
                ha2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ha2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((ql1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((rl1) this.c).invalidate();
                return;
            case 11:
                k63 k63Var = (k63) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    k63.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                k63Var.m.l0.invalidate();
                return;
            case 12:
                ((fd3) this.b).P((yc9) this.c);
                return;
            case 13:
                th3 th3Var = (th3) this.b;
                dra draVar = (dra) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                draVar.setAlpha(f7);
                draVar.setTranslationY((-gl.M(5.0f)) * floatValue7);
                th3Var.E.setAlpha(floatValue7);
                th3Var.E.setTranslationY(gl.M(5.0f) * f7);
                return;
            case 14:
                ((zi3) this.b).M.Z4((xk3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                wj4 wj4Var = (wj4) this.b;
                ((rk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) wj4Var.c).size()) {
                    if (!sl5.b) {
                        ((View) ((ArrayList) wj4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                oq4 oq4Var = (oq4) this.b;
                int[] iArr = (int[]) this.c;
                oq4Var.getClass();
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{yn2.f(floatValue8, iArr[0], oq4Var.h[0]), yn2.f(floatValue8, iArr[1], oq4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                oq4Var.b = linearGradient;
                linearGradient.setLocalMatrix(oq4Var.c);
                paint.setShader(oq4Var.b);
                oq4Var.a.r.put(0, paint);
                oq4Var.g.setColor(yn2.f(0.1f, yn2.f(floatValue8, iArr[1], oq4Var.h[1]), -1));
                oq4Var.f.setColor(yn2.f(0.1f, yn2.f(floatValue8, iArr[0], oq4Var.h[0]), -16777216));
                oq4Var.invalidateSelf();
                return;
            case 17:
                ne5 ne5Var = (ne5) this.b;
                ne5Var.getClass();
                ((ld5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ne5Var.invalidate();
                return;
            case 18:
                okc okcVar = (okc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                okcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                lh8 lh8Var = photoViewer.F2;
                if (lh8Var != null) {
                    lh8Var.invalidateOutline();
                    return;
                }
                return;
            case 20:
                ((gi8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fi8) this.b).invalidate();
                return;
            case 21:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((aq8) ((ji8) this.b).c).r2;
                if (view instanceof yc2) {
                    ((yc2) view).r2();
                    return;
                } else {
                    view.invalidate();
                    return;
                }
            case 22:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue9 > 0.2f) {
                    zArr[0] = true;
                    if (vja.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new dl8(profileStoriesView, (byte) 20), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue9);
                profileStoriesView.invalidate();
                return;
            case 23:
                ((TextView) this.b).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((TextView) this.c).setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                j89 j89Var = (j89) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue10 < 0.5f) {
                    float f8 = floatValue10 / 0.5f;
                    j89Var.setRotationY(90.0f * f8);
                    j89Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    j89Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    j89Var.t0.b(j89Var.A0, false);
                }
                float f9 = (floatValue10 - 0.5f) / 0.5f;
                j89Var.setRotationY((1.0f - f9) * (-90.0f));
                j89Var.B0 = (f9 * 0.3f) + 0.7f;
                j89Var.invalidate();
                return;
            case 25:
                jp jpVar = (jp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jpVar.b;
                ((tb9) jpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jpVar.b = intValue2;
                return;
            case 26:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((ge1) this.b).a = intValue3;
                ((fg9) this.c).d(intValue3);
                return;
            case 27:
                View view2 = (View) this.c;
                ((vp9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 28:
                cab cabVar = (cab) this.b;
                i65[] i65VarArr = (i65[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < i65VarArr.length) {
                    cabVar.c[i] = (cabVar.d[i] * floatValue11) + ((1.0f - floatValue11) * cabVar.e[i]);
                    i++;
                }
                cabVar.invalidate();
                return;
            default:
                mkb mkbVar = (mkb) this.b;
                mkbVar.getClass();
                ((lkb) this.c).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkbVar.i();
                return;
        }
    }
}
