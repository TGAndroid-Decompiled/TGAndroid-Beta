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
public final class kta implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public kta(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        neb nebVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                d41.b0((h2b) obj).I(2131624221, nd6.M0(2131750148, null), nd6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                d41.b0((q4b) obj).I(2131624221, nd6.M0(2131750148, null), nd6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = q4b.e0(ye7.t1(((z8b) obj).a).N0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    seb sebVar = seb.H2;
                    if (sebVar != null && sebVar.d) {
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
                nh7 nh7Var = ((l9b) obj).b;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    nh7Var.p(th, true);
                    return;
                }
            case 5:
                rcb rcbVar = (rcb) obj;
                Context context = rcbVar.getContext();
                wcb wcbVar = rcbVar.a0;
                e eVar = wcbVar.i1;
                int i2 = wcb.X1;
                jk.P(context, eVar, wcbVar.J0, new h12(rcbVar, j, (byte) 11));
                return;
            case 6:
                seb sebVar2 = (seb) obj;
                neb nebVar2 = sebVar2.G;
                if (nebVar2 != null) {
                    nebVar2.f(true);
                    sebVar2.G = null;
                }
                jeb jebVar = sebVar2.y;
                if (jebVar != null) {
                    nebVar = jebVar.b(j);
                } else {
                    nebVar = null;
                }
                sebVar2.G = nebVar;
                if (nebVar != null) {
                    sebVar2.K = nebVar.a;
                    sebVar2.r.c();
                    feb febVar = sebVar2.i0;
                    boolean z = sebVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    febVar.setBackgroundColor(i);
                    sebVar2.I.set(sebVar2.G.c);
                    neb nebVar3 = sebVar2.G;
                    sebVar2.H = nebVar3.b;
                    nebVar3.e();
                    if (rha.o() > 1) {
                        ga6.e(360928);
                    }
                }
                sebVar2.y = null;
                Activity activity = sebVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new bdb(sebVar2, (byte) 6));
                    return;
                } else {
                    sebVar2.p(true);
                    return;
                }
            case 7:
                gvb gvbVar = ((mvb) obj).a;
                if (gvbVar != null) {
                    gvbVar.C(j, false);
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
