package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sd7 extends zd4 {
    public final g4b X;
    public final zd7 Y;

    public sd7(zd7 zd7Var) {
        super(100, false);
        this.Y = zd7Var;
        this.X = new Object();
    }

    @Override
    public final g4b B1(int i) {
        zd7 zd7Var;
        TLRPC.PhotoSize x;
        float f;
        pd7 pd7Var = this.Y.f;
        g4b g4bVar = this.X;
        int i2 = 0;
        g4bVar.c = false;
        if (i == 0) {
            g4bVar.a = this.m;
            g4bVar.b = zd7Var.e.h;
            g4bVar.c = true;
            return g4bVar;
        }
        int i3 = i - 1;
        if (pd7Var.I() == null && pd7Var.Y == null) {
            i = i3;
        }
        g4bVar.a = 0.0f;
        g4bVar.b = 0.0f;
        Object J = pd7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = kj4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                g4bVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                g4bVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        g4bVar.a = documentAttribute.w;
                        g4bVar.b = documentAttribute.h;
                        return g4bVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        g4bVar.a = documentAttribute2.w;
                        g4bVar.b = documentAttribute2.h;
                        return g4bVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        g4bVar.a = documentAttribute3.w;
                        g4bVar.b = documentAttribute3.h;
                        return g4bVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = kj4.x(photo.sizes, cm.a1(false), false, null, false)) != null) {
                    g4bVar.a = x.w;
                    g4bVar.b = x.h;
                }
            }
        }
        return g4bVar;
    }

    @Override
    public final int z() {
        pd7 pd7Var = this.Y.f;
        if (pd7Var.I() == null && pd7Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
