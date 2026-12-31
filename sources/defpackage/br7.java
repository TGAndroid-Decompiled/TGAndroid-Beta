package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class br7 implements Runnable {
    public final byte a;
    public final sca b;
    public final long c;

    public br7(sca scaVar, long j, byte b) {
        this.a = b;
        this.b = scaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sca scaVar = this.b;
        switch (b) {
            case 0:
                scaVar.getClass();
                scaVar.C(wu1.ra(j));
                return;
            case 1:
                scaVar.getClass();
                scaVar.C(ProfileActivity.m3(j));
                return;
            default:
                wue wueVar = (wue) scaVar.c;
                FrameLayout g = scaVar.g();
                e eVar = (e) scaVar.b;
                Context context = eVar.getContext();
                if (g != null) {
                    eVar = null;
                }
                c41 v = j41.v(context, eVar, g, 1, this.c, 1, ave.u0(ave.oj, wueVar), ave.u0(ave.qj, wueVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
