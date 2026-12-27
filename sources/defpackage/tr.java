package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class tr implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public tr(Object obj, byte b) {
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
                es esVar = (es) obj;
                if (!esVar.getInternalPopup().a()) {
                    esVar.f.m(vr.b(esVar), vr.a(esVar));
                }
                ViewTreeObserver viewTreeObserver = esVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    ur.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                bs bsVar = (bs) obj;
                es esVar2 = bsVar.a0;
                WeakHashMap weakHashMap = sne.a;
                if (esVar2.isAttachedToWindow() && esVar2.getGlobalVisibleRect(bsVar.Y)) {
                    bsVar.r();
                    bsVar.f();
                    return;
                }
                bsVar.dismiss();
                return;
            case 2:
                eg1 eg1Var = (eg1) obj;
                ArrayList arrayList = eg1Var.n;
                if (eg1Var.a() && arrayList.size() > 0 && !((dg1) arrayList.get(0)).a.R) {
                    View view = eg1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((dg1) obj2).a.f();
                        }
                        return;
                    }
                    eg1Var.dismiss();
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
                e87 e87Var = (e87) obj;
                e87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = e87Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    u77 u77Var = new u77(e87Var, (byte) 0);
                    int firstVisiblePosition = e87Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < e87Var.Y.getChildCount()) {
                        View childAt = e87Var.Y.getChildAt(i);
                        if (e87Var.b0.contains((l97) e87Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(e87Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(u77Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                e87Var.j(true);
                return;
            case 5:
                lb8 lb8Var = (lb8) obj;
                lb8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = lb8Var.e.getCurrentItem();
                lb8Var.h = currentItem;
                lb8Var.d(currentItem, 0);
                return;
            default:
                x9b x9bVar = (x9b) obj;
                zf7 zf7Var = x9bVar.n;
                if (x9bVar.a() && !zf7Var.R) {
                    View view2 = x9bVar.y;
                    if (view2 != null && view2.isShown()) {
                        zf7Var.f();
                        return;
                    } else {
                        x9bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
