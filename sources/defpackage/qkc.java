package defpackage;

import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.a;
public final class qkc implements md, y1d {
    public final byte a;

    public static AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void c() {
        throw new ClassCastException();
    }

    public static void d(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void e(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void f(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void g(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 4:
                pdVar.dismiss();
                return;
            default:
                pdVar.dismiss();
                return;
        }
    }
}
