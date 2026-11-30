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
        hnb hnbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                a02 a02Var = (a02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (a02Var != null) {
                    s12 s12Var = a02Var.b;
                    s12Var.G0 = -1;
                    s12Var.H0 = intValue;
                    s12Var.b.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                de0 de0Var = (de0) this.b;
                de0 de0Var2 = (de0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                de0Var.setScaleX(floatValue);
                de0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !de0Var2.getImageReceiver().B()) {
                    de0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                pf0 pf0Var = (pf0) this.b;
                tk1 tk1Var = (tk1) this.c;
                tk1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = pf0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tk1 tk1Var2 = (tk1) obj;
                    if (tk1Var2 != tk1Var) {
                        tk1Var2.f = (int) ((tk1Var2.g / 255.0f) * (255 - tk1Var.f));
                    }
                }
                pf0Var.invalidate();
                return;
            case 3:
                pf0 pf0Var2 = (pf0) this.b;
                ok1 ok1Var = (ok1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = pf0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ok1 ok1Var2 = (ok1) obj2;
                    if (ok1Var2 == ok1Var) {
                        ok1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        ok1Var2.d = (int) ((1.0f - floatValue2) * ok1Var2.e);
                    }
                }
                pf0Var2.invalidate();
                return;
            case 4:
                ((gw) this.b).accept(Float.valueOf(((a21) this.c).getTranslationY()));
                return;
            case 5:
                ((d52) this.b).accept(Float.valueOf(((a21) this.c).getTranslationY()));
                return;
            case 6:
                cv1 cv1Var = (cv1) this.b;
                cv1 cv1Var2 = (cv1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var2.sa = floatValue3;
                cv1Var2.fragmentView.invalidate();
                cv1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = gl.M(8.0f) * f2;
                cv1Var.p1.setTranslationY(M);
                cv1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-gl.M(8.0f)) * floatValue3;
                cv1Var2.p1.setTranslationY(f3);
                cv1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                cv1Var.p1.getAvatarImageView().setScaleX(f4);
                cv1Var.p1.getAvatarImageView().setScaleY(f4);
                cv1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                cv1Var2.p1.getAvatarImageView().setScaleX(f5);
                cv1Var2.p1.getAvatarImageView().setScaleY(f5);
                cv1Var2.p1.getAvatarImageView().setAlpha(f2);
                zz1 zz1Var = cv1Var2.b1;
                if (zz1Var != null) {
                    zz1Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                ((hu3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                s12 s12Var2 = ((u02) this.b).d0;
                s12Var2.F1();
                k12 k12Var = s12Var2.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var2.d2;
                if (k12Var == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.m(s12Var2.i4);
                    return;
                }
                return;
            case 8:
                m92 m92Var = (m92) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m92Var.O.setAlpha(floatValue4);
                float f6 = 1.0f - floatValue4;
                m92Var.O.setTranslationY(((-hnbVar.getHeight()) / 2.0f) * f6);
                m92Var.O.setScaleY((floatValue4 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-m92Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 9:
                ((el1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fl1) this.c).invalidate();
                return;
            case 10:
                n53 n53Var = (n53) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    n53.g((View) arrayList4.get(i), floatValue5);
                    i++;
                }
                n53Var.m.l0.invalidate();
                return;
            case 11:
                ((ic3) this.b).P((na9) this.c);
                return;
            case 12:
                xg3 xg3Var = (xg3) this.b;
                qoa qoaVar = (qoa) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue6;
                qoaVar.setAlpha(f7);
                qoaVar.setTranslationY((-gl.M(5.0f)) * floatValue6);
                xg3Var.E.setAlpha(floatValue6);
                xg3Var.E.setTranslationY(gl.M(5.0f) * f7);
                return;
            case 13:
                ((di3) this.b).M.Z4((ck3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 14:
                si4 si4Var = (si4) this.b;
                ((rk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) si4Var.c).size()) {
                    if (!qj5.b) {
                        ((View) ((ArrayList) si4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 15:
                mp4 mp4Var = (mp4) this.b;
                int[] iArr = (int[]) this.c;
                mp4Var.getClass();
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{en2.f(floatValue7, iArr[0], mp4Var.h[0]), en2.f(floatValue7, iArr[1], mp4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                mp4Var.b = linearGradient;
                linearGradient.setLocalMatrix(mp4Var.c);
                paint.setShader(mp4Var.b);
                mp4Var.a.r.put(0, paint);
                mp4Var.g.setColor(en2.f(0.1f, en2.f(floatValue7, iArr[1], mp4Var.h[1]), -1));
                mp4Var.f.setColor(en2.f(0.1f, en2.f(floatValue7, iArr[0], mp4Var.h[0]), -16777216));
                mp4Var.invalidateSelf();
                return;
            case 16:
                kc5 kc5Var = (kc5) this.b;
                kc5Var.getClass();
                ((hb5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kc5Var.invalidate();
                return;
            case 17:
                bic bicVar = (bic) this.c;
                String[] strArr = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                bicVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                ze8 ze8Var = photoViewer.F2;
                if (ze8Var != null) {
                    ze8Var.invalidateOutline();
                    return;
                }
                return;
            case 19:
                ((uf8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((tf8) this.b).invalidate();
                return;
            case 20:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((on8) ((xf8) this.b).c).v2;
                if (view instanceof ec2) {
                    ((ec2) view).r2();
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
                    if (kha.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new om8(profileStoriesView, (byte) 18), 180L);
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
                a69 a69Var = (a69) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue9 < 0.5f) {
                    float f8 = floatValue9 / 0.5f;
                    a69Var.setRotationY(90.0f * f8);
                    a69Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    a69Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    a69Var.t0.b(a69Var.A0, false);
                }
                float f9 = (floatValue9 - 0.5f) / 0.5f;
                a69Var.setRotationY((1.0f - f9) * (-90.0f));
                a69Var.B0 = (f9 * 0.3f) + 0.7f;
                a69Var.invalidate();
                return;
            case 24:
                kp kpVar = (kp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - kpVar.b;
                ((l99) kpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                kpVar.b = intValue2;
                return;
            case 25:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((ud1) this.b).a = intValue3;
                ((ud9) this.c).j(intValue3);
                return;
            case 26:
                View view2 = (View) this.c;
                ((ln9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 27:
                r7b r7bVar = (r7b) this.b;
                g45[] g45VarArr = (g45[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < g45VarArr.length) {
                    r7bVar.c[i] = (r7bVar.d[i] * floatValue10) + ((1.0f - floatValue10) * r7bVar.e[i]);
                    i++;
                }
                r7bVar.invalidate();
                return;
            case 28:
                aib aibVar = (aib) this.b;
                aibVar.getClass();
                ((zhb) this.c).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aibVar.i();
                return;
            default:
                ((View) ((m4d) ((us8) this.b).b).d.getParent()).invalidate();
                return;
        }
    }
}
