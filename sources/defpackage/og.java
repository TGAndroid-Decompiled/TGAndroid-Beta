package defpackage;

import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
public final class og implements Runnable {
    public final byte a;
    public final ArrayList b;

    public og(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e R;
        ov3 ov3Var;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList != null && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new og(arrayList, (byte) 1));
                return;
            case 3:
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((Bitmap) obj2).recycle();
                }
                return;
            case 4:
                pv3 pv3Var = pv3.k;
                pv3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!pv3Var.c.isEmpty() && (pv3Var.g / 2 <= pv3Var.c.size() || (pv3Var.a.isEmpty() && pv3Var.e >= pv3Var.d))) {
                            ov3Var = (ov3) pv3Var.c.remove(0);
                        } else if (pv3Var.a.isEmpty()) {
                            ov3Var = new ov3("DispatchQueuePoolThreadSafety_" + pv3Var.f + "_" + Utilities.b.nextInt(), true);
                            ov3Var.setPriority(10);
                            pv3Var.e = pv3Var.e + 1;
                        } else {
                            ov3Var = (ov3) pv3Var.a.remove(0);
                        }
                        if (!pv3Var.h) {
                            Utilities.e.c(pv3Var.i, 30000L);
                            pv3Var.h = true;
                        }
                        pv3Var.g++;
                        pv3Var.c.add(ov3Var);
                        pv3Var.b.put(ov3Var.index, pv3Var.b.get(ov3Var.index, 0) + 1);
                        if (yu5.b) {
                            ov3Var.setPriority(1);
                        } else if (ov3Var.getPriority() != 10) {
                            ov3Var.setPriority(10);
                        }
                        ov3Var.postRunnable(new v33(pv3Var, runnable, ov3Var, (byte) 11));
                    }
                }
                arrayList.clear();
                cn.g3(new og(arrayList, (byte) 5));
                return;
            case 5:
                pv3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                v28.e().k(265, arrayList);
                return;
            case 8:
                ob8.h = arrayList;
                ob8.i = false;
                v28.e().k(341, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof dg2) {
                        ((dg2) arrayList.get(i3)).y3(false, false);
                        ((dg2) arrayList.get(i3)).A3(false, false, false);
                    }
                }
                return;
        }
        while (i < arrayList.size()) {
            Bitmap bitmap = (Bitmap) ((WeakReference) arrayList.get(i)).get();
            ((WeakReference) arrayList.get(i)).clear();
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    bitmap.recycle();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            i++;
        }
    }
}
