package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class b9b extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final c9b c;
    public final on0 d;

    public b9b(on0 on0Var, View view, ArrayList arrayList, c9b c9bVar) {
        this.d = on0Var;
        this.a = view;
        this.b = arrayList;
        this.c = c9bVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        on0 on0Var = this.d;
        int i = x - on0Var.b;
        int i2 = paddingTop - on0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((y8b) obj).getBounds().contains(i, i2)) {
                on0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        on0 on0Var = this.d;
        if (on0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            on0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - on0Var.b;
            int i2 = paddingTop - on0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                y8b y8bVar = (y8b) obj;
                if (y8bVar.getBounds().contains(i, i2)) {
                    this.c.g(y8bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
