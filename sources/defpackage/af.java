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
public final class af implements Runnable {
    public final byte a;
    public final ArrayList b;

    public af(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        wq3 wq3Var;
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
                Utilities.e.b(new af(arrayList, (byte) 1));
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
                xq3 xq3Var = xq3.k;
                xq3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!xq3Var.c.isEmpty() && (xq3Var.g / 2 <= xq3Var.c.size() || (xq3Var.a.isEmpty() && xq3Var.e >= xq3Var.d))) {
                            wq3Var = (wq3) xq3Var.c.remove(0);
                        } else if (xq3Var.a.isEmpty()) {
                            wq3Var = new wq3("DispatchQueuePoolThreadSafety_" + xq3Var.f + "_" + Utilities.b.nextInt(), true);
                            wq3Var.setPriority(10);
                            xq3Var.e = xq3Var.e + 1;
                        } else {
                            wq3Var = (wq3) xq3Var.a.remove(0);
                        }
                        if (!xq3Var.h) {
                            Utilities.e.c(xq3Var.i, 30000L);
                            xq3Var.h = true;
                        }
                        xq3Var.g++;
                        xq3Var.c.add(wq3Var);
                        xq3Var.b.put(wq3Var.index, xq3Var.b.get(wq3Var.index, 0) + 1);
                        if (nm5.b) {
                            wq3Var.setPriority(1);
                        } else if (wq3Var.getPriority() != 10) {
                            wq3Var.setPriority(10);
                        }
                        wq3Var.postRunnable(new ex2(xq3Var, runnable, wq3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                pl.e3(new af(arrayList, (byte) 5));
                return;
            case 5:
                xq3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                es7.e().k(259, arrayList);
                return;
            case 8:
                u08.h = arrayList;
                u08.i = false;
                es7.e().k(335, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof md2) {
                        ((md2) arrayList.get(i3)).m3(false, false);
                        ((md2) arrayList.get(i3)).o3(false, false, false);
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
                    ve4.g(e, true);
                }
            }
            i++;
        }
    }
}
