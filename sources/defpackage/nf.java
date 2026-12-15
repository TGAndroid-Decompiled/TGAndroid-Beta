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
public final class nf implements Runnable {
    public final byte a;
    public final ArrayList b;

    public nf(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        tr3 tr3Var;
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
                Utilities.e.b(new nf(arrayList, (byte) 1));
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
                ur3 ur3Var = ur3.k;
                ur3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!ur3Var.c.isEmpty() && (ur3Var.g / 2 <= ur3Var.c.size() || (ur3Var.a.isEmpty() && ur3Var.e >= ur3Var.d))) {
                            tr3Var = (tr3) ur3Var.c.remove(0);
                        } else if (ur3Var.a.isEmpty()) {
                            tr3Var = new tr3("DispatchQueuePoolThreadSafety_" + ur3Var.f + "_" + Utilities.b.nextInt(), true);
                            tr3Var.setPriority(10);
                            ur3Var.e = ur3Var.e + 1;
                        } else {
                            tr3Var = (tr3) ur3Var.a.remove(0);
                        }
                        if (!ur3Var.h) {
                            Utilities.e.c(ur3Var.i, 30000L);
                            ur3Var.h = true;
                        }
                        ur3Var.g++;
                        ur3Var.c.add(tr3Var);
                        ur3Var.b.put(tr3Var.index, ur3Var.b.get(tr3Var.index, 0) + 1);
                        if (ap5.b) {
                            tr3Var.setPriority(1);
                        } else if (tr3Var.getPriority() != 10) {
                            tr3Var.setPriority(10);
                        }
                        tr3Var.postRunnable(new g33(ur3Var, runnable, tr3Var, (byte) 10));
                    }
                }
                arrayList.clear();
                bm.f3(new nf(arrayList, (byte) 5));
                return;
            case 5:
                ur3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                rv7.e().k(261, arrayList);
                return;
            case 8:
                j48.h = arrayList;
                j48.i = false;
                rv7.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).o3(false, false);
                        ((yd2) arrayList.get(i3)).q3(false, false, false);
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
                    bg4.g(e, true);
                }
            }
            i++;
        }
    }
}
