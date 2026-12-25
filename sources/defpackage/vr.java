package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class vr implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public vr(Object obj, byte b) {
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
                gs gsVar = (gs) obj;
                if (!gsVar.getInternalPopup().a()) {
                    gsVar.f.m(xr.b(gsVar), xr.a(gsVar));
                }
                ViewTreeObserver viewTreeObserver = gsVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    wr.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                ds dsVar = (ds) obj;
                gs gsVar2 = dsVar.a0;
                WeakHashMap weakHashMap = b3d.a;
                if (gsVar2.isAttachedToWindow() && gsVar2.getGlobalVisibleRect(dsVar.Y)) {
                    dsVar.r();
                    dsVar.g();
                    return;
                }
                dsVar.dismiss();
                return;
            case 2:
                ig1 ig1Var = (ig1) obj;
                ArrayList arrayList = ig1Var.n;
                if (ig1Var.a() && arrayList.size() > 0 && !((hg1) arrayList.get(0)).a.R) {
                    View view = ig1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((hg1) obj2).a.g();
                        }
                        return;
                    }
                    ig1Var.dismiss();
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
                w77 w77Var = (w77) obj;
                w77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = w77Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    m77 m77Var = new m77(w77Var, (byte) 0);
                    int firstVisiblePosition = w77Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < w77Var.Y.getChildCount()) {
                        View childAt = w77Var.Y.getChildAt(i);
                        if (w77Var.b0.contains((e97) w77Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(w77Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(m77Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                w77Var.j(true);
                return;
            case 5:
                qa8 qa8Var = (qa8) obj;
                qa8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = qa8Var.e.getCurrentItem();
                qa8Var.h = currentItem;
                qa8Var.d(currentItem, 0);
                return;
            default:
                f9b f9bVar = (f9b) obj;
                tf7 tf7Var = f9bVar.n;
                if (f9bVar.a() && !tf7Var.R) {
                    View view2 = f9bVar.y;
                    if (view2 != null && view2.isShown()) {
                        tf7Var.g();
                        return;
                    } else {
                        f9bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
