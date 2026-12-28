package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class i25 extends LinearLayout implements tie {
    public final int a;
    public final m25 b;

    public i25(m25 m25Var, Context context, int i) {
        super(context);
        this.b = m25Var;
        this.a = i;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !omh.a(this, motionEvent, this.a)) {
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
