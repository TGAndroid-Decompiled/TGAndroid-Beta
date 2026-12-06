package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class h56 implements Runnable {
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

    public h56(yw6 yw6Var, j0c j0cVar, qm6 qm6Var, AtomicInteger atomicInteger, Runnable runnable, int i, k0c k0cVar, qm6 qm6Var2, qm6 qm6Var3, boolean z, long j) {
        this.e = yw6Var;
        this.f = j0cVar;
        this.h = qm6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = k0cVar;
        this.w = qm6Var2;
        this.x = qm6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h56.run():void");
    }

    public h56(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, nvb nvbVar, kza kzaVar, h41 h41Var, lza lzaVar, mza mzaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = nvbVar;
        this.r = kzaVar;
        this.s = h41Var;
        this.w = lzaVar;
        this.x = mzaVar;
    }

    public h56(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, xl3 xl3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = xl3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
