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
                a = bm.y2(null, 2131624036);
            }
            gc.c();
            Shader e = gc.e(a);
            e.setFloatUniform("radius", f);
            e.setFloatUniform("glow", f2);
            e.setColorUniform("centerColor", i);
            e.setColorUniform("edgeColor", i2);
            Paint paint = new Paint(1);
            paint.setShader(e);
            return paint;
        } catch (Exception e2) {
            mf4.g(e2, true);
            return null;
        }
    }

    public static void c(Canvas canvas, pac pacVar, int i, Paint paint) {
        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i << 3, (float[]) pacVar.c, 0, (float[]) pacVar.d, 0, (int[]) pacVar.f, 0, (short[]) pacVar.e, 0, i * 6, paint);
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
            list = j54.a;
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
        ArrayList arrayList3 = new ArrayList(un2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new nw8(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, hx5.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static b10 e(AudioManager audioManager, y00 y00Var, cu5 cu5Var, List list) {
        List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(y00Var.b());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(jze.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = (AudioProfile) directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (wkc.N(format) || b10.h.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(jze.a(audioProfile.getChannelMasks()));
                    } else {
                        hashMap.put(Integer.valueOf(format), new HashSet(jze.a(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        zt5 p = cu5.p();
        for (Map.Entry entry : hashMap.entrySet()) {
            p.c(new a10(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new b10(p.f(), cu5Var, list);
    }

    public static AudioDeviceInfo f(AudioManager audioManager, y00 y00Var) {
        audioManager.getClass();
        List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(y00Var.b());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
    }

    public static nw8 g(Context context) {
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
                if (((nw8) obj).b == myPid) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        nw8 nw8Var = (nw8) obj;
        if (nw8Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 33) {
                j = Process.myProcessName();
                j.getClass();
            } else if ((i2 < 28 || (j = Application.getProcessName()) == null) && (j = fp.j()) == null) {
                j = "";
            }
            return new nw8(myPid, 0, j, false);
        }
        return nw8Var;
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

    public static tp k(xsc xscVar, psc pscVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = xscVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return null;
        }
        tp tpVar = new tp(pscVar, (byte) 6);
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, tpVar);
        return tpVar;
    }

    public static void l(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static void m(xsc xscVar, tp tpVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = xscVar.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(tpVar);
        }
    }
}
