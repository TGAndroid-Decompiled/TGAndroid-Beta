package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class j89 extends FrameLayout {
    public final p76 a;
    public final s76 b;
    public final CheckBoxSquare c;

    public j89(Context context, kqb kqbVar) {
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
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, que.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        p76 p76Var = new p76(this);
        this.a = p76Var;
        s76 s76Var = new s76(context, p76Var, kqbVar);
        this.b = s76Var;
        nrb.X(s76Var, pqb.G6, kqbVar);
        nrb.G(s76Var, pqb.J6, kqbVar);
        s76Var.setTextSize(1, 15.0f);
        s76Var.setMaxLines(2);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        s76Var.setGravity(i2 | 16);
        s76Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = sc6.a0;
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
        addView(s76Var, que.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        p76 p76Var = this.a;
        if (p76Var != null) {
            canvas.save();
            s76 s76Var = this.b;
            canvas.translate(s76Var.getLeft(), s76Var.getTop());
            if (p76Var.g(canvas)) {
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
