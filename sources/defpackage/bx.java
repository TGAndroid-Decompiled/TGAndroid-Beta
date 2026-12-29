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
public final class bx implements Runnable {
    public static final bx b = new bx((byte) 14);
    public final byte a;

    public bx(q8b q8bVar, int i) {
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
                ArrayList arrayList = ls3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = ls3.j;
                    ls3.j = null;
                    if (ls3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new o1(obj, (byte) 28);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        ls3.k = obj;
                    }
                    Utilities.e.b(new kg(arrayList2, (byte) 4));
                    return;
                }
                ls3.j = null;
                return;
            case 7:
                try {
                    int i = tze.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (d14.j == null) {
                        z = false;
                    }
                    if (z) {
                        d14.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = tze.a;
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
                b95[] b95VarArr = mgb.a;
                ex7.f(t9f.w0).k(2, 0);
                nm.i3(mgb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                yle.j = false;
                yle.l(false);
                return;
            case 12:
                yle.k = false;
                yle.l(true);
                return;
            case 13:
                amf amfVar = amf.X;
                if (amfVar != null) {
                    zlf zlfVar = amfVar.b;
                    int i3 = zlf.h;
                    nm.r(zlfVar.f.R);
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

    public bx(n73 n73Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public bx(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public bx(Object obj, byte b2) {
        this.a = b2;
    }

    public bx(byte b2) {
        this.a = b2;
    }

    public bx(n73 n73Var, int i, Bundle bundle) {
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
