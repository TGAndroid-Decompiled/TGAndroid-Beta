package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class em7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final fv6 h;
    public final TLRPC.TL_messages_dialogs n;

    public em7(kq7 kq7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, fv6 fv6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = fv6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em7.run():void");
    }
}
