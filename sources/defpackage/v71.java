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
public class v71 extends pj6 {
    private final Path P;
    public final RectF Q;
    public w71 R;
    public w71 S;

    public v71(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - an.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.S = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w71 w71Var;
        Runnable runnable;
        w71 w71Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            w71[] w71VarArr = (w71[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), w71.class);
            for (int i = 0; i < w71VarArr.length; i++) {
                w71Var = w71VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(w71Var), spanned.getSpanEnd(w71Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        w71Var = null;
        if (action == 0) {
            this.R = w71Var;
            if (w71Var != null) {
                p71 p71Var = w71Var.e;
                if (p71Var == null) {
                    p71Var = new p71(this);
                    w71Var.e = p71Var;
                }
                p71Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (w71Var2 = this.R) != null && w71Var2 != w71Var) {
                p71 p71Var2 = w71Var2.e;
                if (p71Var2 == null) {
                    p71Var2 = new p71(this);
                    w71Var2.e = p71Var2;
                }
                p71Var2.c(false);
                this.R = null;
            }
        } else {
            w71 w71Var3 = this.R;
            if (w71Var3 != null) {
                p71 p71Var3 = w71Var3.e;
                if (p71Var3 == null) {
                    p71Var3 = new p71(this);
                    w71Var3.e = p71Var3;
                }
                p71Var3.c(false);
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

    public v71(Context context, krd krdVar) {
        super(context, krdVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
