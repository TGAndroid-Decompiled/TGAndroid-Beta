package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.UndoView;
public final class bjc implements View.OnTouchListener {
    public final byte a;

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                int i = UndoView.j0;
                return true;
            default:
                return true;
        }
    }
}
