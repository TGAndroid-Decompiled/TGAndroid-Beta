package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class ud0 {
    public final tq5 a;
    public final tq5 b;
    public final tq5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final zd0[] i;
    public final td0 j;

    public ud0(tq5 tq5Var, tq5 tq5Var2, tq5 tq5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, zd0[] zd0VarArr, td0 td0Var) {
        this.a = tq5Var;
        this.b = tq5Var2;
        this.c = tq5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = zd0VarArr;
        this.j = td0Var;
    }

    public static ud0 a(iqb iqbVar, lqb lqbVar, zd0... zd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        tq5 tq5Var;
        String str2;
        wsb wsbVar;
        tq5 m = tq5.m(zhf.w0, 0, iqbVar);
        tq5 m2 = tq5.m(zhf.w0, 1, iqbVar);
        String str3 = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (iqbVar != null && (wsbVar = iqbVar.photo) != null) {
            bitmapDrawable = wsbVar.strippedBitmap;
        } else {
            bitmapDrawable = null;
        }
        TLRPC.Photo photo = lqbVar.chat_photo;
        if (photo != null && !photo.video_sizes.isEmpty()) {
            dbd z = le4.z(1000, lqbVar.chat_photo.video_sizes);
            tq5Var = tq5.h(z, lqbVar.chat_photo);
            str2 = le4.t(null, z);
        } else {
            tq5Var = null;
            str2 = null;
        }
        if (tq5Var != null && tq5Var.p == 2) {
            str3 = "g";
        }
        return new ud0(m, m2, tq5Var, str, str3, str2, bitmapDrawable, iqbVar, zd0VarArr, null);
    }

    public static ud0 b(s8d s8dVar, int i, zd0... zd0VarArr) {
        String str;
        q9d q9dVar;
        tq5 m = tq5.m(zhf.w0, 0, s8dVar);
        tq5 m2 = tq5.m(zhf.w0, 1, s8dVar);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (s8dVar != null && (q9dVar = s8dVar.photo) != null) {
            bitmapDrawable = q9dVar.strippedBitmap;
        }
        return new ud0(m, m2, null, str, null, null, bitmapDrawable, s8dVar, zd0VarArr, new td0(s8dVar, i, ws7.G0, (byte) 1));
    }

    public static ud0 c(s8d s8dVar, t8d t8dVar, zd0... zd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        tq5 tq5Var;
        String str2;
        q9d q9dVar;
        TLRPC.Photo photo;
        tq5 m = tq5.m(zhf.w0, 0, t8dVar.user);
        String str3 = null;
        if (m == null && (photo = t8dVar.profile_photo) != null) {
            m = tq5.j(le4.y(photo.sizes, 500, false, null, false), t8dVar.profile_photo);
        }
        tq5 tq5Var2 = m;
        tq5 m2 = tq5.m(zhf.w0, 1, t8dVar.user);
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (s8dVar != null && (q9dVar = s8dVar.photo) != null) {
            bitmapDrawable = q9dVar.strippedBitmap;
        } else {
            bitmapDrawable = null;
        }
        TLRPC.Photo photo2 = t8dVar.profile_photo;
        if (photo2 != null && !photo2.video_sizes.isEmpty()) {
            dbd z = le4.z(1000, t8dVar.profile_photo.video_sizes);
            tq5 h = tq5.h(z, t8dVar.profile_photo);
            str2 = le4.t(null, z);
            tq5Var = h;
        } else {
            tq5Var = null;
            str2 = null;
        }
        if (tq5Var != null && tq5Var.p == 2) {
            str3 = "g";
        }
        return new ud0(tq5Var2, m2, tq5Var, str, str3, str2, bitmapDrawable, t8dVar.user, zd0VarArr, null);
    }
}
