package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class an3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public an3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, b82 b82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = b82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an3.run():void");
    }

    public an3(z57 z57Var, a67 a67Var, int i, y57 y57Var, boolean z) {
        this.a = (byte) 2;
        this.f = z57Var;
        this.c = a67Var;
        this.b = i;
        this.e = y57Var;
        this.d = z;
    }

    public an3(pk7 pk7Var, TLRPC.Chat chat, boolean z, int i, wn1 wn1Var) {
        this.a = (byte) 3;
        this.f = pk7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = wn1Var;
    }

    public an3(v78 v78Var, rb8 rb8Var, int i, boolean z, uw5 uw5Var) {
        this.a = (byte) 4;
        this.f = v78Var;
        this.c = rb8Var;
        this.b = i;
        this.d = z;
        this.e = uw5Var;
    }

    public an3(pia piaVar, TLObject tLObject, bia biaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = piaVar;
        this.e = tLObject;
        this.c = biaVar;
        this.d = z;
        this.b = i;
    }

    public an3(r8b r8bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = r8bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public an3(jmc jmcVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jmcVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public an3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
