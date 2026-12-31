package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class vsa extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final wsa c;
    public final im0 d;

    public vsa(im0 im0Var, View view, ArrayList arrayList, wsa wsaVar) {
        this.d = im0Var;
        this.a = view;
        this.b = arrayList;
        this.c = wsaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        im0 im0Var = this.d;
        int i = x - im0Var.b;
        int i2 = paddingTop - im0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((ssa) obj).getBounds().contains(i, i2)) {
                im0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        im0 im0Var = this.d;
        if (im0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            im0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - im0Var.b;
            int i2 = paddingTop - im0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ssa ssaVar = (ssa) obj;
                if (ssaVar.getBounds().contains(i, i2)) {
                    this.c.k(ssaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
