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
public final class ila implements Continuation, kz4, vd, wpc, o1c, p1c, zva, OnFailureListener, eqc, Vector.TLDeserializer {
    public final byte a;

    public ila(byte b) {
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

    public static void l(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void m(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void d(int i, View view) {
        ((z8b) view).setColor(i);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return TLRPC.TL_contactStatus.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_langPackLanguage.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_factCheck.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_readParticipantDate.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int e(View view) {
        return ((z8b) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        return ((cbb) view).a;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 11:
                if (num.intValue() == 0) {
                    return wi6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return wi6.M0(2131748474, null);
                    }
                    return wi6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = tpa.P2;
        return 0;
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            m90 m90Var = (m90) task.getResult();
            gpe gpeVar = gpe.b;
            gpeVar.h("Crashlytics report successfully enqueued to DataTransport: " + m90Var.b);
            File file = m90Var.c;
            if (file.delete()) {
                gpeVar.h("Deleted report file: " + file.getPath());
            } else {
                gpeVar.m("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(de deVar, int i) {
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
                o6b.h2(new lkc(6, null));
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void n(de deVar, int i) {
    }
}
