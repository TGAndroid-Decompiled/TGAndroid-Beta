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
public final class j0b implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public j0b(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        ulb ulbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                m41.b0((m9b) obj).I(2131624224, ki6.M0(2131750170, null), ki6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((vbb) obj).I(2131624224, ki6.M0(2131750170, null), ki6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = vbb.f0(oj7.s1(((egb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    zlb zlbVar = zlb.H2;
                    if (zlbVar != null && zlbVar.d) {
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
                cm7 cm7Var = ((pgb) obj).b;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    cm7Var.p(th, true);
                    return;
                }
            case 5:
                xjb xjbVar = (xjb) obj;
                Context context = xjbVar.getContext();
                dkb dkbVar = xjbVar.a0;
                e eVar = dkbVar.f1;
                int i2 = dkb.T1;
                dk.P(context, eVar, dkbVar.H0, new m12(xjbVar, j, (byte) 12));
                return;
            case 6:
                zlb zlbVar2 = (zlb) obj;
                ulb ulbVar2 = zlbVar2.G;
                if (ulbVar2 != null) {
                    ulbVar2.f(true);
                    zlbVar2.G = null;
                }
                qlb qlbVar = zlbVar2.y;
                if (qlbVar != null) {
                    ulbVar = qlbVar.a(j);
                } else {
                    ulbVar = null;
                }
                zlbVar2.G = ulbVar;
                if (ulbVar != null) {
                    zlbVar2.K = ulbVar.a;
                    zlbVar2.r.c();
                    mlb mlbVar = zlbVar2.i0;
                    boolean z = zlbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    mlbVar.setBackgroundColor(i);
                    zlbVar2.I.set(zlbVar2.G.c);
                    ulb ulbVar3 = zlbVar2.G;
                    zlbVar2.H = ulbVar3.b;
                    ulbVar3.e();
                    if (joa.o() > 1) {
                        bf6.e(360928);
                    }
                }
                zlbVar2.y = null;
                Activity activity = zlbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new ikb(zlbVar2, (byte) 6));
                    return;
                } else {
                    zlbVar2.p(true);
                    return;
                }
            case 7:
                q2c q2cVar = ((w2c) obj).a;
                if (q2cVar != null) {
                    q2cVar.p(j, false);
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
