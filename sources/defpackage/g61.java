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
public class g61 extends aa6 {
    private final Path P;
    public final RectF Q;
    public h61 R;
    public h61 S;

    public g61(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - pm.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.S = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h61 h61Var;
        Runnable runnable;
        h61 h61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            h61[] h61VarArr = (h61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), h61.class);
            for (int i = 0; i < h61VarArr.length; i++) {
                h61Var = h61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(h61Var), spanned.getSpanEnd(h61Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        h61Var = null;
        if (action == 0) {
            this.R = h61Var;
            if (h61Var != null) {
                a61 a61Var = h61Var.e;
                if (a61Var == null) {
                    a61Var = new a61(this);
                    h61Var.e = a61Var;
                }
                a61Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (h61Var2 = this.R) != null && h61Var2 != h61Var) {
                a61 a61Var2 = h61Var2.e;
                if (a61Var2 == null) {
                    a61Var2 = new a61(this);
                    h61Var2.e = a61Var2;
                }
                a61Var2.c(false);
                this.R = null;
            }
        } else {
            h61 h61Var3 = this.R;
            if (h61Var3 != null) {
                a61 a61Var3 = h61Var3.e;
                if (a61Var3 == null) {
                    a61Var3 = new a61(this);
                    h61Var3.e = a61Var3;
                }
                a61Var3.c(false);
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

    public g61(Context context, wue wueVar) {
        super(context, wueVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
