package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cqc extends gz5 {
    public final TLRPC.User i1;
    public final TLRPC.Chat j1;
    public final String k1;
    public final TLRPC.InputPeer l1;
    public final boolean m1;
    public final boolean n1;
    public final boolean o1;
    public final Activity p1;
    public final e q1;
    public final k5 r1;
    public final boolean s1;

    public cqc(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3, Activity activity, e eVar, k5 k5Var, boolean z4) {
        super(context, chat);
        this.i1 = user;
        this.j1 = chat2;
        this.k1 = str;
        this.l1 = inputPeer;
        this.m1 = z;
        this.n1 = z2;
        this.o1 = z3;
        this.p1 = activity;
        this.q1 = eVar;
        this.r1 = k5Var;
        this.s1 = z4;
    }

    @Override
    public final void y0() {
        dqc.b(this.i1, this.j1, this.k1, this.l1, false, this.m1, this.n1, this.o1, this.p1, this.q1, this.r1, false, true, this.s1);
    }
}
