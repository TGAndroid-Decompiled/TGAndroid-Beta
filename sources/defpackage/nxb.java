package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class nxb extends TextureView {
    public static Boolean f;
    public lxb a;
    public final oo b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public nxb(Context context, Runnable runnable) {
        super(context);
        this.b = new oo(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new hy5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            bm.f3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(mj7.e1().getBoolean("nothanos", false));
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
            mxb mxbVar = (mxb) arrayList.get(i2);
            if (mxbVar.a == view) {
                Runnable runnable = mxbVar.d;
                if (runnable != null) {
                    b(runnable);
                    mxbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            lxb lxbVar = this.a;
            ArrayList arrayList2 = lxbVar.X;
            if (lxbVar.b.get()) {
                Handler handler = lxbVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        kxb kxbVar = (kxb) arrayList2.get(i);
                        if (kxbVar.a.contains(view)) {
                            Runnable runnable2 = kxbVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                kxbVar.f = null;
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
