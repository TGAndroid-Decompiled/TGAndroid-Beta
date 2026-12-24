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
public final class f87 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final l87 c;

    public f87(l87 l87Var, HashMap hashMap, HashMap hashMap2) {
        this.c = l87Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        cb8 cb8Var;
        int i;
        t97 t97Var;
        l87 l87Var = this.c;
        l87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = l87Var.b0;
        if (hashSet != null && l87Var.c0 != null) {
            int size = hashSet.size() - l87Var.c0.size();
            boolean z = true;
            b87 b87Var = new b87(l87Var, (byte) 1);
            int firstVisiblePosition = l87Var.Y.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = l87Var.Y.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = l87Var.Y.getChildAt(i2);
                t97 t97Var2 = (t97) l87Var.Z.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(t97Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (l87Var.i0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = l87Var.b0;
                if (hashSet2 != null && hashSet2.contains(t97Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    t97Var = t97Var2;
                    alphaAnimation.setDuration(l87Var.C0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    t97Var = t97Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(l87Var.B0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(l87Var.E0);
                if (!z2) {
                    animationSet.setAnimationListener(b87Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                t97 t97Var3 = t97Var;
                hashMap.remove(t97Var3);
                hashMap2.remove(t97Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                t97 t97Var4 = (t97) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(t97Var4);
                if (l87Var.c0.contains(t97Var4)) {
                    cb8Var = new cb8(bitmapDrawable, rect2);
                    cb8Var.h = 0.0f;
                    cb8Var.e = l87Var.D0;
                    cb8Var.d = l87Var.E0;
                } else {
                    cb8 cb8Var2 = new cb8(bitmapDrawable, rect2);
                    cb8Var2.g = l87Var.i0 * size;
                    cb8Var2.e = l87Var.B0;
                    cb8Var2.d = l87Var.E0;
                    cb8Var2.l = new aj4(l87Var, t97Var4, false, (byte) 12);
                    l87Var.d0.add(t97Var4);
                    cb8Var = cb8Var2;
                }
                l87Var.Y.a.add(cb8Var);
            }
        }
    }
}
