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
public final class ji8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public ji8(xa9 xa9Var, sm4 sm4Var, jc9 jc9Var) {
        this.a = (byte) 7;
        this.c = xa9Var;
        this.b = sm4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((foc) this.b).a();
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
                ((ki8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((np8) obj).r1 = false;
                ((bp8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                aq8 aq8Var = (aq8) obj;
                aq8Var.y2 = false;
                aq8Var.x2 = 1.0f;
                aq8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new kk(this, drawable, (byte) 21));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                iq8 iq8Var = (iq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = iq8Var.n;
                ((fq8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != iq8Var.e) {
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
                    if (vja.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new dl8(profileStoriesView, (byte) 20), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                j89 j89Var = (j89) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    j89Var.t0.b(j89Var.A0, false);
                }
                j89Var.setRotationY(0.0f);
                j89Var.B0 = 1.0f;
                return;
            case 6:
                ua9 ua9Var = (ua9) obj;
                lz6 lz6Var = ua9Var.e;
                if (((ValueAnimator) lz6Var.h) != null) {
                    ((tb9) lz6Var.e).W1 = false;
                    ArrayList arrayList = ua9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof qn5) {
                            ((qn5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((b86) lz6Var.f).getClass();
                        jc9.w0(view);
                        ((tb9) lz6Var.e).removeView(view);
                        z2f z2fVar = (z2f) lz6Var.r;
                        if (z2fVar != null) {
                            z2fVar.d(view);
                        }
                    }
                    ((tb9) lz6Var.e).setScrollEnabled(true);
                    ((tb9) lz6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = r11.a;
                    int childCount = ((tb9) lz6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((tb9) lz6Var.e).getChildAt(i4);
                        if (childAt2 instanceof qn5) {
                            ((qn5) childAt2).b(false, false);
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
                        if (view2 instanceof qn5) {
                            ((qn5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    va9 va9Var = ua9Var.d;
                    if (va9Var != null) {
                        va9Var.E();
                    }
                    z2f z2fVar2 = (z2f) lz6Var.r;
                    if (z2fVar2 != null) {
                        z2fVar2.a();
                    }
                    ((SparseArray) lz6Var.s).clear();
                    lz6Var.h = null;
                    return;
                }
                return;
            case 7:
                sm4 sm4Var = (sm4) obj2;
                sm4Var.setAlpha(1.0f);
                jc9.w0(sm4Var);
                xa9 xa9Var = (xa9) obj;
                xa9Var.c.remove(sm4Var);
                xa9Var.a.removeView(sm4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                xa9 xa9Var2 = (xa9) ((m42) obj).d;
                xa9Var2.g.remove((AnimatorSet) obj2);
                if (xa9Var2.g.isEmpty()) {
                    xa9Var2.b.clear();
                    xa9Var2.d = true;
                    xa9Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                ql9 ql9Var = (ql9) obj;
                ql9Var.F = false;
                ql9Var.w.setAlpha(1.0f);
                ql9Var.w.p2.setVisibility(0);
                ql9Var.y.s(gl.M(22.0f));
                ql9Var.y.setAlpha(255);
                bb2 bb2Var = ql9Var.s;
                bb2Var.e = true;
                bb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                vp9 vp9Var = (vp9) obj;
                vp9Var.b = true;
                vp9Var.f = null;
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
                ((iu9) obj2).setDraw(true);
                if (kc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kc1Var.getParent()).removeView(kc1Var);
                    return;
                }
                return;
            case 13:
                rh8 rh8Var = (rh8) obj2;
                if (rh8Var != null) {
                    rh8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                gl.d3(new w0a(this, (byte) 4));
                return;
            case 14:
                ((w5a) obj2).run();
                h6a h6aVar = (h6a) obj;
                w4a w4aVar = h6aVar.Y0;
                if (w4aVar != null) {
                    w4aVar.dismiss();
                    h6aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                v7a v7aVar = (v7a) obj;
                v7aVar.removeView((ag5) obj2);
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                ((w7a) v7aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                xca xcaVar = (xca) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(xcaVar.B);
                } catch (Exception unused) {
                }
                bca bcaVar = xcaVar.C;
                if (bcaVar != null) {
                    gl.r(bcaVar);
                    return;
                }
                return;
            case 17:
                v8b v8bVar = (v8b) obj;
                v8bVar.b = 0.0f;
                v8bVar.invalidate();
                ((qz9) obj2).invalidate();
                return;
            case 18:
                v7a v7aVar2 = (v7a) obj;
                v7aVar2.removeView((ag5) obj2);
                v7aVar2.h.clear();
                v7aVar2.b = null;
                v7aVar2.c = false;
                veb vebVar = (veb) v7aVar2.n;
                vebVar.b.setAllowDrawCursor(true);
                jeb jebVar = vebVar.h;
                if (jebVar != null) {
                    jebVar.run();
                }
                if (vebVar.M) {
                    vebVar.fullScroll(130);
                    vebVar.M = false;
                    return;
                }
                return;
            case 19:
                mkb mkbVar = (mkb) obj;
                mkbVar.b.remove((lkb) obj2);
                mkbVar.i();
                return;
            case 20:
                fhc fhcVar = (fhc) obj;
                fhcVar.removeView((ag5) obj2);
                fhcVar.e = null;
                fhcVar.a = null;
                fhcVar.b = false;
                UsersSelectActivity usersSelectActivity = fhcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.t(true, true);
                    return;
                }
                return;
            case 21:
                ((foc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                spc spcVar = (spc) obj;
                spcVar.f0.setScaleX(1.15f);
                spcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) spcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = gl.M(10.0f);
                marginLayoutParams.rightMargin = gl.M(10.0f);
                spcVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((ksc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((ksc) obj).removeView((jsc) obj2);
                return;
            default:
                p7d p7dVar = (p7d) obj2;
                p7dVar.a.d(1.0f);
                l7d.e((View) obj, p7dVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((foc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ji8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ji8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
