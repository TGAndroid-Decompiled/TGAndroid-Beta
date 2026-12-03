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
public final class gwa implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public gwa(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        ihb ihbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                b41.b0((e5b) obj).I(2131624223, of6.M0(2131750172, null), of6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                b41.b0((o7b) obj).I(2131624223, of6.M0(2131750172, null), of6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = o7b.e0(yg7.s1(((wbb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    nhb nhbVar = nhb.H2;
                    if (nhbVar != null && nhbVar.d) {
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
                oj7 oj7Var = ((hcb) obj).b;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    oj7Var.p(th, true);
                    return;
                }
            case 5:
                mfb mfbVar = (mfb) obj;
                Context context = mfbVar.getContext();
                rfb rfbVar = mfbVar.a0;
                e eVar = rfbVar.f1;
                int i2 = rfb.T1;
                qj.P(context, eVar, rfbVar.H0, new h12(mfbVar, j, (byte) 11));
                return;
            case 6:
                nhb nhbVar2 = (nhb) obj;
                ihb ihbVar2 = nhbVar2.G;
                if (ihbVar2 != null) {
                    ihbVar2.f(true);
                    nhbVar2.G = null;
                }
                ehb ehbVar = nhbVar2.y;
                if (ehbVar != null) {
                    ihbVar = ehbVar.b(j);
                } else {
                    ihbVar = null;
                }
                nhbVar2.G = ihbVar;
                if (ihbVar != null) {
                    nhbVar2.K = ihbVar.a;
                    nhbVar2.r.c();
                    ahb ahbVar = nhbVar2.i0;
                    boolean z = nhbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    ahbVar.setBackgroundColor(i);
                    nhbVar2.I.set(nhbVar2.G.c);
                    ihb ihbVar3 = nhbVar2.G;
                    nhbVar2.H = ihbVar3.b;
                    ihbVar3.e();
                    if (lka.o() > 1) {
                        fc6.e(360928);
                    }
                }
                nhbVar2.y = null;
                Activity activity = nhbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new wfb(nhbVar2, (byte) 6));
                    return;
                } else {
                    nhbVar2.p(true);
                    return;
                }
            case 7:
                ayb aybVar = ((hyb) obj).a;
                if (aybVar != null) {
                    aybVar.C(j, false);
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
