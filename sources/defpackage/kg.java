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
        ks3 ks3Var;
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
                ls3 ls3Var = ls3.k;
                ls3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!ls3Var.c.isEmpty() && (ls3Var.g / 2 <= ls3Var.c.size() || (ls3Var.a.isEmpty() && ls3Var.e >= ls3Var.d))) {
                            ks3Var = (ks3) ls3Var.c.remove(0);
                        } else if (ls3Var.a.isEmpty()) {
                            ks3Var = new ks3("DispatchQueuePoolThreadSafety_" + ls3Var.f + "_" + Utilities.b.nextInt(), true);
                            ks3Var.setPriority(10);
                            ls3Var.e = ls3Var.e + 1;
                        } else {
                            ks3Var = (ks3) ls3Var.a.remove(0);
                        }
                        if (!ls3Var.h) {
                            Utilities.e.c(ls3Var.i, 30000L);
                            ls3Var.h = true;
                        }
                        ls3Var.g++;
                        ls3Var.c.add(ks3Var);
                        ls3Var.b.put(ks3Var.index, ls3Var.b.get(ks3Var.index, 0) + 1);
                        if (gp5.b) {
                            ks3Var.setPriority(1);
                        } else if (ks3Var.getPriority() != 10) {
                            ks3Var.setPriority(10);
                        }
                        ks3Var.postRunnable(new ex2(ls3Var, runnable, ks3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                nm.h3(new kg(arrayList, (byte) 5));
                return;
            case 5:
                ls3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                ex7.e().k(265, arrayList);
                return;
            case 8:
                i68.h = arrayList;
                i68.i = false;
                ex7.e().k(341, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof pd2) {
                        ((pd2) arrayList.get(i3)).B3(false, false);
                        ((pd2) arrayList.get(i3)).D3(false, false, false);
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
                    ug4.g(e, true);
                }
            }
            i++;
        }
    }
}
