package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class up implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public up(Object obj, byte b) {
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
                fq fqVar = (fq) obj;
                if (!fqVar.getInternalPopup().a()) {
                    fqVar.f.l(wp.b(fqVar), wp.a(fqVar));
                }
                ViewTreeObserver viewTreeObserver = fqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    vp.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                cq cqVar = (cq) obj;
                fq fqVar2 = cqVar.X;
                WeakHashMap weakHashMap = hlc.a;
                if (fqVar2.isAttachedToWindow() && fqVar2.getGlobalVisibleRect(cqVar.V)) {
                    cqVar.q();
                    cqVar.g();
                    return;
                }
                cqVar.dismiss();
                return;
            case 2:
                hd1 hd1Var = (hd1) obj;
                ArrayList arrayList = hd1Var.n;
                if (hd1Var.a() && arrayList.size() > 0 && !((gd1) arrayList.get(0)).a.O) {
                    View view = hd1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((gd1) obj2).a.g();
                        }
                        return;
                    }
                    hd1Var.dismiss();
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
                hx6 hx6Var = (hx6) obj;
                hx6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = hx6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    xw6 xw6Var = new xw6(hx6Var, (byte) 0);
                    int firstVisiblePosition = hx6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < hx6Var.V.getChildCount()) {
                        View childAt = hx6Var.V.getChildAt(i);
                        if (hx6Var.Y.contains((oy6) hx6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(hx6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(xw6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                hx6Var.j(true);
                return;
            case 5:
                by7 by7Var = (by7) obj;
                by7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = by7Var.e.getCurrentItem();
                by7Var.h = currentItem;
                by7Var.d(currentItem, 0);
                return;
            default:
                pua puaVar = (pua) obj;
                d57 d57Var = puaVar.n;
                if (puaVar.a() && !d57Var.O) {
                    View view2 = puaVar.y;
                    if (view2 != null && view2.isShown()) {
                        d57Var.g();
                        return;
                    } else {
                        puaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
