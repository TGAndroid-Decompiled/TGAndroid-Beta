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
public final class qr4 implements e04 {
    public final Context a;
    public final pr4 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public vue h;

    public qr4(Context context, pr4 pr4Var) {
        n7f.a(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = pr4Var;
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
    public final void b(vue vueVar) {
        synchronized (this.c) {
            this.h = vueVar;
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
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new bu2("emojiCompat", (byte) 0));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.f = threadPoolExecutor2;
                this.e = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new il4(this, (byte) 9));
        }
    }

    public final bs4 d() {
        try {
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            as4 a = or4.a(context, DesugarCollections.unmodifiableList(arrayList));
            boolean z = a.c;
            if (!z) {
                bs4[] bs4VarArr = (bs4[]) a.b.get(0);
                if (bs4VarArr != null && bs4VarArr.length != 0) {
                    return bs4VarArr[0];
                }
                im4.j("fetchFonts failed (empty result)");
                return null;
            }
            im4.j(go4.n(z ? 1 : 0, "fetchFonts failed (", ")"));
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            gfc.h("provider not found", e);
            return null;
        }
    }
}
