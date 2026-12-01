package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class oa9 extends FrameLayout {
    public final q96 a;
    public final t96 b;
    public final CheckBoxSquare c;

    public oa9(Context context, vsb vsbVar) {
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
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, rxe.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        q96 q96Var = new q96(this);
        this.a = q96Var;
        t96 t96Var = new t96(context, q96Var, vsbVar);
        this.b = t96Var;
        xtb.X(t96Var, zsb.G6, vsbVar);
        xtb.G(t96Var, zsb.J6, vsbVar);
        t96Var.setTextSize(1, 15.0f);
        t96Var.setMaxLines(2);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        t96Var.setGravity(i2 | 16);
        t96Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ue6.a0;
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
        addView(t96Var, rxe.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        q96 q96Var = this.a;
        if (q96Var != null) {
            canvas.save();
            t96 t96Var = this.b;
            canvas.translate(t96Var.getLeft(), t96Var.getTop());
            if (q96Var.g(canvas)) {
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
