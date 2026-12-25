package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class k8c {
    public final String a;
    public final String b;

    public k8c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(k8c k8cVar, k8c k8cVar2) {
        if (k8cVar == k8cVar2) {
            return true;
        }
        if (k8cVar != null && k8cVar2 != null) {
            return k8cVar.equals(k8cVar2);
        }
        return false;
    }

    public static k8c c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new k8c(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new k8c(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static k8c d(String str) {
        return new k8c(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof k8c) {
            k8c k8cVar = (k8c) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = k8cVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, k8cVar.b)) {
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
