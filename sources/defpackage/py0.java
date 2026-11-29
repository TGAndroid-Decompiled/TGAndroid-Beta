package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class py0 extends nz0 {
    public final LinearLayout S1;
    public FrameLayout T1;
    public c61 U1;

    public py0(Context context, wqb wqbVar) {
        super(context, null, false, false, wqbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        return new ny0(this, (byte) 0);
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.o1.setTitle(charSequence);
    }
}
