package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class j12 extends uv3 {
    public final j22 d0;

    public j12(j22 j22Var, Context context, s12 s12Var, ysb ysbVar) {
        super(context, s12Var, null, 1, true, ysbVar);
        this.d0 = j22Var;
    }

    @Override
    public final void g() {
        super.g();
        x34 emojiView = getEmojiView();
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
        if (eVar instanceof ov1) {
            ov1.D6(menu, ((ov1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.d0;
        j12 j12Var = j22Var.Y1;
        if (!j22Var.A2) {
            if (motionEvent.getX() > j12Var.getEditText().getLeft() && motionEvent.getX() < j12Var.getEditText().getRight() && motionEvent.getY() > j12Var.getEditText().getTop() && motionEvent.getY() < j12Var.getEditText().getBottom()) {
                j22Var.A0(j12Var.getEditText(), true);
            } else {
                j22Var.A0(j12Var.getEditText(), false);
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
        j22 j22Var = this.d0;
        j22Var.w1();
        if (j22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            j22Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.d0.q3 = true;
    }
}
