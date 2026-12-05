package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class my3 extends r94 {
    public final sta X;
    public final ny3 Y;

    public my3(ny3 ny3Var) {
        super(100, true);
        this.Y = ny3Var;
        this.X = new Object();
        this.O = new as1(this, (byte) 3);
    }

    @Override
    public final sta B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        sta staVar = this.X;
        staVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) E;
            document = botInlineResult.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                TLRPC.WebDocument webDocument = botInlineResult.content;
                if (webDocument != null) {
                    arrayList = webDocument.attributes;
                } else {
                    TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                    if (webDocument2 != null) {
                        arrayList = webDocument2.attributes;
                    } else {
                        arrayList = null;
                    }
                }
            }
        } else if (E instanceof TLRPC.Document) {
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        } else {
            staVar.c = true;
            return staVar;
        }
        staVar.b = 100.0f;
        staVar.a = 100.0f;
        staVar.c = false;
        if (document != null && (x = ze4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            staVar.a = i2;
            staVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    staVar.a = documentAttribute.w;
                    staVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return staVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
