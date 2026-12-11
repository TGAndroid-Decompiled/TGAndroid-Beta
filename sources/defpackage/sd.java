package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.LocusId;
import android.graphics.Insets;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodecInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class sd {
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        boolean z;
        int i3;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            em1.p();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 < supportedPerformancePoints.size()) {
                    if (ih6.d(supportedPerformancePoints.get(i4)).covers(performancePoint)) {
                        i3 = 2;
                        break;
                    }
                    i4++;
                } else {
                    i3 = 1;
                    break;
                }
            }
            if (i3 == 1 && j2f.a == null) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 37) {
                    int d2 = d(true);
                    if (i5 < 35) {
                        j2f.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    } else {
                        j2f.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    }
                }
                z = false;
                j2f.a = Boolean.valueOf(z);
                if (!z) {
                }
            }
            return i3;
        }
        return 0;
    }

    public static int b(Context context, String str) {
        if (str != null) {
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                if (new wv7(context).a()) {
                    return 0;
                }
                return -1;
            }
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        t8d.i("permission must be non-null");
        return 0;
    }

    public static LocusId c(String str) {
        return new LocusId(str);
    }

    public static int d(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            rr4 rr4Var = new rr4();
            rr4Var.s = tl7.n("video/avc");
            sr4 sr4Var = new sr4(rr4Var);
            if (sr4Var.t != null) {
                dh9 g = rs6.g(sr4Var, z, false);
                for (int i = 0; i < g.d; i++) {
                    if (((is6) g.get(i)).d != null && (videoCapabilities = ((is6) g.get(i)).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        em1.p();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (ih6.d(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (os6 unused) {
        }
        return 0;
    }

    public static android.content.res.ColorStateList e(android.content.Context r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd.e(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static dh9 f(x00 x00Var) {
        yt5 p = bu5.p();
        fu5 fu5Var = a10.h;
        nu5 nu5Var = fu5Var.b;
        if (nu5Var == null) {
            nu5Var = fu5Var.d();
            fu5Var.b = nu5Var;
        }
        bic n = nu5Var.n();
        while (n.hasNext()) {
            Integer num = (Integer) n.next();
            int intValue = num.intValue();
            if (Build.VERSION.SDK_INT >= nkc.s(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), x00Var.b())) {
                p.c(num);
            }
        }
        p.c(2);
        return p.f();
    }

    public static Executor g(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return fp.i(context);
        }
        return new jk0(new Handler(context.getMainLooper()), (byte) 2);
    }

    public static int h(int i, int i2, x00 x00Var) {
        for (int i3 = 10; i3 > 0; i3--) {
            int t = nkc.t(i3);
            if (t != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(t).build(), x00Var.b())) {
                return i3;
            }
        }
        return 0;
    }

    public static String i(Context context) {
        return context.getOpPackageName();
    }

    public static void j(android.content.Context r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd.j(android.content.Context):void");
    }

    public static boolean k(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "GMS core is set for proxying");
                        return true;
                    }
                    return true;
                }
            } else {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
        }
        return false;
    }

    public static String l(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (s4f.b(context, str) != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
                if (s4f.b(context, str) == 0) {
                    return str;
                }
            }
            ul4.i(ah4.y("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
            return null;
        }
        return str;
    }

    public static Insets m(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static void n(View view, tg2 tg2Var) {
        view.getViewTreeObserver().registerFrameCommitCallback(tg2Var);
    }

    public static void o(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        if ((i & 2) == 0) {
            if ((i & 4) == 0) {
                ih6.i("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
                return;
            }
        } else if ((i & 4) != 0) {
            ih6.i("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            aw5.g(context, broadcastReceiver, intentFilter, i);
        } else if (i2 >= 26) {
            q10.h(context, broadcastReceiver, intentFilter, i);
        } else if ((i & 4) != 0) {
            context.registerReceiver(broadcastReceiver, intentFilter, l(context), null);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    public static void p(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static void q(AudioAttributes.Builder builder, int i) {
        builder.setAllowedCapturePolicy(i);
    }

    public static void r(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        builder.setBubbleMetadata(bubbleMetadata);
    }

    public static void s(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void t(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }

    public static void u(AudioAttributes.Builder builder, boolean z) {
        builder.setHapticChannelsMuted(z);
    }

    public static void v(Notification.Builder builder, Object obj) {
        builder.setLocusId((LocusId) obj);
    }
}
