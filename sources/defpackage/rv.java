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
public final class rv implements Runnable {
    public static final rv b = new rv((byte) 14);
    public final byte a;

    public rv(ic9 ic9Var, int i) {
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
                        obj.i = new p1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        cq3.k = obj;
                    }
                    Utilities.e.c(new re(arrayList2, (byte) 4));
                    return;
                }
                cq3.j = null;
                return;
            case 7:
                try {
                    int i = q6c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (qy3.j == null) {
                        z = false;
                    }
                    if (z) {
                        qy3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = q6c.a;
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
                e45[] e45VarArr = tbb.a;
                nr7.f(bgc.t0).k(2, 0);
                gl.e3(tbb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                ctb.j = false;
                ctb.l(false);
                return;
            case 12:
                ctb.k = false;
                ctb.l(true);
                return;
            case 13:
                jqc jqcVar = jqc.U;
                if (jqcVar != null) {
                    iqc iqcVar = jqcVar.b;
                    int i3 = iqc.h;
                    gl.r(iqcVar.f.O);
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

    public rv(v63 v63Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public rv(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public rv(Object obj, byte b2) {
        this.a = b2;
    }

    public rv(byte b2) {
        this.a = b2;
    }

    public rv(v63 v63Var, int i, Bundle bundle) {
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
