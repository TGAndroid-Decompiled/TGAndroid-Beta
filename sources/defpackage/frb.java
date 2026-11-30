package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class frb extends TextureView {
    public static Boolean f;
    public drb a;
    public final nn b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public frb(Context context, Runnable runnable) {
        super(context);
        this.b = new nn(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new zt5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            hl.d3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(ef7.e1().getBoolean("nothanos", false));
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
            erb erbVar = (erb) arrayList.get(i2);
            if (erbVar.a == view) {
                Runnable runnable = erbVar.d;
                if (runnable != null) {
                    b(runnable);
                    erbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            drb drbVar = this.a;
            ArrayList arrayList2 = drbVar.X;
            if (drbVar.b.get()) {
                Handler handler = drbVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        crb crbVar = (crb) arrayList2.get(i);
                        if (crbVar.a.contains(view)) {
                            Runnable runnable2 = crbVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                crbVar.f = null;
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
