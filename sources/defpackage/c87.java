package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c87 extends pa4 {
    public final kwa X;
    public final j87 Y;

    public c87(j87 j87Var) {
        super(100, false);
        this.Y = j87Var;
        this.X = new Object();
    }

    @Override
    public final kwa B1(int i) {
        j87 j87Var;
        TLRPC.PhotoSize x;
        float f;
        z77 z77Var = this.Y.f;
        kwa kwaVar = this.X;
        int i2 = 0;
        kwaVar.c = false;
        if (i == 0) {
            kwaVar.a = this.m;
            kwaVar.b = j87Var.e.h;
            kwaVar.c = true;
            return kwaVar;
        }
        int i3 = i - 1;
        if (z77Var.I() == null && z77Var.V == null) {
            i = i3;
        }
        kwaVar.a = 0.0f;
        kwaVar.b = 0.0f;
        Object J = z77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = xf4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                kwaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                kwaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        kwaVar.a = documentAttribute.w;
                        kwaVar.b = documentAttribute.h;
                        return kwaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        kwaVar.a = documentAttribute2.w;
                        kwaVar.b = documentAttribute2.h;
                        return kwaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        kwaVar.a = documentAttribute3.w;
                        kwaVar.b = documentAttribute3.h;
                        return kwaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = xf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    kwaVar.a = x.w;
                    kwaVar.b = x.h;
                }
            }
        }
        return kwaVar;
    }

    @Override
    public final int z() {
        z77 z77Var = this.Y.f;
        if (z77Var.I() == null && z77Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
