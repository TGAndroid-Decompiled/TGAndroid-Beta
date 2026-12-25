package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class tm9 extends FrameLayout {
    public final qj6 a;
    public final tj6 b;
    public final CheckBoxSquare c;

    public tm9(Context context, z6c z6cVar) {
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
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, eff.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        qj6 qj6Var = new qj6(this);
        this.a = qj6Var;
        tj6 tj6Var = new tj6(context, qj6Var, z6cVar);
        this.b = tj6Var;
        f8c.X(tj6Var, d7c.A6, z6cVar);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        tj6Var.setTextSize(1, 15.0f);
        tj6Var.setMaxLines(2);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        tj6Var.setGravity(i2 | 16);
        tj6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = uo6.a0;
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
        addView(tj6Var, eff.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        qj6 qj6Var = this.a;
        if (qj6Var != null) {
            canvas.save();
            tj6 tj6Var = this.b;
            canvas.translate(tj6Var.getLeft(), tj6Var.getTop());
            if (qj6Var.g(canvas)) {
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
