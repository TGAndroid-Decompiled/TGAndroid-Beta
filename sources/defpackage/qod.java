package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class qod extends WindowInsetsAnimation$Callback {
    public final fod a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public qod(fod fodVar) {
        super(0);
        this.d = new HashMap();
        this.a = fodVar;
    }

    public final tod a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        tod todVar = (tod) hashMap.get(windowInsetsAnimation);
        if (todVar == null) {
            todVar = new tod(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                todVar.a = new rod(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, todVar);
        }
        return todVar;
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
            tod a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        ipd h = ipd.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        f5b e = this.a.e(a(windowInsetsAnimation), new f5b(bounds));
        e.getClass();
        qi3.d();
        return qi3.a(((x26) e.b).d(), ((x26) e.c).d());
    }
}
