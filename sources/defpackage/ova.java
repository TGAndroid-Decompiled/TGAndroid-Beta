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
public final class ova implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public ova(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        qgb qgbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                p31.b0((m4b) obj).I(2131624223, ue6.M0(2131750172, null), ue6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                p31.b0((w6b) obj).I(2131624223, ue6.M0(2131750172, null), ue6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = w6b.e0(fg7.s1(((ebb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    vgb vgbVar = vgb.H2;
                    if (vgbVar != null && vgbVar.d) {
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
                vi7 vi7Var = ((qbb) obj).b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            case 5:
                ueb uebVar = (ueb) obj;
                Context context = uebVar.getContext();
                zeb zebVar = uebVar.a0;
                e eVar = zebVar.f1;
                int i2 = zeb.T1;
                ij.P(context, eVar, zebVar.H0, new u02(uebVar, j, (byte) 11));
                return;
            case 6:
                vgb vgbVar2 = (vgb) obj;
                qgb qgbVar2 = vgbVar2.G;
                if (qgbVar2 != null) {
                    qgbVar2.f(true);
                    vgbVar2.G = null;
                }
                mgb mgbVar = vgbVar2.y;
                if (mgbVar != null) {
                    qgbVar = mgbVar.b(j);
                } else {
                    qgbVar = null;
                }
                vgbVar2.G = qgbVar;
                if (qgbVar != null) {
                    vgbVar2.K = qgbVar.a;
                    vgbVar2.r.c();
                    igb igbVar = vgbVar2.i0;
                    boolean z = vgbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    igbVar.setBackgroundColor(i);
                    vgbVar2.I.set(vgbVar2.G.c);
                    qgb qgbVar3 = vgbVar2.G;
                    vgbVar2.H = qgbVar3.b;
                    qgbVar3.e();
                    if (wja.o() > 1) {
                        mb6.e(360928);
                    }
                }
                vgbVar2.y = null;
                Activity activity = vgbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new efb(vgbVar2, (byte) 6));
                    return;
                } else {
                    vgbVar2.p(true);
                    return;
                }
            case 7:
                jxb jxbVar = ((pxb) obj).a;
                if (jxbVar != null) {
                    jxbVar.C(j, false);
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
