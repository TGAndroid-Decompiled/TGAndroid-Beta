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
                WeakHashMap weakHashMap = lmc.a;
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
                fy6 fy6Var = (fy6) obj;
                fy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = fy6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    vx6 vx6Var = new vx6(fy6Var, (byte) 0);
                    int firstVisiblePosition = fy6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < fy6Var.V.getChildCount()) {
                        View childAt = fy6Var.V.getChildAt(i);
                        if (fy6Var.Y.contains((nz6) fy6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(fy6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(vx6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                fy6Var.j(true);
                return;
            case 5:
                fz7 fz7Var = (fz7) obj;
                fz7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = fz7Var.e.getCurrentItem();
                fz7Var.h = currentItem;
                fz7Var.d(currentItem, 0);
                return;
            default:
                tva tvaVar = (tva) obj;
                c67 c67Var = tvaVar.n;
                if (tvaVar.a() && !c67Var.O) {
                    View view2 = tvaVar.y;
                    if (view2 != null && view2.isShown()) {
                        c67Var.h();
                        return;
                    } else {
                        tvaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
