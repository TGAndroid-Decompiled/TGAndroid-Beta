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
public class h61 extends ic6 {
    private final Path M;
    public final RectF N;
    public i61 O;
    public i61 P;

    public h61(Context context) {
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
        i61 i61Var;
        Runnable runnable;
        i61 i61Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            i61[] i61VarArr = (i61[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), i61.class);
            for (int i = 0; i < i61VarArr.length; i++) {
                i61Var = i61VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(i61Var), spanned.getSpanEnd(i61Var), this.M);
                Path path = this.M;
                RectF rectF = this.N;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        i61Var = null;
        if (action == 0) {
            this.O = i61Var;
            if (i61Var != null) {
                e61 e61Var = i61Var.e;
                if (e61Var == null) {
                    e61Var = new e61(this);
                    i61Var.e = e61Var;
                }
                e61Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (i61Var2 = this.O) != null && i61Var2 != i61Var) {
                e61 e61Var2 = i61Var2.e;
                if (e61Var2 == null) {
                    e61Var2 = new e61(this);
                    i61Var2.e = e61Var2;
                }
                e61Var2.c(false);
                this.O = null;
            }
        } else {
            i61 i61Var3 = this.O;
            if (i61Var3 != null) {
                e61 e61Var3 = i61Var3.e;
                if (e61Var3 == null) {
                    e61Var3 = new e61(this);
                    i61Var3.e = e61Var3;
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

    public h61(Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.M = new Path();
        this.N = new RectF();
    }
}
