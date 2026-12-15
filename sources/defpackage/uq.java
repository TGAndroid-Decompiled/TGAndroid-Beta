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
                WeakHashMap weakHashMap = vrc.a;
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
                i17 i17Var = (i17) obj;
                i17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = i17Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    y07 y07Var = new y07(i17Var, (byte) 0);
                    int firstVisiblePosition = i17Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < i17Var.V.getChildCount()) {
                        View childAt = i17Var.V.getChildAt(i);
                        if (i17Var.Y.contains((p27) i17Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(i17Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(y07Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                i17Var.j(true);
                return;
            case 5:
                n38 n38Var = (n38) obj;
                n38Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = n38Var.e.getCurrentItem();
                n38Var.h = currentItem;
                n38Var.d(currentItem, 0);
                return;
            default:
                p0b p0bVar = (p0b) obj;
                f97 f97Var = p0bVar.n;
                if (p0bVar.a() && !f97Var.O) {
                    View view2 = p0bVar.y;
                    if (view2 != null && view2.isShown()) {
                        f97Var.f();
                        return;
                    } else {
                        p0bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
