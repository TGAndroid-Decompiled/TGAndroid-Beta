package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iz3 extends oa4 {
    public final hwa X;
    public final jz3 Y;

    public iz3(jz3 jz3Var) {
        super(100, true);
        this.Y = jz3Var;
        this.X = new Object();
        this.O = new is1(this, (byte) 3);
    }

    @Override
    public final hwa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        hwa hwaVar = this.X;
        hwaVar.c = false;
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
            hwaVar.c = true;
            return hwaVar;
        }
        hwaVar.b = 100.0f;
        hwaVar.a = 100.0f;
        hwaVar.c = false;
        if (document != null && (x = wf4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            hwaVar.a = i2;
            hwaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    hwaVar.a = documentAttribute.w;
                    hwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return hwaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
