package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class qa9 extends FrameLayout {
    public final x96 a;
    public final aa6 b;
    public final CheckBoxSquare c;

    public qa9(Context context, wue wueVar) {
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
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, g2i.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        x96 x96Var = new x96(this);
        this.a = x96Var;
        aa6 aa6Var = new aa6(context, x96Var, wueVar);
        this.b = aa6Var;
        bwe.X(aa6Var, ave.A6, wueVar);
        bwe.G(aa6Var, ave.D6, wueVar);
        aa6Var.setTextSize(1, 15.0f);
        aa6Var.setMaxLines(2);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        aa6Var.setGravity(i2 | 16);
        aa6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = rf6.a0;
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
        addView(aa6Var, g2i.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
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
        x96 x96Var = this.a;
        if (x96Var != null) {
            canvas.save();
            aa6 aa6Var = this.b;
            canvas.translate(aa6Var.getLeft(), aa6Var.getTop());
            if (x96Var.g(canvas)) {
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
