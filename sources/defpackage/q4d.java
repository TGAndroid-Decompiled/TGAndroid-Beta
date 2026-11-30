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
public final class q4d extends WindowInsetsAnimation$Callback {
    public final g4d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public q4d(g4d g4dVar) {
        super(0);
        this.d = new HashMap();
        this.a = g4dVar;
    }

    public final t4d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        t4d t4dVar = (t4d) hashMap.get(windowInsetsAnimation);
        if (t4dVar == null) {
            t4dVar = new t4d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                t4dVar.a = new r4d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, t4dVar);
        }
        return t4dVar;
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
            t4d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        i5d h = i5d.h(null, windowInsets);
        this.a.c(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        lr5 f = r4d.f(bounds);
        lr5 e = r4d.e(bounds);
        g4d g4dVar = this.a;
        if (g4dVar.c == 0) {
            Iterator it = g4dVar.d.iterator();
            while (it.hasNext()) {
                ((f4d) it.next()).w();
            }
        }
        g4dVar.c++;
        dd3.d();
        return dd3.a(f.d(), e.d());
    }
}
