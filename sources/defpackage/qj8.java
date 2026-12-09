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
public final class qj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public qj8(le9 le9Var, bo4 bo4Var, tf9 tf9Var) {
        this.a = (byte) 8;
        this.c = le9Var;
        this.b = bo4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((trc) this.b).a();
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
                eg8 eg8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = eg8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                eg8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = eg8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = eg8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                eg8Var.h = true;
                eg8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                eg8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(eg8Var, eg8Var.F, 0.0f, 1.0f));
                eg8Var.s.setDuration(250L);
                eg8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                eg8Var.s.addListener(new cg8(eg8Var, (byte) 0));
                eg8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(t63.g);
                photoViewer.B2.addListener(new v48(this, (byte) 11));
                photoViewer.B2.start();
                return;
            case 1:
                ((xl8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 2:
                ((ys8) obj).r1 = false;
                ((ms8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 3:
                lt8 lt8Var = (lt8) obj;
                lt8Var.y2 = false;
                lt8Var.x2 = 1.0f;
                lt8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new fl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 4:
                tt8 tt8Var = (tt8) obj;
                PremiumPreviewFragment premiumPreviewFragment = tt8Var.n;
                ((qt8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != tt8Var.e) {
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
                    if (bna.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new o39(profileStoriesView, (byte) 1), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 6:
                zb9 zb9Var = (zb9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    zb9Var.t0.b(zb9Var.A0, false);
                }
                zb9Var.setRotationY(0.0f);
                zb9Var.B0 = 1.0f;
                return;
            case 7:
                ie9 ie9Var = (ie9) obj;
                z17 z17Var = ie9Var.e;
                if (((ValueAnimator) z17Var.h) != null) {
                    ((hf9) z17Var.e).W1 = false;
                    ArrayList arrayList = ie9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof cq5) {
                            ((cq5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((ra6) z17Var.f).getClass();
                        tf9.w0(view);
                        ((hf9) z17Var.e).removeView(view);
                        t6f t6fVar = (t6f) z17Var.r;
                        if (t6fVar != null) {
                            t6fVar.d(view);
                        }
                    }
                    ((hf9) z17Var.e).setScrollEnabled(true);
                    ((hf9) z17Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = o21.a;
                    int childCount = ((hf9) z17Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((hf9) z17Var.e).getChildAt(i4);
                        if (childAt2 instanceof cq5) {
                            ((cq5) childAt2).b(false, false);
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
                        if (view2 instanceof cq5) {
                            ((cq5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    je9 je9Var = ie9Var.d;
                    if (je9Var != null) {
                        je9Var.E();
                    }
                    t6f t6fVar2 = (t6f) z17Var.r;
                    if (t6fVar2 != null) {
                        t6fVar2.a();
                    }
                    ((SparseArray) z17Var.s).clear();
                    z17Var.h = null;
                    return;
                }
                return;
            case 8:
                bo4 bo4Var = (bo4) obj2;
                bo4Var.setAlpha(1.0f);
                tf9.w0(bo4Var);
                le9 le9Var = (le9) obj;
                le9Var.c.remove(bo4Var);
                le9Var.a.removeView(bo4Var);
                return;
            case 9:
                super.onAnimationEnd(animator);
                le9 le9Var2 = (le9) ((i52) obj).d;
                le9Var2.g.remove((AnimatorSet) obj2);
                if (le9Var2.g.isEmpty()) {
                    le9Var2.b.clear();
                    le9Var2.d = true;
                    le9Var2.a.invalidate();
                    return;
                }
                return;
            case 10:
                so9 so9Var = (so9) obj;
                so9Var.F = false;
                so9Var.w.setAlpha(1.0f);
                so9Var.w.p2.setVisibility(0);
                so9Var.y.s(bm.M(22.0f));
                so9Var.y.setAlpha(255);
                yb2 yb2Var = so9Var.s;
                yb2Var.e = true;
                yb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 11:
                xs9 xs9Var = (xs9) obj;
                xs9Var.b = true;
                xs9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 12:
                tk3 tk3Var = (tk3) obj;
                if (tk3Var.h != null) {
                    tk3Var.h = null;
                    tk3Var.n.e();
                    ((al3) obj2).onTransitionAnimationEnd(true, false);
                    tk3Var.e = 1.0f;
                    tk3Var.g();
                    tk3Var.d(false);
                    return;
                }
                return;
            case 13:
                hd1 hd1Var = (hd1) obj;
                ((nx9) obj2).setDraw(true);
                if (hd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hd1Var.getParent()).removeView(hd1Var);
                    return;
                }
                return;
            case 14:
                el8 el8Var = (el8) obj2;
                if (el8Var != null) {
                    el8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                bm.f3(new ku9(this, (byte) 16));
                return;
            case 15:
                ((b9a) obj2).run();
                m9a m9aVar = (m9a) obj;
                a8a a8aVar = m9aVar.Y0;
                if (a8aVar != null) {
                    a8aVar.dismiss();
                    m9aVar.Y0 = null;
                    return;
                }
                return;
            case 16:
                yaa yaaVar = (yaa) obj;
                yaaVar.removeView((mi5) obj2);
                yaaVar.h.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                ((zaa) yaaVar.n).b.setAllowDrawCursor(true);
                return;
            case 17:
                aga agaVar = (aga) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(agaVar.C);
                } catch (Exception unused) {
                }
                wx9 wx9Var = agaVar.D;
                if (wx9Var != null) {
                    bm.r(wx9Var);
                    return;
                }
                return;
            case 18:
                gcb gcbVar = (gcb) obj;
                gcbVar.b = 0.0f;
                gcbVar.invalidate();
                ((u2a) obj2).invalidate();
                return;
            case 19:
                yaa yaaVar2 = (yaa) obj;
                yaaVar2.removeView((mi5) obj2);
                yaaVar2.h.clear();
                yaaVar2.b = null;
                yaaVar2.c = false;
                hib hibVar = (hib) yaaVar2.n;
                hibVar.b.setAllowDrawCursor(true);
                vhb vhbVar = hibVar.h;
                if (vhbVar != null) {
                    vhbVar.run();
                }
                if (hibVar.M) {
                    hibVar.fullScroll(130);
                    hibVar.M = false;
                    return;
                }
                return;
            case 20:
                xnb xnbVar = (xnb) obj;
                xnbVar.b.remove((wnb) obj2);
                xnbVar.i();
                return;
            case 21:
                skc skcVar = (skc) obj;
                skcVar.removeView((mi5) obj2);
                skcVar.e = null;
                skcVar.a = null;
                skcVar.b = false;
                UsersSelectActivity usersSelectActivity = skcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 22:
                ((trc) obj2).c();
                return;
            case 23:
                ((Runnable) obj2).run();
                etc etcVar = (etc) obj;
                etcVar.f0.setScaleX(1.15f);
                etcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) etcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(10.0f);
                marginLayoutParams.rightMargin = bm.M(10.0f);
                etcVar.f0.setVisibility(8);
                return;
            case 24:
                TextView textView = ((wvc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 25:
                ((wvc) obj).removeView((vvc) obj2);
                return;
            default:
                dbd dbdVar = (dbd) obj2;
                dbdVar.a.d(1.0f);
                zad.e((View) obj, dbdVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 22:
                ((trc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public qj8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qj8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
