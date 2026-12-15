package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class jzb {
    public final String a;
    public final String b;

    public jzb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(jzb jzbVar, jzb jzbVar2) {
        if (jzbVar == jzbVar2) {
            return true;
        }
        if (jzbVar != null && jzbVar2 != null) {
            return jzbVar.equals(jzbVar2);
        }
        return false;
    }

    public static jzb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new jzb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new jzb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static jzb d(String str) {
        return new jzb(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof jzb) {
            jzb jzbVar = (jzb) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = jzbVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, jzbVar.b)) {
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
