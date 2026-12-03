package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class vc0 {
    public final cr5 a;
    public final cr5 b;
    public final cr5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final bd0[] i;
    public final xc0 j;

    public vc0(cr5 cr5Var, cr5 cr5Var2, cr5 cr5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, bd0[] bd0VarArr, xc0 xc0Var) {
        this.a = cr5Var;
        this.b = cr5Var2;
        this.c = cr5Var3;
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
        cr5 cr5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        cr5 m = cr5.m(xgc.t0, 0, chat);
        cr5 m2 = cr5.m(xgc.t0, 1, chat);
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
            TLRPC.VideoSize y = pe4.y(1000, chatFull.chat_photo.video_sizes);
            cr5Var = cr5.j(y, chatFull.chat_photo);
            str2 = pe4.s(null, y);
        } else {
            cr5Var = null;
            str2 = null;
        }
        if (cr5Var != null && cr5Var.p == 2) {
            str3 = "g";
        }
        return new vc0(m, m2, cr5Var, str, str3, str2, bitmapDrawable, chat, bd0VarArr, null);
    }

    public static vc0 b(TLRPC.User user, int i, bd0... bd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        cr5 m = cr5.m(xgc.t0, 0, user);
        cr5 m2 = cr5.m(xgc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new vc0(m, m2, null, str, null, null, bitmapDrawable, user, bd0VarArr, new xc0(i, ds7.E0, user));
    }

    public static vc0 c(TLRPC.User user, TLRPC.UserFull userFull, bd0... bd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        cr5 cr5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        cr5 m = cr5.m(xgc.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = cr5.i(pe4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        cr5 cr5Var2 = m;
        cr5 m2 = cr5.m(xgc.t0, 1, userFull.user);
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
            TLRPC.VideoSize y = pe4.y(1000, userFull.profile_photo.video_sizes);
            cr5 j = cr5.j(y, userFull.profile_photo);
            str2 = pe4.s(null, y);
            cr5Var = j;
        } else {
            cr5Var = null;
            str2 = null;
        }
        if (cr5Var != null && cr5Var.p == 2) {
            str3 = "g";
        }
        return new vc0(cr5Var2, m2, cr5Var, str, str3, str2, bitmapDrawable, userFull.user, bd0VarArr, null);
    }
}
