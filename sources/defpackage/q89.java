package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class q89 extends FrameLayout {
    public final k86 a;
    public final n86 b;
    public final CheckBoxSquare c;

    public q89(Context context, wqb wqbVar) {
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
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, dve.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        k86 k86Var = new k86(this);
        this.a = k86Var;
        n86 n86Var = new n86(context, k86Var, wqbVar);
        this.b = n86Var;
        asb.X(n86Var, brb.G6, wqbVar);
        asb.G(n86Var, brb.J6, wqbVar);
        n86Var.setTextSize(1, 15.0f);
        n86Var.setMaxLines(2);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        n86Var.setGravity(i2 | 16);
        n86Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = nd6.a0;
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
        addView(n86Var, dve.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        k86 k86Var = this.a;
        if (k86Var != null) {
            canvas.save();
            n86 n86Var = this.b;
            canvas.translate(n86Var.getLeft(), n86Var.getTop());
            if (k86Var.g(canvas)) {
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
