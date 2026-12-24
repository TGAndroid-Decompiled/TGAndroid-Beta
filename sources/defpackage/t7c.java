package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class t7c extends TextureView {
    public static Boolean f;
    public r7c a;
    public final pp b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public t7c(Context context, Runnable runnable) {
        super(context);
        this.b = new pp(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new t46(this, (byte) 5));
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
            bool = Boolean.valueOf(pq7.f1().getBoolean("nothanos", false));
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
            s7c s7cVar = (s7c) arrayList.get(i2);
            if (s7cVar.a == view) {
                Runnable runnable = s7cVar.d;
                if (runnable != null) {
                    b(runnable);
                    s7cVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            r7c r7cVar = this.a;
            ArrayList arrayList2 = r7cVar.a0;
            if (r7cVar.b.get()) {
                Handler handler = r7cVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        q7c q7cVar = (q7c) arrayList2.get(i);
                        if (q7cVar.a.contains(view)) {
                            Runnable runnable2 = q7cVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                q7cVar.f = null;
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
