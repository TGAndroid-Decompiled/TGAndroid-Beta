package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qk3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public qk3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, s62 s62Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = s62Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk3.run():void");
    }

    public qk3(uz6 uz6Var, vz6 vz6Var, int i, tz6 tz6Var, boolean z) {
        this.a = (byte) 2;
        this.f = uz6Var;
        this.c = vz6Var;
        this.b = i;
        this.e = tz6Var;
        this.d = z;
    }

    public qk3(ce7 ce7Var, TLRPC.Chat chat, boolean z, int i, vm1 vm1Var) {
        this.a = (byte) 3;
        this.f = ce7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vm1Var;
    }

    public qk3(kz7 kz7Var, h38 h38Var, int i, boolean z, xq5 xq5Var) {
        this.a = (byte) 4;
        this.f = kz7Var;
        this.c = h38Var;
        this.b = i;
        this.d = z;
        this.e = xq5Var;
    }

    public qk3(eaa eaaVar, TLObject tLObject, p9a p9aVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = eaaVar;
        this.e = tLObject;
        this.c = p9aVar;
        this.d = z;
        this.b = i;
    }

    public qk3(ccc cccVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = cccVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public qk3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
