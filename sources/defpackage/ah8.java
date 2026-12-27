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
public final class ah8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public ah8(tn9 tn9Var, it4 it4Var, ap9 ap9Var) {
        this.a = (byte) 9;
        this.c = tn9Var;
        this.b = it4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((mpe) this.b).a();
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
                h6b h6bVar = (h6b) obj;
                h6bVar.setVisibility(8);
                h6bVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                bp8 bp8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = bp8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                bp8Var.f = z;
                imageReceiver.e0(bitmap);
                imageReceiver.n0(0, 0, false);
                AnimatorSet animatorSet = bp8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = bp8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                bp8Var.h = true;
                bp8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                bp8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(bp8Var, bp8Var.I, 0.0f, 1.0f));
                bp8Var.s.setDuration(250L);
                bp8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                bp8Var.s.addListener(new zo8(bp8Var, (byte) 0));
                bp8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(d93.g);
                photoViewer.E2.addListener(new j58(this, (byte) 14));
                photoViewer.E2.start();
                return;
            case 2:
                ((ru8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((w19) obj).u1 = false;
                ((j19) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                j29 j29Var = (j29) obj;
                j29Var.B2 = false;
                j29Var.A2 = 1.0f;
                j29Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new em(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                r29 r29Var = (r29) obj;
                PremiumPreviewFragment premiumPreviewFragment = r29Var.n;
                ((o29) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != r29Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 6:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.w0;
                    if (pxa.o() > 0) {
                        an.c4(profileStoriesView);
                        an.i3(new d99(profileStoriesView, (byte) 7), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                hl9 hl9Var = (hl9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hl9Var.w0.b(hl9Var.D0, false);
                }
                hl9Var.setRotationY(0.0f);
                hl9Var.E0 = 1.0f;
                return;
            case 8:
                qn9 qn9Var = (qn9) obj;
                j97 j97Var = qn9Var.e;
                if (((ValueAnimator) j97Var.g) != null) {
                    ((oo9) j97Var.e).Z1 = false;
                    ArrayList arrayList = qn9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof rw5) {
                            ((rw5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((xh6) j97Var.f).getClass();
                        ap9.w0(view);
                        ((oo9) j97Var.e).removeView(view);
                        i5h i5hVar = (i5h) j97Var.i;
                        if (i5hVar != null) {
                            i5hVar.d(view);
                        }
                    }
                    ((oo9) j97Var.e).setScrollEnabled(true);
                    ((oo9) j97Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = a41.a;
                    int childCount = ((oo9) j97Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((oo9) j97Var.e).getChildAt(i4);
                        if (childAt2 instanceof rw5) {
                            ((rw5) childAt2).b(false, false);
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
                        if (view2 instanceof rw5) {
                            ((rw5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    rn9 rn9Var = qn9Var.d;
                    if (rn9Var != null) {
                        rn9Var.E();
                    }
                    i5h i5hVar2 = (i5h) j97Var.i;
                    if (i5hVar2 != null) {
                        i5hVar2.a();
                    }
                    ((SparseArray) j97Var.j).clear();
                    j97Var.g = null;
                    return;
                }
                return;
            case 9:
                it4 it4Var = (it4) obj2;
                it4Var.setAlpha(1.0f);
                ap9.w0(it4Var);
                tn9 tn9Var = (tn9) obj;
                tn9Var.c.remove(it4Var);
                tn9Var.a.removeView(it4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                tn9 tn9Var2 = (tn9) ((w62) obj).d;
                tn9Var2.g.remove((AnimatorSet) obj2);
                if (tn9Var2.g.isEmpty()) {
                    tn9Var2.b.clear();
                    tn9Var2.d = true;
                    tn9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                ey9 ey9Var = (ey9) obj;
                ey9Var.I = false;
                ey9Var.w.setAlpha(1.0f);
                ey9Var.w.s2.setVisibility(0);
                ey9Var.y.s(an.M(22.0f));
                ey9Var.y.setAlpha(255);
                wd2 wd2Var = ey9Var.s;
                wd2Var.e = true;
                wd2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                i2a i2aVar = (i2a) obj;
                i2aVar.b = true;
                i2aVar.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                ro3 ro3Var = (ro3) obj;
                if (ro3Var.h != null) {
                    ro3Var.h = null;
                    ro3Var.n.e();
                    ((yo3) obj2).onTransitionAnimationEnd(true, false);
                    ro3Var.e = 1.0f;
                    ro3Var.g();
                    ro3Var.d(false);
                    return;
                }
                return;
            case 14:
                ve1 ve1Var = (ve1) obj;
                ((k7a) obj2).setDraw(true);
                if (ve1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ve1Var.getParent()).removeView(ve1Var);
                    return;
                }
                return;
            case 15:
                zt8 zt8Var = (zt8) obj2;
                if (zt8Var != null) {
                    zt8Var.a.u0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                an.h3(new ay9(this, (byte) 23));
                return;
            case 16:
                ((fja) obj2).run();
                pja pjaVar = (pja) obj;
                fia fiaVar = pjaVar.b1;
                if (fiaVar != null) {
                    fiaVar.dismiss();
                    pjaVar.b1 = null;
                    return;
                }
                return;
            case 17:
                fla flaVar = (fla) obj;
                flaVar.removeView((cp5) obj2);
                flaVar.h.clear();
                flaVar.b = null;
                flaVar.c = false;
                ((gla) flaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                gqa gqaVar = (gqa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(gqaVar.C);
                } catch (Exception unused) {
                }
                tja tjaVar = gqaVar.D;
                if (tjaVar != null) {
                    an.r(tjaVar);
                    return;
                }
                return;
            case 19:
                enb enbVar = (enb) obj;
                enbVar.b = 0.0f;
                enbVar.invalidate();
                ((tca) obj2).invalidate();
                return;
            case 20:
                fla flaVar2 = (fla) obj;
                flaVar2.removeView((cp5) obj2);
                flaVar2.h.clear();
                flaVar2.b = null;
                flaVar2.c = false;
                mtb mtbVar = (mtb) flaVar2.n;
                mtbVar.b.setAllowDrawCursor(true);
                btb btbVar = mtbVar.h;
                if (btbVar != null) {
                    btbVar.run();
                }
                if (mtbVar.P) {
                    mtbVar.fullScroll(130);
                    mtbVar.P = false;
                    return;
                }
                return;
            case 21:
                mzb mzbVar = (mzb) obj;
                mzbVar.b.remove((lzb) obj2);
                mzbVar.i();
                return;
            case 22:
                che cheVar = (che) obj;
                cheVar.removeView((cp5) obj2);
                cheVar.e = null;
                cheVar.a = null;
                cheVar.b = false;
                UsersSelectActivity usersSelectActivity = cheVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((mpe) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                yqe yqeVar = (yqe) obj;
                yqeVar.i0.setScaleX(1.15f);
                yqeVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yqeVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = an.M(10.0f);
                marginLayoutParams.rightMargin = an.M(10.0f);
                yqeVar.i0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((ute) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((ute) obj).removeView((tte) obj2);
                return;
            default:
                h9f h9fVar = (h9f) obj2;
                h9fVar.a.d(1.0f);
                d9f.e((View) obj, h9fVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h6b) obj).setVisibility(0);
                return;
            case 23:
                ((mpe) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ah8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ah8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
