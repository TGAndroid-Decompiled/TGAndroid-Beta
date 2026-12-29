package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class gr implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public gr(Object obj, byte b) {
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
                rr rrVar = (rr) obj;
                if (!rrVar.getInternalPopup().a()) {
                    rrVar.f.n(ir.b(rrVar), ir.a(rrVar));
                }
                ViewTreeObserver viewTreeObserver = rrVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    hr.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                or orVar = (or) obj;
                rr rrVar2 = orVar.a0;
                WeakHashMap weakHashMap = cif.a;
                if (rrVar2.isAttachedToWindow() && rrVar2.getGlobalVisibleRect(orVar.Y)) {
                    orVar.s();
                    orVar.g();
                    return;
                }
                orVar.dismiss();
                return;
            case 2:
                we1 we1Var = (we1) obj;
                ArrayList arrayList = we1Var.n;
                if (we1Var.a() && arrayList.size() > 0 && !((ve1) arrayList.get(0)).a.R) {
                    View view = we1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((ve1) obj2).a.g();
                        }
                        return;
                    }
                    we1Var.dismiss();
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
                n27 n27Var = (n27) obj;
                n27Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = n27Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    e27 e27Var = new e27(n27Var, (byte) 0);
                    int firstVisiblePosition = n27Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < n27Var.Y.getChildCount()) {
                        View childAt = n27Var.Y.getChildAt(i);
                        if (n27Var.b0.contains((v37) n27Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(n27Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(e27Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                n27Var.j(true);
                return;
            case 5:
                l58 l58Var = (l58) obj;
                l58Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = l58Var.e.getCurrentItem();
                l58Var.h = currentItem;
                l58Var.d(currentItem, 0);
                return;
            default:
                q0b q0bVar = (q0b) obj;
                ha7 ha7Var = q0bVar.n;
                if (q0bVar.a() && !ha7Var.R) {
                    View view2 = q0bVar.y;
                    if (view2 != null && view2.isShown()) {
                        ha7Var.g();
                        return;
                    } else {
                        q0bVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
