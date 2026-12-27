package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class nn9 extends FrameLayout {
    public final mj6 a;
    public final pj6 b;
    public final CheckBoxSquare c;

    public nn9(Context context, krd krdVar) {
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
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, tzg.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        mj6 mj6Var = new mj6(this);
        this.a = mj6Var;
        pj6 pj6Var = new pj6(context, mj6Var, krdVar);
        this.b = pj6Var;
        qsd.X(pj6Var, ord.A6, krdVar);
        qsd.G(pj6Var, ord.D6, krdVar);
        pj6Var.setTextSize(1, 15.0f);
        pj6Var.setMaxLines(2);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        pj6Var.setGravity(i2 | 16);
        pj6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = qo6.a0;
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
        addView(pj6Var, tzg.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        mj6 mj6Var = this.a;
        if (mj6Var != null) {
            canvas.save();
            pj6 pj6Var = this.b;
            canvas.translate(pj6Var.getLeft(), pj6Var.getTop());
            if (mj6Var.g(canvas)) {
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
