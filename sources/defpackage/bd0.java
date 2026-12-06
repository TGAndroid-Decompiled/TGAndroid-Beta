package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class bd0 {
    public final sr5 a;
    public final sr5 b;
    public final sr5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final hd0[] i;
    public final dd0 j;

    public bd0(sr5 sr5Var, sr5 sr5Var2, sr5 sr5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, hd0[] hd0VarArr, dd0 dd0Var) {
        this.a = sr5Var;
        this.b = sr5Var2;
        this.c = sr5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = hd0VarArr;
        this.j = dd0Var;
    }

    public static bd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, hd0... hd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        sr5 sr5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        sr5 m = sr5.m(uic.t0, 0, chat);
        sr5 m2 = sr5.m(uic.t0, 1, chat);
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
            TLRPC.VideoSize y = df4.y(1000, chatFull.chat_photo.video_sizes);
            sr5Var = sr5.j(y, chatFull.chat_photo);
            str2 = df4.s(null, y);
        } else {
            sr5Var = null;
            str2 = null;
        }
        if (sr5Var != null && sr5Var.p == 2) {
            str3 = "g";
        }
        return new bd0(m, m2, sr5Var, str, str3, str2, bitmapDrawable, chat, hd0VarArr, null);
    }

    public static bd0 b(TLRPC.User user, int i, hd0... hd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        sr5 m = sr5.m(uic.t0, 0, user);
        sr5 m2 = sr5.m(uic.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new bd0(m, m2, null, str, null, null, bitmapDrawable, user, hd0VarArr, new dd0(i, yt7.G0, user));
    }

    public static bd0 c(TLRPC.User user, TLRPC.UserFull userFull, hd0... hd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        sr5 sr5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        sr5 m = sr5.m(uic.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = sr5.i(df4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        sr5 sr5Var2 = m;
        sr5 m2 = sr5.m(uic.t0, 1, userFull.user);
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
            TLRPC.VideoSize y = df4.y(1000, userFull.profile_photo.video_sizes);
            sr5 j = sr5.j(y, userFull.profile_photo);
            str2 = df4.s(null, y);
            sr5Var = j;
        } else {
            sr5Var = null;
            str2 = null;
        }
        if (sr5Var != null && sr5Var.p == 2) {
            str3 = "g";
        }
        return new bd0(sr5Var2, m2, sr5Var, str, str3, str2, bitmapDrawable, userFull.user, hd0VarArr, null);
    }
}
