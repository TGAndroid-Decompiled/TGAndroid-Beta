package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class sad extends WindowInsetsAnimation$Callback {
    public final iad a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public sad(iad iadVar) {
        super(0);
        this.d = new HashMap();
        this.a = iadVar;
    }

    public final vad a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        vad vadVar = (vad) hashMap.get(windowInsetsAnimation);
        if (vadVar == null) {
            vadVar = new vad(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                vadVar.a = new tad(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, vadVar);
        }
        return vadVar;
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
            vad a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        kbd h = kbd.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        sxa e = this.a.e(a(windowInsetsAnimation), new sxa(bounds));
        e.getClass();
        cf3.d();
        return cf3.a(((xv5) e.b).d(), ((xv5) e.c).d());
    }
}
