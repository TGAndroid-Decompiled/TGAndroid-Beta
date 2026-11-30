package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class p99 extends FrameLayout {
    public final s86 a;
    public final v86 b;
    public final CheckBoxSquare c;

    public p99(Context context, trb trbVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, rwe.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        s86 s86Var = new s86(this);
        this.a = s86Var;
        v86 v86Var = new v86(context, s86Var, trbVar);
        this.b = v86Var;
        vsb.X(v86Var, xrb.G6, trbVar);
        vsb.G(v86Var, xrb.J6, trbVar);
        v86Var.setTextSize(1, 15.0f);
        v86Var.setMaxLines(2);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        v86Var.setGravity(i2 | 16);
        v86Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = xd6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 16.0f;
        } else {
            f = 58.0f;
        }
        if (z) {
            f2 = 58.0f;
        } else {
            f2 = 16.0f;
        }
        addView(v86Var, rwe.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
        setWillNotDraw(false);
    }

    public CheckBoxSquare getCheckBox() {
        return this.c;
    }

    public TextView getTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s86 s86Var = this.a;
        if (s86Var != null) {
            canvas.save();
            v86 v86Var = this.b;
            canvas.translate(v86Var.getLeft(), v86Var.getTop());
            if (s86Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    public void setChecked(boolean z) {
        this.c.a(z, true);
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
