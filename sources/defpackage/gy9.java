package defpackage;

import android.app.ApplicationExitInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.voip.NativeInstance;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class gy9 implements hy9, NativeInstance.AudioLevelsCallback, eb4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, y0a, ew2, vd, bzb, czb, go4, qva, rva {
    public final byte a;

    public gy9(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static void d(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override
    public final void a(int i) {
        ay9 ay9Var;
        switch (this.a) {
            case 0:
                ssd.c.b(zx9.values()[i]);
                return;
            case 1:
                j74 j74Var = ssd.d;
                if (i == 0) {
                    ay9Var = ay9.FPS_30;
                } else {
                    ay9Var = ay9.FPS_60;
                }
                j74Var.b(ay9Var);
                return;
            default:
                tx5 tx5Var = ssd.e;
                int i2 = iy9.d[i];
                synchronized (tx5Var) {
                    tx5Var.b = i2;
                    tx5Var.a = true;
                    fla.a.edit().putInt("round_video_video_bitrate", i2).apply();
                }
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((t1a) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                v37 a = cc0.a();
                a.k0(rawQuery.getString(1));
                a.d = nv8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                if (string == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(string, 0);
                }
                a.c = decode;
                arrayList.add(a.r());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override
    public final void b(Object obj, float f) {
        cha chaVar = (cha) obj;
        chaVar.n = f;
        chaVar.invalidate();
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
            case 5:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 6:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 7:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 8:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 9:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 10:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 11:
            case 14:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 12:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 13:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 15:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override
    public final void e(int i, View view) {
        int i2 = g6a.x;
        ((g6a) view).setTextColor(i);
    }

    @Override
    public final bb4[] f(Uri uri, Map map) {
        return new bb4[]{new ef3()};
    }

    @Override
    public final int g(View view) {
        return ((g6a) view).w;
    }

    @Override
    public final float get(Object obj) {
        return ((cha) obj).n;
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 21:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        switch (this.a) {
            case 11:
                RtpTransceiver.lambda$stop$6(j);
                return;
            case 14:
                RtpTransceiver.lambda$stopInternal$8(j);
                return;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                return;
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }

    @Override
    public final boolean run() {
        return true;
    }
}
