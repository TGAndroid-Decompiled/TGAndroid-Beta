package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class e15 extends LinearLayout implements vxb {
    public final int a;
    public final i15 b;

    public e15(i15 i15Var, Context context, int i) {
        super(context);
        this.b = i15Var;
        this.a = i;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !xye.a(this, motionEvent, this.a)) {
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
