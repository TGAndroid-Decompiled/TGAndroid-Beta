package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class s12 extends qv3 {
    public final o22 W;

    public s12(o22 o22Var, Context context, b22 b22Var, wqb wqbVar) {
        super(context, b22Var, null, 1, true, wqbVar);
        this.W = o22Var;
    }

    @Override
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(hm.n);
        }
    }

    @Override
    public final void i(ActionMode actionMode, Menu menu) {
        e eVar = this.W.Z1;
        if (eVar instanceof zv1) {
            zv1.E6(menu, ((zv1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o22 o22Var = this.W;
        s12 s12Var = o22Var.M2;
        if (!o22Var.r3) {
            if (motionEvent.getX() > s12Var.getEditText().getLeft() && motionEvent.getX() < s12Var.getEditText().getRight() && motionEvent.getY() > s12Var.getEditText().getTop() && motionEvent.getY() < s12Var.getEditText().getBottom()) {
                o22Var.d1(s12Var.getEditText(), true);
            } else {
                o22Var.d1(s12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.W.M1();
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        o22 o22Var = this.W;
        o22Var.M1();
        if (o22Var.W1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            o22Var.x1(z);
        }
    }
}
