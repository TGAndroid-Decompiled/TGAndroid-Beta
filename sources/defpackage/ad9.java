package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class ad9 extends FrameLayout {
    public final ab6 a;
    public final db6 b;
    public final CheckBoxSquare c;

    public ad9(Context context, nvb nvbVar) {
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
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, n0f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ab6 ab6Var = new ab6(this);
        this.a = ab6Var;
        db6 db6Var = new db6(context, ab6Var, nvbVar);
        this.b = db6Var;
        qwb.X(db6Var, svb.G6, nvbVar);
        qwb.G(db6Var, svb.J6, nvbVar);
        db6Var.setTextSize(1, 15.0f);
        db6Var.setMaxLines(2);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        db6Var.setGravity(i2 | 16);
        db6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = fg6.a0;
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
        addView(db6Var, n0f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        ab6 ab6Var = this.a;
        if (ab6Var != null) {
            canvas.save();
            db6 db6Var = this.b;
            canvas.translate(db6Var.getLeft(), db6Var.getTop());
            if (ab6Var.g(canvas)) {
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
