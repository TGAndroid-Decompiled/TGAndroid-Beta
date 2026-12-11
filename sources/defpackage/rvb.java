package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class rvb extends TextureView {
    public static Boolean f;
    public pvb a;
    public final no b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public rvb(Context context, Runnable runnable) {
        super(context);
        this.b = new no(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new ix5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            am.f3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(li7.e1().getBoolean("nothanos", false));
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
            qvb qvbVar = (qvb) arrayList.get(i2);
            if (qvbVar.a == view) {
                Runnable runnable = qvbVar.d;
                if (runnable != null) {
                    b(runnable);
                    qvbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            pvb pvbVar = this.a;
            ArrayList arrayList2 = pvbVar.X;
            if (pvbVar.b.get()) {
                Handler handler = pvbVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        ovb ovbVar = (ovb) arrayList2.get(i);
                        if (ovbVar.a.contains(view)) {
                            Runnable runnable2 = ovbVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                ovbVar.f = null;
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
