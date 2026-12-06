package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class o9 implements Runnable {
    public final byte a;
    public final Activity b;

    public o9(Activity activity, byte b) {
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
                    Handler handler = r9.g;
                    Method method = r9.f;
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 28) {
                        activity.recreate();
                        return;
                    }
                    if (((i != 26 && i != 27) || method != null) && (r9.e != null || r9.d != null)) {
                        try {
                            Object obj2 = r9.c.get(activity);
                            if (obj2 != null && (obj = r9.b.get(activity)) != null) {
                                Application application = activity.getApplication();
                                q9 q9Var = new q9(activity);
                                application.registerActivityLifecycleCallbacks(q9Var);
                                handler.post(new xyd(q9Var, obj2, (byte) 1));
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
                                handler.post(new dw4(application, q9Var, (byte) 2));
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
                int i2 = ChatActivityEnterView.W7;
                ul.M3(activity);
                return;
            case 2:
                q11.u(activity, "https://promote.telegram.org/guidelines");
                return;
            case 3:
                q11.u(activity, "https://promote.telegram.org/guidelines");
                return;
            case 4:
                q11.u(activity, "https://promote.telegram.org/guidelines");
                return;
            default:
                q11.u(activity, fg6.M0(2131744565, null));
                return;
        }
    }
}
