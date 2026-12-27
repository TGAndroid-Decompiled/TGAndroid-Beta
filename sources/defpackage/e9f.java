package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class e9f extends WindowInsetsAnimation$Callback {
    public final u8f a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public e9f(u8f u8fVar) {
        super(0);
        this.d = new HashMap();
        this.a = u8fVar;
    }

    public final h9f a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        h9f h9fVar = (h9f) hashMap.get(windowInsetsAnimation);
        if (h9fVar == null) {
            h9fVar = new h9f(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                h9fVar.a = new f9f(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, h9fVar);
        }
        return h9fVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = DesugarCollections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            h9f a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        w9f h = w9f.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        x5b e = this.a.e(a(windowInsetsAnimation), new x5b(bounds));
        e.getClass();
        ji3.d();
        return ji3.a(((t26) e.b).d(), ((t26) e.c).d());
    }
}
