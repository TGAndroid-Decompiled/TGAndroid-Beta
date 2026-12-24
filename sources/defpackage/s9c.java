package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class s9c {
    public final String a;
    public final String b;

    public s9c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(s9c s9cVar, s9c s9cVar2) {
        if (s9cVar == s9cVar2) {
            return true;
        }
        if (s9cVar != null && s9cVar2 != null) {
            return s9cVar.equals(s9cVar2);
        }
        return false;
    }

    public static s9c c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new s9c(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new s9c(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static s9c d(String str) {
        return new s9c(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof s9c) {
            s9c s9cVar = (s9c) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = s9cVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, s9cVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.a;
        if (str != null) {
            i = str.replace("️", "").hashCode();
        } else {
            i = 0;
        }
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i ^ i2;
    }
}
