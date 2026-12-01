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
public final class re implements Runnable {
    public final byte a;
    public final ArrayList b;

    public re(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        aq3 aq3Var;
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
                Utilities.e.c(new re(arrayList, (byte) 1));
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
                bq3 bq3Var = bq3.k;
                bq3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!bq3Var.c.isEmpty() && (bq3Var.g / 2 <= bq3Var.c.size() || (bq3Var.a.isEmpty() && bq3Var.e >= bq3Var.d))) {
                            aq3Var = (aq3) bq3Var.c.remove(0);
                        } else if (bq3Var.a.isEmpty()) {
                            aq3Var = new aq3("DispatchQueuePoolThreadSafety_" + bq3Var.f + "_" + Utilities.b.nextInt(), true);
                            aq3Var.setPriority(10);
                            bq3Var.e = bq3Var.e + 1;
                        } else {
                            aq3Var = (aq3) bq3Var.a.remove(0);
                        }
                        if (!bq3Var.h) {
                            Utilities.e.d(bq3Var.i, 30000L);
                            bq3Var.h = true;
                        }
                        bq3Var.g++;
                        bq3Var.c.add(aq3Var);
                        bq3Var.b.put(aq3Var.index, bq3Var.b.get(aq3Var.index, 0) + 1);
                        if (rl5.b) {
                            aq3Var.setPriority(1);
                        } else if (aq3Var.getPriority() != 10) {
                            aq3Var.setPriority(10);
                        }
                        aq3Var.postRunnable(new kw2(bq3Var, runnable, aq3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                gl.d3(new re(arrayList, (byte) 5));
                return;
            case 5:
                bq3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                or7.e().k(259, arrayList);
                return;
            case 8:
                e08.h = arrayList;
                e08.i = false;
                or7.e().k(335, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yc2) {
                        ((yc2) arrayList.get(i3)).m3(false, false);
                        ((yc2) arrayList.get(i3)).o3(false, false, false);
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
                    zd4.g(e, true);
                }
            }
            i++;
        }
    }
}
