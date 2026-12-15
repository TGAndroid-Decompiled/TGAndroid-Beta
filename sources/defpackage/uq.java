package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class uq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public uq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                fr frVar = (fr) obj;
                if (!frVar.getInternalPopup().a()) {
                    frVar.f.m(wq.b(frVar), wq.a(frVar));
                }
                ViewTreeObserver viewTreeObserver = frVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    vq.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                cr crVar = (cr) obj;
                fr frVar2 = crVar.X;
                WeakHashMap weakHashMap = trc.a;
                if (frVar2.isAttachedToWindow() && frVar2.getGlobalVisibleRect(crVar.V)) {
                    crVar.r();
                    crVar.f();
                    return;
                }
                crVar.dismiss();
                return;
            case 2:
                te1 te1Var = (te1) obj;
                ArrayList arrayList = te1Var.n;
                if (te1Var.a() && arrayList.size() > 0 && !((se1) arrayList.get(0)).a.O) {
                    View view = te1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((se1) obj2).a.f();
                        }
                        return;
                    }
                    te1Var.dismiss();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                externalActionActivity.f();
                ActionBarLayout actionBarLayout = externalActionActivity.c;
                if (actionBarLayout != null) {
                    actionBarLayout.getView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    return;
                }
                return;
            case 4:
                g17 g17Var = (g17) obj;
                g17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = g17Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    w07 w07Var = new w07(g17Var, (byte) 0);
                    int firstVisiblePosition = g17Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < g17Var.V.getChildCount()) {
                        View childAt = g17Var.V.getChildAt(i);
                        if (g17Var.Y.contains((n27) g17Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(g17Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(w07Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                g17Var.j(true);
                return;
            case 5:
                l38 l38Var = (l38) obj;
                l38Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = l38Var.e.getCurrentItem();
                l38Var.h = currentItem;
                l38Var.d(currentItem, 0);
                return;
            default:
                n0b n0bVar = (n0b) obj;
                d97 d97Var = n0bVar.n;
                if (n0bVar.a() && !d97Var.O) {
                    View view2 = n0bVar.y;
                    if (view2 != null && view2.isShown()) {
                        d97Var.f();
                        return;
                    } else {
                        n0bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
