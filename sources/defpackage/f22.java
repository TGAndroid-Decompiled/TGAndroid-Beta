package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class f22 extends xw3 {
    public final f32 d0;

    public f22(f32 f32Var, Context context, o22 o22Var, iwb iwbVar) {
        super(context, o22Var, null, 1, true, iwbVar);
        this.d0 = f32Var;
    }

    @Override
    public final void g() {
        super.g();
        a54 emojiView = getEmojiView();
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
        if (eVar instanceof kw1) {
            kw1.E6(menu, ((kw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.d0;
        f22 f22Var = f32Var.Y1;
        if (!f32Var.A2) {
            if (motionEvent.getX() > f22Var.getEditText().getLeft() && motionEvent.getX() < f22Var.getEditText().getRight() && motionEvent.getY() > f22Var.getEditText().getTop() && motionEvent.getY() < f22Var.getEditText().getBottom()) {
                f32Var.A0(f22Var.getEditText(), true);
            } else {
                f32Var.A0(f22Var.getEditText(), false);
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
        f32 f32Var = this.d0;
        f32Var.w1();
        if (f32Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            f32Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.d0.q3 = true;
    }
}
