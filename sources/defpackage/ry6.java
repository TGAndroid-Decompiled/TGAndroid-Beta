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
public final class ry6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final xy6 c;

    public ry6(xy6 xy6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = xy6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        jz7 jz7Var;
        int i;
        f07 f07Var;
        xy6 xy6Var = this.c;
        xy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = xy6Var.Y;
        if (hashSet != null && xy6Var.Z != null) {
            int size = hashSet.size() - xy6Var.Z.size();
            boolean z = true;
            ny6 ny6Var = new ny6(xy6Var, (byte) 1);
            int firstVisiblePosition = xy6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = xy6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = xy6Var.V.getChildAt(i2);
                f07 f07Var2 = (f07) xy6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(f07Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (xy6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = xy6Var.Y;
                if (hashSet2 != null && hashSet2.contains(f07Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    f07Var = f07Var2;
                    alphaAnimation.setDuration(xy6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    f07Var = f07Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(xy6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(xy6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(ny6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                f07 f07Var3 = f07Var;
                hashMap.remove(f07Var3);
                hashMap2.remove(f07Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                f07 f07Var4 = (f07) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(f07Var4);
                if (xy6Var.Z.contains(f07Var4)) {
                    jz7Var = new jz7(bitmapDrawable, rect2);
                    jz7Var.h = 0.0f;
                    jz7Var.e = xy6Var.A0;
                    jz7Var.d = xy6Var.B0;
                } else {
                    jz7 jz7Var2 = new jz7(bitmapDrawable, rect2);
                    jz7Var2.g = xy6Var.f0 * size;
                    jz7Var2.e = xy6Var.y0;
                    jz7Var2.d = xy6Var.B0;
                    jz7Var2.l = new sp4(xy6Var, f07Var4, false, (byte) 9);
                    xy6Var.a0.add(f07Var4);
                    jz7Var = jz7Var2;
                }
                xy6Var.V.a.add(jz7Var);
            }
        }
    }
}
