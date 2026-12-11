package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;
public final class tya implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public tya(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        wjb wjbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                m41.b0((t7b) obj).I(2131624224, jh6.M0(2131750174, null), jh6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((cab) obj).I(2131624224, jh6.M0(2131750174, null), jh6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = cab.f0(li7.s1(((meb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    bkb bkbVar = bkb.H2;
                    if (bkbVar != null && bkbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        Q.showAsSheet(f0, obj2);
                        return;
                    }
                    Q.presentFragment(f0);
                    return;
                }
                return;
            case 4:
                zk7 zk7Var = ((xeb) obj).b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            case 5:
                zhb zhbVar = (zhb) obj;
                Context context = zhbVar.getContext();
                eib eibVar = zhbVar.a0;
                e eVar = eibVar.f1;
                int i2 = eib.T1;
                ck.P(context, eVar, eibVar.H0, new m12(zhbVar, j, (byte) 12));
                return;
            case 6:
                bkb bkbVar2 = (bkb) obj;
                wjb wjbVar2 = bkbVar2.G;
                if (wjbVar2 != null) {
                    wjbVar2.f(true);
                    bkbVar2.G = null;
                }
                sjb sjbVar = bkbVar2.y;
                if (sjbVar != null) {
                    wjbVar = sjbVar.a(j);
                } else {
                    wjbVar = null;
                }
                bkbVar2.G = wjbVar;
                if (wjbVar != null) {
                    bkbVar2.K = wjbVar.a;
                    bkbVar2.r.c();
                    ojb ojbVar = bkbVar2.i0;
                    boolean z = bkbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    ojbVar.setBackgroundColor(i);
                    bkbVar2.I.set(bkbVar2.G.c);
                    wjb wjbVar3 = bkbVar2.G;
                    bkbVar2.H = wjbVar3.b;
                    wjbVar3.e();
                    if (uma.o() > 1) {
                        ae6.e(360928);
                    }
                }
                bkbVar2.y = null;
                Activity activity = bkbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new jib(bkbVar2, (byte) 6));
                    return;
                } else {
                    bkbVar2.p(true);
                    return;
                }
            case 7:
                n0c n0cVar = ((t0c) obj).a;
                if (n0cVar != null) {
                    n0cVar.B(j, false);
                    return;
                }
                return;
            case 8:
                ((VideoPlayerHolderBase) obj).lambda$seekTo$11(j);
                return;
            default:
                z zVar = (z) obj;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }
}
