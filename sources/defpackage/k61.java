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
public class k61 extends id6 {
    private final Path M;
    public final RectF N;
    public l61 O;
    public l61 P;

    public k61(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.P.a()) - bm.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.P = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l61 l61Var;
        Runnable runnable;
        l61 l61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            l61[] l61VarArr = (l61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), l61.class);
            for (int i = 0; i < l61VarArr.length; i++) {
                l61Var = l61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(l61Var), spanned.getSpanEnd(l61Var), this.M);
                Path path = this.M;
                RectF rectF = this.N;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        l61Var = null;
        if (action == 0) {
            this.O = l61Var;
            if (l61Var != null) {
                e61 e61Var = l61Var.e;
                if (e61Var == null) {
                    e61Var = new e61(this);
                    l61Var.e = e61Var;
                }
                e61Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (l61Var2 = this.O) != null && l61Var2 != l61Var) {
                e61 e61Var2 = l61Var2.e;
                if (e61Var2 == null) {
                    e61Var2 = new e61(this);
                    l61Var2.e = e61Var2;
                }
                e61Var2.c(false);
                this.O = null;
            }
        } else {
            l61 l61Var3 = this.O;
            if (l61Var3 != null) {
                e61 e61Var3 = l61Var3.e;
                if (e61Var3 == null) {
                    e61Var3 = new e61(this);
                    l61Var3.e = e61Var3;
                }
                e61Var3.c(false);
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

    public k61(Context context, cyb cybVar) {
        super(context, cybVar);
        this.M = new Path();
        this.N = new RectF();
    }
}
