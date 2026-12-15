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
public final class pw implements Runnable {
    public static final pw b = new pw((byte) 14);
    public final byte a;

    public pw(a09 a09Var, int i) {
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
                ArrayList arrayList = vr3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = vr3.j;
                    vr3.j = null;
                    if (vr3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new p1(obj, (byte) 26);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        vr3.k = obj;
                    }
                    Utilities.e.b(new nf(arrayList2, (byte) 4));
                    return;
                }
                vr3.j = null;
                return;
            case 7:
                try {
                    int i = vbc.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (i04.j == null) {
                        z = false;
                    }
                    if (z) {
                        i04.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = vbc.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                return;
            case 10:
                Utilities.b.nextInt();
                k75[] k75VarArr = sgb.a;
                sv7.f(glc.t0).k(2, 0);
                bm.g3(sgb.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                eyb.j = false;
                eyb.l(false);
                return;
            case 12:
                eyb.k = false;
                eyb.l(true);
                return;
            case 13:
                pvc pvcVar = pvc.U;
                if (pvcVar != null) {
                    ovc ovcVar = pvcVar.b;
                    int i3 = ovc.h;
                    bm.r(ovcVar.f.O);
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

    public pw(k83 k83Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public pw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public pw(Object obj, byte b2) {
        this.a = b2;
    }

    public pw(byte b2) {
        this.a = b2;
    }

    public pw(k83 k83Var, int i, Bundle bundle) {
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
