package defpackage;

import android.app.Activity;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nlf implements re, y26 {
    public final boolean a;
    public final Activity b;
    public final j5 c;
    public final bxb d;
    public final String e;
    public final k2d f;
    public final boolean h;
    public final boolean n;
    public final e r;

    public nlf(k2d k2dVar, bxb bxbVar, String str, boolean z, boolean z2, boolean z3, Activity activity, e eVar, j5 j5Var) {
        this.f = k2dVar;
        this.d = bxbVar;
        this.e = str;
        this.a = z;
        this.h = z2;
        this.n = z3;
        this.b = activity;
        this.r = eVar;
        this.c = j5Var;
    }

    @Override
    public final void a(g8c g8cVar, boolean z, boolean z2, boolean z3) {
        boolean z4 = this.a;
        Activity activity = this.b;
        j5 j5Var = this.c;
        bxb bxbVar = this.d;
        String str = this.e;
        if (z4 && z2) {
            og5.O0((LaunchActivity) activity, j5Var, bxbVar, g8cVar, z, str);
            return;
        }
        k2d k2dVar = this.f;
        boolean z5 = this.h;
        boolean z6 = this.n;
        e eVar = this.r;
        if (!z && str != null) {
            tlf tlfVar = new tlf(activity, bxbVar, k2dVar, bxbVar, str, g8cVar, z5, z6, z4, activity, eVar, j5Var, z3);
            if (eVar != null) {
                eVar.showDialog(tlfVar);
                return;
            }
            return;
        }
        ulf.b(k2dVar, bxbVar, str, g8cVar, z, z5, z6, z4, activity, eVar, j5Var, false, true, z3);
    }

    @Override
    public final void u(ze zeVar, int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        final k2d k2dVar = this.f;
        final bxb bxbVar = this.d;
        final String str = this.e;
        final boolean z = this.a;
        final boolean z2 = this.h;
        final boolean z3 = this.n;
        final Activity activity = this.b;
        final e eVar = this.r;
        final j5 j5Var = this.c;
        if (sharedInstance != null) {
            VoIPService.getSharedInstance().hangUp(new Runnable() {
                @Override
                public final void run() {
                    ulf.a = 0L;
                    ulf.b(k2d.this, bxbVar, str, null, false, z, z2, z3, activity, eVar, j5Var, true, true, false);
                }
            });
        } else {
            ulf.b(k2dVar, bxbVar, str, null, false, z, z2, z3, activity, eVar, j5Var, true, true, false);
        }
    }

    public nlf(boolean z, Activity activity, j5 j5Var, bxb bxbVar, String str, k2d k2dVar, boolean z2, boolean z3, e eVar) {
        this.a = z;
        this.b = activity;
        this.c = j5Var;
        this.d = bxbVar;
        this.e = str;
        this.f = k2dVar;
        this.h = z2;
        this.n = z3;
        this.r = eVar;
    }
}
