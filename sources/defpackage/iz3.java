package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iz3 extends ma4 {
    public final jya X;
    public final jz3 Y;

    public iz3(jz3 jz3Var) {
        super(100, true);
        this.Y = jz3Var;
        this.X = new Object();
        this.O = new es0(this, (byte) 4);
    }

    @Override
    public final jya B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        jya jyaVar = this.X;
        jyaVar.c = false;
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
            jyaVar.c = true;
            return jyaVar;
        }
        jyaVar.b = 100.0f;
        jyaVar.a = 100.0f;
        jyaVar.c = false;
        if (document != null && (y = uf4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            jyaVar.a = i2;
            jyaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jyaVar.a = documentAttribute.w;
                    jyaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jyaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
