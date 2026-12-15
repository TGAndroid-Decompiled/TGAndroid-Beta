package defpackage;

import android.content.pm.ShortcutManager;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class jja implements Continuation, dz4, vd, rmc, bzb, czb, fua, OnFailureListener, zmc, Vector.TLDeserializer {
    public final byte a;

    public jja(byte b) {
        this.a = b;
    }

    public static ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class c() {
        return ShortcutManager.class;
    }

    public static void j(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void k(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return hua.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void e(int i, View view) {
        ((c7b) view).setColor(i);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 11:
                if (num.intValue() == 0) {
                    return hi6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return hi6.M0(2131748523, null);
                    }
                    return hi6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final int g(View view) {
        return ((c7b) view).y;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((g9b) view).a;
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        int i = tna.P2;
        return 0;
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 3:
                return;
            case 4:
                deVar.dismiss();
                return;
            case 5:
                deVar.dismiss();
                return;
            case 6:
                deVar.dismiss();
                return;
            case 13:
                s4b.d2(new thc(6, null));
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        ps9.d(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            m90 m90Var = (m90) task.getResult();
            ule uleVar = ule.b;
            uleVar.h("Crashlytics report successfully enqueued to DataTransport: " + m90Var.b);
            File file = m90Var.c;
            if (file.delete()) {
                uleVar.h("Deleted report file: " + file.getPath());
            } else {
                uleVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void m(de deVar, int i) {
    }
}
