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
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class ue {
    public static void A(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void B(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(bxb.i(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static void C(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }

    public static void D(AudioAttributes.Builder builder, boolean z) {
        builder.setHapticChannelsMuted(z);
    }

    public static void E(Notification.Builder builder, Object obj) {
        builder.setLocusId((LocusId) obj);
    }

    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        boolean z;
        int i3;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            yx1.n();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 < supportedPerformancePoints.size()) {
                    if (to6.d(supportedPerformancePoints.get(i4)).covers(performancePoint)) {
                        i3 = 2;
                        break;
                    }
                    i4++;
                } else {
                    i3 = 1;
                    break;
                }
            }
            if (i3 == 1 && lgf.a == null) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 37) {
                    int e = e(true);
                    if (i5 < 35) {
                        lgf.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    } else {
                        lgf.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    }
                }
                z = false;
                lgf.a = Boolean.valueOf(z);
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
                if (new a48(context).a()) {
                    return 0;
                }
                return -1;
            }
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        pod.j("permission must be non-null");
        return 0;
    }

    public static LocusId c(String str) {
        return new LocusId(str);
    }

    public static android.media.MediaFormat d(defpackage.gx4 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue.d(gx4):android.media.MediaFormat");
    }

    public static int e(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            fx4 fx4Var = new fx4();
            fx4Var.s = lt7.n("video/avc");
            gx4 gx4Var = new gx4(fx4Var);
            if (gx4Var.t != null) {
                zp9 g = i07.g(gx4Var, z, false);
                for (int i = 0; i < g.d; i++) {
                    if (((zz6) g.get(i)).d != null && (videoCapabilities = ((zz6) g.get(i)).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        yx1.n();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (to6.d(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (f07 unused) {
        }
        return 0;
    }

    public static String f(MediaCodec mediaCodec) {
        return mediaCodec.getCanonicalName();
    }

    public static android.content.res.ColorStateList g(android.content.Context r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue.g(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static zp9 h(e20 e20Var) {
        v06 p = x06.p();
        wtc n = h20.h.keySet().n();
        while (n.hasNext()) {
            Integer num = (Integer) n.next();
            int intValue = num.intValue();
            if (Build.VERSION.SDK_INT >= swc.u(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), e20Var.b())) {
                p.c(num);
            }
        }
        p.c(2);
        return p.g();
    }

    public static float i(MediaFormat mediaFormat) {
        int integer;
        if (!mediaFormat.containsKey("frame-rate")) {
            return -1.0f;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            if (mediaFormat.getValueTypeForKey("frame-rate") == 3) {
                return mediaFormat.getFloat("frame-rate");
            }
            integer = mediaFormat.getInteger("frame-rate");
        } else {
            try {
                return mediaFormat.getFloat("frame-rate");
            } catch (ClassCastException unused) {
                integer = mediaFormat.getInteger("frame-rate");
            }
        }
        return integer;
    }

    public static int j(MediaFormat mediaFormat, String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaFormat.getInteger(str, i);
        }
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        return i;
    }

    public static Executor k(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return hq.i(context);
        }
        return new ul0(new Handler(context.getMainLooper()), (byte) 2);
    }

    public static int l(int i, int i2, e20 e20Var) {
        for (int i3 = 10; i3 > 0; i3--) {
            int v = swc.v(i3);
            if (v != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(v).build(), e20Var.b())) {
                return i3;
            }
        }
        return 0;
    }

    public static String m(Context context) {
        return context.getOpPackageName();
    }

    public static void n(android.content.Context r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue.n(android.content.Context):void");
    }

    public static boolean o(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean p(Context context) {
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

    public static boolean q(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    public static void r(MediaFormat mediaFormat, rq2 rq2Var) {
        if (rq2Var != null) {
            s(mediaFormat, "color-transfer", rq2Var.c);
            s(mediaFormat, "color-standard", rq2Var.a);
            s(mediaFormat, "color-range", rq2Var.b);
            byte[] bArr = rq2Var.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static void s(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static String t(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (yif.b(context, str) != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
                if (yif.b(context, str) == 0) {
                    return str;
                }
            }
            hr4.g(jz6.n("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
            return null;
        }
        return str;
    }

    public static Insets u(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static void v(View view, hj2 hj2Var) {
        view.getViewTreeObserver().registerFrameCommitCallback(hj2Var);
    }

    public static void w(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        if ((i & 2) == 0) {
            if ((i & 4) == 0) {
                to6.k("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
                return;
            }
        } else if ((i & 4) != 0) {
            to6.k("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            b36.g(context, broadcastReceiver, intentFilter, i);
        } else if (i2 >= 26) {
            b30.h(context, broadcastReceiver, intentFilter, i);
        } else if ((i & 4) != 0) {
            context.registerReceiver(broadcastReceiver, intentFilter, t(context), null);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    public static void x(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static void y(AudioAttributes.Builder builder, int i) {
        builder.setAllowedCapturePolicy(i);
    }

    public static void z(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        builder.setBubbleMetadata(bubbleMetadata);
    }
}
