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
public final class gg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public gg8(x89 x89Var, xl4 xl4Var, ia9 ia9Var) {
        this.a = (byte) 7;
        this.c = x89Var;
        this.b = xl4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((emc) this.b).a();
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
                ((hg8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((jn8) obj).v1 = false;
                ((xm8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                wn8 wn8Var = (wn8) obj;
                wn8Var.C2 = false;
                wn8Var.B2 = 1.0f;
                wn8Var.n2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new ll(this, drawable, (byte) 20));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                eo8 eo8Var = (eo8) obj;
                PremiumPreviewFragment premiumPreviewFragment = eo8Var.n;
                ((bo8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != eo8Var.e) {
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
                    if (rha.o() > 0) {
                        hm.W3(profileStoriesView);
                        hm.d3(new aj8(profileStoriesView, (byte) 19), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                i69 i69Var = (i69) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    i69Var.t0.b(i69Var.A0, false);
                }
                i69Var.setRotationY(0.0f);
                i69Var.B0 = 1.0f;
                return;
            case 6:
                u89 u89Var = (u89) obj;
                ey6 ey6Var = u89Var.e;
                if (((ValueAnimator) ey6Var.h) != null) {
                    ((u99) ey6Var.e).W1 = false;
                    ArrayList arrayList = u89Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof jm5) {
                            ((jm5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((v66) ey6Var.f).getClass();
                        ia9.w0(view);
                        ((u99) ey6Var.e).removeView(view);
                        m0f m0fVar = (m0f) ey6Var.r;
                        if (m0fVar != null) {
                            m0fVar.d(view);
                        }
                    }
                    ((u99) ey6Var.e).setScrollEnabled(true);
                    ((u99) ey6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = f21.a;
                    int childCount = ((u99) ey6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((u99) ey6Var.e).getChildAt(i4);
                        if (childAt2 instanceof jm5) {
                            ((jm5) childAt2).b(false, false);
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
                        if (view2 instanceof jm5) {
                            ((jm5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    v89 v89Var = u89Var.d;
                    if (v89Var != null) {
                        v89Var.E();
                    }
                    m0f m0fVar2 = (m0f) ey6Var.r;
                    if (m0fVar2 != null) {
                        m0fVar2.a();
                    }
                    ((SparseArray) ey6Var.s).clear();
                    ey6Var.h = null;
                    return;
                }
                return;
            case 7:
                xl4 xl4Var = (xl4) obj2;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                x89 x89Var = (x89) obj;
                x89Var.c.remove(xl4Var);
                x89Var.a.removeView(xl4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                x89 x89Var2 = (x89) ((s42) obj).d;
                x89Var2.g.remove((AnimatorSet) obj2);
                if (x89Var2.g.isEmpty()) {
                    x89Var2.b.clear();
                    x89Var2.d = true;
                    x89Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                qj9 qj9Var = (qj9) obj;
                qj9Var.F = false;
                qj9Var.w.setAlpha(1.0f);
                qj9Var.w.p2.setVisibility(0);
                qj9Var.y.s(hm.L(22.0f));
                qj9Var.y.setAlpha(255);
                db2 db2Var = qj9Var.s;
                db2Var.e = true;
                db2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                vn9 vn9Var = (vn9) obj;
                vn9Var.b = true;
                vn9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 11:
                sj3 sj3Var = (sj3) obj;
                if (sj3Var.h != null) {
                    sj3Var.h = null;
                    sj3Var.n.e();
                    ((zj3) obj2).onTransitionAnimationEnd(true, false);
                    sj3Var.e = 1.0f;
                    sj3Var.g();
                    sj3Var.d(false);
                    return;
                }
                return;
            case 12:
                zc1 zc1Var = (zc1) obj;
                ((hs9) obj2).setDraw(true);
                if (zc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zc1Var.getParent()).removeView(zc1Var);
                    return;
                }
                return;
            case 13:
                pf8 pf8Var = (pf8) obj2;
                if (pf8Var != null) {
                    pf8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                hm.c3(new xy9(this, (byte) 3));
                return;
            case 14:
                ((v3a) obj2).run();
                g4a g4aVar = (g4a) obj;
                v2a v2aVar = g4aVar.Y0;
                if (v2aVar != null) {
                    v2aVar.dismiss();
                    g4aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                s5a s5aVar = (s5a) obj;
                s5aVar.removeView((te5) obj2);
                s5aVar.h.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                ((t5a) s5aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                uaa uaaVar = (uaa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(uaaVar.B);
                } catch (Exception unused) {
                }
                naa naaVar = uaaVar.C;
                if (naaVar != null) {
                    hm.r(naaVar);
                    return;
                }
                return;
            case 17:
                r6b r6bVar = (r6b) obj;
                r6bVar.b = 0.0f;
                r6bVar.invalidate();
                ((px9) obj2).invalidate();
                return;
            case 18:
                s5a s5aVar2 = (s5a) obj;
                s5aVar2.removeView((te5) obj2);
                s5aVar2.h.clear();
                s5aVar2.b = null;
                s5aVar2.c = false;
                tcb tcbVar = (tcb) s5aVar2.n;
                tcbVar.b.setAllowDrawCursor(true);
                hcb hcbVar = tcbVar.h;
                if (hcbVar != null) {
                    hcbVar.run();
                }
                if (tcbVar.M) {
                    tcbVar.fullScroll(130);
                    tcbVar.M = false;
                    return;
                }
                return;
            case 19:
                kib kibVar = (kib) obj;
                kibVar.b.remove((jib) obj2);
                kibVar.i();
                return;
            case 20:
                efc efcVar = (efc) obj;
                efcVar.removeView((te5) obj2);
                efcVar.e = null;
                efcVar.a = null;
                efcVar.b = false;
                UsersSelectActivity usersSelectActivity = efcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.t(true, true);
                    return;
                }
                return;
            case 21:
                ((emc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                pnc pncVar = (pnc) obj;
                pncVar.f0.setScaleX(1.15f);
                pncVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pncVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = hm.L(10.0f);
                marginLayoutParams.rightMargin = hm.L(10.0f);
                pncVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((hqc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((hqc) obj).removeView((gqc) obj2);
                return;
            default:
                ((e5d) obj2).a.d(1.0f);
                a5d.e((View) obj);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((emc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public gg8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public gg8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
