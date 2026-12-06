package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class avb extends TextureView {
    public static Boolean f;
    public yub a;
    public final go b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public avb(Context context, Runnable runnable) {
        super(context);
        this.b = new go(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new fw5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            ul.e3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(qh7.e1().getBoolean("nothanos", false));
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
            zub zubVar = (zub) arrayList.get(i2);
            if (zubVar.a == view) {
                Runnable runnable = zubVar.d;
                if (runnable != null) {
                    b(runnable);
                    zubVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            yub yubVar = this.a;
            ArrayList arrayList2 = yubVar.X;
            if (yubVar.b.get()) {
                Handler handler = yubVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        xub xubVar = (xub) arrayList2.get(i);
                        if (xubVar.a.contains(view)) {
                            Runnable runnable2 = xubVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                xubVar.f = null;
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
