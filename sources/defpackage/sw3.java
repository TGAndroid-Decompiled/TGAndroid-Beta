package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sw3 extends b84 {
    public final jqa X;
    public final tw3 Y;

    public sw3(tw3 tw3Var) {
        super(100, true);
        this.Y = tw3Var;
        this.X = new Object();
        this.O = new cr1(this, (byte) 3);
    }

    @Override
    public final jqa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        jqa jqaVar = this.X;
        jqaVar.c = false;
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
            jqaVar.c = true;
            return jqaVar;
        }
        jqaVar.b = 100.0f;
        jqaVar.a = 100.0f;
        jqaVar.c = false;
        if (document != null && (x = zc4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            jqaVar.a = i2;
            jqaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jqaVar.a = documentAttribute.w;
                    jqaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jqaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
