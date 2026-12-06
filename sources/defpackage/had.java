package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class had extends WindowInsetsAnimation$Callback {
    public final x9d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public had(x9d x9dVar) {
        super(0);
        this.d = new HashMap();
        this.a = x9dVar;
    }

    public final kad a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        kad kadVar = (kad) hashMap.get(windowInsetsAnimation);
        if (kadVar == null) {
            kadVar = new kad(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                kadVar.a = new iad(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, kadVar);
        }
        return kadVar;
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
            kad a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        zad h = zad.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        cxa e = this.a.e(a(windowInsetsAnimation), new cxa(bounds));
        e.getClass();
        ze3.d();
        return ze3.a(((uu5) e.b).d(), ((uu5) e.c).d());
    }
}
