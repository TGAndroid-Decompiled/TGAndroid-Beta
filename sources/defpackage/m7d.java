package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class m7d extends WindowInsetsAnimation$Callback {
    public final c7d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public m7d(c7d c7dVar) {
        super(0);
        this.d = new HashMap();
        this.a = c7dVar;
    }

    public final p7d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        p7d p7dVar = (p7d) hashMap.get(windowInsetsAnimation);
        if (p7dVar == null) {
            p7dVar = new p7d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                p7dVar.a = new n7d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, p7dVar);
        }
        return p7dVar;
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
            p7d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        e8d h = e8d.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        whb e = this.a.e(a(windowInsetsAnimation), new whb(bounds));
        e.getClass();
        ae3.d();
        return ae3.a(((lt5) e.b).d(), ((lt5) e.c).d());
    }
}
