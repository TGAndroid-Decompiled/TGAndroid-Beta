package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class vk9 implements qnd {
    public final byte a;
    public final String b;

    public vk9(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = qld.g.getContentResolver();
        Uri uri = wwf.a;
        synchronized (wwf.class) {
            wwf.c(contentResolver);
            obj = wwf.k;
        }
        HashMap hashMap = wwf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) wwf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = wwf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (wwf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!wwf.d.matcher(b).matches()) {
                    Log.w("Gservices", o40.k("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                wwf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            wwf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
