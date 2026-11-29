package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class tw7 implements hu3, igd {
    public final byte a = 0;
    public String b;

    public tw7(String str) {
        this.b = str;
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override
    public final int h(int i) {
        return -1;
    }

    @Override
    public final boolean i(int i) {
        return false;
    }

    @Override
    public final int length() {
        return this.b.length();
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = ied.g.getContentResolver();
        Uri uri = ppf.a;
        synchronized (ppf.class) {
            ppf.c(contentResolver);
            obj = ppf.k;
        }
        HashMap hashMap = ppf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) ppf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = ppf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (ppf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!ppf.d.matcher(b).matches()) {
                    Log.w("Gservices", b10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                ppf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            ppf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public tw7() {
    }
}
