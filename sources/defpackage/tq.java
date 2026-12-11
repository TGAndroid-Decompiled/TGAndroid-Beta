package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;
public final class tq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public tq(Object obj, byte b) {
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
                er erVar = (er) obj;
                if (!erVar.getInternalPopup().a()) {
                    erVar.f.m(vq.b(erVar), vq.a(erVar));
                }
                ViewTreeObserver viewTreeObserver = erVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    uq.a(viewTreeObserver, this);
                    return;
                }
                return;
            case 1:
                br brVar = (br) obj;
                er erVar2 = brVar.X;
                WeakHashMap weakHashMap = qpc.a;
                if (erVar2.isAttachedToWindow() && erVar2.getGlobalVisibleRect(brVar.V)) {
                    brVar.s();
                    brVar.f();
                    return;
                }
                brVar.dismiss();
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
                i07 i07Var = (i07) obj;
                i07Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = i07Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    yz6 yz6Var = new yz6(i07Var, (byte) 0);
                    int firstVisiblePosition = i07Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < i07Var.V.getChildCount()) {
                        View childAt = i07Var.V.getChildAt(i);
                        if (i07Var.Y.contains((p17) i07Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(i07Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            if (!z) {
                                alphaAnimation.setAnimationListener(yz6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                    }
                    return;
                }
                i07Var.j(true);
                return;
            case 5:
                e28 e28Var = (e28) obj;
                e28Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = e28Var.e.getCurrentItem();
                e28Var.h = currentItem;
                e28Var.d(currentItem, 0);
                return;
            default:
                zya zyaVar = (zya) obj;
                e87 e87Var = zyaVar.n;
                if (zyaVar.a() && !e87Var.O) {
                    View view2 = zyaVar.y;
                    if (view2 != null && view2.isShown()) {
                        e87Var.f();
                        return;
                    } else {
                        zyaVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
