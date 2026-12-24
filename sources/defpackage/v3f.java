package defpackage;

import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;
public final class v3f {
    public static void a() {
        throw new zzsw("Protocol message tag had invalid wire type.");
    }

    public static void b(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static void c(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void d(int i, int i2, Throwable th) {
        throw new zzdm(i, i2, th);
    }

    public static void e(int i, Object obj) {
        String obj2 = obj.toString();
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj2));
    }

    public static void f(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static void g(String str) {
        throw new zzsx(str);
    }

    public static void h(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }
}
