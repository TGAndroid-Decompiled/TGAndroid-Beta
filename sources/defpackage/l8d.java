package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class l8d extends WindowInsetsAnimation$Callback {
    public final b8d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public l8d(b8d b8dVar) {
        super(0);
        this.d = new HashMap();
        this.a = b8dVar;
    }

    public final o8d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        o8d o8dVar = (o8d) hashMap.get(windowInsetsAnimation);
        if (o8dVar == null) {
            o8dVar = new o8d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                o8dVar.a = new m8d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, o8dVar);
        }
        return o8dVar;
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
            o8d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        d9d h = d9d.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        jpb e = this.a.e(a(windowInsetsAnimation), new jpb(bounds));
        e.getClass();
        ue3.d();
        return ue3.a(((gu5) e.b).d(), ((gu5) e.c).d());
    }
}
