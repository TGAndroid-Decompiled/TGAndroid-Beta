package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class tn9 extends FrameLayout {
    public final sj6 a;
    public final vj6 b;
    public final CheckBoxSquare c;

    public tn9(Context context, h8c h8cVar) {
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
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, mgf.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        sj6 sj6Var = new sj6(this);
        this.a = sj6Var;
        vj6 vj6Var = new vj6(context, sj6Var, h8cVar);
        this.b = vj6Var;
        n9c.X(vj6Var, l8c.A6, h8cVar);
        n9c.G(vj6Var, l8c.D6, h8cVar);
        vj6Var.setTextSize(1, 15.0f);
        vj6Var.setMaxLines(2);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        vj6Var.setGravity(i2 | 16);
        vj6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = xo6.a0;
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
        addView(vj6Var, mgf.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        sj6 sj6Var = this.a;
        if (sj6Var != null) {
            canvas.save();
            vj6 vj6Var = this.b;
            canvas.translate(vj6Var.getLeft(), vj6Var.getTop());
            if (sj6Var.g(canvas)) {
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
