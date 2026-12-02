package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class kb9 extends FrameLayout {
    public final ka6 a;
    public final na6 b;
    public final CheckBoxSquare c;

    public kb9(Context context, stb stbVar) {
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
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, tye.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ka6 ka6Var = new ka6(this);
        this.a = ka6Var;
        na6 na6Var = new na6(context, ka6Var, stbVar);
        this.b = na6Var;
        vub.X(na6Var, xtb.G6, stbVar);
        vub.G(na6Var, xtb.J6, stbVar);
        na6Var.setTextSize(1, 15.0f);
        na6Var.setMaxLines(2);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        na6Var.setGravity(i2 | 16);
        na6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = pf6.a0;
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
        addView(na6Var, tye.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        ka6 ka6Var = this.a;
        if (ka6Var != null) {
            canvas.save();
            na6 na6Var = this.b;
            canvas.translate(na6Var.getLeft(), na6Var.getTop());
            if (ka6Var.g(canvas)) {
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
