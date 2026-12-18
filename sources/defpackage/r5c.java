package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class r5c extends TextureView {
    public static Boolean f;
    public p5c a;
    public final po b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public r5c(Context context, Runnable runnable) {
        super(context);
        this.b = new po(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new m36(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            cm.f3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(ep7.e1().getBoolean("nothanos", false));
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
            q5c q5cVar = (q5c) arrayList.get(i2);
            if (q5cVar.a == view) {
                Runnable runnable = q5cVar.d;
                if (runnable != null) {
                    b(runnable);
                    q5cVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            p5c p5cVar = this.a;
            ArrayList arrayList2 = p5cVar.a0;
            if (p5cVar.b.get()) {
                Handler handler = p5cVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        o5c o5cVar = (o5c) arrayList2.get(i);
                        if (o5cVar.a.contains(view)) {
                            Runnable runnable2 = o5cVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                o5cVar.f = null;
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
