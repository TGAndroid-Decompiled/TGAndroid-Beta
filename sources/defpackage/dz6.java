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
public final class dz6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final jz6 c;

    public dz6(jz6 jz6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = jz6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        s08 s08Var;
        int i;
        r07 r07Var;
        jz6 jz6Var = this.c;
        jz6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = jz6Var.Y;
        if (hashSet != null && jz6Var.Z != null) {
            int size = hashSet.size() - jz6Var.Z.size();
            boolean z = true;
            zy6 zy6Var = new zy6(jz6Var, (byte) 1);
            int firstVisiblePosition = jz6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = jz6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = jz6Var.V.getChildAt(i2);
                r07 r07Var2 = (r07) jz6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(r07Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (jz6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = jz6Var.Y;
                if (hashSet2 != null && hashSet2.contains(r07Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    r07Var = r07Var2;
                    alphaAnimation.setDuration(jz6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    r07Var = r07Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(jz6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(jz6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(zy6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                r07 r07Var3 = r07Var;
                hashMap.remove(r07Var3);
                hashMap2.remove(r07Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                r07 r07Var4 = (r07) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(r07Var4);
                if (jz6Var.Z.contains(r07Var4)) {
                    s08Var = new s08(bitmapDrawable, rect2);
                    s08Var.h = 0.0f;
                    s08Var.e = jz6Var.A0;
                    s08Var.d = jz6Var.B0;
                } else {
                    s08 s08Var2 = new s08(bitmapDrawable, rect2);
                    s08Var2.g = jz6Var.f0 * size;
                    s08Var2.e = jz6Var.y0;
                    s08Var2.d = jz6Var.B0;
                    s08Var2.l = new cq4(jz6Var, r07Var4, false, (byte) 9);
                    jz6Var.a0.add(r07Var4);
                    s08Var = s08Var2;
                }
                jz6Var.V.a.add(s08Var);
            }
        }
    }
}
