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
                WeakHashMap weakHashMap = lkc.a;
                if (frVar2.isAttachedToWindow() && frVar2.getGlobalVisibleRect(crVar.V)) {
                    crVar.q();
                    crVar.g();
                    return;
                }
                crVar.dismiss();
                return;
            case 2:
                ge1 ge1Var = (ge1) obj;
                ArrayList arrayList = ge1Var.n;
                if (ge1Var.a() && arrayList.size() > 0 && !((fe1) arrayList.get(0)).a.O) {
                    View view = ge1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((fe1) obj2).a.g();
                        }
                        return;
                    }
                    ge1Var.dismiss();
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
                zw6 zw6Var = (zw6) obj;
                zw6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = zw6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    pw6 pw6Var = new pw6(zw6Var, (byte) 0);
                    int firstVisiblePosition = zw6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < zw6Var.V.getChildCount()) {
                        View childAt = zw6Var.V.getChildAt(i);
                        if (zw6Var.Y.contains((gy6) zw6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(zw6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(pw6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                zw6Var.j(true);
                return;
            case 5:
                ex7 ex7Var = (ex7) obj;
                ex7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = ex7Var.e.getCurrentItem();
                ex7Var.h = currentItem;
                ex7Var.d(currentItem, 0);
                return;
            default:
                qta qtaVar = (qta) obj;
                v47 v47Var = qtaVar.n;
                if (qtaVar.a() && !v47Var.O) {
                    View view2 = qtaVar.y;
                    if (view2 != null && view2.isShown()) {
                        v47Var.g();
                        return;
                    } else {
                        qtaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
