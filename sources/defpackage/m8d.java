package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class m8d extends WindowInsetsAnimation$Callback {
    public final c8d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public m8d(c8d c8dVar) {
        super(0);
        this.d = new HashMap();
        this.a = c8dVar;
    }

    public final p8d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        p8d p8dVar = (p8d) hashMap.get(windowInsetsAnimation);
        if (p8dVar == null) {
            p8dVar = new p8d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                p8dVar.a = new n8d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, p8dVar);
        }
        return p8dVar;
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
            p8d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        e9d h = e9d.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        jpb e = this.a.e(a(windowInsetsAnimation), new jpb(bounds));
        e.getClass();
        te3.d();
        return te3.a(((fu5) e.b).d(), ((fu5) e.c).d());
    }
}
