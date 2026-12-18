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
public final class rw implements Runnable {
    public static final rw b = new rw((byte) 14);
    public final byte a;

    public rw(pf9 pf9Var, int i) {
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
                ArrayList arrayList = ku3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = ku3.j;
                    ku3.j = null;
                    if (ku3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new o1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        ku3.k = obj;
                    }
                    Utilities.e.b(new of(arrayList2, (byte) 4));
                    return;
                }
                ku3.j = null;
                return;
            case 7:
                try {
                    int i = gkc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (c34.j == null) {
                        z = false;
                    }
                    if (z) {
                        c34.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = gkc.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                return;
            case 10:
                Utilities.b.nextInt();
                ac5[] ac5VarArr = mob.a;
                v18.f(ztc.w0).k(2, 0);
                cm.g3(mob.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                j6c.j = false;
                j6c.l(false);
                return;
            case 12:
                j6c.k = false;
                j6c.l(true);
                return;
            case 13:
                a6d a6dVar = a6d.X;
                if (a6dVar != null) {
                    z5d z5dVar = a6dVar.b;
                    int i3 = z5d.h;
                    cm.r(z5dVar.f.R);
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

    public rw(n93 n93Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public rw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public rw(Object obj, byte b2) {
        this.a = b2;
    }

    public rw(byte b2) {
        this.a = b2;
    }

    public rw(n93 n93Var, int i, Bundle bundle) {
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
