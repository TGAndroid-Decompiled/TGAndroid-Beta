package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class gr implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public gr(Object obj, byte b) {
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
                rr rrVar = (rr) obj;
                if (!rrVar.getInternalPopup().a()) {
                    rrVar.f.n(ir.b(rrVar), ir.a(rrVar));
                }
                ViewTreeObserver viewTreeObserver = rrVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    hr.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                or orVar = (or) obj;
                rr rrVar2 = orVar.a0;
                WeakHashMap weakHashMap = fef.a;
                if (rrVar2.isAttachedToWindow() && rrVar2.getGlobalVisibleRect(orVar.Y)) {
                    orVar.s();
                    orVar.g();
                    return;
                }
                orVar.dismiss();
                return;
            case 2:
                ve1 ve1Var = (ve1) obj;
                ArrayList arrayList = ve1Var.n;
                if (ve1Var.a() && arrayList.size() > 0 && !((ue1) arrayList.get(0)).a.R) {
                    View view = ve1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((ue1) obj2).a.g();
                        }
                        return;
                    }
                    ve1Var.dismiss();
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
                g17Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = g17Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    x07 x07Var = new x07(g17Var, (byte) 0);
                    int firstVisiblePosition = g17Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < g17Var.Y.getChildCount()) {
                        View childAt = g17Var.Y.getChildAt(i);
                        if (g17Var.b0.contains((o27) g17Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(g17Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(x07Var);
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
                s38 s38Var = (s38) obj;
                s38Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = s38Var.e.getCurrentItem();
                s38Var.h = currentItem;
                s38Var.d(currentItem, 0);
                return;
            default:
                vya vyaVar = (vya) obj;
                b97 b97Var = vyaVar.n;
                if (vyaVar.a() && !b97Var.R) {
                    View view2 = vyaVar.y;
                    if (view2 != null && view2.isShown()) {
                        b97Var.g();
                        return;
                    } else {
                        vyaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
