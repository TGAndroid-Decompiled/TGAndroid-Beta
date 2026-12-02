package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class vc0 {
    public final dr5 a;
    public final dr5 b;
    public final dr5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final bd0[] i;
    public final xc0 j;

    public vc0(dr5 dr5Var, dr5 dr5Var2, dr5 dr5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, bd0[] bd0VarArr, xc0 xc0Var) {
        this.a = dr5Var;
        this.b = dr5Var2;
        this.c = dr5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = bd0VarArr;
        this.j = xc0Var;
    }

    public static vc0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, bd0... bd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        dr5 dr5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        dr5 m = dr5.m(ygc.t0, 0, chat);
        dr5 m2 = dr5.m(ygc.t0, 1, chat);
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
            TLRPC.VideoSize y = qe4.y(1000, chatFull.chat_photo.video_sizes);
            dr5Var = dr5.j(y, chatFull.chat_photo);
            str2 = qe4.s(null, y);
        } else {
            dr5Var = null;
            str2 = null;
        }
        if (dr5Var != null && dr5Var.p == 2) {
            str3 = "g";
        }
        return new vc0(m, m2, dr5Var, str, str3, str2, bitmapDrawable, chat, bd0VarArr, null);
    }

    public static vc0 b(TLRPC.User user, int i, bd0... bd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        dr5 m = dr5.m(ygc.t0, 0, user);
        dr5 m2 = dr5.m(ygc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new vc0(m, m2, null, str, null, null, bitmapDrawable, user, bd0VarArr, new xc0(i, es7.E0, user));
    }

    public static vc0 c(TLRPC.User user, TLRPC.UserFull userFull, bd0... bd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        dr5 dr5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        dr5 m = dr5.m(ygc.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = dr5.i(qe4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        dr5 dr5Var2 = m;
        dr5 m2 = dr5.m(ygc.t0, 1, userFull.user);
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
            TLRPC.VideoSize y = qe4.y(1000, userFull.profile_photo.video_sizes);
            dr5 j = dr5.j(y, userFull.profile_photo);
            str2 = qe4.s(null, y);
            dr5Var = j;
        } else {
            dr5Var = null;
            str2 = null;
        }
        if (dr5Var != null && dr5Var.p == 2) {
            str3 = "g";
        }
        return new vc0(dr5Var2, m2, dr5Var, str, str3, str2, bitmapDrawable, userFull.user, bd0VarArr, null);
    }
}
