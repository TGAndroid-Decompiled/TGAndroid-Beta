package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;
public final class li8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public li8(gd9 gd9Var, wn4 wn4Var, pe9 pe9Var) {
        this.a = (byte) 8;
        this.c = gd9Var;
        this.b = wn4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((arc) this.b).a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ze8 ze8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = ze8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                ze8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = ze8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = ze8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                ze8Var.h = true;
                ze8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                ze8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ze8Var, ze8Var.F, 0.0f, 1.0f));
                ze8Var.s.setDuration(250L);
                ze8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                ze8Var.s.addListener(new xe8(ze8Var, (byte) 0));
                ze8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(n63.g);
                photoViewer.B2.addListener(new m58(this, (byte) 9));
                photoViewer.B2.start();
                return;
            case 1:
                ((qk8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 2:
                ((tr8) obj).r1 = false;
                ((hr8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 3:
                gs8 gs8Var = (gs8) obj;
                gs8Var.y2 = false;
                gs8Var.x2 = 1.0f;
                gs8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new zk(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 4:
                os8 os8Var = (os8) obj;
                PremiumPreviewFragment premiumPreviewFragment = os8Var.n;
                ((ls8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != os8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (fma.o() > 0) {
                        ul.Y3(profileStoriesView);
                        ul.f3(new dk8(profileStoriesView, (byte) 26), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 6:
                ta9 ta9Var = (ta9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ta9Var.t0.b(ta9Var.A0, false);
                }
                ta9Var.setRotationY(0.0f);
                ta9Var.B0 = 1.0f;
                return;
            case 7:
                dd9 dd9Var = (dd9) obj;
                v07 v07Var = dd9Var.e;
                if (((ValueAnimator) v07Var.h) != null) {
                    ((ce9) v07Var.e).W1 = false;
                    ArrayList arrayList = dd9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof yo5) {
                            ((yo5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((l96) v07Var.f).getClass();
                        pe9.w0(view);
                        ((ce9) v07Var.e).removeView(view);
                        y5f y5fVar = (y5f) v07Var.r;
                        if (y5fVar != null) {
                            y5fVar.d(view);
                        }
                    }
                    ((ce9) v07Var.e).setScrollEnabled(true);
                    ((ce9) v07Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = j21.a;
                    int childCount = ((ce9) v07Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((ce9) v07Var.e).getChildAt(i4);
                        if (childAt2 instanceof yo5) {
                            ((yo5) childAt2).b(false, false);
                        }
                        childAt2.setTranslationY(0.0f);
                    }
                    ArrayList arrayList2 = (ArrayList) obj2;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        View view2 = (View) obj4;
                        if (view2 instanceof yo5) {
                            ((yo5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    ed9 ed9Var = dd9Var.d;
                    if (ed9Var != null) {
                        ed9Var.E();
                    }
                    y5f y5fVar2 = (y5f) v07Var.r;
                    if (y5fVar2 != null) {
                        y5fVar2.a();
                    }
                    ((SparseArray) v07Var.s).clear();
                    v07Var.h = null;
                    return;
                }
                return;
            case 8:
                wn4 wn4Var = (wn4) obj2;
                wn4Var.setAlpha(1.0f);
                pe9.w0(wn4Var);
                gd9 gd9Var = (gd9) obj;
                gd9Var.c.remove(wn4Var);
                gd9Var.a.removeView(wn4Var);
                return;
            case 9:
                super.onAnimationEnd(animator);
                gd9 gd9Var2 = (gd9) ((e52) obj).d;
                gd9Var2.g.remove((AnimatorSet) obj2);
                if (gd9Var2.g.isEmpty()) {
                    gd9Var2.b.clear();
                    gd9Var2.d = true;
                    gd9Var2.a.invalidate();
                    return;
                }
                return;
            case 10:
                yn9 yn9Var = (yn9) obj;
                yn9Var.F = false;
                yn9Var.w.setAlpha(1.0f);
                yn9Var.w.p2.setVisibility(0);
                yn9Var.y.s(ul.M(22.0f));
                yn9Var.y.setAlpha(255);
                tb2 tb2Var = yn9Var.s;
                tb2Var.e = true;
                tb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 11:
                cs9 cs9Var = (cs9) obj;
                cs9Var.b = true;
                cs9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 12:
                pk3 pk3Var = (pk3) obj;
                if (pk3Var.h != null) {
                    pk3Var.h = null;
                    pk3Var.n.e();
                    ((wk3) obj2).onTransitionAnimationEnd(true, false);
                    pk3Var.e = 1.0f;
                    pk3Var.g();
                    pk3Var.d(false);
                    return;
                }
                return;
            case 13:
                cd1 cd1Var = (cd1) obj;
                ((rw9) obj2).setDraw(true);
                if (cd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) cd1Var.getParent()).removeView(cd1Var);
                    return;
                }
                return;
            case 14:
                xj8 xj8Var = (xj8) obj2;
                if (xj8Var != null) {
                    xj8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                ul.e3(new lx9(this, (byte) 10));
                return;
            case 15:
                ((g8a) obj2).run();
                r8a r8aVar = (r8a) obj;
                g7a g7aVar = r8aVar.Y0;
                if (g7aVar != null) {
                    g7aVar.dismiss();
                    r8aVar.Y0 = null;
                    return;
                }
                return;
            case 16:
                daa daaVar = (daa) obj;
                daaVar.removeView((ih5) obj2);
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                ((eaa) daaVar.n).b.setAllowDrawCursor(true);
                return;
            case 17:
                ffa ffaVar = (ffa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ffaVar.C);
                } catch (Exception unused) {
                }
                b4a b4aVar = ffaVar.D;
                if (b4aVar != null) {
                    ul.r(b4aVar);
                    return;
                }
                return;
            case 18:
                lbb lbbVar = (lbb) obj;
                lbbVar.b = 0.0f;
                lbbVar.invalidate();
                ((z1a) obj2).invalidate();
                return;
            case 19:
                daa daaVar2 = (daa) obj;
                daaVar2.removeView((ih5) obj2);
                daaVar2.h.clear();
                daaVar2.b = null;
                daaVar2.c = false;
                lhb lhbVar = (lhb) daaVar2.n;
                lhbVar.b.setAllowDrawCursor(true);
                ahb ahbVar = lhbVar.h;
                if (ahbVar != null) {
                    ahbVar.run();
                }
                if (lhbVar.M) {
                    lhbVar.fullScroll(130);
                    lhbVar.M = false;
                    return;
                }
                return;
            case 20:
                bnb bnbVar = (bnb) obj;
                bnbVar.b.remove((anb) obj2);
                bnbVar.i();
                return;
            case 21:
                zjc zjcVar = (zjc) obj;
                zjcVar.removeView((ih5) obj2);
                zjcVar.e = null;
                zjcVar.a = null;
                zjcVar.b = false;
                UsersSelectActivity usersSelectActivity = zjcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 22:
                ((arc) obj2).c();
                return;
            case 23:
                ((Runnable) obj2).run();
                msc mscVar = (msc) obj;
                mscVar.f0.setScaleX(1.15f);
                mscVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mscVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = ul.M(10.0f);
                marginLayoutParams.rightMargin = ul.M(10.0f);
                mscVar.f0.setVisibility(8);
                return;
            case 24:
                TextView textView = ((dvc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 25:
                ((dvc) obj).removeView((cvc) obj2);
                return;
            default:
                kad kadVar = (kad) obj2;
                kadVar.a.d(1.0f);
                gad.e((View) obj, kadVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 22:
                ((arc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public li8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public li8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
