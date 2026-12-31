package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Objects;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public abstract class bna {
    public static volatile yma a;
    public static volatile ArrayList b;

    public static void A(Context context, List list) {
        List<wma> q = q(list);
        int i = Build.VERSION.SDK_INT;
        if (i <= 29) {
            c(context, q);
        }
        if (i >= 25) {
            ArrayList arrayList = new ArrayList();
            for (wma wmaVar : q) {
                arrayList.add(wmaVar.c());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).updateShortcuts(arrayList)) {
                return;
            }
        }
        k(context).a(q);
        Iterator it = ((ArrayList) j(context)).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw zo6.l(it);
    }

    public static void a(Context context, ArrayList arrayList) {
        List<wma> q = q(arrayList);
        int i = Build.VERSION.SDK_INT;
        if (i <= 29) {
            c(context, q);
        }
        if (i >= 25) {
            ArrayList arrayList2 = new ArrayList();
            for (wma wmaVar : q) {
                arrayList2.add(wmaVar.c());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).addDynamicShortcuts(arrayList2)) {
                return;
            }
        }
        k(context).a(q);
        Iterator it = ((ArrayList) j(context)).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw zo6.l(it);
    }

    public static boolean b(Context context, wma wmaVar) {
        Bitmap decodeStream;
        IconCompat c;
        IconCompat iconCompat = wmaVar.h;
        if (iconCompat != null) {
            int i = iconCompat.a;
            if (i != 6 && i != 4) {
                return true;
            }
            InputStream k = iconCompat.k(context);
            if (k == null || (decodeStream = BitmapFactory.decodeStream(k)) == null) {
                return false;
            }
            if (i == 6) {
                c = new IconCompat(5);
                c.b = decodeStream;
            } else {
                c = IconCompat.c(decodeStream);
            }
            wmaVar.h = c;
            return true;
        }
        return false;
    }

    public static void c(Context context, List list) {
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wma wmaVar = (wma) obj;
            if (!b(context, wmaVar)) {
                list.remove(wmaVar);
            }
        }
    }

    public static Icon d(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static void e(WindowManager.LayoutParams layoutParams) {
        layoutParams.setFitInsetsTypes(0);
    }

    public static List f(Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            List<ShortcutInfo> dynamicShortcuts = qba.d(context.getSystemService(qba.l())).getDynamicShortcuts();
            ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
            for (ShortcutInfo shortcutInfo : dynamicShortcuts) {
                arrayList.add(new vma(context, shortcutInfo).a());
            }
            return arrayList;
        }
        try {
            return k(context).b();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static void g(int i) {
        SdkExtensions.getExtensionVersion(i);
    }

    public static int h(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            return qba.d(context.getSystemService(qba.l())).getMaxShortcutCountPerActivity();
        }
        return 5;
    }

    public static ArrayList i(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) it.next();
            if (mediaRoute2Info != null) {
                arrayList.add(mediaRoute2Info.getId());
            }
        }
        return arrayList;
    }

    public static List j(Context context) {
        Bundle bundle;
        String string;
        if (b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 128)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        if (Class.forName(string, false, bna.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context) == null) {
                            arrayList.add(null);
                        } else {
                            throw new ClassCastException();
                            break;
                        }
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
            if (b == null) {
                b = arrayList;
            }
        }
        return b;
    }

    public static yma k(Context context) {
        if (a == null) {
            try {
                a = (yma) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, bna.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (a == null) {
                a = new Object();
            }
        }
        return a;
    }

    public static List l(Context context, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            return wma.a(context, qba.d(context.getSystemService(qba.l())).getShortcuts(i));
        }
        if (i2 >= 25) {
            ShortcutManager d = qba.d(context.getSystemService(qba.l()));
            ArrayList arrayList = new ArrayList();
            if ((i & 2) != 0) {
                arrayList.addAll(d.getDynamicShortcuts());
            }
            if ((i & 4) != 0) {
                arrayList.addAll(d.getPinnedShortcuts());
            }
            return wma.a(context, arrayList);
        }
        if ((i & 2) != 0) {
            try {
                return k(context).b();
            } catch (Exception unused) {
            }
        }
        return Collections.EMPTY_LIST;
    }

    public static CharSequence m(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void n(android.content.Context r11, defpackage.wma r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bna.n(android.content.Context, wma):void");
    }

    public static void o(Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            qba.d(context.getSystemService(qba.l())).removeAllDynamicShortcuts();
        }
        k(context).c();
        Iterator it = ((ArrayList) j(context)).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw zo6.l(it);
    }

    public static void p(Context context, ArrayList arrayList) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(arrayList);
        }
        k(context).d(arrayList);
        Iterator it = ((ArrayList) j(context)).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw zo6.l(it);
    }

    public static List q(List list) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 32) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((wma) it.next()).getClass();
        }
        return arrayList;
    }

    public static void r(Context context, String str) {
        context.getClass();
        str.getClass();
        if (Build.VERSION.SDK_INT >= 25) {
            qba.d(context.getSystemService(qba.l())).reportShortcutUsed(str);
        }
        Iterator it = ((ArrayList) j(context)).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            v8f.e();
        } else {
            Collections.singletonList(str);
            throw null;
        }
    }

    public static void s(android.content.Context r17, defpackage.wma r18, android.content.IntentSender r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bna.s(android.content.Context, wma, android.content.IntentSender):void");
    }

    public static void t(Window window) {
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 256);
        window.setDecorFitsSystemWindows(false);
    }

    public static void u(Window window) {
        window.setDecorFitsSystemWindows(false);
    }

    public static void v(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static void w(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }

    public static void x(Surface surface, float f) {
        int i;
        if (f == 0.0f) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            surface.setFrameRate(f, i);
        } catch (IllegalStateException e) {
            log.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }

    public static boolean y(View view, b1 b1Var) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (rootWindowInsets != null && windowInsetsController != null && rootWindowInsets.isVisible(WindowInsets.Type.ime())) {
            view.setWindowInsetsAnimationCallback(new se(view, b1Var));
            windowInsetsController.hide(WindowInsets.Type.ime());
            return true;
        }
        return false;
    }

    public static defpackage.ty6 z(android.media.MediaRoute2Info r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bna.z(android.media.MediaRoute2Info):ty6");
    }
}
