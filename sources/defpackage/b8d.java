package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b8d extends f96 {
    public final TLRPC.User l1;
    public final TLRPC.Chat m1;
    public final String n1;
    public final TLRPC.InputPeer o1;
    public final boolean p1;
    public final boolean q1;
    public final Activity r1;
    public final e s1;
    public final k5 t1;

    public b8d(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, Activity activity, e eVar, k5 k5Var) {
        super(context, chat);
        this.l1 = user;
        this.m1 = chat2;
        this.n1 = str;
        this.o1 = inputPeer;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = k5Var;
    }

    @Override
    public final void z0() {
        d8d.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}
