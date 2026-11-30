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
public final class i6d extends WindowInsetsAnimation$Callback {
    public final y5d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public i6d(y5d y5dVar) {
        super(0);
        this.d = new HashMap();
        this.a = y5dVar;
    }

    public final l6d a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        l6d l6dVar = (l6d) hashMap.get(windowInsetsAnimation);
        if (l6dVar == null) {
            l6dVar = new l6d(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                l6dVar.a = new j6d(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, l6dVar);
        }
        return l6dVar;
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
            l6d a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        a7d h = a7d.h(null, windowInsets);
        this.a.c(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        os5 f = j6d.f(bounds);
        os5 e = j6d.e(bounds);
        y5d y5dVar = this.a;
        if (y5dVar.c == 0) {
            Iterator it = y5dVar.d.iterator();
            while (it.hasNext()) {
                ((x5d) it.next()).v();
            }
        }
        y5dVar.c++;
        gd3.d();
        return gd3.a(f.d(), e.d());
    }
}
