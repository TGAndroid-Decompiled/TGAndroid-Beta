package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class cf9 extends FrameLayout {
    public final dd6 a;
    public final gd6 b;
    public final CheckBoxSquare c;

    public cf9(Context context, ayb aybVar) {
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
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, j3f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        dd6 dd6Var = new dd6(this);
        this.a = dd6Var;
        gd6 gd6Var = new gd6(context, dd6Var, aybVar);
        this.b = gd6Var;
        gzb.X(gd6Var, eyb.A6, aybVar);
        gzb.G(gd6Var, eyb.D6, aybVar);
        gd6Var.setTextSize(1, 15.0f);
        gd6Var.setMaxLines(2);
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gd6Var.setGravity(i2 | 16);
        gd6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ii6.a0;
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
        addView(gd6Var, j3f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        dd6 dd6Var = this.a;
        if (dd6Var != null) {
            canvas.save();
            gd6 gd6Var = this.b;
            canvas.translate(gd6Var.getLeft(), gd6Var.getTop());
            if (dd6Var.g(canvas)) {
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
