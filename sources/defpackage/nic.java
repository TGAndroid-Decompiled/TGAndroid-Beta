package defpackage;

import android.graphics.Bitmap;
import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class nic implements Vector.TLDeserializer, ed, jk0, d1d {
    public final byte a;

    public nic(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration c(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void d() {
        throw new ClassCastException();
    }

    public static void e(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void f(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void g(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void h(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final Object a(Bitmap bitmap) {
        int i = 0;
        switch (this.a) {
            case 6:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap E = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    E.setHasAlpha(false);
                    return E;
                }
                return null;
            case 7:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    i = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    break;
                }
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    i = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    break;
                }
                break;
        }
        return Integer.valueOf(i);
    }

    @Override
    public final InputStream b() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.Int.TLDeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 5:
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                return;
        }
    }
}
