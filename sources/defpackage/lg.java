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
public final class lg implements Runnable {
    public final byte a;
    public final ArrayList b;

    public lg(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e R;
        uq3 uq3Var;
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
                Utilities.e.b(new lg(arrayList, (byte) 1));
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
                vq3 vq3Var = vq3.k;
                vq3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!vq3Var.c.isEmpty() && (vq3Var.g / 2 <= vq3Var.c.size() || (vq3Var.a.isEmpty() && vq3Var.e >= vq3Var.d))) {
                            uq3Var = (uq3) vq3Var.c.remove(0);
                        } else if (vq3Var.a.isEmpty()) {
                            uq3Var = new uq3("DispatchQueuePoolThreadSafety_" + vq3Var.f + "_" + Utilities.b.nextInt(), true);
                            uq3Var.setPriority(10);
                            vq3Var.e = vq3Var.e + 1;
                        } else {
                            uq3Var = (uq3) vq3Var.a.remove(0);
                        }
                        if (!vq3Var.h) {
                            Utilities.e.c(vq3Var.i, 30000L);
                            vq3Var.h = true;
                        }
                        vq3Var.g++;
                        vq3Var.c.add(uq3Var);
                        vq3Var.b.put(uq3Var.index, vq3Var.b.get(uq3Var.index, 0) + 1);
                        if (cm5.b) {
                            uq3Var.setPriority(1);
                        } else if (uq3Var.getPriority() != 10) {
                            uq3Var.setPriority(10);
                        }
                        uq3Var.postRunnable(new ov2(vq3Var, runnable, uq3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                pm.h3(new lg(arrayList, (byte) 5));
                return;
            case 5:
                vq3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                ws7.e().k(265, arrayList);
                return;
            case 8:
                y18.h = arrayList;
                y18.i = false;
                ws7.e().k(341, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof hc2) {
                        ((hc2) arrayList.get(i3)).B3(false, false);
                        ((hc2) arrayList.get(i3)).D3(false, false, false);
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
                    qe4.g(e, true);
                }
            }
            i++;
        }
    }
}
