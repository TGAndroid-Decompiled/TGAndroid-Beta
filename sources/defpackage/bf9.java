package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class bf9 extends FrameLayout {
    public final cd6 a;
    public final fd6 b;
    public final CheckBoxSquare c;

    public bf9(Context context, yxb yxbVar) {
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
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, h3f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        cd6 cd6Var = new cd6(this);
        this.a = cd6Var;
        fd6 fd6Var = new fd6(context, cd6Var, yxbVar);
        this.b = fd6Var;
        ezb.X(fd6Var, cyb.A6, yxbVar);
        ezb.G(fd6Var, cyb.D6, yxbVar);
        fd6Var.setTextSize(1, 15.0f);
        fd6Var.setMaxLines(2);
        if (hi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fd6Var.setGravity(i2 | 16);
        fd6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = hi6.a0;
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
        addView(fd6Var, h3f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        cd6 cd6Var = this.a;
        if (cd6Var != null) {
            canvas.save();
            fd6 fd6Var = this.b;
            canvas.translate(fd6Var.getLeft(), fd6Var.getTop());
            if (cd6Var.g(canvas)) {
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
