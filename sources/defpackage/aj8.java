package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;
public final class aj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public aj8(qb9 qb9Var, ln4 ln4Var, ad9 ad9Var) {
        this.a = (byte) 7;
        this.c = qb9Var;
        this.b = ln4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((epc) this.b).a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((bj8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((dq8) obj).r1 = false;
                ((rp8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                qq8 qq8Var = (qq8) obj;
                qq8Var.y2 = false;
                qq8Var.x2 = 1.0f;
                qq8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new sk(this, drawable, (byte) 21));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                yq8 yq8Var = (yq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yq8Var.n;
                ((vq8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != yq8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (mka.o() > 0) {
                        ol.X3(profileStoriesView);
                        ol.e3(new rj8(profileStoriesView, (byte) 21), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                c99 c99Var = (c99) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    c99Var.t0.b(c99Var.A0, false);
                }
                c99Var.setRotationY(0.0f);
                c99Var.B0 = 1.0f;
                return;
            case 6:
                nb9 nb9Var = (nb9) obj;
                e07 e07Var = nb9Var.e;
                if (((ValueAnimator) e07Var.h) != null) {
                    ((mc9) e07Var.e).W1 = false;
                    ArrayList arrayList = nb9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof ko5) {
                            ((ko5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((v86) e07Var.f).getClass();
                        ad9.w0(view);
                        ((mc9) e07Var.e).removeView(view);
                        y3f y3fVar = (y3f) e07Var.r;
                        if (y3fVar != null) {
                            y3fVar.d(view);
                        }
                    }
                    ((mc9) e07Var.e).setScrollEnabled(true);
                    ((mc9) e07Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = d21.a;
                    int childCount = ((mc9) e07Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((mc9) e07Var.e).getChildAt(i4);
                        if (childAt2 instanceof ko5) {
                            ((ko5) childAt2).b(false, false);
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
                        if (view2 instanceof ko5) {
                            ((ko5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    ob9 ob9Var = nb9Var.d;
                    if (ob9Var != null) {
                        ob9Var.E();
                    }
                    y3f y3fVar2 = (y3f) e07Var.r;
                    if (y3fVar2 != null) {
                        y3fVar2.a();
                    }
                    ((SparseArray) e07Var.s).clear();
                    e07Var.h = null;
                    return;
                }
                return;
            case 7:
                ln4 ln4Var = (ln4) obj2;
                ln4Var.setAlpha(1.0f);
                ad9.w0(ln4Var);
                qb9 qb9Var = (qb9) obj;
                qb9Var.c.remove(ln4Var);
                qb9Var.a.removeView(ln4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                qb9 qb9Var2 = (qb9) ((z42) obj).d;
                qb9Var2.g.remove((AnimatorSet) obj2);
                if (qb9Var2.g.isEmpty()) {
                    qb9Var2.b.clear();
                    qb9Var2.d = true;
                    qb9Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                hm9 hm9Var = (hm9) obj;
                hm9Var.F = false;
                hm9Var.w.setAlpha(1.0f);
                hm9Var.w.p2.setVisibility(0);
                hm9Var.y.s(ol.M(22.0f));
                hm9Var.y.setAlpha(255);
                ob2 ob2Var = hm9Var.s;
                ob2Var.e = true;
                ob2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                nq9 nq9Var = (nq9) obj;
                nq9Var.b = true;
                nq9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 11:
                jk3 jk3Var = (jk3) obj;
                if (jk3Var.h != null) {
                    jk3Var.h = null;
                    jk3Var.n.e();
                    ((qk3) obj2).onTransitionAnimationEnd(true, false);
                    jk3Var.e = 1.0f;
                    jk3Var.g();
                    jk3Var.d(false);
                    return;
                }
                return;
            case 12:
                wc1 wc1Var = (wc1) obj;
                ((zu9) obj2).setDraw(true);
                if (wc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) wc1Var.getParent()).removeView(wc1Var);
                    return;
                }
                return;
            case 13:
                ii8 ii8Var = (ii8) obj2;
                if (ii8Var != null) {
                    ii8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                ol.d3(new f1a(this, (byte) 5));
                return;
            case 14:
                ((n6a) obj2).run();
                y6a y6aVar = (y6a) obj;
                n5a n5aVar = y6aVar.Y0;
                if (n5aVar != null) {
                    n5aVar.dismiss();
                    y6aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                l8a l8aVar = (l8a) obj;
                l8aVar.removeView((ug5) obj2);
                l8aVar.h.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                ((m8a) l8aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                nda ndaVar = (nda) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ndaVar.B);
                } catch (Exception unused) {
                }
                kca kcaVar = ndaVar.C;
                if (kcaVar != null) {
                    ol.r(kcaVar);
                    return;
                }
                return;
            case 17:
                p9b p9bVar = (p9b) obj;
                p9bVar.b = 0.0f;
                p9bVar.invalidate();
                ((h0a) obj2).invalidate();
                return;
            case 18:
                l8a l8aVar2 = (l8a) obj;
                l8aVar2.removeView((ug5) obj2);
                l8aVar2.h.clear();
                l8aVar2.b = null;
                l8aVar2.c = false;
                pfb pfbVar = (pfb) l8aVar2.n;
                pfbVar.b.setAllowDrawCursor(true);
                dfb dfbVar = pfbVar.h;
                if (dfbVar != null) {
                    dfbVar.run();
                }
                if (pfbVar.M) {
                    pfbVar.fullScroll(130);
                    pfbVar.M = false;
                    return;
                }
                return;
            case 19:
                glb glbVar = (glb) obj;
                glbVar.b.remove((flb) obj2);
                glbVar.i();
                return;
            case 20:
                dic dicVar = (dic) obj;
                dicVar.removeView((ug5) obj2);
                dicVar.e = null;
                dicVar.a = null;
                dicVar.b = false;
                UsersSelectActivity usersSelectActivity = dicVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 21:
                ((epc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                qqc qqcVar = (qqc) obj;
                qqcVar.f0.setScaleX(1.15f);
                qqcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qqcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = ol.M(10.0f);
                marginLayoutParams.rightMargin = ol.M(10.0f);
                qqcVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((htc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((htc) obj).removeView((gtc) obj2);
                return;
            default:
                p8d p8dVar = (p8d) obj2;
                p8dVar.a.d(1.0f);
                l8d.e((View) obj, p8dVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((epc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public aj8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public aj8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
