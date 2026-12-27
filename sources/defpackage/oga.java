package defpackage;

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;
public final class oga implements zs4, d5b, e5b, Continuation, g45, ve, khe, nsd, osd, i3b, OnFailureListener, she {
    public final byte a;

    public oga(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Bitmap.Config f() {
        return Bitmap.Config.HARDWARE;
    }

    public static Class l() {
        return ShortcutManager.class;
    }

    public static void p(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void q(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void r(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void b(Object obj, float f) {
        iqa iqaVar = (iqa) obj;
        iqaVar.n = f;
        iqaVar.invalidate();
    }

    @Override
    public final void d(int i, View view) {
        ((rgb) view).setColor(i);
    }

    @Override
    public final int e(View view) {
        return ((rgb) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((iqa) obj).n;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() == 0) {
                    return qo6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return qo6.M0(2131748444, null);
                    }
                    return qo6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((tib) view).a;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = bxa.S2;
        return 0;
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 8:
                return;
            case 9:
                dfVar.dismiss();
                return;
            case 10:
                dfVar.dismiss();
                return;
            case 11:
                dfVar.dismiss();
                return;
            case 18:
                geb.h2(new ybe(6, null));
                return;
            default:
                dfVar.dismiss();
                return;
        }
    }

    @Override
    public final boolean run() {
        return true;
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            va0 va0Var = (va0) task.getResult();
            bbh bbhVar = bbh.d;
            bbhVar.D1("Crashlytics report successfully enqueued to DataTransport: " + va0Var.b);
            File file = va0Var.c;
            if (file.delete()) {
                bbhVar.D1("Deleted report file: " + file.getPath());
            } else {
                bbhVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public oga(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void s(df dfVar, int i) {
    }
}
