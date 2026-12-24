package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class a42 extends g14 {
    public final a52 g0;

    public a42(a52 a52Var, Context context, j42 j42Var, h8c h8cVar) {
        super(context, j42Var, null, 1, true, h8cVar);
        this.g0 = a52Var;
    }

    @Override
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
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
        if (eVar instanceof yx1) {
            yx1.L6(menu, ((yx1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.g0;
        a42 a42Var = a52Var.b2;
        if (!a52Var.D2) {
            if (motionEvent.getX() > a42Var.getEditText().getLeft() && motionEvent.getX() < a42Var.getEditText().getRight() && motionEvent.getY() > a42Var.getEditText().getTop() && motionEvent.getY() < a42Var.getEditText().getBottom()) {
                a52Var.A0(a42Var.getEditText(), true);
            } else {
                a52Var.A0(a42Var.getEditText(), false);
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
        a52 a52Var = this.g0;
        a52Var.w1();
        if (a52Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            a52Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.g0.t3 = true;
    }
}
