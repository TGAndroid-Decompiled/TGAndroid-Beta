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
public final class qba implements fpa, gpa, Continuation, qx4, te, sjf, yve, zve, mna, OnFailureListener, akf {
    public final byte a;

    public qba(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager d(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Bitmap.Config e() {
        return Bitmap.Config.HARDWARE;
    }

    public static Class l() {
        return ShortcutManager.class;
    }

    public static void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void p(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void b(int i, View view) {
        ((k0b) view).setColor(i);
    }

    @Override
    public final void c(Object obj, float f) {
        sba sbaVar = (sba) obj;
        sbaVar.n = f;
        sbaVar.invalidate();
    }

    @Override
    public final int f(View view) {
        return ((k0b) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((sba) obj).n;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 15:
                if (num.intValue() == 0) {
                    return rf6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return rf6.M0(2131748441, null);
                    }
                    return rf6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((k2b) view).a;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = bia.S2;
        return 0;
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 7:
                return;
            case 8:
                bfVar.dismiss();
                return;
            case 9:
                bfVar.dismiss();
                return;
            case 10:
                bfVar.dismiss();
                return;
            case 17:
                zxa.i2(new nef(6, null));
                return;
            default:
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            aa0 aa0Var = (aa0) task.getResult();
            qci qciVar = qci.d;
            qciVar.g("Crashlytics report successfully enqueued to DataTransport: " + aa0Var.b);
            File file = aa0Var.c;
            if (file.delete()) {
                qciVar.g("Deleted report file: " + file.getPath());
            } else {
                qciVar.j("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public qba(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void r(bf bfVar, int i) {
    }
}
