package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class j25 extends LinearLayout implements rle {
    public final int a;
    public final n25 b;

    public j25(n25 n25Var, Context context, int i) {
        super(context);
        this.b = n25Var;
        this.a = i;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !bqh.a(this, motionEvent, this.a)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        this.b.a();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
