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
public final class ky6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final qy6 c;

    public ky6(qy6 qy6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = qy6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        o08 o08Var;
        int i;
        xz6 xz6Var;
        qy6 qy6Var = this.c;
        qy6Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = qy6Var.b0;
        if (hashSet != null && qy6Var.c0 != null) {
            int size = hashSet.size() - qy6Var.c0.size();
            boolean z = true;
            hy6 hy6Var = new hy6(qy6Var, (byte) 1);
            int firstVisiblePosition = qy6Var.Y.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = qy6Var.Y.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = qy6Var.Y.getChildAt(i2);
                xz6 xz6Var2 = (xz6) qy6Var.Z.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(xz6Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (qy6Var.i0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = qy6Var.b0;
                if (hashSet2 != null && hashSet2.contains(xz6Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    xz6Var = xz6Var2;
                    alphaAnimation.setDuration(qy6Var.C0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    xz6Var = xz6Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(qy6Var.B0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(qy6Var.E0);
                if (!z2) {
                    animationSet.setAnimationListener(hy6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                xz6 xz6Var3 = xz6Var;
                hashMap.remove(xz6Var3);
                hashMap2.remove(xz6Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                xz6 xz6Var4 = (xz6) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(xz6Var4);
                if (qy6Var.c0.contains(xz6Var4)) {
                    o08Var = new o08(bitmapDrawable, rect2);
                    o08Var.h = 0.0f;
                    o08Var.e = qy6Var.D0;
                    o08Var.d = qy6Var.E0;
                } else {
                    o08 o08Var2 = new o08(bitmapDrawable, rect2);
                    o08Var2.g = qy6Var.i0 * size;
                    o08Var2.e = qy6Var.B0;
                    o08Var2.d = qy6Var.E0;
                    o08Var2.l = new nw3(qy6Var, xz6Var4, false, (byte) 17);
                    qy6Var.d0.add(xz6Var4);
                    o08Var = o08Var2;
                }
                qy6Var.Y.a.add(o08Var);
            }
        }
    }
}
