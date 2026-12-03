package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class hva extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final iva c;
    public final kl0 d;

    public hva(kl0 kl0Var, View view, ArrayList arrayList, iva ivaVar) {
        this.d = kl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = ivaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        kl0 kl0Var = this.d;
        int i = x - kl0Var.b;
        int i2 = paddingTop - kl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((eva) obj).getBounds().contains(i, i2)) {
                kl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kl0 kl0Var = this.d;
        if (kl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            kl0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - kl0Var.b;
            int i2 = paddingTop - kl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                eva evaVar = (eva) obj;
                if (evaVar.getBounds().contains(i, i2)) {
                    this.c.d(evaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
