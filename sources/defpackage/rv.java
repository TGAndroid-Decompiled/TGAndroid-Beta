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

    public rv(fc9 fc9Var, int i) {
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
                ArrayList arrayList = bq3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = bq3.j;
                    bq3.j = null;
                    if (bq3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new p1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        bq3.k = obj;
                    }
                    Utilities.e.c(new re(arrayList2, (byte) 4));
                    return;
                }
                bq3.j = null;
                return;
            case 7:
                try {
                    int i = n6c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (py3.j == null) {
                        z = false;
                    }
                    if (z) {
                        py3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = n6c.a;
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
                d45[] d45VarArr = rbb.a;
                kr7.f(yfc.t0).k(2, 0);
                gl.e3(rbb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                zsb.j = false;
                zsb.l(false);
                return;
            case 12:
                zsb.k = false;
                zsb.l(true);
                return;
            case 13:
                gqc gqcVar = gqc.U;
                if (gqcVar != null) {
                    fqc fqcVar = gqcVar.b;
                    int i3 = fqc.h;
                    gl.r(fqcVar.f.O);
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
