package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a87 extends hb4 {
    public final uua X;
    public final f87 Y;

    public a87(f87 f87Var) {
        super(100, false);
        this.Y = f87Var;
        this.X = new Object();
    }

    @Override
    public final uua B1(int i) {
        f87 f87Var;
        TLRPC.PhotoSize y;
        float f;
        x77 x77Var = this.Y.f;
        uua uuaVar = this.X;
        int i2 = 0;
        uuaVar.c = false;
        if (i == 0) {
            uuaVar.a = this.m;
            uuaVar.b = f87Var.e.h;
            uuaVar.c = true;
            return uuaVar;
        }
        int i3 = i - 1;
        if (x77Var.I() == null && x77Var.Y == null) {
            i = i3;
        }
        uuaVar.a = 0.0f;
        uuaVar.b = 0.0f;
        Object J = x77Var.J(i);
        if (J instanceof frb) {
            frb frbVar = (frb) J;
            TLRPC.Document document = frbVar.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = og4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                uuaVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                uuaVar.b = f2;
                while (i2 < frbVar.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = frbVar.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        uuaVar.a = documentAttribute.w;
                        uuaVar.b = documentAttribute.h;
                        return uuaVar;
                    }
                }
            } else if (frbVar.content != null) {
                while (i2 < frbVar.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = frbVar.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        uuaVar.a = documentAttribute2.w;
                        uuaVar.b = documentAttribute2.h;
                        return uuaVar;
                    }
                }
            } else if (frbVar.thumb != null) {
                while (i2 < frbVar.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = frbVar.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        uuaVar.a = documentAttribute3.w;
                        uuaVar.b = documentAttribute3.h;
                        return uuaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = frbVar.photo;
                if (photo != null && (y = og4.y(photo.sizes, nm.b1(false), false, null, false)) != null) {
                    uuaVar.a = y.w;
                    uuaVar.b = y.h;
                }
            }
        }
        return uuaVar;
    }

    @Override
    public final int z() {
        x77 x77Var = this.Y.f;
        if (x77Var.I() == null && x77Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
