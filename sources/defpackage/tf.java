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
public final class tf implements Runnable {
    public final byte a;
    public final ArrayList b;

    public tf(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        bq3 bq3Var;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList != null && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 1:
                break;
            case 2:
                Utilities.e.c(new tf(arrayList, (byte) 1));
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
                cq3 cq3Var = cq3.k;
                cq3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!cq3Var.c.isEmpty() && (cq3Var.g / 2 <= cq3Var.c.size() || (cq3Var.a.isEmpty() && cq3Var.e >= cq3Var.d))) {
                            bq3Var = (bq3) cq3Var.c.remove(0);
                        } else if (cq3Var.a.isEmpty()) {
                            bq3Var = new bq3("DispatchQueuePoolThreadSafety_" + cq3Var.f + "_" + Utilities.b.nextInt(), true);
                            bq3Var.setPriority(10);
                            cq3Var.e = cq3Var.e + 1;
                        } else {
                            bq3Var = (bq3) cq3Var.a.remove(0);
                        }
                        if (!cq3Var.h) {
                            Utilities.e.d(cq3Var.i, 30000L);
                            cq3Var.h = true;
                        }
                        cq3Var.g++;
                        cq3Var.c.add(bq3Var);
                        cq3Var.b.put(bq3Var.index, cq3Var.b.get(bq3Var.index, 0) + 1);
                        if (lk5.b) {
                            bq3Var.setPriority(1);
                        } else if (bq3Var.getPriority() != 10) {
                            bq3Var.setPriority(10);
                        }
                        bq3Var.postRunnable(new iw2(cq3Var, runnable, bq3Var, (byte) 13));
                    }
                }
                arrayList.clear();
                hm.c3(new tf(arrayList, (byte) 5));
                return;
            case 5:
                cq3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                op7.e().k(259, arrayList);
                return;
            case 8:
                dy7.h = arrayList;
                dy7.i = false;
                op7.e().k(335, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof bd2) {
                        ((bd2) arrayList.get(i3)).m3(false, false);
                        ((bd2) arrayList.get(i3)).o3(false, false, false);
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
                    fd4.g(e, true);
                }
            }
            i++;
        }
    }
}
