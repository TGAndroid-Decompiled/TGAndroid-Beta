package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class hd0 {
    public final vt5 a;
    public final vt5 b;
    public final vt5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final nd0[] i;
    public final jd0 j;

    public hd0(vt5 vt5Var, vt5 vt5Var2, vt5 vt5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, nd0[] nd0VarArr, jd0 jd0Var) {
        this.a = vt5Var;
        this.b = vt5Var2;
        this.c = vt5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = nd0VarArr;
        this.j = jd0Var;
    }

    public static hd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, nd0... nd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        vt5 vt5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        vt5 m = vt5.m(ilc.t0, 0, chat);
        vt5 m2 = vt5.m(ilc.t0, 1, chat);
        String str3 = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (chat != null && (chatPhoto = chat.photo) != null) {
            bitmapDrawable = chatPhoto.strippedBitmap;
        } else {
            bitmapDrawable = null;
        }
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo != null && !photo.video_sizes.isEmpty()) {
            TLRPC.VideoSize y = xf4.y(1000, chatFull.chat_photo.video_sizes);
            vt5Var = vt5.j(y, chatFull.chat_photo);
            str2 = xf4.s(null, y);
        } else {
            vt5Var = null;
            str2 = null;
        }
        if (vt5Var != null && vt5Var.p == 2) {
            str3 = "g";
        }
        return new hd0(m, m2, vt5Var, str, str3, str2, bitmapDrawable, chat, nd0VarArr, null);
    }

    public static hd0 b(TLRPC.User user, int i, nd0... nd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        vt5 m = vt5.m(ilc.t0, 0, user);
        vt5 m2 = vt5.m(ilc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new hd0(m, m2, null, str, null, null, bitmapDrawable, user, nd0VarArr, new jd0(i, uv7.G0, user));
    }

    public static hd0 c(TLRPC.User user, TLRPC.UserFull userFull, nd0... nd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        vt5 vt5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        vt5 m = vt5.m(ilc.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = vt5.i(xf4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        vt5 vt5Var2 = m;
        vt5 m2 = vt5.m(ilc.t0, 1, userFull.user);
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        } else {
            bitmapDrawable = null;
        }
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 != null && !photo2.video_sizes.isEmpty()) {
            TLRPC.VideoSize y = xf4.y(1000, userFull.profile_photo.video_sizes);
            vt5 j = vt5.j(y, userFull.profile_photo);
            str2 = xf4.s(null, y);
            vt5Var = j;
        } else {
            vt5Var = null;
            str2 = null;
        }
        if (vt5Var != null && vt5Var.p == 2) {
            str3 = "g";
        }
        return new hd0(vt5Var2, m2, vt5Var, str, str3, str2, bitmapDrawable, userFull.user, nd0VarArr, null);
    }
}
