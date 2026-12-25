package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class m6c extends TextureView {
    public static Boolean f;
    public k6c a;
    public final pp b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public m6c(Context context, Runnable runnable) {
        super(context);
        this.b = new pp(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new r46(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            cn.g3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(cq7.g1().getBoolean("nothanos", false));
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
            l6c l6cVar = (l6c) arrayList.get(i2);
            if (l6cVar.a == view) {
                Runnable runnable = l6cVar.d;
                if (runnable != null) {
                    b(runnable);
                    l6cVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            k6c k6cVar = this.a;
            ArrayList arrayList2 = k6cVar.a0;
            if (k6cVar.b.get()) {
                Handler handler = k6cVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        j6c j6cVar = (j6c) arrayList2.get(i);
                        if (j6cVar.a.contains(view)) {
                            Runnable runnable2 = j6cVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                j6cVar.f = null;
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
