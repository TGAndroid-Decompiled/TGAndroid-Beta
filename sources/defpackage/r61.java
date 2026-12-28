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
public class r61 extends kd6 {
    private final Path P;
    public final RectF Q;
    public s61 R;
    public s61 S;

    public r61(Context context) {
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
        s61 s61Var;
        Runnable runnable;
        s61 s61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            s61[] s61VarArr = (s61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), s61.class);
            for (int i = 0; i < s61VarArr.length; i++) {
                s61Var = s61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(s61Var), spanned.getSpanEnd(s61Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        s61Var = null;
        if (action == 0) {
            this.R = s61Var;
            if (s61Var != null) {
                l61 l61Var = s61Var.e;
                if (l61Var == null) {
                    l61Var = new l61(this);
                    s61Var.e = l61Var;
                }
                l61Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (s61Var2 = this.R) != null && s61Var2 != s61Var) {
                l61 l61Var2 = s61Var2.e;
                if (l61Var2 == null) {
                    l61Var2 = new l61(this);
                    s61Var2.e = l61Var2;
                }
                l61Var2.c(false);
                this.R = null;
            }
        } else {
            s61 s61Var3 = this.R;
            if (s61Var3 != null) {
                l61 l61Var3 = s61Var3.e;
                if (l61Var3 == null) {
                    l61Var3 = new l61(this);
                    s61Var3.e = l61Var3;
                }
                l61Var3.c(false);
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

    public r61(Context context, wie wieVar) {
        super(context, wieVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
