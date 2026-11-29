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
public final class je4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public je4(Context context, wqb wqbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        Paint paint = new Paint();
        this.b = paint;
        this.e = new Paint();
        this.f = new SparseArray();
        this.g = new HashMap();
        textPaint.setTextSize(hm.L(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(hm.o());
        Drawable mutate = context.getDrawable(2131232566).mutate();
        this.c = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231188).mutate();
        this.d = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(brb.v0(brb.Ci, wqbVar));
    }

    public static synchronized void c(File file) {
        synchronized (je4.class) {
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
        wqb wqbVar = (wqb) this.d;
        Context context = (Context) this.b;
        if (!z) {
            this.f = null;
            v31 v31Var = (v31) this.g;
            if (v31Var != null) {
                v31Var.b();
                this.g = null;
                return;
            }
            return;
        }
        if (((p31) this.f) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            p31 p31Var = new p31(context, wqbVar);
            this.f = p31Var;
            p31Var.a.setAutoRepeat(true);
            ((p31) this.f).a.f(2131624005, 32, 32, null);
            ((p31) this.f).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((p31) this.f).b.setText(nd6.a0(null, null, 2131744333, (String) this.a));
            t31 t31Var = new t31(wqbVar, context, true);
            t31Var.b = new vs0(this, (byte) 23);
            ((p31) this.f).setButton(t31Var);
            this.g = v31.f((FrameLayout) this.c, (p31) this.f, -1);
        }
        if (j2 > 0) {
            ((p31) this.f).c.c(nd6.a0(null, null, 2131744332, hm.i0(Math.min(j, j2), false, false), hm.i0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((v31) this.g).k(true);
        }
    }

    public je4(String str, je4 je4Var, oz6 oz6Var) {
        this.d = new bj4(this, false);
        this.e = new bj4(this, true);
        this.f = new rd9((byte) 1);
        this.g = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new uh7(je4Var);
        this.c = oz6Var;
    }

    public je4(Context context, FrameLayout frameLayout, wqb wqbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = wqbVar;
        this.a = str;
        this.e = runnable;
    }
}
