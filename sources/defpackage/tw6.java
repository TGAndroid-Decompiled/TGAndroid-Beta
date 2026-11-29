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
public final class tw6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final zw6 c;

    public tw6(zw6 zw6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = zw6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        sw7 sw7Var;
        int i;
        gy6 gy6Var;
        zw6 zw6Var = this.c;
        zw6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = zw6Var.Y;
        if (hashSet != null && zw6Var.Z != null) {
            int size = hashSet.size() - zw6Var.Z.size();
            boolean z = true;
            pw6 pw6Var = new pw6(zw6Var, (byte) 1);
            int firstVisiblePosition = zw6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = zw6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = zw6Var.V.getChildAt(i2);
                gy6 gy6Var2 = (gy6) zw6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(gy6Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (zw6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = zw6Var.Y;
                if (hashSet2 != null && hashSet2.contains(gy6Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    gy6Var = gy6Var2;
                    alphaAnimation.setDuration(zw6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    gy6Var = gy6Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(zw6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(zw6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(pw6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                gy6 gy6Var3 = gy6Var;
                hashMap.remove(gy6Var3);
                hashMap2.remove(gy6Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                gy6 gy6Var4 = (gy6) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(gy6Var4);
                if (zw6Var.Z.contains(gy6Var4)) {
                    sw7Var = new sw7(bitmapDrawable, rect2);
                    sw7Var.h = 0.0f;
                    sw7Var.e = zw6Var.A0;
                    sw7Var.d = zw6Var.B0;
                } else {
                    sw7 sw7Var2 = new sw7(bitmapDrawable, rect2);
                    sw7Var2.g = zw6Var.f0 * size;
                    sw7Var2.e = zw6Var.y0;
                    sw7Var2.d = zw6Var.B0;
                    sw7Var2.l = new do4(zw6Var, gy6Var4, false, (byte) 9);
                    zw6Var.a0.add(gy6Var4);
                    sw7Var = sw7Var2;
                }
                zw6Var.V.a.add(sw7Var);
            }
        }
    }
}
