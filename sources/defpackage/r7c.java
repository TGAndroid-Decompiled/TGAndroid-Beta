package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class r7c {
    public final String a;
    public final String b;

    public r7c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(r7c r7cVar, r7c r7cVar2) {
        if (r7cVar == r7cVar2) {
            return true;
        }
        if (r7cVar != null && r7cVar2 != null) {
            return r7cVar.equals(r7cVar2);
        }
        return false;
    }

    public static r7c c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new r7c(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new r7c(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static r7c d(String str) {
        return new r7c(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof r7c) {
            r7c r7cVar = (r7c) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = r7cVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, r7cVar.b)) {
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
