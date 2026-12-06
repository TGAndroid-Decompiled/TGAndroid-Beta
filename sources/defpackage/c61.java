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
public class c61 extends db6 {
    private final Path M;
    public final RectF N;
    public d61 O;
    public d61 P;

    public c61(Context context) {
        super(context, null);
        this.M = new Path();
        this.N = new RectF();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.P != null && getMeasuredWidth() > 0) {
            SpannableString spannableString = new SpannableString(" btn");
            spannableString.setSpan(this.P, 1, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.P.a()) - ul.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.P = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d61 d61Var;
        Runnable runnable;
        d61 d61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            d61[] d61VarArr = (d61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), d61.class);
            for (int i = 0; i < d61VarArr.length; i++) {
                d61Var = d61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(d61Var), spanned.getSpanEnd(d61Var), this.M);
                Path path = this.M;
                RectF rectF = this.N;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        d61Var = null;
        if (action == 0) {
            this.O = d61Var;
            if (d61Var != null) {
                z51 z51Var = d61Var.e;
                if (z51Var == null) {
                    z51Var = new z51(this);
                    d61Var.e = z51Var;
                }
                z51Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (d61Var2 = this.O) != null && d61Var2 != d61Var) {
                z51 z51Var2 = d61Var2.e;
                if (z51Var2 == null) {
                    z51Var2 = new z51(this);
                    d61Var2.e = z51Var2;
                }
                z51Var2.c(false);
                this.O = null;
            }
        } else {
            d61 d61Var3 = this.O;
            if (d61Var3 != null) {
                z51 z51Var3 = d61Var3.e;
                if (z51Var3 == null) {
                    z51Var3 = new z51(this);
                    d61Var3.e = z51Var3;
                }
                z51Var3.c(false);
                if (action == 1 && (runnable = this.O.d) != null) {
                    runnable.run();
                }
            }
            this.O = null;
        }
        if (this.O == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public c61(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.M = new Path();
        this.N = new RectF();
    }
}
