package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class sc9 extends FrameLayout {
    public final va6 a;
    public final ya6 b;
    public final CheckBoxSquare c;

    public sc9(Context context, hvb hvbVar) {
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
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, j0f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        va6 va6Var = new va6(this);
        this.a = va6Var;
        ya6 ya6Var = new ya6(context, va6Var, hvbVar);
        this.b = ya6Var;
        jwb.X(ya6Var, lvb.G6, hvbVar);
        jwb.G(ya6Var, lvb.J6, hvbVar);
        ya6Var.setTextSize(1, 15.0f);
        ya6Var.setMaxLines(2);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ya6Var.setGravity(i2 | 16);
        ya6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ag6.a0;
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
        addView(ya6Var, j0f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        va6 va6Var = this.a;
        if (va6Var != null) {
            canvas.save();
            ya6 ya6Var = this.b;
            canvas.translate(ya6Var.getLeft(), ya6Var.getTop());
            if (va6Var.g(canvas)) {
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
