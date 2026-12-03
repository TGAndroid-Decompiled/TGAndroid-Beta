package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class kb9 extends FrameLayout {
    public final la6 a;
    public final oa6 b;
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
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, sye.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        la6 la6Var = new la6(this);
        this.a = la6Var;
        oa6 oa6Var = new oa6(context, la6Var, stbVar);
        this.b = oa6Var;
        uub.X(oa6Var, wtb.G6, stbVar);
        uub.G(oa6Var, wtb.J6, stbVar);
        oa6Var.setTextSize(1, 15.0f);
        oa6Var.setMaxLines(2);
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        oa6Var.setGravity(i2 | 16);
        oa6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = qf6.a0;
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
        addView(oa6Var, sye.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        la6 la6Var = this.a;
        if (la6Var != null) {
            canvas.save();
            oa6 oa6Var = this.b;
            canvas.translate(oa6Var.getLeft(), oa6Var.getTop());
            if (la6Var.g(canvas)) {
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
