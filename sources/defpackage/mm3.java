package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mm3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public mm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, g82 g82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = g82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm3.run():void");
    }

    public mm3(w37 w37Var, x37 x37Var, int i, v37 v37Var, boolean z) {
        this.a = (byte) 2;
        this.f = w37Var;
        this.c = x37Var;
        this.b = i;
        this.e = v37Var;
        this.d = z;
    }

    public mm3(li7 li7Var, TLRPC.Chat chat, boolean z, int i, bo1 bo1Var) {
        this.a = (byte) 3;
        this.f = li7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = bo1Var;
    }

    public mm3(x48 x48Var, u88 u88Var, int i, boolean z, kv5 kv5Var) {
        this.a = (byte) 4;
        this.f = x48Var;
        this.c = u88Var;
        this.b = i;
        this.d = z;
        this.e = kv5Var;
    }

    public mm3(ifa ifaVar, TLObject tLObject, uea ueaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ifaVar;
        this.e = tLObject;
        this.c = ueaVar;
        this.d = z;
        this.b = i;
    }

    public mm3(f5b f5bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = f5bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public mm3(rhc rhcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = rhcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public mm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
