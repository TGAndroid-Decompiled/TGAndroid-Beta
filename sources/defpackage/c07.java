package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
public final class c07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final i07 c;

    public c07(i07 i07Var, HashMap hashMap, HashMap hashMap2) {
        this.c = i07Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        t18 t18Var;
        int i;
        p17 p17Var;
        i07 i07Var = this.c;
        i07Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = i07Var.Y;
        if (hashSet != null && i07Var.Z != null) {
            int size = hashSet.size() - i07Var.Z.size();
            boolean z = true;
            yz6 yz6Var = new yz6(i07Var, (byte) 1);
            int firstVisiblePosition = i07Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = i07Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = i07Var.V.getChildAt(i2);
                p17 p17Var2 = (p17) i07Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(p17Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (i07Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = i07Var.Y;
                if (hashSet2 != null && hashSet2.contains(p17Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    p17Var = p17Var2;
                    alphaAnimation.setDuration(i07Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    p17Var = p17Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(i07Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(i07Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(yz6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                p17 p17Var3 = p17Var;
                hashMap.remove(p17Var3);
                hashMap2.remove(p17Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                p17 p17Var4 = (p17) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(p17Var4);
                if (i07Var.Z.contains(p17Var4)) {
                    t18Var = new t18(bitmapDrawable, rect2);
                    t18Var.h = 0.0f;
                    t18Var.e = i07Var.A0;
                    t18Var.d = i07Var.B0;
                } else {
                    t18 t18Var2 = new t18(bitmapDrawable, rect2);
                    t18Var2.g = i07Var.f0 * size;
                    t18Var2.e = i07Var.y0;
                    t18Var2.d = i07Var.B0;
                    t18Var2.l = new it4(i07Var, p17Var4, false, (byte) 8);
                    i07Var.a0.add(p17Var4);
                    t18Var = t18Var2;
                }
                i07Var.V.a.add(t18Var);
            }
        }
    }
}
