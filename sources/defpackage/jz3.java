package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jz3 extends pa4 {
    public final iwa X;
    public final kz3 Y;

    public jz3(kz3 kz3Var) {
        super(100, true);
        this.Y = kz3Var;
        this.X = new Object();
        this.O = new is1(this, (byte) 3);
    }

    @Override
    public final iwa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        iwa iwaVar = this.X;
        iwaVar.c = false;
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
            iwaVar.c = true;
            return iwaVar;
        }
        iwaVar.b = 100.0f;
        iwaVar.a = 100.0f;
        iwaVar.c = false;
        if (document != null && (x = xf4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            iwaVar.a = i2;
            iwaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    iwaVar.a = documentAttribute.w;
                    iwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return iwaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
