package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class bad extends WindowInsetsAnimation$Callback {
    public final r9d a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public bad(r9d r9dVar) {
        super(0);
        this.d = new HashMap();
        this.a = r9dVar;
    }

    public final ead a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        ead eadVar = (ead) hashMap.get(windowInsetsAnimation);
        if (eadVar == null) {
            eadVar = new ead(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                eadVar.a = new cad(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, eadVar);
        }
        return eadVar;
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
            ead a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        tad h = tad.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        wqb e = this.a.e(a(windowInsetsAnimation), new wqb(bounds));
        e.getClass();
        te3.d();
        return te3.a(((nu5) e.b).d(), ((nu5) e.c).d());
    }
}
