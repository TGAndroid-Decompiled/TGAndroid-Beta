package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
public final class gx5 implements pag {
    public String a;

    public gx5(String str) {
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
            yl7.j(e);
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = p8g.g.getContentResolver();
        Uri uri = qji.a;
        synchronized (qji.class) {
            qji.c(contentResolver);
            obj = qji.k;
        }
        HashMap hashMap = qji.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) qji.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = qji.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (qji.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!qji.d.matcher(b).matches()) {
                    Log.w("Gservices", h50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                qji.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            qji.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public gx5(String str, boolean z) {
        this.a = str;
    }
}
