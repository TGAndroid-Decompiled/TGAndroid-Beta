package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class sv implements Runnable {
    public static final sv b = new sv((byte) 14);
    public final byte a;

    public sv(gh9 gh9Var, int i) {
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
                ArrayList arrayList = fp3.j;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = fp3.j;
                    fp3.j = null;
                    if (fp3.k == null) {
                        int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                        ?? obj = new Object();
                        obj.a = new ArrayList(10);
                        obj.b = new SparseIntArray();
                        obj.c = new ArrayList(10);
                        obj.i = new p1(obj, (byte) 24);
                        obj.d = max;
                        obj.f = Utilities.b.nextInt();
                        fp3.k = obj;
                    }
                    Utilities.e.c(new re(arrayList2, (byte) 4));
                    return;
                }
                fp3.j = null;
                return;
            case 7:
                try {
                    int i = e4c.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (px3.j == null) {
                        z = false;
                    }
                    if (z) {
                        px3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = e4c.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                String[] strArr = MediaController.W1;
                return;
            case 10:
                Utilities.b.nextInt();
                l25[] l25VarArr = i9b.a;
                ep7.f(pdc.t0).k(2, 0);
                gl.e3(i9b.o, 1000L);
                LaunchActivity.Q().getFragmentView();
                return;
            case 11:
                pqb.j = false;
                pqb.l(false);
                return;
            case 12:
                pqb.k = false;
                pqb.l(true);
                return;
            case 13:
                wnc wncVar = wnc.U;
                if (wncVar != null) {
                    vnc vncVar = wncVar.b;
                    int i3 = vnc.h;
                    gl.r(vncVar.f.O);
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

    public sv(y53 y53Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public sv(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public sv(Object obj, byte b2) {
        this.a = b2;
    }

    public sv(byte b2) {
        this.a = b2;
    }

    public sv(y53 y53Var, int i, Bundle bundle) {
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
