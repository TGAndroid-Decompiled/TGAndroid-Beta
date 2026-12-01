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
public final class kva implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public kva(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        mgb mgbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                p31.b0((i4b) obj).I(2131624223, ue6.M0(2131750172, null), ue6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                p31.b0((s6b) obj).I(2131624223, ue6.M0(2131750172, null), ue6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e d0 = s6b.d0(fg7.s1(((abb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    rgb rgbVar = rgb.H2;
                    if (rgbVar != null && rgbVar.d) {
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
                ui7 ui7Var = ((mbb) obj).b;
                SQLiteDatabase sQLiteDatabase = ui7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ui7Var.p(th, true);
                    return;
                }
            case 5:
                qeb qebVar = (qeb) obj;
                Context context = qebVar.getContext();
                veb vebVar = qebVar.a0;
                e eVar = vebVar.f1;
                int i2 = veb.T1;
                ij.P(context, eVar, vebVar.H0, new u02(qebVar, j, (byte) 11));
                return;
            case 6:
                rgb rgbVar2 = (rgb) obj;
                mgb mgbVar2 = rgbVar2.G;
                if (mgbVar2 != null) {
                    mgbVar2.f(true);
                    rgbVar2.G = null;
                }
                igb igbVar = rgbVar2.y;
                if (igbVar != null) {
                    mgbVar = igbVar.b(j);
                } else {
                    mgbVar = null;
                }
                rgbVar2.G = mgbVar;
                if (mgbVar != null) {
                    rgbVar2.K = mgbVar.a;
                    rgbVar2.r.c();
                    egb egbVar = rgbVar2.i0;
                    boolean z = rgbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    egbVar.setBackgroundColor(i);
                    rgbVar2.I.set(rgbVar2.G.c);
                    mgb mgbVar3 = rgbVar2.G;
                    rgbVar2.H = mgbVar3.b;
                    mgbVar3.e();
                    if (sja.o() > 1) {
                        mb6.e(360928);
                    }
                }
                rgbVar2.y = null;
                Activity activity = rgbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new afb(rgbVar2, (byte) 6));
                    return;
                } else {
                    rgbVar2.p(true);
                    return;
                }
            case 7:
                exb exbVar = ((kxb) obj).a;
                if (exbVar != null) {
                    exbVar.C(j, false);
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
