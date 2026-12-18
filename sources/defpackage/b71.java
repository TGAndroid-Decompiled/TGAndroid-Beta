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
public class b71 extends mi6 {
    private final Path P;
    public final RectF Q;
    public c71 R;
    public c71 S;

    public b71(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - cm.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.S = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c71 c71Var;
        Runnable runnable;
        c71 c71Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            c71[] c71VarArr = (c71[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), c71.class);
            for (int i = 0; i < c71VarArr.length; i++) {
                c71Var = c71VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(c71Var), spanned.getSpanEnd(c71Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        c71Var = null;
        if (action == 0) {
            this.R = c71Var;
            if (c71Var != null) {
                v61 v61Var = c71Var.e;
                if (v61Var == null) {
                    v61Var = new v61(this);
                    c71Var.e = v61Var;
                }
                v61Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (c71Var2 = this.R) != null && c71Var2 != c71Var) {
                v61 v61Var2 = c71Var2.e;
                if (v61Var2 == null) {
                    v61Var2 = new v61(this);
                    c71Var2.e = v61Var2;
                }
                v61Var2.c(false);
                this.R = null;
            }
        } else {
            c71 c71Var3 = this.R;
            if (c71Var3 != null) {
                v61 v61Var3 = c71Var3.e;
                if (v61Var3 == null) {
                    v61Var3 = new v61(this);
                    c71Var3.e = v61Var3;
                }
                v61Var3.c(false);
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

    public b71(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
