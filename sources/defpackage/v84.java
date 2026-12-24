package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class v84 extends df4 {
    public final c6b X;
    public final p94 Y;

    public v84(p94 p94Var) {
        super(100, true);
        this.Y = p94Var;
        this.X = new Object();
        this.O = new wt0(this, (byte) 6);
    }

    @Override
    public final c6b B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        p94 p94Var = this.Y;
        u84 u84Var = p94Var.n0;
        zo9 adapter = p94Var.l0.getAdapter();
        u84 u84Var2 = p94Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == u84Var2) {
            int i2 = u84Var2.L;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) u84Var2.y.get((i - i2) - 1);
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
                document2 = (TLRPC.Document) p94Var.m1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!u84Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) u84Var.y.get(i);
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

    public final c6b D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        c6b c6bVar = this.X;
        c6bVar.b = 100.0f;
        c6bVar.a = 100.0f;
        if (document != null && (y = ok4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            c6bVar.a = i;
            c6bVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    c6bVar.a = documentAttribute.w;
                    c6bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return c6bVar;
    }

    @Override
    public final int z() {
        p94 p94Var = this.Y;
        zo9 adapter = p94Var.l0.getAdapter();
        u84 u84Var = p94Var.n0;
        if (adapter == u84Var && u84Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
