package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class sd0 {
    public final qy5 a;
    public final qy5 b;
    public final qy5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final yd0[] i;
    public final ud0 j;

    public sd0(qy5 qy5Var, qy5 qy5Var2, qy5 qy5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, yd0[] yd0VarArr, ud0 ud0Var) {
        this.a = qy5Var;
        this.b = qy5Var2;
        this.c = qy5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = yd0VarArr;
        this.j = ud0Var;
    }

    public static sd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, yd0... yd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        qy5 qy5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        qy5 m = qy5.m(ztc.w0, 0, chat);
        qy5 m2 = qy5.m(ztc.w0, 1, chat);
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
            TLRPC.VideoSize y = kj4.y(1000, chatFull.chat_photo.video_sizes);
            qy5Var = qy5.j(y, chatFull.chat_photo);
            str2 = kj4.s(null, y);
        } else {
            qy5Var = null;
            str2 = null;
        }
        if (qy5Var != null && qy5Var.p == 2) {
            str3 = "g";
        }
        return new sd0(m, m2, qy5Var, str, str3, str2, bitmapDrawable, chat, yd0VarArr, null);
    }

    public static sd0 b(TLRPC.User user, int i, yd0... yd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        qy5 m = qy5.m(ztc.w0, 0, user);
        qy5 m2 = qy5.m(ztc.w0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new sd0(m, m2, null, str, null, null, bitmapDrawable, user, yd0VarArr, new ud0(i, v18.G0, user));
    }

    public static sd0 c(TLRPC.User user, TLRPC.UserFull userFull, yd0... yd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        qy5 qy5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        qy5 m = qy5.m(ztc.w0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = qy5.i(kj4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        qy5 qy5Var2 = m;
        qy5 m2 = qy5.m(ztc.w0, 1, userFull.user);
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
            TLRPC.VideoSize y = kj4.y(1000, userFull.profile_photo.video_sizes);
            qy5 j = qy5.j(y, userFull.profile_photo);
            str2 = kj4.s(null, y);
            qy5Var = j;
        } else {
            qy5Var = null;
            str2 = null;
        }
        if (qy5Var != null && qy5Var.p == 2) {
            str3 = "g";
        }
        return new sd0(qy5Var2, m2, qy5Var, str, str3, str2, bitmapDrawable, userFull.user, yd0VarArr, null);
    }
}
