package defpackage;

import android.view.MotionEvent;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qca extends EditTextBoldCursor {
    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && !bm.I3(this)) {
            clearFocus();
            requestFocus();
        }
        return super.onTouchEvent(motionEvent);
    }
}
