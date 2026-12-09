package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class fe9 extends FrameLayout {
    public final fc6 a;
    public final ic6 b;
    public final CheckBoxSquare c;

    public fe9(Context context, iwb iwbVar) {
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
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, k1f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        fc6 fc6Var = new fc6(this);
        this.a = fc6Var;
        ic6 ic6Var = new ic6(context, fc6Var, iwbVar);
        this.b = ic6Var;
        lxb.X(ic6Var, nwb.G6, iwbVar);
        lxb.G(ic6Var, nwb.J6, iwbVar);
        ic6Var.setTextSize(1, 15.0f);
        ic6Var.setMaxLines(2);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ic6Var.setGravity(i2 | 16);
        ic6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = kh6.a0;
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
        addView(ic6Var, k1f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        fc6 fc6Var = this.a;
        if (fc6Var != null) {
            canvas.save();
            ic6 ic6Var = this.b;
            canvas.translate(ic6Var.getLeft(), ic6Var.getTop());
            if (fc6Var.g(canvas)) {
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
