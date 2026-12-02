package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class s46 implements Runnable {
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

    public s46(hw6 hw6Var, nyb nybVar, am6 am6Var, AtomicInteger atomicInteger, Runnable runnable, int i, oyb oybVar, am6 am6Var2, am6 am6Var3, boolean z, long j) {
        this.e = hw6Var;
        this.f = nybVar;
        this.h = am6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = oybVar;
        this.w = am6Var2;
        this.x = am6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s46.run():void");
    }

    public s46(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, stb stbVar, nxa nxaVar, b41 b41Var, oxa oxaVar, pxa pxaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = stbVar;
        this.r = nxaVar;
        this.s = b41Var;
        this.w = oxaVar;
        this.x = pxaVar;
    }

    public s46(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, rl3 rl3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = rl3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
