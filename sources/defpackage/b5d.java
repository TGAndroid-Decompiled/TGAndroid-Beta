package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
public final class b5d extends WindowInsetsAnimation$Callback {
    public final r4d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public b5d(r4d r4dVar) {
        super(0);
        this.d = new HashMap();
        this.a = r4dVar;
    }

    public final e5d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        e5d e5dVar = (e5d) hashMap.get(windowInsetsAnimation);
        if (e5dVar == null) {
            e5dVar = new e5d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                e5dVar.a = new c5d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, e5dVar);
        }
        return e5dVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.b();
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.getClass();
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
            e5d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        t5d h = t5d.h(null, windowInsets);
        this.a.c(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        gs5 f = c5d.f(bounds);
        gs5 e = c5d.e(bounds);
        r4d r4dVar = this.a;
        if (r4dVar.c == 0) {
            Iterator it = r4dVar.d.iterator();
            while (it.hasNext()) {
                ((q4d) it.next()).v();
            }
        }
        r4dVar.c++;
        ce3.d();
        return ce3.a(f.d(), e.d());
    }
}
