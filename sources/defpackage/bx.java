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

    public bx(x6b x6bVar, int i) {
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
                ArrayList arrayList = ks3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = ks3.j;
                    ks3.j = null;
                    if (ks3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new o1(obj, (byte) 28);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        ks3.k = obj;
                    }
                    Utilities.e.b(new kg(arrayList2, (byte) 4));
                    return;
                }
                ks3.j = null;
                return;
            case 7:
                try {
                    int i = pwe.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (c14.j == null) {
                        z = false;
                    }
                    if (z) {
                        c14.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = pwe.a;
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
                a95[] a95VarArr = teb.a;
                yv7.f(b6f.w0).k(2, 0);
                nm.i3(teb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                aje.j = false;
                aje.l(false);
                return;
            case 12:
                aje.k = false;
                aje.l(true);
                return;
            case 13:
                eif eifVar = eif.X;
                if (eifVar != null) {
                    dif difVar = eifVar.b;
                    int i3 = dif.h;
                    nm.r(difVar.f.R);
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

    public bx(m73 m73Var, String str, Bundle bundle, byte b2) {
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

    public bx(m73 m73Var, int i, Bundle bundle) {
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
