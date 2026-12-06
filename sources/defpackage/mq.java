package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class mq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public mq(Object obj, byte b) {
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
                xq xqVar = (xq) obj;
                if (!xqVar.getInternalPopup().a()) {
                    xqVar.f.m(oq.b(xqVar), oq.a(xqVar));
                }
                ViewTreeObserver viewTreeObserver = xqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    nq.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                uq uqVar = (uq) obj;
                xq xqVar2 = uqVar.X;
                WeakHashMap weakHashMap = gpc.a;
                if (xqVar2.isAttachedToWindow() && xqVar2.getGlobalVisibleRect(uqVar.V)) {
                    uqVar.s();
                    uqVar.g();
                    return;
                }
                uqVar.dismiss();
                return;
            case 2:
                le1 le1Var = (le1) obj;
                ArrayList arrayList = le1Var.n;
                if (le1Var.a() && arrayList.size() > 0 && !((ke1) arrayList.get(0)).a.O) {
                    View view = le1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((ke1) obj2).a.g();
                        }
                        return;
                    }
                    le1Var.dismiss();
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
                pz6 pz6Var = (pz6) obj;
                pz6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = pz6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    fz6 fz6Var = new fz6(pz6Var, (byte) 0);
                    int firstVisiblePosition = pz6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < pz6Var.V.getChildCount()) {
                        View childAt = pz6Var.V.getChildAt(i);
                        if (pz6Var.Y.contains((x07) pz6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(pz6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(fz6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                pz6Var.j(true);
                return;
            case 5:
                k18 k18Var = (k18) obj;
                k18Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = k18Var.e.getCurrentItem();
                k18Var.h = currentItem;
                k18Var.d(currentItem, 0);
                return;
            default:
                jya jyaVar = (jya) obj;
                m77 m77Var = jyaVar.n;
                if (jyaVar.a() && !m77Var.O) {
                    View view2 = jyaVar.y;
                    if (view2 != null && view2.isShown()) {
                        m77Var.g();
                        return;
                    } else {
                        jyaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
