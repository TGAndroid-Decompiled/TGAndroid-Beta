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
        rr3 rr3Var;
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
                sr3 sr3Var = sr3.k;
                sr3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!sr3Var.c.isEmpty() && (sr3Var.g / 2 <= sr3Var.c.size() || (sr3Var.a.isEmpty() && sr3Var.e >= sr3Var.d))) {
                            rr3Var = (rr3) sr3Var.c.remove(0);
                        } else if (sr3Var.a.isEmpty()) {
                            rr3Var = new rr3("DispatchQueuePoolThreadSafety_" + sr3Var.f + "_" + Utilities.b.nextInt(), true);
                            rr3Var.setPriority(10);
                            sr3Var.e = sr3Var.e + 1;
                        } else {
                            rr3Var = (rr3) sr3Var.a.remove(0);
                        }
                        if (!sr3Var.h) {
                            Utilities.e.c(sr3Var.i, 30000L);
                            sr3Var.h = true;
                        }
                        sr3Var.g++;
                        sr3Var.c.add(rr3Var);
                        sr3Var.b.put(rr3Var.index, sr3Var.b.get(rr3Var.index, 0) + 1);
                        if (yo5.b) {
                            rr3Var.setPriority(1);
                        } else if (rr3Var.getPriority() != 10) {
                            rr3Var.setPriority(10);
                        }
                        rr3Var.postRunnable(new g33(sr3Var, runnable, rr3Var, (byte) 10));
                    }
                }
                arrayList.clear();
                bm.f3(new nf(arrayList, (byte) 5));
                return;
            case 5:
                sr3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                ov7.e().k(261, arrayList);
                return;
            case 8:
                f48.h = arrayList;
                f48.i = false;
                ov7.e().k(337, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).n3(false, false);
                        ((yd2) arrayList.get(i3)).p3(false, false, false);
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
                    zf4.g(e, true);
                }
            }
            i++;
        }
    }
}
