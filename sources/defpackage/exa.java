package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class exa extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final fxa c;
    public final rl0 d;

    public exa(rl0 rl0Var, View view, ArrayList arrayList, fxa fxaVar) {
        this.d = rl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = fxaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        rl0 rl0Var = this.d;
        int i = x - rl0Var.b;
        int i2 = paddingTop - rl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((axa) obj).getBounds().contains(i, i2)) {
                rl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rl0 rl0Var = this.d;
        if (rl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            rl0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - rl0Var.b;
            int i2 = paddingTop - rl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                axa axaVar = (axa) obj;
                if (axaVar.getBounds().contains(i, i2)) {
                    this.c.e(axaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
