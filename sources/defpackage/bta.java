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
public final class bta implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public bta(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        eeb eebVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                e31.b0((b2b) obj).I(2131624223, sc6.M0(2131750172, null), sc6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                e31.b0((k4b) obj).I(2131624223, sc6.M0(2131750172, null), sc6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e c0 = k4b.c0(ce7.s1(((s8b) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    jeb jebVar = jeb.G2;
                    if (jebVar != null && jebVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        Q.showAsSheet(c0, obj2);
                        return;
                    }
                    Q.presentFragment(c0);
                    return;
                }
                return;
            case 4:
                rg7 rg7Var = ((d9b) obj).b;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    rg7Var.p(th, true);
                    return;
                }
            case 5:
                jcb jcbVar = (jcb) obj;
                Context context = jcbVar.getContext();
                ocb ocbVar = jcbVar.a0;
                e eVar = ocbVar.i1;
                int i2 = ocb.X1;
                ij.P(context, eVar, ocbVar.J0, new l02(jcbVar, j, (byte) 11));
                return;
            case 6:
                jeb jebVar2 = (jeb) obj;
                eeb eebVar2 = jebVar2.G;
                if (eebVar2 != null) {
                    eebVar2.f(true);
                    jebVar2.G = null;
                }
                aeb aebVar = jebVar2.y;
                if (aebVar != null) {
                    eebVar = aebVar.b(j);
                } else {
                    eebVar = null;
                }
                jebVar2.G = eebVar;
                if (eebVar != null) {
                    jebVar2.K = eebVar.a;
                    jebVar2.r.c();
                    wdb wdbVar = jebVar2.i0;
                    boolean z = jebVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    wdbVar.setBackgroundColor(i);
                    jebVar2.I.set(jebVar2.G.c);
                    eeb eebVar3 = jebVar2.G;
                    jebVar2.H = eebVar3.b;
                    eebVar3.e();
                    if (kha.o() > 1) {
                        l96.e(360928);
                    }
                }
                jebVar2.y = null;
                Activity activity = jebVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new tcb(jebVar2, (byte) 4));
                    return;
                } else {
                    jebVar2.p(true);
                    return;
                }
            case 7:
                uub uubVar = ((avb) obj).a;
                if (uubVar != null) {
                    uubVar.C(j, false);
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
