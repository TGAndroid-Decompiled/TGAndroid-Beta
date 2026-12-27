package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.Callable;
import org.webrtc.EglBase;
import org.webrtc.EglThread;
public final class fc3 implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fc3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object call() {
        EglBase.EglConnection lambda$create$0;
        String str;
        ServiceInfo serviceInfo;
        String str2;
        String str3;
        int i;
        ComponentName startService;
        int i2 = -1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                gc3 gc3Var = (gc3) this.b;
                byte[] bArr = (byte[]) this.c;
                return k00.h(bArr, bArr.length, gc3Var.c, gc3Var.d);
            case 1:
                gc3 gc3Var2 = (gc3) this.b;
                Uri uri = (Uri) this.c;
                ec3 createDataSource = gc3Var2.b.createDataSource();
                BitmapFactory.Options options = gc3Var2.c;
                int i4 = gc3Var2.d;
                try {
                    kc3 kc3Var = new kc3(0L, uri);
                    wf3 wf3Var = (wf3) createDataSource;
                    wf3Var.open(kc3Var);
                    byte[] bArr2 = new byte[1024];
                    int i5 = 0;
                    while (i3 != -1) {
                        if (i5 == bArr2.length) {
                            bArr2 = Arrays.copyOf(bArr2, bArr2.length << 1);
                        }
                        i3 = wf3Var.read(bArr2, i5, bArr2.length - i5);
                        if (i3 != -1) {
                            i5 += i3;
                        }
                    }
                    byte[] copyOf = Arrays.copyOf(bArr2, i5);
                    Bitmap h = k00.h(copyOf, copyOf.length, options, i4);
                    wf3Var.close();
                    return h;
                } catch (Throwable th) {
                    ((wf3) createDataSource).close();
                    throw th;
                }
            case 2:
                lambda$create$0 = EglThread.lambda$create$0((EglBase.Context) this.b, (int[]) this.c);
                return lambda$create$0;
            default:
                Context context = (Context) this.b;
                Intent intent = (Intent) this.c;
                ira u = ira.u();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) u.e).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (u) {
                    str = (String) u.b;
                    if (str == null) {
                        ResolveInfo resolveService = context.getPackageManager().resolveService(intent2, 0);
                        str = null;
                        if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                            if (context.getPackageName().equals(serviceInfo.packageName) && (str2 = serviceInfo.name) != null) {
                                if (str2.startsWith(".")) {
                                    str3 = context.getPackageName() + serviceInfo.name;
                                    u.b = str3;
                                } else {
                                    str3 = serviceInfo.name;
                                    u.b = str3;
                                }
                                str = str3;
                            } else {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            }
                        } else {
                            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                        }
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (u.x(context)) {
                        startService = qpf.d(context, intent2);
                    } else {
                        startService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (startService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i2 = 404;
                    }
                } catch (IllegalStateException e) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
                    i = 402;
                    i2 = i;
                    return Integer.valueOf(i2);
                } catch (SecurityException e2) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e2);
                    i = 401;
                    i2 = i;
                    return Integer.valueOf(i2);
                }
                return Integer.valueOf(i2);
        }
    }
}
