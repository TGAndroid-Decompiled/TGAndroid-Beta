package defpackage;

import android.view.View;
import org.telegram.ui.Components.UndoView;
public final class agf implements View.OnClickListener {
    public final byte a;
    public final UndoView b;

    public agf(UndoView undoView, byte b) {
        this.a = b;
        this.b = undoView;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        UndoView undoView = this.b;
        switch (b) {
            case 0:
                int i = UndoView.m0;
                if (undoView.a()) {
                    undoView.d(false, 1);
                    return;
                }
                return;
            default:
                int i2 = UndoView.m0;
                undoView.d(false, 1);
                return;
        }
    }
}
