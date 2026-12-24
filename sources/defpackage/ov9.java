package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class ov9 implements Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, wf4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, baa, ny2, we, k9c, l9c {
    public final byte a;

    public ov9(byte b) {
        this.a = b;
    }

    public static CameraCharacteristics.Key a() {
        return CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
    }

    public static void b(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    public static void c(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override
    public final void accept(Object obj) {
        ((yaa) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                bb7 a = nd0.a();
                a.r0(rawQuery.getString(1));
                a.d = w39.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                if (string == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(string, 0);
                }
                a.c = decode;
                arrayList.add(a.o());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override
    public final Object call(long j) {
        RtpParameters lambda$getParameters$0;
        String lambda$id$1;
        String lambda$id$6;
        RtpParameters lambda$getParameters$5;
        List lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection lambda$getCurrentDirection$4;
        String lambda$getMid$1;
        Boolean lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 10:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 11:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 12:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 13:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 14:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 15:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 16:
            case 19:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 17:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 18:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 20:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override
    public final void d(int i, View view) {
        int i2 = pfa.x;
        ((pfa) view).setTextColor(i);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final tf4[] e(Uri uri, Map map) {
        return new tf4[]{new ci3()};
    }

    @Override
    public final int f(View view) {
        return ((pfa) view).w;
    }

    @Override
    public final void run(long j) {
        switch (this.a) {
            case 16:
                RtpTransceiver.lambda$stop$6(j);
                return;
            case 19:
                RtpTransceiver.lambda$stopInternal$8(j);
                return;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 26:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
