package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicMarkableReference;
public final class ce4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public ce4(Context context, kqb kqbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        Paint paint = new Paint();
        this.b = paint;
        this.e = new Paint();
        this.f = new SparseArray();
        this.g = new HashMap();
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(gl.o());
        Drawable mutate = context.getDrawable(2131232568).mutate();
        this.c = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231190).mutate();
        this.d = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(pqb.v0(pqb.Ci, kqbVar));
    }

    public static synchronized void c(File file) {
        synchronized (ce4.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        if (objArr == null) {
            return Collections.EMPTY_LIST;
        }
        return Arrays.asList(objArr);
    }

    public final void a(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File b(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public final void f(long j, long j2, boolean z) {
        boolean z2;
        kqb kqbVar = (kqb) this.d;
        Context context = (Context) this.b;
        if (!z) {
            this.f = null;
            w21 w21Var = (w21) this.g;
            if (w21Var != null) {
                w21Var.b();
                this.g = null;
                return;
            }
            return;
        }
        if (((q21) this.f) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            q21 q21Var = new q21(context, kqbVar);
            this.f = q21Var;
            q21Var.a.setAutoRepeat(true);
            ((q21) this.f).a.f(2131624005, 32, 32, null);
            ((q21) this.f).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((q21) this.f).b.setText(sc6.a0(null, null, 2131744357, (String) this.a));
            u21 u21Var = new u21(kqbVar, context, true);
            u21Var.b = new fv0(this, (byte) 21);
            ((q21) this.f).setButton(u21Var);
            this.g = w21.f((FrameLayout) this.c, (q21) this.f, -1);
        }
        if (j2 > 0) {
            ((q21) this.f).c.c(sc6.a0(null, null, 2131744356, gl.j0(Math.min(j, j2), false, false), gl.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((w21) this.g).k(true);
        }
    }

    public ce4(String str, ce4 ce4Var, vy6 vy6Var) {
        this.d = new si4(this, false);
        this.e = new si4(this, true);
        this.f = new yh2((byte) 3);
        this.g = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new yg7(ce4Var);
        this.c = vy6Var;
    }

    public ce4(Context context, FrameLayout frameLayout, kqb kqbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = kqbVar;
        this.a = str;
        this.e = runnable;
    }
}
