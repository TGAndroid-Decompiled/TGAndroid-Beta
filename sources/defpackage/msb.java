package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class msb extends TextureView {
    public static Boolean f;
    public ksb a;
    public final mn b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public msb(Context context, Runnable runnable) {
        super(context);
        this.b = new mn(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new wu5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            gl.d3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(fg7.e1().getBoolean("nothanos", false));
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
            lsb lsbVar = (lsb) arrayList.get(i2);
            if (lsbVar.a == view) {
                Runnable runnable = lsbVar.d;
                if (runnable != null) {
                    b(runnable);
                    lsbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            ksb ksbVar = this.a;
            ArrayList arrayList2 = ksbVar.X;
            if (ksbVar.b.get()) {
                Handler handler = ksbVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        jsb jsbVar = (jsb) arrayList2.get(i);
                        if (jsbVar.a.contains(view)) {
                            Runnable runnable2 = jsbVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                jsbVar.f = null;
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
