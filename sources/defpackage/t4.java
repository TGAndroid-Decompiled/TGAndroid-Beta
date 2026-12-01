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
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
public abstract class t4 {
    public static Paint a(Bitmap bitmap) {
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

    public static void b(Canvas canvas, d7c d7cVar, int i, Paint paint) {
        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i << 3, (float[]) d7cVar.c, 0, (float[]) d7cVar.d, 0, (int[]) d7cVar.f, 0, (short[]) d7cVar.e, 0, i * 6, paint);
    }

    public static ArrayList c(Context context) {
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
        ArrayList arrayList3 = new ArrayList(xm2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new bt8(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, uu5.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static d00 d(AudioManager audioManager, a00 a00Var, or5 or5Var, List list) {
        List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(a00Var.b());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(sve.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = (AudioProfile) directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (ghc.N(format) || d00.h.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(sve.a(audioProfile.getChannelMasks()));
                    } else {
                        hashMap.put(Integer.valueOf(format), new HashSet(sve.a(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        lr5 p = or5.p();
        for (Map.Entry entry : hashMap.entrySet()) {
            p.c(new c00(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new d00(p.f(), or5Var, list);
    }

    public static AudioDeviceInfo e(AudioManager audioManager, a00 a00Var) {
        audioManager.getClass();
        List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(a00Var.b());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
    }

    public static bt8 f(Context context) {
        Object obj;
        String j;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList c = c(context);
        int size = c.size();
        int i = 0;
        while (true) {
            if (i < size) {
                obj = c.get(i);
                i++;
                if (((bt8) obj).b == myPid) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        bt8 bt8Var = (bt8) obj;
        if (bt8Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 33) {
                j = Process.myProcessName();
                j.getClass();
            } else if ((i2 < 28 || (j = Application.getProcessName()) == null) && (j = fo.j()) == null) {
                j = "";
            }
            return new bt8(myPid, 0, j, false);
        }
        return bt8Var;
    }

    public static Object g(Bundle bundle) {
        return bundle.getParcelable("RESULT_DATA", Intent.class);
    }

    public static String h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static to j(ipc ipcVar, zoc zocVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = ipcVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return null;
        }
        to toVar = new to(zocVar, (byte) 6);
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, toVar);
        return toVar;
    }

    public static void k(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static void l(ipc ipcVar, to toVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = ipcVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(toVar);
        }
    }
}
