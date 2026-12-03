package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ly3 extends s94 {
    public final gsa X;
    public final my3 Y;

    public ly3(my3 my3Var) {
        super(100, true);
        this.Y = my3Var;
        this.X = new Object();
        this.O = new bs1(this, (byte) 3);
    }

    @Override
    public final gsa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        gsa gsaVar = this.X;
        gsaVar.c = false;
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
            gsaVar.c = true;
            return gsaVar;
        }
        gsaVar.b = 100.0f;
        gsaVar.a = 100.0f;
        gsaVar.c = false;
        if (document != null && (x = qe4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            gsaVar.a = i2;
            gsaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    gsaVar.a = documentAttribute.w;
                    gsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return gsaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
