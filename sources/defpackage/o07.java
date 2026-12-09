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
public final class o07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final u07 c;

    public o07(u07 u07Var, HashMap hashMap, HashMap hashMap2) {
        this.c = u07Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        e28 e28Var;
        int i;
        b27 b27Var;
        u07 u07Var = this.c;
        u07Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = u07Var.Y;
        if (hashSet != null && u07Var.Z != null) {
            int size = hashSet.size() - u07Var.Z.size();
            boolean z = true;
            k07 k07Var = new k07(u07Var, (byte) 1);
            int firstVisiblePosition = u07Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = u07Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = u07Var.V.getChildAt(i2);
                b27 b27Var2 = (b27) u07Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(b27Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (u07Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = u07Var.Y;
                if (hashSet2 != null && hashSet2.contains(b27Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    b27Var = b27Var2;
                    alphaAnimation.setDuration(u07Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    b27Var = b27Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(u07Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(u07Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(k07Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                b27 b27Var3 = b27Var;
                hashMap.remove(b27Var3);
                hashMap2.remove(b27Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                b27 b27Var4 = (b27) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(b27Var4);
                if (u07Var.Z.contains(b27Var4)) {
                    e28Var = new e28(bitmapDrawable, rect2);
                    e28Var.h = 0.0f;
                    e28Var.e = u07Var.A0;
                    e28Var.d = u07Var.B0;
                } else {
                    e28 e28Var2 = new e28(bitmapDrawable, rect2);
                    e28Var2.g = u07Var.f0 * size;
                    e28Var2.e = u07Var.y0;
                    e28Var2.d = u07Var.B0;
                    e28Var2.l = new kt4(u07Var, b27Var4, false, (byte) 8);
                    u07Var.a0.add(b27Var4);
                    e28Var = e28Var2;
                }
                u07Var.V.a.add(e28Var);
            }
        }
    }
}
