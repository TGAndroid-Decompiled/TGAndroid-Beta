package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class tp implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public tp(Object obj, byte b) {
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
                eq eqVar = (eq) obj;
                if (!eqVar.getInternalPopup().a()) {
                    eqVar.f.m(vp.b(eqVar), vp.a(eqVar));
                }
                ViewTreeObserver viewTreeObserver = eqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    up.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                bq bqVar = (bq) obj;
                eq eqVar2 = bqVar.X;
                WeakHashMap weakHashMap = imc.a;
                if (eqVar2.isAttachedToWindow() && eqVar2.getGlobalVisibleRect(bqVar.V)) {
                    bqVar.s();
                    bqVar.h();
                    return;
                }
                bqVar.dismiss();
                return;
            case 2:
                td1 td1Var = (td1) obj;
                ArrayList arrayList = td1Var.n;
                if (td1Var.a() && arrayList.size() > 0 && !((sd1) arrayList.get(0)).a.O) {
                    View view = td1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((sd1) obj2).a.h();
                        }
                        return;
                    }
                    td1Var.dismiss();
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
                ey6 ey6Var = (ey6) obj;
                ey6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = ey6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    ux6 ux6Var = new ux6(ey6Var, (byte) 0);
                    int firstVisiblePosition = ey6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < ey6Var.V.getChildCount()) {
                        View childAt = ey6Var.V.getChildAt(i);
                        if (ey6Var.Y.contains((mz6) ey6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(ey6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(ux6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                ey6Var.j(true);
                return;
            case 5:
                cz7 cz7Var = (cz7) obj;
                cz7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = cz7Var.e.getCurrentItem();
                cz7Var.h = currentItem;
                cz7Var.d(currentItem, 0);
                return;
            default:
                qva qvaVar = (qva) obj;
                b67 b67Var = qvaVar.n;
                if (qvaVar.a() && !b67Var.O) {
                    View view2 = qvaVar.y;
                    if (view2 != null && view2.isShown()) {
                        b67Var.h();
                        return;
                    } else {
                        qvaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
