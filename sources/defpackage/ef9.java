package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class ef9 extends FrameLayout {
    public final fd6 a;
    public final id6 b;
    public final CheckBoxSquare c;

    public ef9(Context context, cyb cybVar) {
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
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, l3f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        fd6 fd6Var = new fd6(this);
        this.a = fd6Var;
        id6 id6Var = new id6(context, fd6Var, cybVar);
        this.b = id6Var;
        izb.X(id6Var, gyb.A6, cybVar);
        izb.G(id6Var, gyb.D6, cybVar);
        id6Var.setTextSize(1, 15.0f);
        id6Var.setMaxLines(2);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        id6Var.setGravity(i2 | 16);
        id6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ki6.a0;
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
        addView(id6Var, l3f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        fd6 fd6Var = this.a;
        if (fd6Var != null) {
            canvas.save();
            id6 id6Var = this.b;
            canvas.translate(id6Var.getLeft(), id6Var.getTop());
            if (fd6Var.g(canvas)) {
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
