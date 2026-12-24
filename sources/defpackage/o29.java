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
public final class o29 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public o29(lsa lsaVar, ni9 ni9Var) {
        this.a = (byte) 22;
        this.b = lsaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                lua luaVar = (lua) this.b;
                AnimatorSet animatorSet = luaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    luaVar.h = null;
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
                p29 p29Var = (p29) obj;
                if (!p29Var.F) {
                    p29Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                b69 b69Var = (b69) obj;
                if (animator.equals(b69Var.d)) {
                    b69Var.d = null;
                    return;
                }
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                z09 z09Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                z09Var.S = 1.0f;
                z09Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                ((h99) obj).b();
                return;
            case 4:
                ((pe9) obj).h.setVisibility(8);
                return;
            case 5:
                ((Runnable) obj).run();
                return;
            case 6:
                ((of9) obj).y.c();
                return;
            case 7:
                bi9 bi9Var = (bi9) obj;
                View view = bi9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (bi9Var.h1()) {
                    bi9Var.invalidate();
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((xu9) obj).w = null;
                return;
            case 9:
                kz9 kz9Var = (kz9) obj;
                if (kz9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kz9Var.getParent()).removeView(kz9Var);
                    return;
                }
                return;
            case 10:
                r5a r5aVar = (r5a) obj;
                if (r5aVar.s != null) {
                    r5aVar.j();
                    r5aVar.s.invalidate();
                    r5aVar.e.invalidate();
                    r5aVar.invalidate();
                    r5aVar.s = null;
                    return;
                }
                return;
            case 11:
                ((w5a) obj).d = false;
                return;
            case 12:
                ((i8a) obj).P0.setVisibility(8);
                return;
            case 13:
                ((u8a) obj).d.Z.k0 = 1.0f;
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = ((u8a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 15:
                jca jcaVar = ((zaa) obj).e;
                jcaVar.T0.F = 0.0f;
                jcaVar.T0 = null;
                jcaVar.i0.invalidate();
                return;
            case 16:
                op5.a();
                jca jcaVar2 = (jca) obj;
                gba gbaVar = jcaVar2.i0;
                gba gbaVar2 = jcaVar2.i0;
                gbaVar.setLayerType(0, null);
                aba abaVar = jcaVar2.g0;
                abaVar.setLayerType(0, null);
                jcaVar2.f0.setLayerType(0, null);
                jcaVar2.c0.setLayerType(0, null);
                i82 i82Var = jcaVar2.o0;
                if (i82Var != null) {
                    i82Var.setLayerType(0, null);
                }
                View view2 = jcaVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                abaVar.a();
                jcaVar2.e0.m(false);
                xw7.e().k(102, 512);
                jcaVar2.Y1.e();
                bm.g3(new ow7(xw7.e(), (byte) 3));
                jcaVar2.f();
                jcaVar2.D(1.0f);
                for (int i2 = 0; i2 < gbaVar2.getChildCount(); i2++) {
                    View childAt = gbaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = jcaVar2.e0.b.getChildCount();
                    x14 x14Var = jcaVar2.e0;
                    if (i < childCount) {
                        View childAt2 = x14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        x14Var.b.invalidate();
                        jcaVar2.l0.invalidate();
                        gbaVar2.invalidate();
                        return;
                    }
                }
            case 17:
                ((dea) obj).N = null;
                return;
            case 18:
                oea oeaVar = (oea) obj;
                oeaVar.x = null;
                oeaVar.r = 1.0f;
                oeaVar.invalidate();
                return;
            case 19:
                bja bjaVar = (bja) obj;
                if (animator == bjaVar.h) {
                    bjaVar.h = null;
                    return;
                }
                return;
            case 20:
                ((hpa) obj).f = null;
                return;
            case 21:
                y19 y19Var = (y19) obj;
                if (y19Var.getParent() != null) {
                    ((ViewGroup) y19Var.getParent()).removeView(y19Var);
                    return;
                }
                return;
            case 22:
                lsa lsaVar = (lsa) obj;
                po4 po4Var = lsaVar.c;
                po4Var.setAlpha(1.0f);
                ni9.w0(po4Var);
                lsaVar.a.removeView(po4Var);
                return;
            case 23:
                lua luaVar = (lua) obj;
                AnimatorSet animatorSet = luaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    luaVar.h = null;
                    return;
                }
                return;
            case 24:
                nua nuaVar = (nua) obj;
                nuaVar.n.P0 = true;
                nuaVar.invalidate();
                return;
            case 25:
                oxa oxaVar = (oxa) obj;
                if (oxaVar.f == animator) {
                    oxaVar.f = null;
                    return;
                }
                return;
            case 26:
                d1b d1bVar = (d1b) obj;
                Stack stack = d1bVar.c;
                Iterator it = d1bVar.h.iterator();
                while (it.hasNext()) {
                    z0b z0bVar = (z0b) it.next();
                    if (stack.size() < d1bVar.d) {
                        stack.push(z0bVar);
                    }
                    it.remove();
                }
                Runnable runnable = d1bVar.q;
                if (runnable != null) {
                    runnable.run();
                    d1bVar.q = null;
                }
                d1bVar.r = null;
                d1bVar.invalidateSelf();
                return;
            case 27:
                h5b h5bVar = (h5b) obj;
                h5bVar.F = 1.0f;
                h5bVar.G = -1;
                g5b g5bVar = h5bVar.I;
                if (g5bVar != null && (z = g5bVar.l) && z) {
                    g5bVar.l = false;
                    g5bVar.b();
                }
                h5bVar.H = null;
                return;
            case 28:
                bj2 bj2Var = ((tab) obj).c;
                bj2Var.setScaleX(1.0f);
                bj2Var.setScaleY(1.0f);
                return;
            default:
                ((pdb) obj).b0.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p29) obj).setVisibility(0);
                return;
            case 11:
                w5a w5aVar = (w5a) obj;
                w5aVar.d = true;
                if (w5aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) w5aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public o29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
