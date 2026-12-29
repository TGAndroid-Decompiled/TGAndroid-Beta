package defpackage;

import android.content.Context;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class f3b extends View {
    public final TextPaint a;
    public final ed6 b;
    public final Paint c;
    public final Paint d;
    public StaticLayout e;
    public boolean f;
    public int h;
    public int n;
    public BitmapShader r;
    public Matrix s;
    public Matrix w;
    public CharSequence x;

    public f3b(Context context) {
        super(context);
        this.h = nm.M(6.0f);
        this.n = nm.M(2.0f);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(nm.M(13.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setPathEffect(new CornerPathEffect(nm.M(9.66f)));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setPathEffect(new CornerPathEffect(nm.M(9.66f)));
        this.b = new ed6(true);
    }

    public final void a(int i, voc vocVar) {
        int i2;
        if (vocVar != null && vocVar.from_id != null && (vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            setVisibility(0);
            long e = t9f.h(i).e();
            long n = gj3.n(vocVar.from_id);
            long n2 = gj3.n(vocVar.gift.owner_id);
            if (e == n) {
                if (vocVar.gift.crafted) {
                    i2 = 2131749297;
                } else {
                    i2 = 2131749298;
                }
                set(nm.X2(fj6.a0(null, null, i2, fj6.r(vocVar.date, false))));
                return;
            } else if (e == n2) {
                set(nm.X2(fj6.a0(null, null, 2131749264, gj3.r(i, n), fj6.r(vocVar.date, false))));
                return;
            } else {
                set(nm.X2(fj6.a0(null, null, 2131749263, gj3.r(i, n), gj3.r(i, n2), fj6.r(vocVar.date, false))));
                return;
            }
        }
        setVisibility(8);
    }

    public final void b(int i, CharSequence charSequence) {
        if (i <= 0) {
            this.x = charSequence;
            return;
        }
        this.e = new StaticLayout(charSequence, this.a, i - nm.M(18.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        ed6 ed6Var = this.b;
        ed6Var.rewind();
        int i2 = this.h;
        int i3 = this.n;
        ed6Var.e = i2;
        ed6Var.f = i3;
        if (this.f) {
            ed6Var.e(null, 0, 0.0f, 0.0f);
            float width = this.e.getWidth();
            float f = Float.MIN_VALUE;
            float f2 = 0.0f;
            for (int i4 = 0; i4 < this.e.getLineCount(); i4++) {
                width = Math.min(width, this.e.getLineLeft(i4));
                f = Math.min(f, this.e.getLineTop(i4));
                f2 = Math.max(f2, this.e.getLineRight(i4));
                this.e.getLineBottom(i4);
            }
            this.b.addRect(width, f, f2, this.e.getHeight(), Path.Direction.CW);
        } else {
            ed6Var.e(this.e, 0, 0.0f, 0.0f);
            StaticLayout staticLayout = this.e;
            staticLayout.getSelectionPath(0, staticLayout.getText().length(), ed6Var);
            ed6Var.a();
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Matrix matrix;
        super.onDraw(canvas);
        if (this.e != null) {
            canvas.save();
            canvas.translate((getWidth() - this.e.getWidth()) / 2.0f, nm.M(16.0f));
            Matrix matrix2 = this.s;
            if (matrix2 != null) {
                matrix2.reset();
                this.w.reset();
                f3b f3bVar = this;
                while (true) {
                    matrix = this.w;
                    if (f3bVar == 0) {
                        break;
                    }
                    matrix.postConcat(f3bVar.getMatrix());
                    if (f3bVar.getParent() instanceof View) {
                        f3bVar = (View) f3bVar.getParent();
                    } else {
                        f3bVar = 0;
                    }
                }
                matrix.invert(this.s);
                this.s.preTranslate((-this.h) / 2, -nm.M(16.0f));
                this.s.preScale(12.0f, 12.0f);
                this.r.setLocalMatrix(this.s);
            }
            Paint paint = this.c;
            ed6 ed6Var = this.b;
            canvas.drawPath(ed6Var, paint);
            int q1 = yle.q1(0.35f, -16777216);
            Paint paint2 = this.d;
            paint2.setColor(q1);
            canvas.drawPath(ed6Var, paint2);
            this.e.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int height;
        int size = View.MeasureSpec.getSize(i);
        CharSequence charSequence = this.x;
        if (charSequence != null) {
            b(size, charSequence);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        StaticLayout staticLayout = this.e;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight() + nm.M(32.0f);
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        setPivotX(getMeasuredWidth() / 2.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(dc7 dc7Var) {
        TLRPC.Message message;
        int i;
        if (dc7Var != null && (message = dc7Var.k) != null && message.action != null) {
            int i2 = dc7Var.K1;
            long e = t9f.h(i2).e();
            aec aecVar = dc7Var.k.action;
            if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                setVisibility(8);
                return;
            } else if (aecVar instanceof ygc) {
                ygc ygcVar = (ygc) aecVar;
                ukc ukcVar = ygcVar.from_id;
                if (ukcVar == null) {
                    setVisibility(8);
                    return;
                }
                long n = gj3.n(ukcVar);
                long n2 = gj3.n(ygcVar.peer);
                if (e == n) {
                    if (!ygcVar.craft && !ygcVar.gift.crafted) {
                        i = 2131749298;
                    } else {
                        i = 2131749297;
                    }
                    set(nm.X2(fj6.a0(null, null, i, fj6.r(dc7Var.k.date, false))));
                } else if (e == n2) {
                    set(nm.X2(fj6.a0(null, null, 2131749264, gj3.r(i2, n), fj6.r(dc7Var.k.date, false))));
                } else {
                    set(nm.X2(fj6.a0(null, null, 2131749263, gj3.r(i2, n), gj3.r(i2, n2), fj6.r(dc7Var.k.date, false))));
                }
                setVisibility(0);
                return;
            } else {
                setVisibility(8);
                return;
            }
        }
        setVisibility(8);
    }

    public void setFullRect(boolean z) {
        this.f = z;
    }

    public void setRoundRadius(float f) {
        this.c.setPathEffect(new CornerPathEffect(f));
        this.d.setPathEffect(new CornerPathEffect(f));
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }

    public void set(CharSequence charSequence) {
        b(getMeasuredWidth(), charSequence);
    }
}
