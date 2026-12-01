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
public final class gi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public gi8(ua9 ua9Var, rm4 rm4Var, gc9 gc9Var) {
        this.a = (byte) 7;
        this.c = ua9Var;
        this.b = rm4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((coc) this.b).a();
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
                ((hi8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((kp8) obj).r1 = false;
                ((yo8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                xp8 xp8Var = (xp8) obj;
                xp8Var.y2 = false;
                xp8Var.x2 = 1.0f;
                xp8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new kk(this, drawable, (byte) 21));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                fq8 fq8Var = (fq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = fq8Var.n;
                ((cq8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != fq8Var.e) {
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
                    if (sja.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new xi8(profileStoriesView, (byte) 22), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                g89 g89Var = (g89) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    g89Var.t0.b(g89Var.A0, false);
                }
                g89Var.setRotationY(0.0f);
                g89Var.B0 = 1.0f;
                return;
            case 6:
                ra9 ra9Var = (ra9) obj;
                kz6 kz6Var = ra9Var.e;
                if (((ValueAnimator) kz6Var.h) != null) {
                    ((qb9) kz6Var.e).W1 = false;
                    ArrayList arrayList = ra9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof pn5) {
                            ((pn5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((a86) kz6Var.f).getClass();
                        gc9.w0(view);
                        ((qb9) kz6Var.e).removeView(view);
                        w2f w2fVar = (w2f) kz6Var.r;
                        if (w2fVar != null) {
                            w2fVar.d(view);
                        }
                    }
                    ((qb9) kz6Var.e).setScrollEnabled(true);
                    ((qb9) kz6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = r11.a;
                    int childCount = ((qb9) kz6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((qb9) kz6Var.e).getChildAt(i4);
                        if (childAt2 instanceof pn5) {
                            ((pn5) childAt2).b(false, false);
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
                        if (view2 instanceof pn5) {
                            ((pn5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    sa9 sa9Var = ra9Var.d;
                    if (sa9Var != null) {
                        sa9Var.E();
                    }
                    w2f w2fVar2 = (w2f) kz6Var.r;
                    if (w2fVar2 != null) {
                        w2fVar2.a();
                    }
                    ((SparseArray) kz6Var.s).clear();
                    kz6Var.h = null;
                    return;
                }
                return;
            case 7:
                rm4 rm4Var = (rm4) obj2;
                rm4Var.setAlpha(1.0f);
                gc9.w0(rm4Var);
                ua9 ua9Var = (ua9) obj;
                ua9Var.c.remove(rm4Var);
                ua9Var.a.removeView(rm4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ua9 ua9Var2 = (ua9) ((m42) obj).d;
                ua9Var2.g.remove((AnimatorSet) obj2);
                if (ua9Var2.g.isEmpty()) {
                    ua9Var2.b.clear();
                    ua9Var2.d = true;
                    ua9Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                nl9 nl9Var = (nl9) obj;
                nl9Var.F = false;
                nl9Var.w.setAlpha(1.0f);
                nl9Var.w.p2.setVisibility(0);
                nl9Var.y.s(gl.M(22.0f));
                nl9Var.y.setAlpha(255);
                bb2 bb2Var = nl9Var.s;
                bb2Var.e = true;
                bb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                sp9 sp9Var = (sp9) obj;
                sp9Var.b = true;
                sp9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 11:
                qj3 qj3Var = (qj3) obj;
                if (qj3Var.h != null) {
                    qj3Var.h = null;
                    qj3Var.n.e();
                    ((xj3) obj2).onTransitionAnimationEnd(true, false);
                    qj3Var.e = 1.0f;
                    qj3Var.g();
                    qj3Var.d(false);
                    return;
                }
                return;
            case 12:
                kc1 kc1Var = (kc1) obj;
                ((fu9) obj2).setDraw(true);
                if (kc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kc1Var.getParent()).removeView(kc1Var);
                    return;
                }
                return;
            case 13:
                oh8 oh8Var = (oh8) obj2;
                if (oh8Var != null) {
                    oh8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                gl.d3(new j0a(this, (byte) 6));
                return;
            case 14:
                ((t5a) obj2).run();
                e6a e6aVar = (e6a) obj;
                t4a t4aVar = e6aVar.Y0;
                if (t4aVar != null) {
                    t4aVar.dismiss();
                    e6aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                s7a s7aVar = (s7a) obj;
                s7aVar.removeView((zf5) obj2);
                s7aVar.h.clear();
                s7aVar.b = null;
                s7aVar.c = false;
                ((t7a) s7aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                uca ucaVar = (uca) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ucaVar.B);
                } catch (Exception unused) {
                }
                yba ybaVar = ucaVar.C;
                if (ybaVar != null) {
                    gl.r(ybaVar);
                    return;
                }
                return;
            case 17:
                s8b s8bVar = (s8b) obj;
                s8bVar.b = 0.0f;
                s8bVar.invalidate();
                ((nz9) obj2).invalidate();
                return;
            case 18:
                s7a s7aVar2 = (s7a) obj;
                s7aVar2.removeView((zf5) obj2);
                s7aVar2.h.clear();
                s7aVar2.b = null;
                s7aVar2.c = false;
                seb sebVar = (seb) s7aVar2.n;
                sebVar.b.setAllowDrawCursor(true);
                geb gebVar = sebVar.h;
                if (gebVar != null) {
                    gebVar.run();
                }
                if (sebVar.M) {
                    sebVar.fullScroll(130);
                    sebVar.M = false;
                    return;
                }
                return;
            case 19:
                jkb jkbVar = (jkb) obj;
                jkbVar.b.remove((ikb) obj2);
                jkbVar.i();
                return;
            case 20:
                chc chcVar = (chc) obj;
                chcVar.removeView((zf5) obj2);
                chcVar.e = null;
                chcVar.a = null;
                chcVar.b = false;
                UsersSelectActivity usersSelectActivity = chcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.t(true, true);
                    return;
                }
                return;
            case 21:
                ((coc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                ppc ppcVar = (ppc) obj;
                ppcVar.f0.setScaleX(1.15f);
                ppcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ppcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = gl.M(10.0f);
                marginLayoutParams.rightMargin = gl.M(10.0f);
                ppcVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((hsc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((hsc) obj).removeView((gsc) obj2);
                return;
            default:
                m7d m7dVar = (m7d) obj2;
                m7dVar.a.d(1.0f);
                i7d.e((View) obj, m7dVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((coc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public gi8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public gi8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
