package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s37 extends t84 {
    public final kpa X;
    public final z37 Y;

    public s37(z37 z37Var) {
        super(100, false);
        this.Y = z37Var;
        this.X = new Object();
    }

    @Override
    public final kpa B1(int i) {
        z37 z37Var;
        TLRPC.PhotoSize w;
        float f;
        p37 p37Var = this.Y.f;
        kpa kpaVar = this.X;
        int i2 = 0;
        kpaVar.c = false;
        if (i == 0) {
            kpaVar.a = this.m;
            kpaVar.b = z37Var.e.h;
            kpaVar.c = true;
            return kpaVar;
        }
        int i3 = i - 1;
        if (p37Var.I() == null && p37Var.V == null) {
            i = i3;
        }
        kpaVar.a = 0.0f;
        kpaVar.b = 0.0f;
        Object J = p37Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize w2 = ad4.w(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (w2 != null) {
                    f = w2.w;
                } else {
                    f = 100.0f;
                }
                kpaVar.a = f;
                if (w2 != null) {
                    f2 = w2.h;
                }
                kpaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        kpaVar.a = documentAttribute.w;
                        kpaVar.b = documentAttribute.h;
                        return kpaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        kpaVar.a = documentAttribute2.w;
                        kpaVar.b = documentAttribute2.h;
                        return kpaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        kpaVar.a = documentAttribute3.w;
                        kpaVar.b = documentAttribute3.h;
                        return kpaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (w = ad4.w(photo.sizes, hm.Y0(false), false, null, false)) != null) {
                    kpaVar.a = w.w;
                    kpaVar.b = w.h;
                }
            }
        }
        return kpaVar;
    }

    @Override
    public final int z() {
        p37 p37Var = this.Y.f;
        if (p37Var.I() == null && p37Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
