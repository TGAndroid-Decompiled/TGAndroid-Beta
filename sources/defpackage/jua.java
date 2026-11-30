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
public final class jua implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public jua(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        lfb lfbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                e31.b0((h3b) obj).I(2131624223, xd6.M0(2131750172, null), xd6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                e31.b0((q5b) obj).I(2131624223, xd6.M0(2131750172, null), xd6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e d0 = q5b.d0(ef7.s1(((z9b) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    qfb qfbVar = qfb.H2;
                    if (qfbVar != null && qfbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        Q.showAsSheet(d0, obj2);
                        return;
                    }
                    Q.presentFragment(d0);
                    return;
                }
                return;
            case 4:
                uh7 uh7Var = ((kab) obj).b;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    uh7Var.p(th, true);
                    return;
                }
            case 5:
                pdb pdbVar = (pdb) obj;
                Context context = pdbVar.getContext();
                udb udbVar = pdbVar.a0;
                e eVar = udbVar.i1;
                int i2 = udb.X1;
                jj.P(context, eVar, udbVar.J0, new l02(pdbVar, j, (byte) 11));
                return;
            case 6:
                qfb qfbVar2 = (qfb) obj;
                lfb lfbVar2 = qfbVar2.G;
                if (lfbVar2 != null) {
                    lfbVar2.f(true);
                    qfbVar2.G = null;
                }
                hfb hfbVar = qfbVar2.y;
                if (hfbVar != null) {
                    lfbVar = hfbVar.b(j);
                } else {
                    lfbVar = null;
                }
                qfbVar2.G = lfbVar;
                if (lfbVar != null) {
                    qfbVar2.K = lfbVar.a;
                    qfbVar2.r.c();
                    dfb dfbVar = qfbVar2.i0;
                    boolean z = qfbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    dfbVar.setBackgroundColor(i);
                    qfbVar2.I.set(qfbVar2.G.c);
                    lfb lfbVar3 = qfbVar2.G;
                    qfbVar2.H = lfbVar3.b;
                    lfbVar3.e();
                    if (qia.o() > 1) {
                        oa6.e(360928);
                    }
                }
                qfbVar2.y = null;
                Activity activity = qfbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new zdb(qfbVar2, (byte) 6));
                    return;
                } else {
                    qfbVar2.p(true);
                    return;
                }
            case 7:
                bwb bwbVar = ((hwb) obj).a;
                if (bwbVar != null) {
                    bwbVar.C(j, false);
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
