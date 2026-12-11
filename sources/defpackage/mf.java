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
public final class mf implements Runnable {
    public final byte a;
    public final ArrayList b;

    public mf(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        dr3 dr3Var;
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
                Utilities.e.b(new mf(arrayList, (byte) 1));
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
                er3 er3Var = er3.k;
                er3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!er3Var.c.isEmpty() && (er3Var.g / 2 <= er3Var.c.size() || (er3Var.a.isEmpty() && er3Var.e >= er3Var.d))) {
                            dr3Var = (dr3) er3Var.c.remove(0);
                        } else if (er3Var.a.isEmpty()) {
                            dr3Var = new dr3("DispatchQueuePoolThreadSafety_" + er3Var.f + "_" + Utilities.b.nextInt(), true);
                            dr3Var.setPriority(10);
                            er3Var.e = er3Var.e + 1;
                        } else {
                            dr3Var = (dr3) er3Var.a.remove(0);
                        }
                        if (!er3Var.h) {
                            Utilities.e.c(er3Var.i, 30000L);
                            er3Var.h = true;
                        }
                        er3Var.g++;
                        er3Var.c.add(dr3Var);
                        er3Var.b.put(dr3Var.index, er3Var.b.get(dr3Var.index, 0) + 1);
                        if (do5.b) {
                            dr3Var.setPriority(1);
                        } else if (dr3Var.getPriority() != 10) {
                            dr3Var.setPriority(10);
                        }
                        dr3Var.postRunnable(new d13(er3Var, runnable, dr3Var, (byte) 11));
                    }
                }
                arrayList.clear();
                am.f3(new mf(arrayList, (byte) 5));
                return;
            case 5:
                er3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                ru7.e().k(261, arrayList);
                return;
            case 8:
                c38.h = arrayList;
                c38.i = false;
                ru7.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof td2) {
                        ((td2) arrayList.get(i3)).n3(false, false);
                        ((td2) arrayList.get(i3)).p3(false, false, false);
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
                    lf4.g(e, true);
                }
            }
            i++;
        }
    }
}
