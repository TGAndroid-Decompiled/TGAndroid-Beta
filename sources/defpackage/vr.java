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
                WeakHashMap weakHashMap = m4d.a;
                if (gsVar2.isAttachedToWindow() && gsVar2.getGlobalVisibleRect(dsVar.Y)) {
                    dsVar.r();
                    dsVar.g();
                    return;
                }
                dsVar.dismiss();
                return;
            case 2:
                kg1 kg1Var = (kg1) obj;
                ArrayList arrayList = kg1Var.n;
                if (kg1Var.a() && arrayList.size() > 0 && !((jg1) arrayList.get(0)).a.R) {
                    View view = kg1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((jg1) obj2).a.g();
                        }
                        return;
                    }
                    kg1Var.dismiss();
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
                l87 l87Var = (l87) obj;
                l87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = l87Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    b87 b87Var = new b87(l87Var, (byte) 0);
                    int firstVisiblePosition = l87Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < l87Var.Y.getChildCount()) {
                        View childAt = l87Var.Y.getChildAt(i);
                        if (l87Var.b0.contains((t97) l87Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(l87Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(b87Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                l87Var.j(true);
                return;
            case 5:
                pb8 pb8Var = (pb8) obj;
                pb8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = pb8Var.e.getCurrentItem();
                pb8Var.h = currentItem;
                pb8Var.d(currentItem, 0);
                return;
            default:
                eab eabVar = (eab) obj;
                ig7 ig7Var = eabVar.n;
                if (eabVar.a() && !ig7Var.R) {
                    View view2 = eabVar.y;
                    if (view2 != null && view2.isShown()) {
                        ig7Var.g();
                        return;
                    } else {
                        eabVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
