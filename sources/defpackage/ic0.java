package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class ic0 {
    public final iq5 a;
    public final iq5 b;
    public final iq5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final oc0[] i;
    public final kc0 j;

    public ic0(iq5 iq5Var, iq5 iq5Var2, iq5 iq5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, oc0[] oc0VarArr, kc0 kc0Var) {
        this.a = iq5Var;
        this.b = iq5Var2;
        this.c = iq5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = oc0VarArr;
        this.j = kc0Var;
    }

    public static ic0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, oc0... oc0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        iq5 iq5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        iq5 m = iq5.m(dgc.t0, 0, chat);
        iq5 m2 = iq5.m(dgc.t0, 1, chat);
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
            TLRPC.VideoSize y = ud4.y(1000, chatFull.chat_photo.video_sizes);
            iq5Var = iq5.j(y, chatFull.chat_photo);
            str2 = ud4.s(null, y);
        } else {
            iq5Var = null;
            str2 = null;
        }
        if (iq5Var != null && iq5Var.p == 2) {
            str3 = "g";
        }
        return new ic0(m, m2, iq5Var, str, str3, str2, bitmapDrawable, chat, oc0VarArr, null);
    }

    public static ic0 b(TLRPC.User user, int i, oc0... oc0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        iq5 m = iq5.m(dgc.t0, 0, user);
        iq5 m2 = iq5.m(dgc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new ic0(m, m2, null, str, null, null, bitmapDrawable, user, oc0VarArr, new kc0(i, or7.E0, user));
    }

    public static ic0 c(TLRPC.User user, TLRPC.UserFull userFull, oc0... oc0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        iq5 iq5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        iq5 m = iq5.m(dgc.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = iq5.i(ud4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        iq5 iq5Var2 = m;
        iq5 m2 = iq5.m(dgc.t0, 1, userFull.user);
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
            TLRPC.VideoSize y = ud4.y(1000, userFull.profile_photo.video_sizes);
            iq5 j = iq5.j(y, userFull.profile_photo);
            str2 = ud4.s(null, y);
            iq5Var = j;
        } else {
            iq5Var = null;
            str2 = null;
        }
        if (iq5Var != null && iq5Var.p == 2) {
            str3 = "g";
        }
        return new ic0(iq5Var2, m2, iq5Var, str, str3, str2, bitmapDrawable, userFull.user, oc0VarArr, null);
    }
}
