package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class ri6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final ui6 e2;

    public ri6(ui6 ui6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ui6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        ui6 ui6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                hw7 hw7Var = ui6Var.f;
                if (!z && !ui6Var.b.isFocused()) {
                    f = 0.0f;
                }
                hw7Var.b(f, f, true);
                if (z) {
                    ui6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                vi6 vi6Var = ui6Var.h0;
                hw7 hw7Var2 = ui6Var.f;
                if (!z && !ui6Var.a.isFocused()) {
                    f = 0.0f;
                }
                hw7Var2.b(f, f, true);
                if (z) {
                    vi6Var.c.setEditText(this);
                    vi6Var.c.setDispatchBackWhenEmpty(true);
                    if (ui6Var.F == 2) {
                        ui6.n(ui6Var, sc6.M0(2131742482, null));
                        return;
                    }
                    return;
                } else if (ui6Var.F == 2) {
                    ui6.n(ui6Var, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                ui6 ui6Var = this.e2;
                ri6 ri6Var = ui6Var.a;
                if (i == 67 && ui6Var.b.length() == 0) {
                    ri6Var.requestFocus();
                    ri6Var.setSelection(ri6Var.length());
                    ri6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.d2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    vi6 vi6Var = this.e2.h0;
                    short s = vi6.A0;
                    if (!vi6Var.L1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
