package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class mxb {
    public final String a;
    public final String b;

    public mxb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(mxb mxbVar, mxb mxbVar2) {
        if (mxbVar == mxbVar2) {
            return true;
        }
        if (mxbVar != null && mxbVar2 != null) {
            return mxbVar.equals(mxbVar2);
        }
        return false;
    }

    public static mxb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new mxb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        return new mxb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
    }

    public static mxb d(String str) {
        return new mxb(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof mxb) {
            mxb mxbVar = (mxb) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = mxbVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, mxbVar.b)) {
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
