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
public abstract class akb extends ScrollView implements zxb {
    public final gn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public boolean M;
    public final cyb a;
    public final n7 b;
    public final int c;
    public final bca d;
    public final ArrayList e;
    public lj5 f;
    public final ojb h;
    public boolean n;
    public cnc r;
    public final gn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public akb(Context context, cyb cybVar, ojb ojbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        f73 f73Var = f73.h;
        this.s = new gn(this, 0L, 300L, f73Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new gn(this, 0L, 300L, f73Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = cybVar;
        this.h = ojbVar;
        setVerticalScrollBarEnabled(false);
        bm.x3(this, gyb.v0(null, gyb.X5, false));
        bca bcaVar = new bca(this, context);
        this.d = bcaVar;
        addView(bcaVar, l3f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 8, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        izb.l(n7Var, 34, gyb.Gi, cybVar);
        izb.X(n7Var, gyb.A6, cybVar);
        int i2 = gyb.Hi;
        izb.l(n7Var, 30, i2, cybVar);
        izb.l(n7Var, 36, i2, cybVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        bcaVar.addView(n7Var);
        n7Var.setHintText(ki6.M0(2131745476, null));
        this.c = (int) n7Var.getPaint().measureText(ki6.M0(2131745476, null));
        n7Var.addTextChangedListener(new sm6(this, (byte) 17));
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
        canvas.drawRect(0.0f, scrollY2, getWidth(), bm.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - bm.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - bm.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = ss9.v(20.0f, this.J, rect.top);
        rect.bottom = ss9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        bca bcaVar = this.d;
        if (bcaVar != null) {
            bcaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(cnc cncVar) {
        this.r = cncVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        cyb cybVar = this.a;
        n7 n7Var = this.b;
        if (n7Var != null) {
            try {
                n7Var.setHintColor(gyb.u0(gyb.Gi, cybVar));
                int i = gyb.Hi;
                n7Var.setCursorColor(gyb.u0(i, cybVar));
                n7Var.setHandlesColor(gyb.u0(i, cybVar));
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        bm.x3(this, gyb.v0(null, gyb.X5, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
