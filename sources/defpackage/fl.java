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
        pub pubVar;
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
                mf0 mf0Var = (mf0) this.b;
                mf0 mf0Var2 = (mf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf0Var.setScaleX(floatValue);
                mf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !mf0Var2.getImageReceiver().B()) {
                    mf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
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
                ((p62) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                return;
            case 6:
                gw1 gw1Var = (gw1) this.b;
                gw1 gw1Var2 = (gw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var2.wa = floatValue3;
                gw1Var2.fragmentView.invalidate();
                gw1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = bm.M(8.0f) * f2;
                gw1Var.p1.setTranslationY(M);
                gw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-bm.M(8.0f)) * floatValue3;
                gw1Var2.p1.setTranslationY(f3);
                gw1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                gw1Var.p1.getAvatarImageView().setScaleX(f4);
                gw1Var.p1.getAvatarImageView().setScaleY(f4);
                gw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                gw1Var2.p1.getAvatarImageView().setScaleX(f5);
                gw1Var2.p1.getAvatarImageView().setScaleY(f5);
                gw1Var2.p1.getAvatarImageView().setAlpha(f2);
                d12 d12Var = gw1Var2.b1;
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
                ((vw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                fb2 fb2Var = (fb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fb2Var.O.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                fb2Var.O.setTranslationY(((-pubVar.getHeight()) / 2.0f) * f6);
                fb2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-fb2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((km1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((lm1) this.c).invalidate();
                return;
            case 11:
                z73 z73Var = (z73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    z73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                z73Var.m.l0.invalidate();
                return;
            case 12:
                ((ve3) this.b).P((bh9) this.c);
                return;
            case 13:
                jj3 jj3Var = (jj3) this.b;
                sva svaVar = (sva) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                svaVar.setAlpha(f7);
                svaVar.setTranslationY((-bm.M(5.0f)) * floatValue7);
                jj3Var.E.setAlpha(floatValue7);
                jj3Var.E.setTranslationY(bm.M(5.0f) * f7);
                return;
            case 14:
                ((ok3) this.b).M.b5((mm3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                tl4 tl4Var = (tl4) this.b;
                ((ml) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) tl4Var.c).size()) {
                    if (!yo5.b) {
                        ((View) ((ArrayList) tl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                sd4 sd4Var = (sd4) this.b;
                HashSet hashSet = (HashSet) this.c;
                sd4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = sd4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    nd4 nd4Var = (nd4) obj3;
                    if (!hashSet.contains(nd4Var.getTag())) {
                        nd4Var.setAlpha(Math.min(1.0f, sd4Var.I * 1.3f));
                    }
                }
                sd4Var.requestLayout();
                return;
            case 17:
                sd4 sd4Var2 = (sd4) this.b;
                x24 x24Var = (x24) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd4Var2.G = floatValue8;
                float B = zu2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < sd4Var2.getChildCount()) {
                    sd4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                sd4Var2.requestLayout();
                if (sd4Var2.G * sd4Var2.F < 1.0f) {
                    x24Var.run();
                    return;
                }
                return;
            case 18:
                js4 js4Var = (js4) this.b;
                int[] iArr = (int[]) this.c;
                js4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{hp2.f(floatValue9, iArr[0], js4Var.h[0]), hp2.f(floatValue9, iArr[1], js4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                js4Var.b = linearGradient;
                linearGradient.setLocalMatrix(js4Var.c);
                paint.setShader(js4Var.b);
                js4Var.a.r.put(0, paint);
                js4Var.g.setColor(hp2.f(0.1f, hp2.f(floatValue9, iArr[1], js4Var.h[1]), -1));
                js4Var.f.setColor(hp2.f(0.1f, hp2.f(floatValue9, iArr[0], js4Var.h[0]), -16777216));
                js4Var.invalidateSelf();
                return;
            case 19:
                uh5 uh5Var = (uh5) this.b;
                uh5Var.getClass();
                ((tg5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                uh5Var.invalidate();
                return;
            case 20:
                mpc mpcVar = (mpc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                mpcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                pl8 pl8Var = photoViewer.F2;
                if (pl8Var != null) {
                    pl8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((km8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((jm8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((bu8) ((w88) this.b).c).r2;
                if (view instanceof yd2) {
                    ((yd2) view).r2();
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
                    if (doa.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new f49(profileStoriesView, (byte) 1), 180L);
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
                rc9 rc9Var = (rc9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    rc9Var.setRotationY(90.0f * f8);
                    rc9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    rc9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    rc9Var.t0.b(rc9Var.A0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                rc9Var.setRotationY((1.0f - f9) * (-90.0f));
                rc9Var.B0 = (f9 * 0.3f) + 0.7f;
                rc9Var.invalidate();
                return;
            case 27:
                kq kqVar = (kq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - kqVar.b;
                ((ag9) kqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                kqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((gf1) this.b).a = intValue3;
                ((qn9) this.c).b(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((vt9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
