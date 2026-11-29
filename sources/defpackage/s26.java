package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class s26 implements Runnable {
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

    public s26(iu6 iu6Var, rvb rvbVar, zj6 zj6Var, AtomicInteger atomicInteger, Runnable runnable, int i, svb svbVar, zj6 zj6Var2, zj6 zj6Var3, boolean z, long j) {
        this.e = iu6Var;
        this.f = rvbVar;
        this.h = zj6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = svbVar;
        this.w = zj6Var2;
        this.x = zj6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s26.run():void");
    }

    public s26(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wqb wqbVar, qua quaVar, d41 d41Var, rua ruaVar, sua suaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = wqbVar;
        this.r = quaVar;
        this.s = d41Var;
        this.w = ruaVar;
        this.x = suaVar;
    }

    public s26(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, bl3 bl3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = bl3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
