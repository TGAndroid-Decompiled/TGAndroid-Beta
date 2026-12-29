package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
public abstract class n92 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();
    private static final Path i = new Path();

    public static int a(StaticLayout staticLayout) {
        return staticLayout.getLineBottom(Math.min(staticLayout.getLineCount(), 3) - 1);
    }

    public static void b(android.view.View r25, android.graphics.Canvas r26, int r27, defpackage.dc7 r28, defpackage.rn r29, org.telegram.messenger.ImageReceiver r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.b(android.view.View, android.graphics.Canvas, int, dc7, rn, org.telegram.messenger.ImageReceiver, int):void");
    }

    public static void c(Canvas canvas, StaticLayout staticLayout, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        f.setAlpha(Utilities.j((int) (f4 * 255.0f), 255, 0));
        canvas.save();
        canvas.translate(f2 - (staticLayout.getWidth() * 0.5f), f3);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean d(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void e(boolean z) {
        int i2 = c;
        if (z) {
            c = i2 + 1;
        } else {
            c = Math.max(0, i2 - 1);
        }
    }

    public static void f() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m92 m92Var = (m92) arrayList.remove(size);
            m92Var.a();
            View view = m92Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void g(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((m92) arrayList.get(size)).a == view) {
                ((m92) arrayList.remove(size)).a();
            }
        }
    }

    public static void h() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = a;
            if (i2 < arrayList.size()) {
                m92 m92Var = (m92) arrayList.get(i2);
                uhb uhbVar = m92Var.c;
                View view = m92Var.a;
                if (uhbVar != null && uhbVar.f != null) {
                    uhbVar.y(bgf.o(uhbVar), false);
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }
}
