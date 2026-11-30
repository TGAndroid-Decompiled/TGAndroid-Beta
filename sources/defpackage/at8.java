package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class at8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public at8(eba ebaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = ebaVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at8.run():void");
    }

    public at8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public at8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public at8(TLObject tLObject, boolean[] zArr, yt0 yt0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = yt0Var;
        this.e = userFull;
    }

    public at8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
