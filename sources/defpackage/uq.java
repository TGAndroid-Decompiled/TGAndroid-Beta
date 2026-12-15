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
                WeakHashMap weakHashMap = rrc.a;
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
                f17 f17Var = (f17) obj;
                f17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = f17Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    v07 v07Var = new v07(f17Var, (byte) 0);
                    int firstVisiblePosition = f17Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < f17Var.V.getChildCount()) {
                        View childAt = f17Var.V.getChildAt(i);
                        if (f17Var.Y.contains((m27) f17Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(f17Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(v07Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                f17Var.j(true);
                return;
            case 5:
                k38 k38Var = (k38) obj;
                k38Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = k38Var.e.getCurrentItem();
                k38Var.h = currentItem;
                k38Var.d(currentItem, 0);
                return;
            default:
                m0b m0bVar = (m0b) obj;
                c97 c97Var = m0bVar.n;
                if (m0bVar.a() && !c97Var.O) {
                    View view2 = m0bVar.y;
                    if (view2 != null && view2.isShown()) {
                        c97Var.f();
                        return;
                    } else {
                        m0bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
