package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class c66 implements Runnable {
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

    public c66(rx6 rx6Var, y0c y0cVar, vn6 vn6Var, AtomicInteger atomicInteger, Runnable runnable, int i, z0c z0cVar, vn6 vn6Var2, vn6 vn6Var3, boolean z, long j) {
        this.e = rx6Var;
        this.f = y0cVar;
        this.h = vn6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = z0cVar;
        this.w = vn6Var2;
        this.x = vn6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c66.run():void");
    }

    public c66(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ewb ewbVar, zza zzaVar, m41 m41Var, a0b a0bVar, b0b b0bVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = ewbVar;
        this.r = zzaVar;
        this.s = m41Var;
        this.w = a0bVar;
        this.x = b0bVar;
    }

    public c66(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, am3 am3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = am3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
