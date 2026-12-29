package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
public class s61 extends od6 {
    private final Path P;
    public final RectF Q;
    public t61 R;
    public t61 S;

    public s61(Context context) {
        super(context, null);
        this.P = new Path();
        this.Q = new RectF();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.S != null && getMeasuredWidth() > 0) {
            SpannableString spannableString = new SpannableString(" btn");
            spannableString.setSpan(this.S, 1, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - nm.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.S = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t61 t61Var;
        Runnable runnable;
        t61 t61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            t61[] t61VarArr = (t61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), t61.class);
            for (int i = 0; i < t61VarArr.length; i++) {
                t61Var = t61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(t61Var), spanned.getSpanEnd(t61Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        t61Var = null;
        if (action == 0) {
            this.R = t61Var;
            if (t61Var != null) {
                m61 m61Var = t61Var.e;
                if (m61Var == null) {
                    m61Var = new m61(this);
                    t61Var.e = m61Var;
                }
                m61Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (t61Var2 = this.R) != null && t61Var2 != t61Var) {
                m61 m61Var2 = t61Var2.e;
                if (m61Var2 == null) {
                    m61Var2 = new m61(this);
                    t61Var2.e = m61Var2;
                }
                m61Var2.c(false);
                this.R = null;
            }
        } else {
            t61 t61Var3 = this.R;
            if (t61Var3 != null) {
                m61 m61Var3 = t61Var3.e;
                if (m61Var3 == null) {
                    m61Var3 = new m61(this);
                    t61Var3.e = m61Var3;
                }
                m61Var3.c(false);
                if (action == 1 && (runnable = this.R.d) != null) {
                    runnable.run();
                }
            }
            this.R = null;
        }
        if (this.R == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public s61(Context context, ule uleVar) {
        super(context, uleVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
