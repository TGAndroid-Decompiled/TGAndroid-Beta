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
public abstract class tcb extends ScrollView implements tqb {
    public final mn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public boolean M;
    public final wqb a;
    public final l7 b;
    public final int c;
    public final s5a d;
    public final ArrayList e;
    public te5 f;
    public final hcb h;
    public boolean n;
    public rfc r;
    public final mn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public tcb(Context context, wqb wqbVar, hcb hcbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        r53 r53Var = r53.h;
        this.s = new mn(this, 0L, 300L, r53Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new mn(this, 0L, 300L, r53Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = wqbVar;
        this.h = hcbVar;
        setVerticalScrollBarEnabled(false);
        hm.u3(this, brb.w0(null, brb.d6, false));
        s5a s5aVar = new s5a(this, context);
        this.d = s5aVar;
        addView(s5aVar, dve.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 8, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        asb.l(l7Var, 34, brb.Oi, wqbVar);
        asb.X(l7Var, brb.G6, wqbVar);
        int i2 = brb.Pi;
        asb.l(l7Var, 30, i2, wqbVar);
        asb.l(l7Var, 36, i2, wqbVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        s5aVar.addView(l7Var);
        l7Var.setHintText(nd6.M0(2131745532, null));
        this.c = (int) l7Var.getPaint().measureText(nd6.M0(2131745532, null));
        l7Var.addTextChangedListener(new ti6(this, (byte) 16));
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
        canvas.drawRect(0.0f, scrollY2, getWidth(), hm.L(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - hm.L(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - hm.L(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = mk9.w(20.0f, this.J, rect.top);
        rect.bottom = mk9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        s5a s5aVar = this.d;
        if (s5aVar != null) {
            s5aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(rfc rfcVar) {
        this.r = rfcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        wqb wqbVar = this.a;
        l7 l7Var = this.b;
        if (l7Var != null) {
            try {
                l7Var.setHintColor(brb.v0(brb.Oi, wqbVar));
                int i = brb.Pi;
                l7Var.setCursorColor(brb.v0(i, wqbVar));
                l7Var.setHandlesColor(brb.v0(i, wqbVar));
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        hm.u3(this, brb.w0(null, brb.d6, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
