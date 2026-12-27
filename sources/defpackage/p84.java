package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class p84 extends we4 {
    public final v5b X;
    public final j94 Y;

    public p84(j94 j94Var) {
        super(100, true);
        this.Y = j94Var;
        this.X = new Object();
        this.O = new rt0(this, (byte) 6);
    }

    @Override
    public final v5b B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        j94 j94Var = this.Y;
        o84 o84Var = j94Var.n0;
        to9 adapter = j94Var.l0.getAdapter();
        o84 o84Var2 = j94Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == o84Var2) {
            int i2 = o84Var2.L;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) o84Var2.y.get((i - i2) - 1);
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
                document2 = (TLRPC.Document) j94Var.m1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!o84Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) o84Var.y.get(i);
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

    public final v5b D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        v5b v5bVar = this.X;
        v5bVar.b = 100.0f;
        v5bVar.a = 100.0f;
        if (document != null && (y = hk4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            v5bVar.a = i;
            v5bVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    v5bVar.a = documentAttribute.w;
                    v5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return v5bVar;
    }

    @Override
    public final int z() {
        j94 j94Var = this.Y;
        to9 adapter = j94Var.l0.getAdapter();
        o84 o84Var = j94Var.n0;
        if (adapter == o84Var && o84Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
