package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.WeakHashMap;
public abstract class tb2 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();

    public static void a(android.view.View r32, android.graphics.Canvas r33, int r34, defpackage.qh7 r35, defpackage.ho r36, org.telegram.messenger.ImageReceiver r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb2.a(android.view.View, android.graphics.Canvas, int, qh7, ho, org.telegram.messenger.ImageReceiver, int):void");
    }

    public static boolean b(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void c(boolean z) {
        int i = c;
        if (z) {
            c = i + 1;
        } else {
            c = Math.max(0, i - 1);
        }
    }

    public static void d() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sb2 sb2Var = (sb2) arrayList.remove(size);
            sb2Var.a();
            View view = sb2Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((sb2) arrayList.get(size)).a == view) {
                ((sb2) arrayList.remove(size)).a();
            }
        }
    }
}
