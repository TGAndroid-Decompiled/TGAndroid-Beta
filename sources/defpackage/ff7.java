package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ff7 extends df4 {
    public final c6b X;
    public final mf7 Y;

    public ff7(mf7 mf7Var) {
        super(100, false);
        this.Y = mf7Var;
        this.X = new Object();
    }

    @Override
    public final c6b B1(int i) {
        mf7 mf7Var;
        TLRPC.PhotoSize y;
        float f;
        cf7 cf7Var = this.Y.f;
        c6b c6bVar = this.X;
        int i2 = 0;
        c6bVar.c = false;
        if (i == 0) {
            c6bVar.a = this.m;
            c6bVar.b = mf7Var.e.h;
            c6bVar.c = true;
            return c6bVar;
        }
        int i3 = i - 1;
        if (cf7Var.I() == null && cf7Var.Y == null) {
            i = i3;
        }
        c6bVar.a = 0.0f;
        c6bVar.b = 0.0f;
        Object J = cf7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = ok4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                c6bVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                c6bVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        c6bVar.a = documentAttribute.w;
                        c6bVar.b = documentAttribute.h;
                        return c6bVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        c6bVar.a = documentAttribute2.w;
                        c6bVar.b = documentAttribute2.h;
                        return c6bVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        c6bVar.a = documentAttribute3.w;
                        c6bVar.b = documentAttribute3.h;
                        return c6bVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = ok4.y(photo.sizes, cn.b1(false), false, null, false)) != null) {
                    c6bVar.a = y.w;
                    c6bVar.b = y.h;
                }
            }
        }
        return c6bVar;
    }

    @Override
    public final int z() {
        cf7 cf7Var = this.Y.f;
        if (cf7Var.I() == null && cf7Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
