package defpackage;

import android.app.ApplicationExitInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class bv9 implements s84, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, sv9, xt2, fd, ssb, tsb, spa, tpa, Continuation, fw4 {
    public final byte a;

    public static ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static void g(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override
    public final void a(int i, View view) {
        int i2 = d1a.x;
        ((d1a) view).setTextColor(i);
    }

    @Override
    public final void accept(Object obj) {
        ((nw9) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                wz6 a = ta0.a();
                a.k0(rawQuery.getString(1));
                a.d = dq8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                if (string == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(string, 0);
                }
                a.c = decode;
                arrayList.add(a.u());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override
    public final p84[] b(Uri uri, Map map) {
        return new p84[]{new uc3()};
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
            case 1:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 2:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 3:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 4:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 5:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 6:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 7:
            case 10:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 8:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 9:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 11:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override
    public final void d(Object obj, float f) {
        vba vbaVar = (vba) obj;
        vbaVar.n = f;
        vbaVar.invalidate();
    }

    @Override
    public final int e(View view) {
        return ((d1a) view).w;
    }

    @Override
    public final float get(Object obj) {
        return ((vba) obj).n;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = dia.T2;
        return 0;
    }

    @Override
    public final void run(long j) {
        switch (this.a) {
            case 7:
                RtpTransceiver.lambda$stop$6(j);
                return;
            case 10:
                RtpTransceiver.lambda$stopInternal$8(j);
                return;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            d80 d80Var = (d80) task.getResult();
            jfe jfeVar = jfe.b;
            jfeVar.g("Crashlytics report successfully enqueued to DataTransport: " + d80Var.b);
            File file = d80Var.c;
            if (file.delete()) {
                jfeVar.g("Deleted report file: " + file.getPath());
            } else {
                jfeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 17:
                idVar.dismiss();
                return;
            case 18:
                idVar.dismiss();
                return;
            case 27:
                return;
            case 28:
                idVar.dismiss();
                return;
            default:
                idVar.dismiss();
                return;
        }
    }

    public bv9(byte b) {
        this.a = b;
    }

    private final void h(id idVar, int i) {
    }
}
