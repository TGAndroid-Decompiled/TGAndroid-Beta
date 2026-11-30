package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class a36 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;

    public a36(qu6 qu6Var, mwb mwbVar, ik6 ik6Var, AtomicInteger atomicInteger, Runnable runnable, int i, nwb nwbVar, ik6 ik6Var2, ik6 ik6Var3, boolean z, long j) {
        this.e = qu6Var;
        this.f = mwbVar;
        this.h = ik6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = nwbVar;
        this.w = ik6Var2;
        this.x = ik6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a36.run():void");
    }

    public a36(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, trb trbVar, pva pvaVar, e31 e31Var, qva qvaVar, rva rvaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = trbVar;
        this.r = pvaVar;
        this.s = e31Var;
        this.w = qvaVar;
        this.x = rvaVar;
    }

    public a36(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, gk3 gk3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = gk3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
