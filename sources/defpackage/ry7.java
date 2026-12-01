package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class ry7 implements gu3, oid {
    public final byte a = 0;
    public String b;

    public ry7(String str) {
        this.b = str;
    }

    @Override
    public final int a(int i) {
        return -1;
    }

    @Override
    public final boolean b(int i) {
        return false;
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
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
        ContentResolver contentResolver = ogd.g.getContentResolver();
        Uri uri = urf.a;
        synchronized (urf.class) {
            urf.c(contentResolver);
            obj = urf.k;
        }
        HashMap hashMap = urf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) urf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = urf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (urf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!urf.d.matcher(b).matches()) {
                    Log.w("Gservices", m00.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                urf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            urf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public ry7() {
    }
}
