package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;
public abstract class v4 {
    public static void a(l6c l6cVar, ArrayList arrayList, boolean z, int i) {
        boolean z2;
        int size = arrayList.size();
        k6c k6cVar = null;
        boolean z3 = false;
        k6c k6cVar2 = null;
        k6c k6cVar3 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            k6c k6cVar4 = (k6c) obj;
            if ((k6cVar4.flags & 1) != 0) {
                i2++;
                if (k6cVar4.subscription_id == i) {
                    k6cVar3 = k6cVar4;
                }
            }
            if (k6cVar4.number_readable) {
                i3++;
            }
            if (k6cVar4.number_matches && (k6cVar2 == null || k6cVar4 == k6cVar3)) {
                k6cVar2 = k6cVar4;
            }
        }
        if (!z) {
            l6cVar.status = bwc.simMatchStatusNoPermission;
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (k6cVar3 != null) {
                l6cVar.matched_subscription_id = k6cVar3.subscription_id;
                l6cVar.flags |= 2;
            } else if (!z2) {
                if (arrayList.size() == 1 && i2 == 1) {
                    l6cVar.matched_subscription_id = ((k6c) arrayList.get(0)).subscription_id;
                    l6cVar.flags |= 2;
                } else if (arrayList.size() > 1) {
                    l6cVar.ambiguous = true;
                }
            }
        } else if (k6cVar2 != null) {
            l6cVar.status = bwc.simMatchStatusMatched;
            l6cVar.matched_subscription_id = k6cVar2.subscription_id;
            l6cVar.flags |= 2;
        } else if (i3 == arrayList.size()) {
            l6cVar.status = bwc.simMatchStatusNumberMismatch;
            if (k6cVar3 != null) {
                l6cVar.matched_subscription_id = k6cVar3.subscription_id;
                l6cVar.flags |= 2;
            }
        } else {
            l6cVar.status = bwc.simMatchStatusNoNumberOnSim;
            if (k6cVar3 != null && !k6cVar3.number_readable) {
                l6cVar.matched_subscription_id = k6cVar3.subscription_id;
                l6cVar.flags |= 2;
            } else if (i <= 0) {
                int size2 = arrayList.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    k6c k6cVar5 = (k6c) obj2;
                    if (!k6cVar5.number_readable) {
                        i5++;
                        k6cVar = k6cVar5;
                    }
                }
                if (i5 == 1 && (k6cVar.flags & 1) != 0) {
                    l6cVar.matched_subscription_id = k6cVar.subscription_id;
                    l6cVar.flags |= 2;
                    return;
                }
                if (i5 > 1) {
                    z3 = true;
                }
                l6cVar.ambiguous = z3;
            }
        }
    }

    public static Paint b(Bitmap bitmap) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        if (Build.VERSION.SDK_INT >= 33) {
            bitmapShader.setFilterMode(2);
        }
        Paint paint = new Paint(1);
        paint.setShader(bitmapShader);
        paint.setFilterBitmap(true);
        return paint;
    }

    public static void c(Canvas canvas, mo6 mo6Var, int i, Paint paint) {
        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i << 3, (float[]) mo6Var.c, 0, (float[]) mo6Var.d, 0, (int[]) mo6Var.f, 0, (short[]) mo6Var.e, 0, i * 6, paint);
    }

    public static ArrayList d(Context context) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        } else {
            activityManager = null;
        }
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = f44.a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj2).uid == i) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(bm2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new pt8(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, lv5.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static l10 e(AudioManager audioManager, i10 i10Var, vr5 vr5Var, List list) {
        List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(i10Var.b());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(h1i.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = (AudioProfile) directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (pjf.P(format) || l10.h.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(h1i.a(audioProfile.getChannelMasks()));
                    } else {
                        hashMap.put(Integer.valueOf(format), new HashSet(h1i.a(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        tr5 p = vr5.p();
        for (Map.Entry entry : hashMap.entrySet()) {
            p.c(new k10(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new l10(p.g(), vr5Var, list);
    }

    public static AudioDeviceInfo f(AudioManager audioManager, i10 i10Var) {
        audioManager.getClass();
        List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(i10Var.b());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
    }

    public static pt8 g(Context context) {
        Object obj;
        String k;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList d = d(context);
        int size = d.size();
        int i = 0;
        while (true) {
            if (i < size) {
                obj = d.get(i);
                i++;
                if (((pt8) obj).b == myPid) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        pt8 pt8Var = (pt8) obj;
        if (pt8Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 33) {
                k = Process.myProcessName();
                k.getClass();
            } else if ((i2 < 28 || (k = Application.getProcessName()) == null) && (k = up.k()) == null) {
                k = "";
            }
            return new pt8(myPid, 0, k, false);
        }
        return pt8Var;
    }

    public static Object h(Bundle bundle) {
        return bundle.getParcelable("RESULT_DATA", Intent.class);
    }

    public static String i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean j(Context context) {
        if (context.checkSelfPermission(l()) == 0) {
            return true;
        }
        return false;
    }

    public static boolean k(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static String l() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "android.permission.READ_PHONE_NUMBERS";
        }
        return "android.permission.READ_PHONE_STATE";
    }

    public static defpackage.t41 m(int r22, android.content.Context r23, java.lang.String r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4.m(int, android.content.Context, java.lang.String):t41");
    }

    public static i6c n(Context context) {
        Network network;
        NetworkCapabilities networkCapabilities;
        boolean z;
        ?? tLObject = new TLObject();
        String str = null;
        boolean z2 = true;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                network = connectivityManager.getActiveNetwork();
            } else {
                network = null;
            }
            if (network != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            } else {
                networkCapabilities = null;
            }
            if (networkCapabilities != null) {
                if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(3)) {
                    z = false;
                } else {
                    z = true;
                }
                tLObject.wifi = z;
                tLObject.cellular = networkCapabilities.hasTransport(0);
                tLObject.vpn = networkCapabilities.hasTransport(4);
            }
        } catch (Throwable unused) {
        }
        try {
            if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0) {
                z2 = false;
            }
            tLObject.airplane = z2;
        } catch (Throwable unused2) {
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && !tLObject.airplane) {
                tLObject.roaming = telephonyManager.isNetworkRoaming();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && networkOperator.matches("[0-9]{5,6}")) {
                    str = networkOperator;
                }
                tLObject.network_mcc_mnc = str;
            }
        } catch (Throwable unused3) {
        }
        return tLObject;
    }

    public static iq o(htf htfVar, zsf zsfVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = htfVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return null;
        }
        iq iqVar = new iq(zsfVar, (byte) 6);
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, iqVar);
        return iqVar;
    }

    public static void p(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static String q(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= '0' && charAt <= '9') {
                sb.append(charAt);
            }
        }
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }
        return sb.substring(i);
    }

    public static void r(htf htfVar, iq iqVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = htfVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(iqVar);
        }
    }
}
