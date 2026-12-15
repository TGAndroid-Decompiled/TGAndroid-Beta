package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class c15 extends LinearLayout implements oxb {
    public final int a;
    public final g15 b;

    public c15(g15 g15Var, Context context, int i) {
        super(context);
        this.b = g15Var;
        this.a = i;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !nye.a(this, motionEvent, this.a)) {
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
