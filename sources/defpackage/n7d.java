package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class n7d extends WindowInsetsAnimation$Callback {
    public final d7d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public n7d(d7d d7dVar) {
        super(0);
        this.d = new HashMap();
        this.a = d7dVar;
    }

    public final q7d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        q7d q7dVar = (q7d) hashMap.get(windowInsetsAnimation);
        if (q7dVar == null) {
            q7dVar = new q7d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                q7dVar.a = new o7d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, q7dVar);
        }
        return q7dVar;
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
            q7d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        f8d h = f8d.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        xhb e = this.a.e(a(windowInsetsAnimation), new xhb(bounds));
        e.getClass();
        ae3.d();
        return ae3.a(((kt5) e.b).d(), ((kt5) e.c).d());
    }
}
