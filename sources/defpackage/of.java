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
public final class of implements Runnable {
    public final byte a;
    public final ArrayList b;

    public of(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        ju3 ju3Var;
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
                Utilities.e.b(new of(arrayList, (byte) 1));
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
                ku3 ku3Var = ku3.k;
                ku3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!ku3Var.c.isEmpty() && (ku3Var.g / 2 <= ku3Var.c.size() || (ku3Var.a.isEmpty() && ku3Var.e >= ku3Var.d))) {
                            ju3Var = (ju3) ku3Var.c.remove(0);
                        } else if (ku3Var.a.isEmpty()) {
                            ju3Var = new ju3("DispatchQueuePoolThreadSafety_" + ku3Var.f + "_" + Utilities.b.nextInt(), true);
                            ju3Var.setPriority(10);
                            ku3Var.e = ku3Var.e + 1;
                        } else {
                            ju3Var = (ju3) ku3Var.a.remove(0);
                        }
                        if (!ku3Var.h) {
                            Utilities.e.c(ku3Var.i, 30000L);
                            ku3Var.h = true;
                        }
                        ku3Var.g++;
                        ku3Var.c.add(ju3Var);
                        ku3Var.b.put(ju3Var.index, ku3Var.b.get(ju3Var.index, 0) + 1);
                        if (vt5.b) {
                            ju3Var.setPriority(1);
                        } else if (ju3Var.getPriority() != 10) {
                            ju3Var.setPriority(10);
                        }
                        ju3Var.postRunnable(new l43(ku3Var, runnable, ju3Var, (byte) 10));
                    }
                }
                arrayList.clear();
                cm.f3(new of(arrayList, (byte) 5));
                return;
            case 5:
                ku3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                v18.e().k(261, arrayList);
                return;
            case 8:
                za8.h = arrayList;
                za8.i = false;
                v18.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof bf2) {
                        ((bf2) arrayList.get(i3)).q3(false, false);
                        ((bf2) arrayList.get(i3)).s3(false, false, false);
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
                    pj4.g(e, true);
                }
            }
            i++;
        }
    }
}
