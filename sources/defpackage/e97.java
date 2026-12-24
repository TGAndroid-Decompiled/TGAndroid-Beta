package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e97 extends ma4 {
    public final jya X;
    public final l97 Y;

    public e97(l97 l97Var) {
        super(100, false);
        this.Y = l97Var;
        this.X = new Object();
    }

    @Override
    public final jya B1(int i) {
        l97 l97Var;
        TLRPC.PhotoSize y;
        float f;
        b97 b97Var = this.Y.f;
        jya jyaVar = this.X;
        int i2 = 0;
        jyaVar.c = false;
        if (i == 0) {
            jyaVar.a = this.m;
            jyaVar.b = l97Var.e.h;
            jyaVar.c = true;
            return jyaVar;
        }
        int i3 = i - 1;
        if (b97Var.I() == null && b97Var.V == null) {
            i = i3;
        }
        jyaVar.a = 0.0f;
        jyaVar.b = 0.0f;
        Object J = b97Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = uf4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                jyaVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                jyaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        jyaVar.a = documentAttribute.w;
                        jyaVar.b = documentAttribute.h;
                        return jyaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        jyaVar.a = documentAttribute2.w;
                        jyaVar.b = documentAttribute2.h;
                        return jyaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        jyaVar.a = documentAttribute3.w;
                        jyaVar.b = documentAttribute3.h;
                        return jyaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = uf4.y(photo.sizes, bm.b1(false), false, null, false)) != null) {
                    jyaVar.a = y.w;
                    jyaVar.b = y.h;
                }
            }
        }
        return jyaVar;
    }

    @Override
    public final int z() {
        b97 b97Var = this.Y.f;
        if (b97Var.I() == null && b97Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
