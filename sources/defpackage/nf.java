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
        er3 er3Var;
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
                fr3 fr3Var = fr3.k;
                fr3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!fr3Var.c.isEmpty() && (fr3Var.g / 2 <= fr3Var.c.size() || (fr3Var.a.isEmpty() && fr3Var.e >= fr3Var.d))) {
                            er3Var = (er3) fr3Var.c.remove(0);
                        } else if (fr3Var.a.isEmpty()) {
                            er3Var = new er3("DispatchQueuePoolThreadSafety_" + fr3Var.f + "_" + Utilities.b.nextInt(), true);
                            er3Var.setPriority(10);
                            fr3Var.e = fr3Var.e + 1;
                        } else {
                            er3Var = (er3) fr3Var.a.remove(0);
                        }
                        if (!fr3Var.h) {
                            Utilities.e.c(fr3Var.i, 30000L);
                            fr3Var.h = true;
                        }
                        fr3Var.g++;
                        fr3Var.c.add(er3Var);
                        fr3Var.b.put(er3Var.index, fr3Var.b.get(er3Var.index, 0) + 1);
                        if (eo5.b) {
                            er3Var.setPriority(1);
                        } else if (er3Var.getPriority() != 10) {
                            er3Var.setPriority(10);
                        }
                        er3Var.postRunnable(new nx2(fr3Var, runnable, er3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                bm.f3(new nf(arrayList, (byte) 5));
                return;
            case 5:
                fr3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                dv7.e().k(261, arrayList);
                return;
            case 8:
                o38.h = arrayList;
                o38.i = false;
                dv7.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof vd2) {
                        ((vd2) arrayList.get(i3)).j3(false, false);
                        ((vd2) arrayList.get(i3)).l3(false, false, false);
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
                    mf4.g(e, true);
                }
            }
            i++;
        }
    }
}
