package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class j7d extends WindowInsetsAnimation$Callback {
    public final z6d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public j7d(z6d z6dVar) {
        super(0);
        this.d = new HashMap();
        this.a = z6dVar;
    }

    public final m7d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        m7d m7dVar = (m7d) hashMap.get(windowInsetsAnimation);
        if (m7dVar == null) {
            m7dVar = new m7d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                m7dVar.a = new k7d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, m7dVar);
        }
        return m7dVar;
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
            m7d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        b8d h = b8d.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        thb e = this.a.e(a(windowInsetsAnimation), new thb(bounds));
        e.getClass();
        ae3.d();
        return ae3.a(((kt5) e.b).d(), ((kt5) e.c).d());
    }
}
