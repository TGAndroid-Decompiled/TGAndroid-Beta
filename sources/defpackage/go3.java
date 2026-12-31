package defpackage;

import android.text.TextUtils;
public final class go3 {
    public final String a;
    public final String b;
    public final String c;

    public go3(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.isEmpty() ? str : zo6.o(str, "/", str2);
    }

    public final boolean a() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b) && TextUtils.isEmpty(this.c)) {
            return true;
        }
        return false;
    }

    public go3(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
