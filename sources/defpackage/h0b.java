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
public final class h0b implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public h0b(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        slb slbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                m41.b0((k9b) obj).I(2131624224, ii6.M0(2131750170, null), ii6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((tbb) obj).I(2131624224, ii6.M0(2131750170, null), ii6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e f0 = tbb.f0(mj7.s1(((cgb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    xlb xlbVar = xlb.H2;
                    if (xlbVar != null && xlbVar.d) {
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
                am7 am7Var = ((ngb) obj).b;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    am7Var.p(th, true);
                    return;
                }
            case 5:
                vjb vjbVar = (vjb) obj;
                Context context = vjbVar.getContext();
                bkb bkbVar = vjbVar.a0;
                e eVar = bkbVar.f1;
                int i2 = bkb.T1;
                dk.P(context, eVar, bkbVar.H0, new m12(vjbVar, j, (byte) 12));
                return;
            case 6:
                xlb xlbVar2 = (xlb) obj;
                slb slbVar2 = xlbVar2.G;
                if (slbVar2 != null) {
                    slbVar2.f(true);
                    xlbVar2.G = null;
                }
                olb olbVar = xlbVar2.y;
                if (olbVar != null) {
                    slbVar = olbVar.a(j);
                } else {
                    slbVar = null;
                }
                xlbVar2.G = slbVar;
                if (slbVar != null) {
                    xlbVar2.K = slbVar.a;
                    xlbVar2.r.c();
                    klb klbVar = xlbVar2.i0;
                    boolean z = xlbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    klbVar.setBackgroundColor(i);
                    xlbVar2.I.set(xlbVar2.G.c);
                    slb slbVar3 = xlbVar2.G;
                    xlbVar2.H = slbVar3.b;
                    slbVar3.e();
                    if (hoa.o() > 1) {
                        ze6.e(360928);
                    }
                }
                xlbVar2.y = null;
                Activity activity = xlbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new gkb(xlbVar2, (byte) 6));
                    return;
                } else {
                    xlbVar2.p(true);
                    return;
                }
            case 7:
                o2c o2cVar = ((u2c) obj).a;
                if (o2cVar != null) {
                    o2cVar.p(j, false);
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
