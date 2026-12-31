package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class jue extends TextureView {
    public static Boolean f;
    public hue a;
    public final cp b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public jue(Context context, Runnable runnable) {
        super(context);
        this.b = new cp(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new nv5(this, (byte) 6));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pm.h3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(gg7.g1().getBoolean("nothanos", false));
            f = bool;
        }
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void a(View view) {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 >= arrayList.size()) {
                break;
            }
            iue iueVar = (iue) arrayList.get(i2);
            if (iueVar.a == view) {
                Runnable runnable = iueVar.d;
                if (runnable != null) {
                    b(runnable);
                    iueVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            hue hueVar = this.a;
            ArrayList arrayList2 = hueVar.a0;
            if (hueVar.b.get()) {
                Handler handler = hueVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        gue gueVar = (gue) arrayList2.get(i);
                        if (gueVar.a.contains(view)) {
                            Runnable runnable2 = gueVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                gueVar.f = null;
                            }
                            arrayList2.remove(i);
                            i--;
                        }
                        i++;
                    }
                    return;
                }
                handler.sendMessage(handler.obtainMessage(5, view));
            }
        }
    }
}
