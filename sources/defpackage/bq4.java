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
public final class bq4 implements lz3 {
    public final Context a;
    public final aq4 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public svh g;

    public bq4(Context context, aq4 aq4Var) {
        e7i.a(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = aq4Var;
    }

    @Override
    public final void a(svh svhVar) {
        synchronized (this.c) {
            this.g = svhVar;
        }
        c();
    }

    public final void b() {
        synchronized (this.c) {
            this.g = null;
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

    public final void c() {
        synchronized (this.c) {
            if (this.g == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.e;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new yr2("emojiCompat", (byte) 0));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.f = threadPoolExecutor2;
                this.e = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new lj4(this, (byte) 11));
        }
    }

    public final mq4 d() {
        try {
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            lq4 a = zp4.a(context, DesugarCollections.unmodifiableList(arrayList));
            boolean z = a.c;
            if (!z) {
                mq4[] mq4VarArr = (mq4[]) a.b.get(0);
                if (mq4VarArr != null && mq4VarArr.length != 0) {
                    return mq4VarArr[0];
                }
                tk4.h("fetchFonts failed (empty result)");
                return null;
            }
            tk4.h(of4.q(z ? 1 : 0, "fetchFonts failed (", ")"));
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            v8f.h("provider not found", e);
            return null;
        }
    }
}
