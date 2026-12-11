package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b77 extends y94 {
    public final wua X;
    public final i77 Y;

    public b77(i77 i77Var) {
        super(100, false);
        this.Y = i77Var;
        this.X = new Object();
    }

    @Override
    public final wua B1(int i) {
        i77 i77Var;
        TLRPC.PhotoSize x;
        float f;
        y67 y67Var = this.Y.f;
        wua wuaVar = this.X;
        int i2 = 0;
        wuaVar.c = false;
        if (i == 0) {
            wuaVar.a = this.m;
            wuaVar.b = i77Var.e.h;
            wuaVar.c = true;
            return wuaVar;
        }
        int i3 = i - 1;
        if (y67Var.I() == null && y67Var.V == null) {
            i = i3;
        }
        wuaVar.a = 0.0f;
        wuaVar.b = 0.0f;
        Object J = y67Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = gf4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                wuaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                wuaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        wuaVar.a = documentAttribute.w;
                        wuaVar.b = documentAttribute.h;
                        return wuaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        wuaVar.a = documentAttribute2.w;
                        wuaVar.b = documentAttribute2.h;
                        return wuaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        wuaVar.a = documentAttribute3.w;
                        wuaVar.b = documentAttribute3.h;
                        return wuaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = gf4.x(photo.sizes, am.a1(false), false, null, false)) != null) {
                    wuaVar.a = x.w;
                    wuaVar.b = x.h;
                }
            }
        }
        return wuaVar;
    }

    @Override
    public final int z() {
        y67 y67Var = this.Y.f;
        if (y67Var.I() == null && y67Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
