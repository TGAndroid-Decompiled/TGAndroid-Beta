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
public final class q77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final w77 c;

    public q77(w77 w77Var, HashMap hashMap, HashMap hashMap2) {
        this.c = w77Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        fa8 fa8Var;
        int i;
        e97 e97Var;
        w77 w77Var = this.c;
        w77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = w77Var.b0;
        if (hashSet != null && w77Var.c0 != null) {
            int size = hashSet.size() - w77Var.c0.size();
            boolean z = true;
            m77 m77Var = new m77(w77Var, (byte) 1);
            int firstVisiblePosition = w77Var.Y.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = w77Var.Y.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = w77Var.Y.getChildAt(i2);
                e97 e97Var2 = (e97) w77Var.Z.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(e97Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (w77Var.i0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = w77Var.b0;
                if (hashSet2 != null && hashSet2.contains(e97Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    e97Var = e97Var2;
                    alphaAnimation.setDuration(w77Var.C0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    e97Var = e97Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(w77Var.B0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(w77Var.E0);
                if (!z2) {
                    animationSet.setAnimationListener(m77Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                e97 e97Var3 = e97Var;
                hashMap.remove(e97Var3);
                hashMap2.remove(e97Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                e97 e97Var4 = (e97) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(e97Var4);
                if (w77Var.c0.contains(e97Var4)) {
                    fa8Var = new fa8(bitmapDrawable, rect2);
                    fa8Var.h = 0.0f;
                    fa8Var.e = w77Var.D0;
                    fa8Var.d = w77Var.E0;
                } else {
                    fa8 fa8Var2 = new fa8(bitmapDrawable, rect2);
                    fa8Var2.g = w77Var.i0 * size;
                    fa8Var2.e = w77Var.B0;
                    fa8Var2.d = w77Var.E0;
                    fa8Var2.l = new yi4(w77Var, e97Var4, false, (byte) 12);
                    w77Var.d0.add(e97Var4);
                    fa8Var = fa8Var2;
                }
                w77Var.Y.a.add(fa8Var);
            }
        }
    }
}
