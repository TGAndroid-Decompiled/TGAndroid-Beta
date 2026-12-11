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
public abstract class bib extends ScrollView implements bwb {
    public final fn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public boolean M;
    public final ewb a;
    public final n7 b;
    public final int c;
    public final raa d;
    public final ArrayList e;
    public li5 f;
    public final qhb h;
    public boolean n;
    public xkc r;
    public final fn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public bib(Context context, ewb ewbVar, qhb qhbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        r63 r63Var = r63.h;
        this.s = new fn(this, 0L, 300L, r63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new fn(this, 0L, 300L, r63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = ewbVar;
        this.h = qhbVar;
        setVerticalScrollBarEnabled(false);
        am.x3(this, jwb.x0(null, jwb.d6, false));
        raa raaVar = new raa(this, context);
        this.d = raaVar;
        addView(raaVar, b1f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        hxb.l(n7Var, 34, jwb.Mi, ewbVar);
        hxb.X(n7Var, jwb.G6, ewbVar);
        int i2 = jwb.Ni;
        hxb.l(n7Var, 30, i2, ewbVar);
        hxb.l(n7Var, 36, i2, ewbVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        raaVar.addView(n7Var);
        n7Var.setHintText(jh6.M0(2131745492, null));
        this.c = (int) n7Var.getPaint().measureText(jh6.M0(2131745492, null));
        n7Var.addTextChangedListener(new rl6(this, (byte) 17));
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
        canvas.drawRect(0.0f, scrollY2, getWidth(), am.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - am.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - am.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = gp9.w(20.0f, this.J, rect.top);
        rect.bottom = gp9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        raa raaVar = this.d;
        if (raaVar != null) {
            raaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(xkc xkcVar) {
        this.r = xkcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        ewb ewbVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(jwb.w0(jwb.Mi, ewbVar));
                int i = jwb.Ni;
                n7Var.setCursorColor(jwb.w0(i, ewbVar));
                n7Var.setHandlesColor(jwb.w0(i, ewbVar));
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        am.x3(this, jwb.x0(null, jwb.d6, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
