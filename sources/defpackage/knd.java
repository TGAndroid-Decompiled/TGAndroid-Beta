package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class knd extends WindowInsetsAnimation$Callback {
    public final and a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public knd(and andVar) {
        super(0);
        this.d = new HashMap();
        this.a = andVar;
    }

    public final nnd a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        nnd nndVar = (nnd) hashMap.get(windowInsetsAnimation);
        if (nndVar == null) {
            nndVar = new nnd(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                nndVar.a = new lnd(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, nndVar);
        }
        return nndVar;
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
            nnd a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        cod h = cod.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        hsa e = this.a.e(a(windowInsetsAnimation), new hsa(bounds));
        e.getClass();
        nh3.d();
        return nh3.a(((u16) e.b).d(), ((u16) e.c).d());
    }
}
