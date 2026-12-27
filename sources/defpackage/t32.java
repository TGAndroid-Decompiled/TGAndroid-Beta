package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class t32 extends b14 {
    public final t42 g0;

    public t32(t42 t42Var, Context context, c42 c42Var, krd krdVar) {
        super(context, c42Var, null, 1, true, krdVar);
        this.g0 = t42Var;
    }

    @Override
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof rx1) {
            rx1.M6(menu, ((rx1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.g0;
        t32 t32Var = t42Var.b2;
        if (!t42Var.D2) {
            if (motionEvent.getX() > t32Var.getEditText().getLeft() && motionEvent.getX() < t32Var.getEditText().getRight() && motionEvent.getY() > t32Var.getEditText().getTop() && motionEvent.getY() < t32Var.getEditText().getBottom()) {
                t42Var.A0(t32Var.getEditText(), true);
            } else {
                t42Var.A0(t32Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override
    public final void r() {
        this.g0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        boolean z;
        t42 t42Var = this.g0;
        t42Var.w1();
        if (t42Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            t42Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.g0.t3 = true;
    }
}
