package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class b22 extends vw3 {
    public final b32 d0;

    public b22(b32 b32Var, Context context, k22 k22Var, ewb ewbVar) {
        super(context, k22Var, null, 1, true, ewbVar);
        this.d0 = b32Var;
    }

    @Override
    public final void g() {
        super.g();
        y44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof hw1) {
            hw1.F6(menu, ((hw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.d0;
        b22 b22Var = b32Var.Y1;
        if (!b32Var.A2) {
            if (motionEvent.getX() > b22Var.getEditText().getLeft() && motionEvent.getX() < b22Var.getEditText().getRight() && motionEvent.getY() > b22Var.getEditText().getTop() && motionEvent.getY() < b22Var.getEditText().getBottom()) {
                b32Var.A0(b22Var.getEditText(), true);
            } else {
                b32Var.A0(b22Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override
    public final void r() {
        this.d0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        boolean z;
        b32 b32Var = this.d0;
        b32Var.w1();
        if (b32Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            b32Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.d0.q3 = true;
    }
}
