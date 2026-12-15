package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class vcd extends WindowInsetsAnimation$Callback {
    public final lcd a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public vcd(lcd lcdVar) {
        super(0);
        this.d = new HashMap();
        this.a = lcdVar;
    }

    public final ycd a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        ycd ycdVar = (ycd) hashMap.get(windowInsetsAnimation);
        if (ycdVar == null) {
            ycdVar = new ycd(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                ycdVar.a = new wcd(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, ycdVar);
        }
        return ycdVar;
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
            ycd a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        ndd h = ndd.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        eza e = this.a.e(a(windowInsetsAnimation), new eza(bounds));
        e.getClass();
        pf3.d();
        return pf3.a(((uw5) e.b).d(), ((uw5) e.c).d());
    }
}
