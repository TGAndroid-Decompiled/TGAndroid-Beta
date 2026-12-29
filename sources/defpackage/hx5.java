package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
public final class hx5 implements jeg {
    public String a;

    public hx5(String str) {
        str.getClass();
        this.a = str;
    }

    public static CharSequence b(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(b(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    sb.append(b(it.next()));
                }
            }
        } catch (IOException e) {
            dn7.j(e);
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = jcg.g.getContentResolver();
        Uri uri = kni.a;
        synchronized (kni.class) {
            kni.c(contentResolver);
            obj = kni.k;
        }
        HashMap hashMap = kni.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) kni.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = kni.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (kni.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!kni.d.matcher(b).matches()) {
                    Log.w("Gservices", h50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                kni.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            kni.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public hx5(String str, boolean z) {
        this.a = str;
    }
}
