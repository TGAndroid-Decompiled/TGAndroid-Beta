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
public final class c17 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final i17 c;

    public c17(i17 i17Var, HashMap hashMap, HashMap hashMap2) {
        this.c = i17Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        d38 d38Var;
        int i;
        p27 p27Var;
        i17 i17Var = this.c;
        i17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = i17Var.Y;
        if (hashSet != null && i17Var.Z != null) {
            int size = hashSet.size() - i17Var.Z.size();
            boolean z = true;
            y07 y07Var = new y07(i17Var, (byte) 1);
            int firstVisiblePosition = i17Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = i17Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = i17Var.V.getChildAt(i2);
                p27 p27Var2 = (p27) i17Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(p27Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (i17Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = i17Var.Y;
                if (hashSet2 != null && hashSet2.contains(p27Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    p27Var = p27Var2;
                    alphaAnimation.setDuration(i17Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    p27Var = p27Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(i17Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(i17Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(y07Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                p27 p27Var3 = p27Var;
                hashMap.remove(p27Var3);
                hashMap2.remove(p27Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                p27 p27Var4 = (p27) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(p27Var4);
                if (i17Var.Z.contains(p27Var4)) {
                    d38Var = new d38(bitmapDrawable, rect2);
                    d38Var.h = 0.0f;
                    d38Var.e = i17Var.A0;
                    d38Var.d = i17Var.B0;
                } else {
                    d38 d38Var2 = new d38(bitmapDrawable, rect2);
                    d38Var2.g = i17Var.f0 * size;
                    d38Var2.e = i17Var.y0;
                    d38Var2.d = i17Var.B0;
                    d38Var2.l = new yt4(i17Var, p27Var4, false, (byte) 8);
                    i17Var.a0.add(p27Var4);
                    d38Var = d38Var2;
                }
                i17Var.V.a.add(d38Var);
            }
        }
    }
}
