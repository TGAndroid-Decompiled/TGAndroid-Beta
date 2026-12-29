package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class bg9 extends FrameLayout {
    public final ld6 a;
    public final od6 b;
    public final CheckBoxSquare c;

    public bg9(Context context, ule uleVar) {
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
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, euh.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ld6 ld6Var = new ld6(this);
        this.a = ld6Var;
        od6 od6Var = new od6(context, ld6Var, uleVar);
        this.b = od6Var;
        ane.X(od6Var, yle.A6, uleVar);
        ane.G(od6Var, yle.D6, uleVar);
        od6Var.setTextSize(1, 15.0f);
        od6Var.setMaxLines(2);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        od6Var.setGravity(i2 | 16);
        od6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = fj6.a0;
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
        addView(od6Var, euh.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        ld6 ld6Var = this.a;
        if (ld6Var != null) {
            canvas.save();
            od6 od6Var = this.b;
            canvas.translate(od6Var.getLeft(), od6Var.getTop());
            if (ld6Var.g(canvas)) {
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
