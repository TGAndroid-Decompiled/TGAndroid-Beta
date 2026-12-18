package defpackage;

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;
public final class ffa implements as4, o3b, p3b, Continuation, h35, wd, svc, j7c, k7c, c2b, OnFailureListener, awc {
    public final byte a;

    public ffa(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class h() {
        return ShortcutManager.class;
    }

    public static void l(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void n(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void o(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void b(Object obj, float f) {
        zoa zoaVar = (zoa) obj;
        zoaVar.n = f;
        zoaVar.invalidate();
    }

    @Override
    public final void d(int i, View view) {
        ((zeb) view).setColor(i);
    }

    @Override
    public final int f(View view) {
        return ((zeb) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((zoa) obj).n;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() == 0) {
                    return on6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return on6.M0(2131748487, null);
                    }
                    return on6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView j(View view) {
        return ((chb) view).a;
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        int i = tva.S2;
        return 0;
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 8:
                return;
            case 9:
                eeVar.dismiss();
                return;
            case 10:
                eeVar.dismiss();
                return;
            case 11:
                eeVar.dismiss();
                return;
            case 18:
                pcb.e2(new mqc(6, null));
                return;
            default:
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final boolean mo23run() {
        return true;
    }

    @Override
    public final void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            x90 x90Var = (x90) task.getResult();
            ipf ipfVar = ipf.d;
            ipfVar.F1("Crashlytics report successfully enqueued to DataTransport: " + x90Var.b);
            File file = x90Var.c;
            if (file.delete()) {
                ipfVar.F1("Deleted report file: " + file.getPath());
            } else {
                ipfVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public ffa(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void q(ee eeVar, int i) {
    }
}
