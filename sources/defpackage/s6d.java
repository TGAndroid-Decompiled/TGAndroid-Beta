package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s6d extends c96 {
    public final TLRPC.User l1;
    public final TLRPC.Chat m1;
    public final String n1;
    public final TLRPC.InputPeer o1;
    public final boolean p1;
    public final boolean q1;
    public final boolean r1;
    public final Activity s1;
    public final e t1;
    public final k5 u1;
    public final boolean v1;

    public s6d(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3, Activity activity, e eVar, k5 k5Var, boolean z4) {
        super(context, chat);
        this.l1 = user;
        this.m1 = chat2;
        this.n1 = str;
        this.o1 = inputPeer;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = z3;
        this.s1 = activity;
        this.t1 = eVar;
        this.u1 = k5Var;
        this.v1 = z4;
    }

    @Override
    public final void z0() {
        t6d.b(this.l1, this.m1, this.n1, this.o1, false, this.p1, this.q1, this.r1, this.s1, this.t1, this.u1, false, true, this.v1);
    }
}
