package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class dy2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public dy2(jy2 jy2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = jy2Var;
        this.d = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                my2 my2Var = ((jy2) obj2).a;
                if (my2Var.w != null && my2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        my2Var.l.E0(my2Var.W);
                    } else if (intValue == 1) {
                        my2Var.l.g0(my2Var.W);
                    } else if (intValue == 2) {
                        my2Var.l.g0(null);
                    } else if (intValue == 3) {
                        my2Var.l.h1(my2Var.W);
                    } else if (intValue == 4) {
                        my2Var.l.M(my2Var.W);
                    } else if (intValue == 5) {
                        sy6.e0(my2Var.r).d(2, my2Var.b0, my2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    my2Var.d();
                    return;
                }
                return;
            case 1:
                i81 i81Var = (i81) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    R.presentFragment(new PremiumPreviewFragment(0, str));
                    i81Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Runnable runnable2 = (Runnable) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (!z) {
                    runnable2 = runnable3;
                }
                runnable2.run();
                return;
            default:
                toa toaVar = (toa) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    toaVar.a.h.p();
                }
                runnable4.run();
                return;
        }
    }

    public dy2(toa toaVar, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = toaVar;
        this.b = z;
        this.d = runnable;
    }

    public dy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
