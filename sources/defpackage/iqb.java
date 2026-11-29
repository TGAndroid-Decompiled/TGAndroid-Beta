package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class iqb extends TextureView {
    public static Boolean f;
    public gqb a;
    public final oo b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public iqb(Context context, Runnable runnable) {
        super(context);
        this.b = new oo(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new rt5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            hm.c3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(ye7.f1().getBoolean("nothanos", false));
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
            hqb hqbVar = (hqb) arrayList.get(i2);
            if (hqbVar.a == view) {
                Runnable runnable = hqbVar.d;
                if (runnable != null) {
                    b(runnable);
                    hqbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            gqb gqbVar = this.a;
            ArrayList arrayList2 = gqbVar.X;
            if (gqbVar.b.get()) {
                Handler handler = gqbVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        fqb fqbVar = (fqb) arrayList2.get(i);
                        if (fqbVar.a.contains(view)) {
                            Runnable runnable2 = fqbVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                fqbVar.f = null;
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
