package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
public abstract class mtb extends ScrollView implements hrd {
    public final go H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public int O;
    public boolean P;
    public final krd a;
    public final n7 b;
    public final int c;
    public final fla d;
    public final ArrayList e;
    public cp5 f;
    public final btb h;
    public boolean n;
    public qhe r;
    public final go s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public mtb(Context context, krd krdVar, btb btbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        d93 d93Var = d93.h;
        this.s = new go(this, 0L, 300L, d93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new go(this, 0L, 300L, d93Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = krdVar;
        this.h = btbVar;
        setVerticalScrollBarEnabled(false);
        an.z3(this, ord.v0(null, ord.X5, false));
        fla flaVar = new fla(this, context);
        this.d = flaVar;
        addView(flaVar, tzg.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        qsd.l(n7Var, 34, ord.Gi, krdVar);
        qsd.X(n7Var, ord.A6, krdVar);
        int i2 = ord.Hi;
        qsd.l(n7Var, 30, i2, krdVar);
        qsd.l(n7Var, 36, i2, krdVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        flaVar.addView(n7Var);
        n7Var.setHintText(qo6.M0(2131745398, null));
        this.c = (int) n7Var.getPaint().measureText(qo6.M0(2131745398, null));
        n7Var.addTextChangedListener(new is6(this, (byte) 19));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), an.M(8.0f) + scrollY, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - an.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - an.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = de9.v(20.0f, this.M, rect.top);
        rect.bottom = de9.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        fla flaVar = this.d;
        if (flaVar != null) {
            flaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(qhe qheVar) {
        this.r = qheVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        krd krdVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(ord.u0(ord.Gi, krdVar));
                int i = ord.Hi;
                n7Var.setCursorColor(ord.u0(i, krdVar));
                n7Var.setHandlesColor(ord.u0(i, krdVar));
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        an.z3(this, ord.v0(null, ord.X5, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
