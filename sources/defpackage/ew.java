package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseIntArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class ew implements Runnable {
    public static final ew b = new ew((byte) 14);
    public final byte a;

    public ew(yt8 yt8Var, int i) {
        this.a = (byte) 1;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                ArrayList arrayList = wq3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = wq3.j;
                    wq3.j = null;
                    if (wq3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new p1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        wq3.k = obj;
                    }
                    Utilities.e.c(new ze(arrayList2, (byte) 4));
                    return;
                }
                wq3.j = null;
                return;
            case 7:
                try {
                    int i = l7c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (jz3.j == null) {
                        z = false;
                    }
                    if (z) {
                        jz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = l7c.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                return;
            case 10:
                Utilities.b.nextInt();
                y45[] y45VarArr = ncb.a;
                es7.f(ygc.t0).k(2, 0);
                ol.e3(ncb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                xtb.j = false;
                xtb.l(false);
                return;
            case 12:
                xtb.k = false;
                xtb.l(true);
                return;
            case 13:
                hrc hrcVar = hrc.U;
                if (hrcVar != null) {
                    grc grcVar = hrcVar.b;
                    int i3 = grc.h;
                    ol.r(grcVar.f.O);
                    return;
                }
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return;
        }
    }

    public ew(o73 o73Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public ew(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public ew(Object obj, byte b2) {
        this.a = b2;
    }

    public ew(byte b2) {
        this.a = b2;
    }

    public ew(o73 o73Var, int i, Bundle bundle) {
        this.a = (byte) 2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }
}
