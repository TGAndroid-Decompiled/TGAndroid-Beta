package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class oq4 implements iz3 {
    public final Context a;
    public final nq4 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public wqe h;

    public oq4(Context context, nq4 nq4Var) {
        a3f.a(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = nq4Var;
    }

    public final void a() {
        synchronized (this.c) {
            this.h = null;
            Handler handler = this.d;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.d = null;
            ThreadPoolExecutor threadPoolExecutor = this.f;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.e = null;
            this.f = null;
        }
    }

    @Override
    public final void b(wqe wqeVar) {
        synchronized (this.c) {
            this.h = wqeVar;
        }
        c();
    }

    public final void c() {
        synchronized (this.c) {
            if (this.h == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.e;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new gt2("emojiCompat", (byte) 0));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.f = threadPoolExecutor2;
                this.e = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new vl4(this, (byte) 8));
        }
    }

    public final zq4 d() {
        try {
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            yq4 a = mq4.a(context, DesugarCollections.unmodifiableList(arrayList));
            boolean z = a.c;
            if (!z) {
                zq4[] zq4VarArr = (zq4[]) a.b.get(0);
                if (zq4VarArr != null && zq4VarArr.length != 0) {
                    return zq4VarArr[0];
                }
                el4.i("fetchFonts failed (empty result)");
                return null;
            }
            el4.i(jg4.n(z ? 1 : 0, "fetchFonts failed (", ")"));
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            rkc.f("provider not found", e);
            return null;
        }
    }
}
