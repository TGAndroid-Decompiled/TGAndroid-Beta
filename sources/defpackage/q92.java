package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.WeakHashMap;
public abstract class q92 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();

    public static void a(android.view.View r32, android.graphics.Canvas r33, int r34, defpackage.fc7 r35, defpackage.fn r36, org.telegram.messenger.ImageReceiver r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.a(android.view.View, android.graphics.Canvas, int, fc7, fn, org.telegram.messenger.ImageReceiver, int):void");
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
            p92 p92Var = (p92) arrayList.remove(size);
            p92Var.a();
            View view = p92Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((p92) arrayList.get(size)).a == view) {
                ((p92) arrayList.remove(size)).a();
            }
        }
    }
}
