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
public class b81 extends vj6 {
    private final Path P;
    public final RectF Q;
    public c81 R;
    public c81 S;

    public b81(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - cn.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.S = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c81 c81Var;
        Runnable runnable;
        c81 c81Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            c81[] c81VarArr = (c81[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), c81.class);
            for (int i = 0; i < c81VarArr.length; i++) {
                c81Var = c81VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(c81Var), spanned.getSpanEnd(c81Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        c81Var = null;
        if (action == 0) {
            this.R = c81Var;
            if (c81Var != null) {
                v71 v71Var = c81Var.e;
                if (v71Var == null) {
                    v71Var = new v71(this);
                    c81Var.e = v71Var;
                }
                v71Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (c81Var2 = this.R) != null && c81Var2 != c81Var) {
                v71 v71Var2 = c81Var2.e;
                if (v71Var2 == null) {
                    v71Var2 = new v71(this);
                    c81Var2.e = v71Var2;
                }
                v71Var2.c(false);
                this.R = null;
            }
        } else {
            c81 c81Var3 = this.R;
            if (c81Var3 != null) {
                v71 v71Var3 = c81Var3.e;
                if (v71Var3 == null) {
                    v71Var3 = new v71(this);
                    c81Var3.e = v71Var3;
                }
                v71Var3.c(false);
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

    public b81(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
