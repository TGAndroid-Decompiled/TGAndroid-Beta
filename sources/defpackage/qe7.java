package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qe7 extends bf4 {
    public final d5b X;
    public final xe7 Y;

    public qe7(xe7 xe7Var) {
        super(100, false);
        this.Y = xe7Var;
        this.X = new Object();
    }

    @Override
    public final d5b B1(int i) {
        xe7 xe7Var;
        TLRPC.PhotoSize y;
        float f;
        ne7 ne7Var = this.Y.f;
        d5b d5bVar = this.X;
        int i2 = 0;
        d5bVar.c = false;
        if (i == 0) {
            d5bVar.a = this.m;
            d5bVar.b = xe7Var.e.h;
            d5bVar.c = true;
            return d5bVar;
        }
        int i3 = i - 1;
        if (ne7Var.I() == null && ne7Var.Y == null) {
            i = i3;
        }
        d5bVar.a = 0.0f;
        d5bVar.b = 0.0f;
        Object J = ne7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = mk4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                d5bVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                d5bVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        d5bVar.a = documentAttribute.w;
                        d5bVar.b = documentAttribute.h;
                        return d5bVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        d5bVar.a = documentAttribute2.w;
                        d5bVar.b = documentAttribute2.h;
                        return d5bVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        d5bVar.a = documentAttribute3.w;
                        d5bVar.b = documentAttribute3.h;
                        return d5bVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = mk4.y(photo.sizes, cn.b1(false), false, null, false)) != null) {
                    d5bVar.a = y.w;
                    d5bVar.b = y.h;
                }
            }
        }
        return d5bVar;
    }

    @Override
    public final int z() {
        ne7 ne7Var = this.Y.f;
        if (ne7Var.I() == null && ne7Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
