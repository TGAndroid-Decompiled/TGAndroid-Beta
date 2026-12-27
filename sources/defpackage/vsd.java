package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class vsd {
    public final String a;
    public final String b;

    public vsd(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(vsd vsdVar, vsd vsdVar2) {
        if (vsdVar == vsdVar2) {
            return true;
        }
        if (vsdVar != null && vsdVar2 != null) {
            return vsdVar.equals(vsdVar2);
        }
        return false;
    }

    public static vsd c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new vsd(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new vsd(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static vsd d(String str) {
        return new vsd(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof vsd) {
            vsd vsdVar = (vsd) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = vsdVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, vsdVar.b)) {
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
