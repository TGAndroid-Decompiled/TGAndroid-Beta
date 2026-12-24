package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class o15 extends LinearLayout implements h0c {
    public final int a;
    public final s15 b;

    public o15(s15 s15Var, Context context, int i) {
        super(context);
        this.b = s15Var;
        this.a = i;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !d2f.a(this, motionEvent, this.a)) {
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
