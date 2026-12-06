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
public final class gf implements Runnable {
    public final byte a;
    public final ArrayList b;

    public gf(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        br3 br3Var;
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
                Utilities.e.b(new gf(arrayList, (byte) 1));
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
                cr3 cr3Var = cr3.k;
                cr3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!cr3Var.c.isEmpty() && (cr3Var.g / 2 <= cr3Var.c.size() || (cr3Var.a.isEmpty() && cr3Var.e >= cr3Var.d))) {
                            br3Var = (br3) cr3Var.c.remove(0);
                        } else if (cr3Var.a.isEmpty()) {
                            br3Var = new br3("DispatchQueuePoolThreadSafety_" + cr3Var.f + "_" + Utilities.b.nextInt(), true);
                            br3Var.setPriority(10);
                            cr3Var.e = cr3Var.e + 1;
                        } else {
                            br3Var = (br3) cr3Var.a.remove(0);
                        }
                        if (!cr3Var.h) {
                            Utilities.e.c(cr3Var.i, 30000L);
                            cr3Var.h = true;
                        }
                        cr3Var.g++;
                        cr3Var.c.add(br3Var);
                        cr3Var.b.put(br3Var.index, cr3Var.b.get(br3Var.index, 0) + 1);
                        if (an5.b) {
                            br3Var.setPriority(1);
                        } else if (br3Var.getPriority() != 10) {
                            br3Var.setPriority(10);
                        }
                        br3Var.postRunnable(new ix2(cr3Var, runnable, br3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                ul.e3(new gf(arrayList, (byte) 5));
                return;
            case 5:
                cr3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                yt7.e().k(261, arrayList);
                return;
            case 8:
                i28.h = arrayList;
                i28.i = false;
                yt7.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof qd2) {
                        ((qd2) arrayList.get(i3)).j3(false, false);
                        ((qd2) arrayList.get(i3)).l3(false, false, false);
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
                    if4.g(e, true);
                }
            }
            i++;
        }
    }
}
