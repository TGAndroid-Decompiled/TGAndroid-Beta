package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class se0 {
    public final tz5 a;
    public final tz5 b;
    public final tz5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ye0[] i;
    public final ue0 j;

    public se0(tz5 tz5Var, tz5 tz5Var2, tz5 tz5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ye0[] ye0VarArr, ue0 ue0Var) {
        this.a = tz5Var;
        this.b = tz5Var2;
        this.c = tz5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ye0VarArr;
        this.j = ue0Var;
    }

    public static se0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, ye0... ye0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        tz5 tz5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        tz5 m = tz5.m(yuc.w0, 0, chat);
        tz5 m2 = tz5.m(yuc.w0, 1, chat);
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
            TLRPC.VideoSize z = mk4.z(1000, chatFull.chat_photo.video_sizes);
            tz5Var = tz5.j(z, chatFull.chat_photo);
            str2 = mk4.t(null, z);
        } else {
            tz5Var = null;
            str2 = null;
        }
        if (tz5Var != null && tz5Var.p == 2) {
            str3 = "g";
        }
        return new se0(m, m2, tz5Var, str, str3, str2, bitmapDrawable, chat, ye0VarArr, null);
    }

    public static se0 b(TLRPC.User user, int i, ye0... ye0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        tz5 m = tz5.m(yuc.w0, 0, user);
        tz5 m2 = tz5.m(yuc.w0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new se0(m, m2, null, str, null, null, bitmapDrawable, user, ye0VarArr, new ue0(i, v28.G0, user));
    }

    public static se0 c(TLRPC.User user, TLRPC.UserFull userFull, ye0... ye0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        tz5 tz5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        tz5 m = tz5.m(yuc.w0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = tz5.i(mk4.y(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        tz5 tz5Var2 = m;
        tz5 m2 = tz5.m(yuc.w0, 1, userFull.user);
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
            TLRPC.VideoSize z = mk4.z(1000, userFull.profile_photo.video_sizes);
            tz5 j = tz5.j(z, userFull.profile_photo);
            str2 = mk4.t(null, z);
            tz5Var = j;
        } else {
            tz5Var = null;
            str2 = null;
        }
        if (tz5Var != null && tz5Var.p == 2) {
            str3 = "g";
        }
        return new se0(tz5Var2, m2, tz5Var, str, str3, str2, bitmapDrawable, userFull.user, ye0VarArr, null);
    }
}
