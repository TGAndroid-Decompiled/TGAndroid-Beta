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
public final class uxa implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public uxa(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        wib wibVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                c41.b0((t6b) obj).I(2131624223, ag6.M0(2131750172, null), ag6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                c41.b0((c9b) obj).I(2131624223, ag6.M0(2131750172, null), ag6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = c9b.e0(kh7.s1(((mdb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    bjb bjbVar = bjb.H2;
                    if (bjbVar != null && bjbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        Q.showAsSheet(e0, obj2);
                        return;
                    }
                    Q.presentFragment(e0);
                    return;
                }
                return;
            case 4:
                ak7 ak7Var = ((ydb) obj).b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ak7Var.p(th, true);
                    return;
                }
            case 5:
                ahb ahbVar = (ahb) obj;
                Context context = ahbVar.getContext();
                fhb fhbVar = ahbVar.a0;
                e eVar = fhbVar.f1;
                int i2 = fhb.T1;
                rj.P(context, eVar, fhbVar.H0, new h12(ahbVar, j, (byte) 12));
                return;
            case 6:
                bjb bjbVar2 = (bjb) obj;
                wib wibVar2 = bjbVar2.G;
                if (wibVar2 != null) {
                    wibVar2.f(true);
                    bjbVar2.G = null;
                }
                sib sibVar = bjbVar2.y;
                if (sibVar != null) {
                    wibVar = sibVar.a(j);
                } else {
                    wibVar = null;
                }
                bjbVar2.G = wibVar;
                if (wibVar != null) {
                    bjbVar2.K = wibVar.a;
                    bjbVar2.r.c();
                    oib oibVar = bjbVar2.i0;
                    boolean z = bjbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    oibVar.setBackgroundColor(i);
                    bjbVar2.I.set(bjbVar2.G.c);
                    wib wibVar3 = bjbVar2.G;
                    bjbVar2.H = wibVar3.b;
                    wibVar3.e();
                    if (tla.o() > 1) {
                        rc6.e(360928);
                    }
                }
                bjbVar2.y = null;
                Activity activity = bjbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new khb(bjbVar2, (byte) 6));
                    return;
                } else {
                    bjbVar2.p(true);
                    return;
                }
            case 7:
                rzb rzbVar = ((xzb) obj).a;
                if (rzbVar != null) {
                    rzbVar.C(j, false);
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
