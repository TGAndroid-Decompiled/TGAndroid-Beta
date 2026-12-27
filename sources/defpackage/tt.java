package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class tt implements Application.ActivityLifecycleCallbacks {
    public static tt f;
    public int a;
    public boolean b = true;
    public long c = 0;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final ArrayList e = new ArrayList();

    public tt(a aVar) {
        f = this;
        aVar.registerActivityLifecycleCallbacks(this);
    }

    public final void a(Activity activity) {
        int i = this.a + 1;
        this.a = i;
        if (i == 1) {
            if (SystemClock.elapsedRealtime() - this.c < 200) {
                this.b = false;
            }
            if (a41.a) {
                mk4.b("switch to foreground");
            }
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ((ax4) it.next()).b();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void b(Activity activity) {
        int i = this.a - 1;
        this.a = i;
        if (i == 0) {
            this.c = SystemClock.elapsedRealtime();
            this.b = true;
            if (a41.a) {
                mk4.b("switch to background");
            }
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ((ax4) it.next()).a();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void c(Activity activity) {
        ArrayList arrayList = this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Activity activity2 = (Activity) ((WeakReference) arrayList.get(size)).get();
            if (activity2 == null || activity2 == activity) {
                arrayList.remove(size);
            }
        }
    }

    @Override
    public final void onActivityDestroyed(Activity activity) {
        c(activity);
    }

    @Override
    public final void onActivityPaused(Activity activity) {
        c(activity);
    }

    @Override
    public final void onActivityResumed(Activity activity) {
        c(activity);
        this.e.add(new WeakReference(activity));
    }

    @Override
    public final void onActivityStarted(Activity activity) {
        boolean z;
        int max;
        if (this.a == 0) {
            z = true;
        } else {
            z = false;
        }
        a(activity);
        if (z) {
            a.c(true);
            long j = c4b.b0;
            if (j == 0) {
                max = -1;
            } else {
                max = (int) Math.max(0L, (SystemClock.elapsedRealtime() - j) / 1000);
            }
            for (int i = 0; i < 4; i++) {
                if (mfe.h(i).o()) {
                    Utilities.d.b(new xr7(c4b.n(i), max, (byte) 22));
                }
            }
        }
    }

    @Override
    public final void onActivityStopped(Activity activity) {
        boolean z;
        if (this.a == 0) {
            z = true;
        } else {
            z = false;
        }
        b(activity);
        if (!z && this.a == 0) {
            c4b.b0 = SystemClock.elapsedRealtime();
            for (int i = 0; i < 4; i++) {
                if (mfe.h(i).o()) {
                    Utilities.d.b(new y3b(c4b.n(i), (byte) 9));
                }
            }
        }
    }

    @Override
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
