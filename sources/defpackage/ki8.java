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
public final class ki8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public ki8(ya9 ya9Var, rm4 rm4Var, kc9 kc9Var) {
        this.a = (byte) 7;
        this.c = ya9Var;
        this.b = rm4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((joc) this.b).a();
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
                ((li8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((op8) obj).r1 = false;
                ((cp8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                bq8 bq8Var = (bq8) obj;
                bq8Var.y2 = false;
                bq8Var.x2 = 1.0f;
                bq8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new kk(this, drawable, (byte) 21));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                jq8 jq8Var = (jq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = jq8Var.n;
                ((gq8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != jq8Var.e) {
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
                    if (wja.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new bj8(profileStoriesView, (byte) 22), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                k89 k89Var = (k89) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    k89Var.t0.b(k89Var.A0, false);
                }
                k89Var.setRotationY(0.0f);
                k89Var.B0 = 1.0f;
                return;
            case 6:
                va9 va9Var = (va9) obj;
                kz6 kz6Var = va9Var.e;
                if (((ValueAnimator) kz6Var.h) != null) {
                    ((ub9) kz6Var.e).W1 = false;
                    ArrayList arrayList = va9Var.b;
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
                        kc9.w0(view);
                        ((ub9) kz6Var.e).removeView(view);
                        a3f a3fVar = (a3f) kz6Var.r;
                        if (a3fVar != null) {
                            a3fVar.d(view);
                        }
                    }
                    ((ub9) kz6Var.e).setScrollEnabled(true);
                    ((ub9) kz6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = r11.a;
                    int childCount = ((ub9) kz6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((ub9) kz6Var.e).getChildAt(i4);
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
                    wa9 wa9Var = va9Var.d;
                    if (wa9Var != null) {
                        wa9Var.E();
                    }
                    a3f a3fVar2 = (a3f) kz6Var.r;
                    if (a3fVar2 != null) {
                        a3fVar2.a();
                    }
                    ((SparseArray) kz6Var.s).clear();
                    kz6Var.h = null;
                    return;
                }
                return;
            case 7:
                rm4 rm4Var = (rm4) obj2;
                rm4Var.setAlpha(1.0f);
                kc9.w0(rm4Var);
                ya9 ya9Var = (ya9) obj;
                ya9Var.c.remove(rm4Var);
                ya9Var.a.removeView(rm4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                ya9 ya9Var2 = (ya9) ((m42) obj).d;
                ya9Var2.g.remove((AnimatorSet) obj2);
                if (ya9Var2.g.isEmpty()) {
                    ya9Var2.b.clear();
                    ya9Var2.d = true;
                    ya9Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                rl9 rl9Var = (rl9) obj;
                rl9Var.F = false;
                rl9Var.w.setAlpha(1.0f);
                rl9Var.w.p2.setVisibility(0);
                rl9Var.y.s(gl.M(22.0f));
                rl9Var.y.setAlpha(255);
                bb2 bb2Var = rl9Var.s;
                bb2Var.e = true;
                bb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                xp9 xp9Var = (xp9) obj;
                xp9Var.b = true;
                xp9Var.f = null;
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
                ((ju9) obj2).setDraw(true);
                if (kc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kc1Var.getParent()).removeView(kc1Var);
                    return;
                }
                return;
            case 13:
                sh8 sh8Var = (sh8) obj2;
                if (sh8Var != null) {
                    sh8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                gl.d3(new n0a(this, (byte) 6));
                return;
            case 14:
                ((x5a) obj2).run();
                i6a i6aVar = (i6a) obj;
                x4a x4aVar = i6aVar.Y0;
                if (x4aVar != null) {
                    x4aVar.dismiss();
                    i6aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                w7a w7aVar = (w7a) obj;
                w7aVar.removeView((zf5) obj2);
                w7aVar.h.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                ((x7a) w7aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                yca ycaVar = (yca) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ycaVar.B);
                } catch (Exception unused) {
                }
                vba vbaVar = ycaVar.C;
                if (vbaVar != null) {
                    gl.r(vbaVar);
                    return;
                }
                return;
            case 17:
                w8b w8bVar = (w8b) obj;
                w8bVar.b = 0.0f;
                w8bVar.invalidate();
                ((rz9) obj2).invalidate();
                return;
            case 18:
                w7a w7aVar2 = (w7a) obj;
                w7aVar2.removeView((zf5) obj2);
                w7aVar2.h.clear();
                w7aVar2.b = null;
                w7aVar2.c = false;
                web webVar = (web) w7aVar2.n;
                webVar.b.setAllowDrawCursor(true);
                keb kebVar = webVar.h;
                if (kebVar != null) {
                    kebVar.run();
                }
                if (webVar.M) {
                    webVar.fullScroll(130);
                    webVar.M = false;
                    return;
                }
                return;
            case 19:
                nkb nkbVar = (nkb) obj;
                nkbVar.b.remove((mkb) obj2);
                nkbVar.i();
                return;
            case 20:
                ihc ihcVar = (ihc) obj;
                ihcVar.removeView((zf5) obj2);
                ihcVar.e = null;
                ihcVar.a = null;
                ihcVar.b = false;
                UsersSelectActivity usersSelectActivity = ihcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.t(true, true);
                    return;
                }
                return;
            case 21:
                ((joc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                vpc vpcVar = (vpc) obj;
                vpcVar.f0.setScaleX(1.15f);
                vpcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vpcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = gl.M(10.0f);
                marginLayoutParams.rightMargin = gl.M(10.0f);
                vpcVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((msc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((msc) obj).removeView((lsc) obj2);
                return;
            default:
                q7d q7dVar = (q7d) obj2;
                q7dVar.a.d(1.0f);
                m7d.e((View) obj, q7dVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((joc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ki8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ki8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
