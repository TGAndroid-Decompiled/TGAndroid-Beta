package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class u02 extends jw3 {
    public final s12 g0;

    public u02(s12 s12Var, Context context, c12 c12Var, wue wueVar) {
        super(context, c12Var, null, 1, true, wueVar);
        this.g0 = s12Var;
    }

    @Override
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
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
        if (eVar instanceof wu1) {
            wu1.M6(menu, ((wu1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.g0;
        u02 u02Var = s12Var.b2;
        if (!s12Var.D2) {
            if (motionEvent.getX() > u02Var.getEditText().getLeft() && motionEvent.getX() < u02Var.getEditText().getRight() && motionEvent.getY() > u02Var.getEditText().getTop() && motionEvent.getY() < u02Var.getEditText().getBottom()) {
                s12Var.z0(u02Var.getEditText(), true);
            } else {
                s12Var.z0(u02Var.getEditText(), false);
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
        s12 s12Var = this.g0;
        s12Var.w1();
        if (s12Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            s12Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.g0.t3 = true;
    }
}
