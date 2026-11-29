package defpackage;

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class ou9 implements NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, uu9, tu2, fe, xrb, yrb, toa, uoa, Continuation, fw4 {
    public final byte a;

    public static ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager d(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class e() {
        return ShortcutManager.class;
    }

    public static String g() {
        return Build.SOC_MODEL;
    }

    public static void h(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static void i(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void a(int i, View view) {
        int i2 = e0a.x;
        ((e0a) view).setTextColor(i);
    }

    @Override
    public final void accept(Object obj) {
        ((pv9) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                oz6 a = tb0.a();
                a.k0(rawQuery.getString(1));
                a.d = ep8.b(rawQuery.getInt(2));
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
    public final void b(Object obj, float f) {
        vaa vaaVar = (vaa) obj;
        vaaVar.n = f;
        vaaVar.invalidate();
    }

    @Override
    public final Object call(long j) {
        List lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection lambda$getCurrentDirection$4;
        String lambda$getMid$1;
        Boolean lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 0:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 1:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 2:
            case 5:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 3:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 4:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 6:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override
    public final int f(View view) {
        return ((e0a) view).w;
    }

    @Override
    public final float get(Object obj) {
        return ((vaa) obj).n;
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = dha.T2;
        return 0;
    }

    @Override
    public final void run(long j) {
        switch (this.a) {
            case 2:
                RtpTransceiver.lambda$stop$6(j);
                return;
            case 5:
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
            d90 d90Var = (d90) task.getResult();
            dee deeVar = dee.b;
            deeVar.h("Crashlytics report successfully enqueued to DataTransport: " + d90Var.b);
            File file = d90Var.c;
            if (file.delete()) {
                deeVar.h("Deleted report file: " + file.getPath());
            } else {
                deeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 12:
                ieVar.dismiss();
                return;
            case 13:
                ieVar.dismiss();
                return;
            case 22:
                return;
            case 23:
                ieVar.dismiss();
                return;
            case 24:
                ieVar.dismiss();
                return;
            default:
                ieVar.dismiss();
                return;
        }
    }

    public ou9(byte b) {
        this.a = b;
    }

    private final void k(ie ieVar, int i) {
    }
}
