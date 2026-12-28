package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class ozf extends WindowInsetsAnimation$Callback {
    public final ezf a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public ozf(ezf ezfVar) {
        super(0);
        this.d = new HashMap();
        this.a = ezfVar;
    }

    public final rzf a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        rzf rzfVar = (rzf) hashMap.get(windowInsetsAnimation);
        if (rzfVar == null) {
            rzfVar = new rzf(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                rzfVar.a = new pzf(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, rzfVar);
        }
        return rzfVar;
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
            rzf a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        g0g h = g0g.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ck9 e = this.a.e(a(windowInsetsAnimation), new ck9(bounds));
        e.getClass();
        of3.d();
        return of3.a(((dx5) e.b).d(), ((dx5) e.c).d());
    }
}
