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
    public static String a;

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

    public static Paint b(float f, float f2, int i, int i2) {
        try {
            if (a == null) {
                a = ul.x2(null, 2131624036);
            }
            fc.c();
            Shader e = fc.e(a);
            e.setFloatUniform("radius", f);
            e.setFloatUniform("glow", f2);
            e.setColorUniform("centerColor", i);
            e.setColorUniform("edgeColor", i2);
            Paint paint = new Paint(1);
            paint.setShader(e);
            return paint;
        } catch (Exception e2) {
            if4.g(e2, true);
            return null;
        }
    }

    public static void c(Canvas canvas, v9c v9cVar, int i, Paint paint) {
        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i << 3, (float[]) v9cVar.c, 0, (float[]) v9cVar.d, 0, (int[]) v9cVar.f, 0, (short[]) v9cVar.e, 0, i * 6, paint);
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
            list = f54.a;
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
        ArrayList arrayList3 = new ArrayList(pn2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new iv8(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, dw5.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static w00 e(AudioManager audioManager, t00 t00Var, ys5 ys5Var, List list) {
        List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(t00Var.b());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(oye.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = (AudioProfile) directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (dkc.N(format) || w00.h.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(oye.a(audioProfile.getChannelMasks()));
                    } else {
                        hashMap.put(Integer.valueOf(format), new HashSet(oye.a(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        vs5 p = ys5.p();
        for (Map.Entry entry : hashMap.entrySet()) {
            p.c(new v00(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new w00(p.f(), ys5Var, list);
    }

    public static AudioDeviceInfo f(AudioManager audioManager, t00 t00Var) {
        audioManager.getClass();
        List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(t00Var.b());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
    }

    public static iv8 g(Context context) {
        Object obj;
        String j;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList d = d(context);
        int size = d.size();
        int i = 0;
        while (true) {
            if (i < size) {
                obj = d.get(i);
                i++;
                if (((iv8) obj).b == myPid) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        iv8 iv8Var = (iv8) obj;
        if (iv8Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 33) {
                j = Process.myProcessName();
                j.getClass();
            } else if ((i2 < 28 || (j = Application.getProcessName()) == null) && (j = yo.j()) == null) {
                j = "";
            }
            return new iv8(myPid, 0, j, false);
        }
        return iv8Var;
    }

    public static Object h(Bundle bundle) {
        return bundle.getParcelable("RESULT_DATA", Intent.class);
    }

    public static String i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean j(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static mp k(fsc fscVar, xrc xrcVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = fscVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return null;
        }
        mp mpVar = new mp(xrcVar, (byte) 6);
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, mpVar);
        return mpVar;
    }

    public static void l(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static void m(fsc fscVar, mp mpVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = fscVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(mpVar);
        }
    }
}
