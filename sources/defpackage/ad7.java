package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ad7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final zl6 h;
    public final TLRPC.TL_messages_dialogs n;

    public ad7(yg7 yg7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, zl6 zl6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = zl6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad7.run():void");
    }
}
