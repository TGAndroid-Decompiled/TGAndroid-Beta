package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;
public final class fr9 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public fr9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        tnb tnbVar;
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                sr9 sr9Var = (sr9) obj;
                dk.I(sr9Var.getParentActivity(), j, new hm8(sr9Var, (byte) 10), sr9Var.getResourceProvider());
                return;
            case 1:
                pda pdaVar = (pda) obj;
                HashSet hashSet = pdaVar.V1;
                hashSet.remove(Long.valueOf(j));
                pdaVar.P1.b(true, hashSet, new kda(pdaVar, (byte) 4), null);
                pdaVar.e1(true, false);
                return;
            case 2:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 3:
                j41.b0((fbb) obj).I(2131624225, wi6.M0(2131750133, null), wi6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 4:
                j41.b0((pdb) obj).I(2131624225, wi6.M0(2131750133, null), wi6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 5:
                e e0 = pdb.e0(pk7.u1(((yhb) obj).a).M0(Long.valueOf(-j)), true);
                e R = LaunchActivity.R();
                if (R != 0) {
                    xnb xnbVar = xnb.H2;
                    if (xnbVar != null && xnbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        R.showAsSheet(e0, obj2);
                        return;
                    }
                    R.presentFragment(e0);
                    return;
                }
                return;
            case 6:
                en7 en7Var = ((jib) obj).b;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    en7Var.p(th, true);
                    return;
                }
            case 7:
                vlb vlbVar = (vlb) obj;
                Context context = vlbVar.getContext();
                bmb bmbVar = vlbVar.a0;
                e eVar = bmbVar.f1;
                int i2 = bmb.T1;
                dk.P(context, eVar, bmbVar.H0, new f12(vlbVar, j, (byte) 13));
                return;
            case 8:
                xnb xnbVar2 = (xnb) obj;
                tnb tnbVar2 = xnbVar2.G;
                if (tnbVar2 != null) {
                    tnbVar2.f(true);
                    xnbVar2.G = null;
                }
                pnb pnbVar = xnbVar2.y;
                if (pnbVar != null) {
                    tnbVar = pnbVar.a(j);
                } else {
                    tnbVar = null;
                }
                xnbVar2.G = tnbVar;
                if (tnbVar != null) {
                    xnbVar2.K = tnbVar.a;
                    xnbVar2.r.c();
                    knb knbVar = xnbVar2.i0;
                    boolean z = xnbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    knbVar.setBackgroundColor(i);
                    xnbVar2.I.set(xnbVar2.G.c);
                    tnb tnbVar3 = xnbVar2.G;
                    xnbVar2.H = tnbVar3.b;
                    tnbVar3.e();
                    if (hqa.o() > 1) {
                        nf6.e(360928);
                    }
                }
                xnbVar2.y = null;
                Activity activity = xnbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new gmb(xnbVar2, (byte) 6));
                    return;
                } else {
                    xnbVar2.p(true);
                    return;
                }
            case 9:
                f5c f5cVar = ((m5c) obj).a;
                if (f5cVar != null) {
                    f5cVar.p(j, false);
                    return;
                }
                return;
            case 10:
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
