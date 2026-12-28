package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class jie extends TextureView {
    public static Boolean f;
    public hie a;
    public final ap b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public jie(Context context, Runnable runnable) {
        super(context);
        this.b = new ap(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new yy5(this, (byte) 6));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            nm.h3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(gj7.g1().getBoolean("nothanos", false));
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
            iie iieVar = (iie) arrayList.get(i2);
            if (iieVar.a == view) {
                Runnable runnable = iieVar.d;
                if (runnable != null) {
                    b(runnable);
                    iieVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            hie hieVar = this.a;
            ArrayList arrayList2 = hieVar.a0;
            if (hieVar.b.get()) {
                Handler handler = hieVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        gie gieVar = (gie) arrayList2.get(i);
                        if (gieVar.a.contains(view)) {
                            Runnable runnable2 = gieVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                gieVar.f = null;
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
