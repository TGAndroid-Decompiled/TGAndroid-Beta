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
public final class kg implements Runnable {
    public final byte a;
    public final ArrayList b;

    public kg(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e R;
        js3 js3Var;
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
                Utilities.e.b(new kg(arrayList, (byte) 1));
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
                ks3 ks3Var = ks3.k;
                ks3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!ks3Var.c.isEmpty() && (ks3Var.g / 2 <= ks3Var.c.size() || (ks3Var.a.isEmpty() && ks3Var.e >= ks3Var.d))) {
                            js3Var = (js3) ks3Var.c.remove(0);
                        } else if (ks3Var.a.isEmpty()) {
                            js3Var = new js3("DispatchQueuePoolThreadSafety_" + ks3Var.f + "_" + Utilities.b.nextInt(), true);
                            js3Var.setPriority(10);
                            ks3Var.e = ks3Var.e + 1;
                        } else {
                            js3Var = (js3) ks3Var.a.remove(0);
                        }
                        if (!ks3Var.h) {
                            Utilities.e.c(ks3Var.i, 30000L);
                            ks3Var.h = true;
                        }
                        ks3Var.g++;
                        ks3Var.c.add(js3Var);
                        ks3Var.b.put(js3Var.index, ks3Var.b.get(js3Var.index, 0) + 1);
                        if (ep5.b) {
                            js3Var.setPriority(1);
                        } else if (js3Var.getPriority() != 10) {
                            js3Var.setPriority(10);
                        }
                        js3Var.postRunnable(new u03(ks3Var, runnable, js3Var, (byte) 11));
                    }
                }
                arrayList.clear();
                nm.h3(new kg(arrayList, (byte) 5));
                return;
            case 5:
                ks3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                yv7.e().k(265, arrayList);
                return;
            case 8:
                p48.h = arrayList;
                p48.i = false;
                yv7.e().k(341, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof od2) {
                        ((od2) arrayList.get(i3)).z3(false, false);
                        ((od2) arrayList.get(i3)).B3(false, false, false);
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
                    tg4.g(e, true);
                }
            }
            i++;
        }
    }
}
