package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class ir implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public ir(Object obj, byte b) {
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
                tr trVar = (tr) obj;
                if (!trVar.getInternalPopup().a()) {
                    trVar.f.n(kr.b(trVar), kr.a(trVar));
                }
                ViewTreeObserver viewTreeObserver = trVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    jr.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                qr qrVar = (qr) obj;
                tr trVar2 = qrVar.a0;
                WeakHashMap weakHashMap = fqf.a;
                if (trVar2.isAttachedToWindow() && trVar2.getGlobalVisibleRect(qrVar.Y)) {
                    qrVar.s();
                    qrVar.e();
                    return;
                }
                qrVar.dismiss();
                return;
            case 2:
                he1 he1Var = (he1) obj;
                ArrayList arrayList = he1Var.n;
                if (he1Var.a() && arrayList.size() > 0 && !((ge1) arrayList.get(0)).a.R) {
                    View view = he1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((ge1) obj2).a.e();
                        }
                        return;
                    }
                    he1Var.dismiss();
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
                qy6 qy6Var = (qy6) obj;
                qy6Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = qy6Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    hy6 hy6Var = new hy6(qy6Var, (byte) 0);
                    int firstVisiblePosition = qy6Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < qy6Var.Y.getChildCount()) {
                        View childAt = qy6Var.Y.getChildAt(i);
                        if (qy6Var.b0.contains((xz6) qy6Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(qy6Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(hy6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                qy6Var.j(true);
                return;
            case 5:
                b18 b18Var = (b18) obj;
                b18Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = b18Var.e.getCurrentItem();
                b18Var.h = currentItem;
                b18Var.d(currentItem, 0);
                return;
            default:
                yta ytaVar = (yta) obj;
                h67 h67Var = ytaVar.n;
                if (ytaVar.a() && !h67Var.R) {
                    View view2 = ytaVar.y;
                    if (view2 != null && view2.isShown()) {
                        h67Var.e();
                        return;
                    } else {
                        ytaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
