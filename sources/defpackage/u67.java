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
public final class u67 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final a77 c;

    public u67(a77 a77Var, HashMap hashMap, HashMap hashMap2) {
        this.c = a77Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        n98 n98Var;
        int i;
        h87 h87Var;
        a77 a77Var = this.c;
        a77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = a77Var.b0;
        if (hashSet != null && a77Var.c0 != null) {
            int size = hashSet.size() - a77Var.c0.size();
            boolean z = true;
            q67 q67Var = new q67(a77Var, (byte) 1);
            int firstVisiblePosition = a77Var.Y.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = a77Var.Y.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = a77Var.Y.getChildAt(i2);
                h87 h87Var2 = (h87) a77Var.Z.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(h87Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (a77Var.i0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = a77Var.b0;
                if (hashSet2 != null && hashSet2.contains(h87Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    h87Var = h87Var2;
                    alphaAnimation.setDuration(a77Var.C0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    h87Var = h87Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(a77Var.B0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(a77Var.E0);
                if (!z2) {
                    animationSet.setAnimationListener(q67Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                h87 h87Var3 = h87Var;
                hashMap.remove(h87Var3);
                hashMap2.remove(h87Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                h87 h87Var4 = (h87) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(h87Var4);
                if (a77Var.c0.contains(h87Var4)) {
                    n98Var = new n98(bitmapDrawable, rect2);
                    n98Var.h = 0.0f;
                    n98Var.e = a77Var.D0;
                    n98Var.d = a77Var.E0;
                } else {
                    n98 n98Var2 = new n98(bitmapDrawable, rect2);
                    n98Var2.g = a77Var.i0 * size;
                    n98Var2.e = a77Var.B0;
                    n98Var2.d = a77Var.E0;
                    n98Var2.l = new bb4(a77Var, h87Var4, false, (byte) 13);
                    a77Var.d0.add(h87Var4);
                    n98Var = n98Var2;
                }
                a77Var.Y.a.add(n98Var);
            }
        }
    }
}
