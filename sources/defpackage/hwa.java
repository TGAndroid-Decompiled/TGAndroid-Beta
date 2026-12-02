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
public final class hwa implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public hwa(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        jhb jhbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                b41.b0((f5b) obj).I(2131624223, pf6.M0(2131750172, null), pf6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                b41.b0((p7b) obj).I(2131624223, pf6.M0(2131750172, null), pf6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = p7b.e0(zg7.s1(((xbb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ohb ohbVar = ohb.H2;
                    if (ohbVar != null && ohbVar.d) {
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
                pj7 pj7Var = ((icb) obj).b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    pj7Var.p(th, true);
                    return;
                }
            case 5:
                nfb nfbVar = (nfb) obj;
                Context context = nfbVar.getContext();
                sfb sfbVar = nfbVar.a0;
                e eVar = sfbVar.f1;
                int i2 = sfb.T1;
                qj.P(context, eVar, sfbVar.H0, new h12(nfbVar, j, (byte) 11));
                return;
            case 6:
                ohb ohbVar2 = (ohb) obj;
                jhb jhbVar2 = ohbVar2.G;
                if (jhbVar2 != null) {
                    jhbVar2.f(true);
                    ohbVar2.G = null;
                }
                fhb fhbVar = ohbVar2.y;
                if (fhbVar != null) {
                    jhbVar = fhbVar.b(j);
                } else {
                    jhbVar = null;
                }
                ohbVar2.G = jhbVar;
                if (jhbVar != null) {
                    ohbVar2.K = jhbVar.a;
                    ohbVar2.r.c();
                    bhb bhbVar = ohbVar2.i0;
                    boolean z = ohbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    bhbVar.setBackgroundColor(i);
                    ohbVar2.I.set(ohbVar2.G.c);
                    jhb jhbVar3 = ohbVar2.G;
                    ohbVar2.H = jhbVar3.b;
                    jhbVar3.e();
                    if (mka.o() > 1) {
                        gc6.e(360928);
                    }
                }
                ohbVar2.y = null;
                Activity activity = ohbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new xfb(ohbVar2, (byte) 6));
                    return;
                } else {
                    ohbVar2.p(true);
                    return;
                }
            case 7:
                byb bybVar = ((iyb) obj).a;
                if (bybVar != null) {
                    bybVar.C(j, false);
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
