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
public final class sk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public sk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        pqb pqbVar;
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
                af0 af0Var = (af0) this.b;
                af0 af0Var2 = (af0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af0Var.setScaleX(floatValue);
                af0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !af0Var2.getImageReceiver().B()) {
                    af0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                mg0 mg0Var = (mg0) this.b;
                sl1 sl1Var = (sl1) this.c;
                sl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = mg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sl1 sl1Var2 = (sl1) obj;
                    if (sl1Var2 != sl1Var) {
                        sl1Var2.f = (int) ((sl1Var2.g / 255.0f) * (255 - sl1Var.f));
                    }
                }
                mg0Var.invalidate();
                return;
            case 3:
                mg0 mg0Var2 = (mg0) this.b;
                nl1 nl1Var = (nl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = mg0Var2.c;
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
                mg0Var2.invalidate();
                return;
            case 4:
                ((sw) this.b).accept(Float.valueOf(((x21) this.c).getTranslationY()));
                return;
            case 5:
                ((j62) this.b).accept(Float.valueOf(((x21) this.c).getTranslationY()));
                return;
            case 6:
                bw1 bw1Var = (bw1) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var2.ta = floatValue3;
                bw1Var2.fragmentView.invalidate();
                bw1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = ol.M(8.0f) * f2;
                bw1Var.p1.setTranslationY(M);
                bw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-ol.M(8.0f)) * floatValue3;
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
                ((zv3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                ua2Var.O.setTranslationY(((-pqbVar.getHeight()) / 2.0f) * f6);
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
                ((yd3) this.b).P((od9) this.c);
                return;
            case 13:
                mi3 mi3Var = (mi3) this.b;
                tra traVar = (tra) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                traVar.setAlpha(f7);
                traVar.setTranslationY((-ol.M(5.0f)) * floatValue7);
                mi3Var.E.setAlpha(floatValue7);
                mi3Var.E.setTranslationY(ol.M(5.0f) * f7);
                return;
            case 14:
                ((sj3) this.b).M.a5((ql3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                pk4 pk4Var = (pk4) this.b;
                ((zk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) pk4Var.c).size()) {
                    if (!lm5.b) {
                        ((View) ((ArrayList) pk4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                gr4 gr4Var = (gr4) this.b;
                int[] iArr = (int[]) this.c;
                gr4Var.getClass();
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{lo2.f(floatValue8, iArr[0], gr4Var.h[0]), lo2.f(floatValue8, iArr[1], gr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                gr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(gr4Var.c);
                paint.setShader(gr4Var.b);
                gr4Var.a.r.put(0, paint);
                gr4Var.g.setColor(lo2.f(0.1f, lo2.f(floatValue8, iArr[1], gr4Var.h[1]), -1));
                gr4Var.f.setColor(lo2.f(0.1f, lo2.f(floatValue8, iArr[0], gr4Var.h[0]), -16777216));
                gr4Var.invalidateSelf();
                return;
            case 17:
                gf5 gf5Var = (gf5) this.b;
                gf5Var.getClass();
                ((ee5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gf5Var.invalidate();
                return;
            case 18:
                llc llcVar = (llc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                llcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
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
                bi8 bi8Var = photoViewer.F2;
                if (bi8Var != null) {
                    bi8Var.invalidateOutline();
                    return;
                }
                return;
            case 20:
                ((wi8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((vi8) this.b).invalidate();
                return;
            case 21:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((pq8) ((zi8) this.b).c).r2;
                if (view instanceof ld2) {
                    ((ld2) view).r2();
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
                    if (lka.o() > 0) {
                        ol.X3(profileStoriesView);
                        ol.e3(new qj8(profileStoriesView, (byte) 21), 180L);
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
                b99 b99Var = (b99) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue10 < 0.5f) {
                    float f8 = floatValue10 / 0.5f;
                    b99Var.setRotationY(90.0f * f8);
                    b99Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    b99Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    b99Var.t0.b(b99Var.A0, false);
                }
                float f9 = (floatValue10 - 0.5f) / 0.5f;
                b99Var.setRotationY((1.0f - f9) * (-90.0f));
                b99Var.B0 = (f9 * 0.3f) + 0.7f;
                b99Var.invalidate();
                return;
            case 25:
                wp wpVar = (wp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - wpVar.b;
                ((lc9) wpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                wpVar.b = intValue2;
                return;
            case 26:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((se1) this.b).a = intValue3;
                ((ik9) this.c).d(intValue3);
                return;
            case 27:
                View view2 = (View) this.c;
                ((mq9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 28:
                vab vabVar = (vab) this.b;
                b75[] b75VarArr = (b75[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < b75VarArr.length) {
                    vabVar.c[i] = (vabVar.d[i] * floatValue11) + ((1.0f - floatValue11) * vabVar.e[i]);
                    i++;
                }
                vabVar.invalidate();
                return;
            default:
                flb flbVar = (flb) this.b;
                flbVar.getClass();
                ((elb) this.c).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                flbVar.i();
                return;
        }
    }
}
