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
public final class px implements Runnable {
    public static final px b = new px((byte) 14);
    public final byte a;

    public px(c89 c89Var, int i) {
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
                ArrayList arrayList = lv3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = lv3.j;
                    lv3.j = null;
                    if (lv3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new o1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        lv3.k = obj;
                    }
                    Utilities.e.b(new ng(arrayList2, (byte) 4));
                    return;
                }
                lv3.j = null;
                return;
            case 7:
                try {
                    int i = o5e.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (f44.j == null) {
                        z = false;
                    }
                    if (z) {
                        f44.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = o5e.a;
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
                dd5[] dd5VarArr = dqb.a;
                e38.f(mfe.w0).k(2, 0);
                an.i3(dqb.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                ord.j = false;
                ord.l(false);
                return;
            case 12:
                ord.k = false;
                ord.l(true);
                return;
            case 13:
                sre sreVar = sre.X;
                if (sreVar != null) {
                    rre rreVar = sreVar.b;
                    int i3 = rre.h;
                    an.r(rreVar.f.R);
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

    public px(ia3 ia3Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public px(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public px(Object obj, byte b2) {
        this.a = b2;
    }

    public px(byte b2) {
        this.a = b2;
    }

    public px(ia3 ia3Var, int i, Bundle bundle) {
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
