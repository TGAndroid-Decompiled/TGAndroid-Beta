package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eu8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eu8(ica icaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = icaVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu8.run():void");
    }

    public eu8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public eu8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public eu8(TLObject tLObject, boolean[] zArr, ku0 ku0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = ku0Var;
        this.e = userFull;
    }

    public eu8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
