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
                    frVar.f.l(wq.b(frVar), wq.a(frVar));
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
                WeakHashMap weakHashMap = cvc.a;
                if (frVar2.isAttachedToWindow() && frVar2.getGlobalVisibleRect(crVar.V)) {
                    crVar.q();
                    crVar.f();
                    return;
                }
                crVar.dismiss();
                return;
            case 2:
                pe1 pe1Var = (pe1) obj;
                ArrayList arrayList = pe1Var.n;
                if (pe1Var.a() && arrayList.size() > 0 && !((oe1) arrayList.get(0)).a.O) {
                    View view = pe1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((oe1) obj2).a.f();
                        }
                        return;
                    }
                    pe1Var.dismiss();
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
                l27 l27Var = (l27) obj;
                l27Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = l27Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    b27 b27Var = new b27(l27Var, (byte) 0);
                    int firstVisiblePosition = l27Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < l27Var.V.getChildCount()) {
                        View childAt = l27Var.V.getChildAt(i);
                        if (l27Var.Y.contains((s37) l27Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(l27Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(b27Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                l27Var.j(true);
                return;
            case 5:
                c58 c58Var = (c58) obj;
                c58Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = c58Var.e.getCurrentItem();
                c58Var.h = currentItem;
                c58Var.d(currentItem, 0);
                return;
            default:
                j2b j2bVar = (j2b) obj;
                ha7 ha7Var = j2bVar.n;
                if (j2bVar.a() && !ha7Var.O) {
                    View view2 = j2bVar.y;
                    if (view2 != null && view2.isShown()) {
                        ha7Var.f();
                        return;
                    } else {
                        j2bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
