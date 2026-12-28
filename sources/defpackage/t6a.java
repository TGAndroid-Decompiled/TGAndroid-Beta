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
public final class t6a implements bp4, cua, dua, Continuation, f05, re, x7f, zje, ake, ksa, OnFailureListener, f8f {
    public final byte a;

    public t6a(byte b) {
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

    public static void o(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void p(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void b(int i, View view) {
        ((n5b) view).setColor(i);
    }

    @Override
    public final void c(Object obj, float f) {
        fga fgaVar = (fga) obj;
        fgaVar.n = f;
        fgaVar.invalidate();
    }

    @Override
    public final int f(View view) {
        return ((n5b) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((fga) obj).n;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() == 0) {
                    return ki6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return ki6.M0(2131748444, null);
                    }
                    return ki6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((p7b) view).a;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = rma.S2;
        return 0;
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override
    public final boolean run() {
        return true;
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            fa0 fa0Var = (fa0) task.getResult();
            k1i k1iVar = k1i.d;
            k1iVar.h("Crashlytics report successfully enqueued to DataTransport: " + fa0Var.b);
            File file = fa0Var.c;
            if (file.delete()) {
                k1iVar.h("Deleted report file: " + file.getPath());
            } else {
                k1iVar.k("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 8:
                return;
            case 9:
                zeVar.dismiss();
                return;
            case 10:
                zeVar.dismiss();
                return;
            case 11:
                zeVar.dismiss();
                return;
            case 18:
                c3b.h2(new q2f(6, null));
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    public t6a(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void r(ze zeVar, int i) {
    }
}
