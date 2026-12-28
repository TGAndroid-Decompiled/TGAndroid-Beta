package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class je9 extends FrameLayout {
    public final hd6 a;
    public final kd6 b;
    public final CheckBoxSquare c;

    public je9(Context context, wie wieVar) {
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
        addView(checkBoxSquare, nqh.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        hd6 hd6Var = new hd6(this);
        this.a = hd6Var;
        kd6 kd6Var = new kd6(context, hd6Var, wieVar);
        this.b = kd6Var;
        cke.X(kd6Var, aje.A6, wieVar);
        cke.G(kd6Var, aje.D6, wieVar);
        kd6Var.setTextSize(1, 15.0f);
        kd6Var.setMaxLines(2);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kd6Var.setGravity(i2 | 16);
        kd6Var.setEllipsize(TextUtils.TruncateAt.END);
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
        addView(kd6Var, nqh.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        hd6 hd6Var = this.a;
        if (hd6Var != null) {
            canvas.save();
            kd6 kd6Var = this.b;
            canvas.translate(kd6Var.getLeft(), kd6Var.getTop());
            if (hd6Var.g(canvas)) {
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
