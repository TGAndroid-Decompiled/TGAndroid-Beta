package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class slf extends b36 {
    public final k2d l1;
    public final bxb m1;
    public final String n1;
    public final g8c o1;
    public final boolean p1;
    public final boolean q1;
    public final Activity r1;
    public final e s1;
    public final j5 t1;

    public slf(Context context, bxb bxbVar, k2d k2dVar, bxb bxbVar2, String str, g8c g8cVar, boolean z, boolean z2, Activity activity, e eVar, j5 j5Var) {
        super(context, bxbVar);
        this.l1 = k2dVar;
        this.m1 = bxbVar2;
        this.n1 = str;
        this.o1 = g8cVar;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = j5Var;
    }

    @Override
    public final void z0() {
        ulf.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}
