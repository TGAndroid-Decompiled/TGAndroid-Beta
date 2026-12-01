package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qx3 extends w84 {
    public final mra X;
    public final rx3 Y;

    public qx3(rx3 rx3Var) {
        super(100, true);
        this.Y = rx3Var;
        this.X = new Object();
        this.O = new nr1(this, (byte) 3);
    }

    @Override
    public final mra B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        mra mraVar = this.X;
        mraVar.c = false;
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
            mraVar.c = true;
            return mraVar;
        }
        mraVar.b = 100.0f;
        mraVar.a = 100.0f;
        mraVar.c = false;
        if (document != null && (x = ud4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            mraVar.a = i2;
            mraVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    mraVar.a = documentAttribute.w;
                    mraVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return mraVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
