package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class j3g extends WindowInsetsAnimation$Callback {
    public final y2g a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public j3g(y2g y2gVar) {
        super(0);
        this.d = new HashMap();
        this.a = y2gVar;
    }

    public final m3g a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        m3g m3gVar = (m3g) hashMap.get(windowInsetsAnimation);
        if (m3gVar == null) {
            m3gVar = new m3g(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                m3gVar.a = new k3g(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, m3gVar);
        }
        return m3gVar;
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
            m3g a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        b4g h = b4g.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ul9 e = this.a.e(a(windowInsetsAnimation), new ul9(bounds));
        e.getClass();
        pf3.d();
        return pf3.a(((ex5) e.b).d(), ((ex5) e.c).d());
    }
}
