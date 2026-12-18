package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class o74 extends zd4 {
    public final g4b X;
    public final i84 Y;

    public o74(i84 i84Var) {
        super(100, true);
        this.Y = i84Var;
        this.X = new Object();
        this.O = new ws0(this, (byte) 6);
    }

    @Override
    public final g4b B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        i84 i84Var = this.Y;
        n74 n74Var = i84Var.n0;
        gn9 adapter = i84Var.l0.getAdapter();
        n74 n74Var2 = i84Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == n74Var2) {
            int i2 = n74Var2.L;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) n74Var2.y.get((i - i2) - 1);
                document = botInlineResult.document;
                if (document != null) {
                    arrayList2 = document.attributes;
                } else {
                    TLRPC.WebDocument webDocument = botInlineResult.content;
                    if (webDocument != null) {
                        arrayList2 = webDocument.attributes;
                    } else {
                        TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                        if (webDocument2 != null) {
                            arrayList2 = webDocument2.attributes;
                        }
                    }
                }
                arrayList = arrayList2;
                document2 = document;
                return D1(document2, arrayList);
            } else if (i == i2) {
                return null;
            } else {
                document2 = (TLRPC.Document) i84Var.m1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!n74Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) n74Var.y.get(i);
            document = botInlineResult2.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                TLRPC.WebDocument webDocument3 = botInlineResult2.content;
                if (webDocument3 != null) {
                    arrayList2 = webDocument3.attributes;
                } else {
                    TLRPC.WebDocument webDocument4 = botInlineResult2.thumb;
                    if (webDocument4 != null) {
                        arrayList2 = webDocument4.attributes;
                    }
                }
            }
            arrayList = arrayList2;
            document2 = document;
            return D1(document2, arrayList);
        } else {
            arrayList = null;
            return D1(document2, arrayList);
        }
    }

    public final g4b D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize x;
        int i;
        int i2;
        g4b g4bVar = this.X;
        g4bVar.b = 100.0f;
        g4bVar.a = 100.0f;
        if (document != null && (x = kj4.x(document.thumbs, 90, false, null, false)) != null && (i = x.w) != 0 && (i2 = x.h) != 0) {
            g4bVar.a = i;
            g4bVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    g4bVar.a = documentAttribute.w;
                    g4bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return g4bVar;
    }

    @Override
    public final int z() {
        i84 i84Var = this.Y;
        gn9 adapter = i84Var.l0.getAdapter();
        n74 n74Var = i84Var.n0;
        if (adapter == n74Var && n74Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
