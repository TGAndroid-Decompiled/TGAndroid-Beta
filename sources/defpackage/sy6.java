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
public final class sy6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final yy6 c;

    public sy6(yy6 yy6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = yy6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        kz7 kz7Var;
        int i;
        g07 g07Var;
        yy6 yy6Var = this.c;
        yy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = yy6Var.Y;
        if (hashSet != null && yy6Var.Z != null) {
            int size = hashSet.size() - yy6Var.Z.size();
            boolean z = true;
            oy6 oy6Var = new oy6(yy6Var, (byte) 1);
            int firstVisiblePosition = yy6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = yy6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = yy6Var.V.getChildAt(i2);
                g07 g07Var2 = (g07) yy6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(g07Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (yy6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = yy6Var.Y;
                if (hashSet2 != null && hashSet2.contains(g07Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    g07Var = g07Var2;
                    alphaAnimation.setDuration(yy6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    g07Var = g07Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(yy6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(yy6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(oy6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                g07 g07Var3 = g07Var;
                hashMap.remove(g07Var3);
                hashMap2.remove(g07Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                g07 g07Var4 = (g07) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(g07Var4);
                if (yy6Var.Z.contains(g07Var4)) {
                    kz7Var = new kz7(bitmapDrawable, rect2);
                    kz7Var.h = 0.0f;
                    kz7Var.e = yy6Var.A0;
                    kz7Var.d = yy6Var.B0;
                } else {
                    kz7 kz7Var2 = new kz7(bitmapDrawable, rect2);
                    kz7Var2.g = yy6Var.f0 * size;
                    kz7Var2.e = yy6Var.y0;
                    kz7Var2.d = yy6Var.B0;
                    kz7Var2.l = new up4(yy6Var, g07Var4, false, (byte) 9);
                    yy6Var.a0.add(g07Var4);
                    kz7Var = kz7Var2;
                }
                yy6Var.V.a.add(kz7Var);
            }
        }
    }
}
