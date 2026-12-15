package defpackage;

import android.view.View;
public final class js7 implements View.OnClickListener {
    public final byte a;
    public final mt7 b;

    public js7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.g1();
                return;
            default:
                mt7Var.finishPreviewFragment();
                return;
        }
    }
}
