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
public abstract class ttb extends ScrollView implements e8c {
    public final io H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public int O;
    public boolean P;
    public final h8c a;
    public final n7 b;
    public final int c;
    public final nla d;
    public final ArrayList e;
    public lp5 f;
    public final itb h;
    public boolean n;
    public kyc r;
    public final io s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public ttb(Context context, h8c h8cVar, itb itbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        m93 m93Var = m93.h;
        this.s = new io(this, 0L, 300L, m93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new io(this, 0L, 300L, m93Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = h8cVar;
        this.h = itbVar;
        setVerticalScrollBarEnabled(false);
        cn.y3(this, l8c.v0(null, l8c.X5, false));
        nla nlaVar = new nla(this, context);
        this.d = nlaVar;
        addView(nlaVar, mgf.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        n9c.l(n7Var, 34, l8c.Gi, h8cVar);
        n9c.X(n7Var, l8c.A6, h8cVar);
        int i2 = l8c.Hi;
        n9c.l(n7Var, 30, i2, h8cVar);
        n9c.l(n7Var, 36, i2, h8cVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        nlaVar.addView(n7Var);
        n7Var.setHintText(xo6.M0(2131745395, null));
        this.c = (int) n7Var.getPaint().measureText(xo6.M0(2131745395, null));
        n7Var.addTextChangedListener(new os6(this, (byte) 18));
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
        canvas.drawRect(0.0f, scrollY2, getWidth(), cn.M(8.0f) + scrollY, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - cn.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - cn.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = dg9.w(20.0f, this.M, rect.top);
        rect.bottom = dg9.w(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        nla nlaVar = this.d;
        if (nlaVar != null) {
            nlaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(kyc kycVar) {
        this.r = kycVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        h8c h8cVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(l8c.u0(l8c.Gi, h8cVar));
                int i = l8c.Hi;
                n7Var.setCursorColor(l8c.u0(i, h8cVar));
                n7Var.setHandlesColor(l8c.u0(i, h8cVar));
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        cn.y3(this, l8c.v0(null, l8c.X5, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
