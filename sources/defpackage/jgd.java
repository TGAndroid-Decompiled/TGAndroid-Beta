package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class jgd extends WindowInsetsAnimation$Callback {
    public final yfd a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public jgd(yfd yfdVar) {
        super(0);
        this.d = new HashMap();
        this.a = yfdVar;
    }

    public final mgd a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        mgd mgdVar = (mgd) hashMap.get(windowInsetsAnimation);
        if (mgdVar == null) {
            mgdVar = new mgd(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                mgdVar.a = new kgd(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, mgdVar);
        }
        return mgdVar;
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
            mgd a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        bhd h = bhd.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        awb e = this.a.e(a(windowInsetsAnimation), new awb(bounds));
        e.getClass();
        mf3.d();
        return mf3.a(((hx5) e.b).d(), ((hx5) e.c).d());
    }
}
