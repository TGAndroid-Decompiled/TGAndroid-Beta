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
public final class vga implements gt4, k5b, l5b, Continuation, l45, we, eyc, k9c, l9c, q3b, OnFailureListener, myc {
    public final byte a;

    public vga(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Bitmap.Config e() {
        return Bitmap.Config.HARDWARE;
    }

    public static Class k() {
        return ShortcutManager.class;
    }

    public static void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void b(Object obj, float f) {
        qqa qqaVar = (qqa) obj;
        qqaVar.n = f;
        qqaVar.invalidate();
    }

    @Override
    public final void d(int i, View view) {
        ((xgb) view).setColor(i);
    }

    @Override
    public final int f(View view) {
        return ((xgb) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((qqa) obj).n;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((ajb) view).a;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() == 0) {
                    return xo6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return xo6.M0(2131748441, null);
                    }
                    return xo6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = jxa.S2;
        return 0;
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override
    public final boolean mo9run() {
        return true;
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            xa0 xa0Var = (xa0) task.getResult();
            vrf vrfVar = vrf.d;
            vrfVar.F1("Crashlytics report successfully enqueued to DataTransport: " + xa0Var.b);
            File file = xa0Var.c;
            if (file.delete()) {
                vrfVar.F1("Deleted report file: " + file.getPath());
            } else {
                vrfVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 8:
                return;
            case 9:
                efVar.dismiss();
                return;
            case 10:
                efVar.dismiss();
                return;
            case 11:
                efVar.dismiss();
                return;
            case 18:
                meb.h2(new usc(6, null));
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void r(ef efVar, int i) {
    }
}
