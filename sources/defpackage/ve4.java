package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class ve4 {
    public static final vj9 a = new vj9((byte) 2);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final ks3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final ey3 h;
    public static ye4 i;
    public static String j;
    public static final ze4 k;

    static {
        ft ftVar = ft.f;
        if (ftVar != null) {
            ftVar.d.add(new Object());
        }
        d = new HashMap();
        e = new ks3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new ey3((byte) 4, false);
        k = new ze4((byte) 0);
    }

    public static void a(ArrayList arrayList) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int[] iArr = (int[]) obj;
            ConnectionsManager.getInstance(iArr[0]).cancelRequest(iArr[1], false);
        }
    }

    public static boolean b(e eVar) {
        if (eVar.getVisibleDialog() != null && eVar.getVisibleDialog().isShowing()) {
            return true;
        }
        return false;
    }

    public static void c(int i2, ye4 ye4Var, String str) {
        ye4 ye4Var2;
        if (str != null) {
            ye4Var2 = ye4Var;
        } else {
            ye4Var2 = null;
        }
        i = ye4Var2;
        j = str;
        String i3 = i(i2);
        ye4 a2 = ye4.a(ye4Var.b());
        if (i3 != null) {
            e.postRunnable(new pe4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(ch9 ch9Var) {
        if (ch9Var != null && ch9Var.isShown() && ch9Var.getWidth() > 0) {
            float f2 = 1.0f;
            ch9 ch9Var2 = ch9Var;
            while (ch9Var2 != 0) {
                f2 *= ch9Var2.getAlpha();
                if (ch9Var2.getParent() instanceof View) {
                    ch9Var2 = (View) ch9Var2.getParent();
                } else {
                    ch9Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            ch9Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(ch9Var.getWidth() + iArr[0], ch9Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= ch9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        lr5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        lr5 lr5Var = null;
        if (eVar == null) {
            parentActivity = null;
        } else {
            parentActivity = eVar.getParentActivity();
        }
        if (parentActivity instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        if (eVar == null) {
            parentLayout = null;
        } else {
            parentLayout = eVar.getParentLayout();
        }
        if (eVar != null && (eVar.getParentActivity() instanceof LaunchActivity)) {
            launchActivity = (LaunchActivity) eVar.getParentActivity();
        } else {
            launchActivity = null;
        }
        if (launchActivity != null) {
            actionBarLayout = launchActivity.t0;
        } else {
            actionBarLayout = null;
        }
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                lr5Var = (lr5) h50.g(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !apa.A) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (lr5Var == null || lr5Var == parentLayout) {
                    if (!PhotoViewer.D0() || !PhotoViewer.s0().W0()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String f(dc7 dc7Var) {
        if (!dc7Var.G4() && !dc7Var.V2()) {
            if (dc7Var.u4()) {
                return "round";
            }
            if (dc7.H3(dc7Var.k)) {
                return "gif";
            }
            if (dc7.Z4(dc7Var.k)) {
                return "video";
            }
            if (dc7.f5(dc7Var.k)) {
                return "voice";
            }
            if (dc7Var.I0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static bf4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new bf4(new te4(str)));
        }
        return (bf4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        t9f h2 = t9f.h(i2);
        if (h2.o()) {
            StringBuilder sb = new StringBuilder();
            sb.append(h2.e());
            if (ConnectionsManager.getInstance(i2).isTestBackend()) {
                str = "t";
            } else {
                str = "";
            }
            sb.append(str);
            return sb.toString();
        }
        return null;
    }

    public static g8c j(int i2, long j2, long j3, long j4, int i3) {
        bxb O0;
        g8c g8cVar;
        if (j3 != 0) {
            O0 = null;
        } else {
            O0 = mk7.w1(i2).O0(Long.valueOf(-j2));
        }
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            ?? tLObject = new TLObject();
            tLObject.channel_id = -j2;
            tLObject.access_hash = j3;
            return tLObject;
        }
        if (j4 != 0) {
            g8cVar = mk7.w1(i2).n1(j4);
        } else {
            g8cVar = null;
        }
        if (g8cVar == null || (g8cVar instanceof o8c)) {
            return null;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.peer = g8cVar;
        tLObject2.msg_id = i3;
        tLObject2.channel_id = -j2;
        return tLObject2;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new zi7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
        iArr[0] = sendRequestSync;
        k.a.add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (eVar != null && (eVar.getParentActivity() instanceof LaunchActivity)) {
            launchActivity = (LaunchActivity) eVar.getParentActivity();
        } else {
            launchActivity = null;
        }
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                return ((lr5) h50.g(1, arrayList)).getLastFragment();
            }
            actionBarLayout = launchActivity.t0;
        } else {
            actionBarLayout = null;
        }
        if (actionBarLayout != null && actionBarLayout.getLastFragment() != null) {
            return actionBarLayout.getLastFragment();
        }
        if (eVar == null || eVar.getParentLayout() == null) {
            return null;
        }
        return eVar.getParentLayout().getSafeLastFragment();
    }
}
