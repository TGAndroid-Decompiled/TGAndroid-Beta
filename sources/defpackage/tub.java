package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class tub extends TextureView {
    public static Boolean f;
    public rub a;
    public final ao b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public tub(Context context, Runnable runnable) {
        super(context);
        this.b = new ao(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new aw5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pl.e3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(kh7.e1().getBoolean("nothanos", false));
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
            sub subVar = (sub) arrayList.get(i2);
            if (subVar.a == view) {
                Runnable runnable = subVar.d;
                if (runnable != null) {
                    b(runnable);
                    subVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            rub rubVar = this.a;
            ArrayList arrayList2 = rubVar.X;
            if (rubVar.b.get()) {
                Handler handler = rubVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        qub qubVar = (qub) arrayList2.get(i);
                        if (qubVar.a.contains(view)) {
                            Runnable runnable2 = qubVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                qubVar.f = null;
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
