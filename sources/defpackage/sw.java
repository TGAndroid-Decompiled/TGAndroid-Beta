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
public final class sw implements Runnable {
    public static final sw b = new sw((byte) 14);
    public final byte a;

    public sw(dr8 dr8Var, int i) {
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
                ArrayList arrayList = cq3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = cq3.j;
                    cq3.j = null;
                    if (cq3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new p1(obj, (byte) 24);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        cq3.k = obj;
                    }
                    Utilities.e.c(new tf(arrayList2, (byte) 4));
                    return;
                }
                cq3.j = null;
                return;
            case 7:
                try {
                    int i = o4c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (my3.j == null) {
                        z = false;
                    }
                    if (z) {
                        my3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = o4c.a;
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
                g35[] g35VarArr = q9b.a;
                op7.f(aec.t0).k(2, 0);
                hm.d3(q9b.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                brb.j = false;
                brb.l(false);
                return;
            case 12:
                brb.k = false;
                brb.l(true);
                return;
            case 13:
                hoc hocVar = hoc.U;
                if (hocVar != null) {
                    goc gocVar = hocVar.b;
                    int i3 = goc.h;
                    hm.r(gocVar.f.O);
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

    public sw(w63 w63Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public sw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public sw(Object obj, byte b2) {
        this.a = b2;
    }

    public sw(byte b2) {
        this.a = b2;
    }

    public sw(w63 w63Var, int i, Bundle bundle) {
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
