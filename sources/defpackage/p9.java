package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class p9 implements Runnable {
    public final byte a;
    public final Activity b;

    public p9(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override
    public final void run() {
        Object obj;
        boolean z;
        byte b = this.a;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    Handler handler = s9.g;
                    Method method = s9.f;
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 28) {
                        activity.recreate();
                        return;
                    }
                    if (((i != 26 && i != 27) || method != null) && (s9.e != null || s9.d != null)) {
                        try {
                            Object obj2 = s9.c.get(activity);
                            if (obj2 != null && (obj = s9.b.get(activity)) != null) {
                                Application application = activity.getApplication();
                                r9 r9Var = new r9(activity);
                                application.registerActivityLifecycleCallbacks(r9Var);
                                handler.post(new mee(r9Var, obj2, (byte) 1));
                                if (i != 26 && i != 27) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    Boolean bool = Boolean.FALSE;
                                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new f25(application, r9Var, (byte) 2));
                                return;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    activity.recreate();
                    return;
                }
                return;
            case 1:
                float f = ChatActivityEnterView.s9;
                cn.O3(activity);
                return;
            case 2:
                m31.u(activity, "https://promote.telegram.org/guidelines");
                return;
            case 3:
                m31.u(activity, "https://promote.telegram.org/guidelines");
                return;
            case 4:
                m31.u(activity, "https://promote.telegram.org/guidelines");
                return;
            default:
                m31.u(activity, xo6.M0(2131744416, null));
                return;
        }
    }
}
