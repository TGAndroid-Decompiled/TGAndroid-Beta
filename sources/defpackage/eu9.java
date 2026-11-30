package defpackage;

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpTransceiver;
public final class eu9 implements NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ku9, xt2, ed, krb, lrb, loa, moa, Continuation, kv4, afc {
    public final byte a;

    public eu9(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class g() {
        return ShortcutManager.class;
    }

    public static void k(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void accept(Object obj) {
        ((fv9) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                vy6 a = ta0.a();
                a.o0(rawQuery.getString(1));
                a.d = vo8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                if (string == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(string, 0);
                }
                a.c = decode;
                arrayList.add(a.t());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override
    public final void b(Object obj, float f) {
        paa paaVar = (paa) obj;
        paaVar.n = f;
        paaVar.invalidate();
    }

    @Override
    public final Object call(long j) {
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 0:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
        }
    }

    @Override
    public final void d(int i, View view) {
        switch (this.a) {
            case 9:
                int i2 = wz9.x;
                ((wz9) view).setTextColor(i);
                return;
            default:
                ((vza) view).setColor(i);
                return;
        }
    }

    @Override
    public final int f(View view) {
        switch (this.a) {
            case 8:
                return ((wz9) view).w;
            default:
                return ((vza) view).y;
        }
    }

    @Override
    public final float get(Object obj) {
        return ((paa) obj).n;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return sc6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = xga.T2;
        return 0;
    }

    @Override
    public final void run(long j) {
        RtpTransceiver.lambda$stopStandard$9(j);
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            d80 d80Var = (d80) task.getResult();
            pde pdeVar = pde.b;
            pdeVar.f("Crashlytics report successfully enqueued to DataTransport: " + d80Var.b);
            File file = d80Var.c;
            if (file.delete()) {
                pdeVar.f("Deleted report file: " + file.getPath());
            } else {
                pdeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 6:
                hdVar.dismiss();
                return;
            case 7:
                hdVar.dismiss();
                return;
            case 16:
                return;
            case 17:
                hdVar.dismiss();
                return;
            case 18:
                hdVar.dismiss();
                return;
            case 19:
                hdVar.dismiss();
                return;
            default:
                kxa.h2(new gac(6, null));
                return;
        }
    }

    private final void m(hd hdVar, int i) {
    }
}
