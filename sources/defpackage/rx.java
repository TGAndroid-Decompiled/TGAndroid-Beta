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
public final class rx implements Runnable {
    public static final rx b = new rx((byte) 14);
    public final byte a;

    public rx(ap8 ap8Var, int i) {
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
                ArrayList arrayList = pv3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = pv3.j;
                    pv3.j = null;
                    if (pv3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new o1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        pv3.k = obj;
                    }
                    Utilities.e.b(new og(arrayList2, (byte) 4));
                    return;
                }
                pv3.j = null;
                return;
            case 7:
                try {
                    int i = alc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (i44.j == null) {
                        z = false;
                    }
                    if (z) {
                        i44.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = alc.a;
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
                gd5[] gd5VarArr = lpb.a;
                v28.f(yuc.w0).k(2, 0);
                cn.h3(lpb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                d7c.j = false;
                d7c.l(false);
                return;
            case 12:
                d7c.k = false;
                d7c.l(true);
                return;
            case 13:
                z6d z6dVar = z6d.X;
                if (z6dVar != null) {
                    y6d y6dVar = z6dVar.b;
                    int i3 = y6d.h;
                    cn.r(y6dVar.f.R);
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

    public rx(pa3 pa3Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public rx(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public rx(Object obj, byte b2) {
        this.a = b2;
    }

    public rx(byte b2) {
        this.a = b2;
    }

    public rx(pa3 pa3Var, int i, Bundle bundle) {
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
