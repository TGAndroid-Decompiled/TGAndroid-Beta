package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class e7b extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final f7b c;
    public final nm0 d;

    public e7b(nm0 nm0Var, View view, ArrayList arrayList, f7b f7bVar) {
        this.d = nm0Var;
        this.a = view;
        this.b = arrayList;
        this.c = f7bVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        nm0 nm0Var = this.d;
        int i = x - nm0Var.b;
        int i2 = paddingTop - nm0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((b7b) obj).getBounds().contains(i, i2)) {
                nm0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nm0 nm0Var = this.d;
        if (nm0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            nm0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - nm0Var.b;
            int i2 = paddingTop - nm0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                b7b b7bVar = (b7b) obj;
                if (b7bVar.getBounds().contains(i, i2)) {
                    this.c.m(b7bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
