package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class a19 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public a19(rqa rqaVar, qg9 qg9Var) {
        this.a = (byte) 22;
        this.b = rqaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ssa ssaVar = (ssa) this.b;
                AnimatorSet animatorSet = ssaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ssaVar.h = null;
                    return;
                }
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
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                b19 b19Var = (b19) obj;
                if (!b19Var.F) {
                    b19Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                f49 f49Var = (f49) obj;
                if (animator.equals(f49Var.d)) {
                    f49Var.d = null;
                    return;
                }
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                iz8 iz8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                iz8Var.S = 1.0f;
                iz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                ((l79) obj).b();
                return;
            case 4:
                ((rc9) obj).h.setVisibility(8);
                return;
            case 5:
                ((Runnable) obj).run();
                return;
            case 6:
                ((rd9) obj).y.c();
                return;
            case 7:
                eg9 eg9Var = (eg9) obj;
                View view = eg9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (eg9Var.g1()) {
                    eg9Var.invalidate();
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((at9) obj).w = null;
                return;
            case 9:
                nx9 nx9Var = (nx9) obj;
                if (nx9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) nx9Var.getParent()).removeView(nx9Var);
                    return;
                }
                return;
            case 10:
                v3a v3aVar = (v3a) obj;
                if (v3aVar.s != null) {
                    v3aVar.j();
                    v3aVar.s.invalidate();
                    v3aVar.e.invalidate();
                    v3aVar.invalidate();
                    v3aVar.s = null;
                    return;
                }
                return;
            case 11:
                ((a4a) obj).d = false;
                return;
            case 12:
                ((k6a) obj).P0.setVisibility(8);
                return;
            case 13:
                ((x6a) obj).d.Z.k0 = 1.0f;
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = ((x6a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 15:
                naa naaVar = ((c9a) obj).e;
                naaVar.T0.H = 0.0f;
                naaVar.T0 = null;
                naaVar.i0.invalidate();
                return;
            case 16:
                bp5.a();
                naa naaVar2 = (naa) obj;
                j9a j9aVar = naaVar2.i0;
                j9a j9aVar2 = naaVar2.i0;
                j9aVar.setLayerType(0, null);
                d9a d9aVar = naaVar2.g0;
                d9aVar.setLayerType(0, null);
                naaVar2.f0.setLayerType(0, null);
                naaVar2.c0.setLayerType(0, null);
                n82 n82Var = naaVar2.o0;
                if (n82Var != null) {
                    n82Var.setLayerType(0, null);
                }
                View view2 = naaVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                d9aVar.a();
                naaVar2.e0.m(false);
                sv7.e().k(102, 512);
                naaVar2.Y1.e();
                bm.f3(new jv7(sv7.e(), (byte) 3));
                naaVar2.f();
                naaVar2.E(1.0f);
                for (int i2 = 0; i2 < j9aVar2.getChildCount(); i2++) {
                    View childAt = j9aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = naaVar2.e0.b.getChildCount();
                    y14 y14Var = naaVar2.e0;
                    if (i < childCount) {
                        View childAt2 = y14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        y14Var.b.invalidate();
                        naaVar2.l0.invalidate();
                        j9aVar2.invalidate();
                        return;
                    }
                }
            case 17:
                ((gca) obj).N = null;
                return;
            case 18:
                qca qcaVar = (qca) obj;
                qcaVar.x = null;
                qcaVar.r = 1.0f;
                qcaVar.invalidate();
                return;
            case 19:
                dha dhaVar = (dha) obj;
                if (animator == dhaVar.h) {
                    dhaVar.h = null;
                    return;
                }
                return;
            case 20:
                ((hna) obj).f = null;
                return;
            case 21:
                k09 k09Var = (k09) obj;
                if (k09Var.getParent() != null) {
                    ((ViewGroup) k09Var.getParent()).removeView(k09Var);
                    return;
                }
                return;
            case 22:
                rqa rqaVar = (rqa) obj;
                ro4 ro4Var = rqaVar.c;
                ro4Var.setAlpha(1.0f);
                qg9.w0(ro4Var);
                rqaVar.a.removeView(ro4Var);
                return;
            case 23:
                ssa ssaVar = (ssa) obj;
                AnimatorSet animatorSet = ssaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ssaVar.h = null;
                    return;
                }
                return;
            case 24:
                usa usaVar = (usa) obj;
                usaVar.n.P0 = true;
                usaVar.invalidate();
                return;
            case 25:
                nva nvaVar = (nva) obj;
                if (nvaVar.f == animator) {
                    nvaVar.f = null;
                    return;
                }
                return;
            case 26:
                dza dzaVar = (dza) obj;
                Stack stack = dzaVar.c;
                Iterator it = dzaVar.h.iterator();
                while (it.hasNext()) {
                    zya zyaVar = (zya) it.next();
                    if (stack.size() < dzaVar.d) {
                        stack.push(zyaVar);
                    }
                    it.remove();
                }
                Runnable runnable = dzaVar.q;
                if (runnable != null) {
                    runnable.run();
                    dzaVar.q = null;
                }
                dzaVar.r = null;
                dzaVar.invalidateSelf();
                return;
            case 27:
                l3b l3bVar = (l3b) obj;
                l3bVar.F = 1.0f;
                l3bVar.G = -1;
                k3b k3bVar = l3bVar.I;
                if (k3bVar != null && (z = k3bVar.l) && z) {
                    k3bVar.l = false;
                    k3bVar.b();
                }
                l3bVar.H = null;
                return;
            case 28:
                bj2 bj2Var = ((x8b) obj).c;
                bj2Var.setScaleX(1.0f);
                bj2Var.setScaleY(1.0f);
                return;
            default:
                ((tbb) obj).b0.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b19) obj).setVisibility(0);
                return;
            case 11:
                a4a a4aVar = (a4a) obj;
                a4aVar.d = true;
                if (a4aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) a4aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public a19(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
