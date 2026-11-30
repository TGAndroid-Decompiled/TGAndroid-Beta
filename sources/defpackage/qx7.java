package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class qx7 implements mt3, ohd {
    public final byte a = 0;
    public String b;

    public qx7(String str) {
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
        ContentResolver contentResolver = ofd.g.getContentResolver();
        Uri uri = vqf.a;
        synchronized (vqf.class) {
            vqf.c(contentResolver);
            obj = vqf.k;
        }
        HashMap hashMap = vqf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) vqf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = vqf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (vqf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!vqf.d.matcher(b).matches()) {
                    Log.w("Gservices", b00.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                vqf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            vqf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public qx7() {
    }
}
