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
public abstract class chb extends ScrollView implements evb {
    public final um E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public boolean M;
    public final hvb a;
    public final m7 b;
    public final int c;
    public final s9a d;
    public final ArrayList e;
    public ch5 f;
    public final rgb h;
    public boolean n;
    public fkc r;
    public final um s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public chb(Context context, hvb hvbVar, rgb rgbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        j63 j63Var = j63.h;
        this.s = new um(this, 0L, 300L, j63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new um(this, 0L, 300L, j63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = hvbVar;
        this.h = rgbVar;
        setVerticalScrollBarEnabled(false);
        pl.w3(this, lvb.w0(null, lvb.d6, false));
        s9a s9aVar = new s9a(this, context);
        this.d = s9aVar;
        addView(s9aVar, j0f.c(-2.0f, -1));
        m7 m7Var = new m7((byte) 8, context, this);
        this.b = m7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            m7Var.setRevealOnFocusHint(false);
        }
        m7Var.setTextSize(1, 16.0f);
        jwb.l(m7Var, 34, lvb.Oi, hvbVar);
        jwb.X(m7Var, lvb.G6, hvbVar);
        int i2 = lvb.Pi;
        jwb.l(m7Var, 30, i2, hvbVar);
        jwb.l(m7Var, 36, i2, hvbVar);
        m7Var.setCursorWidth(1.5f);
        m7Var.setInputType(m7Var.getInputType() | 176);
        m7Var.setSingleLine(true);
        m7Var.setBackgroundDrawable(null);
        m7Var.setVerticalScrollBarEnabled(false);
        m7Var.setHorizontalScrollBarEnabled(false);
        m7Var.setTextIsSelectable(false);
        m7Var.setPadding(0, 0, 0, 0);
        m7Var.setImeOptions(268435462);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        m7Var.setGravity(i | 16);
        s9aVar.addView(m7Var);
        m7Var.setHintText(ag6.M0(2131745508, null));
        this.c = (int) m7Var.getPaint().measureText(ag6.M0(2131745508, null));
        m7Var.addTextChangedListener(new am6(this, (byte) 15));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), pl.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - pl.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - pl.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = io9.v(20.0f, this.J, rect.top);
        rect.bottom = io9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        s9a s9aVar = this.d;
        if (s9aVar != null) {
            s9aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(fkc fkcVar) {
        this.r = fkcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        hvb hvbVar = this.a;
        m7 m7Var = this.b;
        if (m7Var != null) {
            try {
                m7Var.setHintColor(lvb.v0(lvb.Oi, hvbVar));
                int i = lvb.Pi;
                m7Var.setCursorColor(lvb.v0(i, hvbVar));
                m7Var.setHandlesColor(lvb.v0(i, hvbVar));
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        pl.w3(this, lvb.w0(null, lvb.d6, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
