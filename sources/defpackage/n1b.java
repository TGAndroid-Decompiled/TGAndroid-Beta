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
public final class n1b extends View {
    public final TextPaint a;
    public final xb6 b;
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

    public n1b(Context context) {
        super(context);
        this.h = am.M(6.0f);
        this.n = am.M(2.0f);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(am.M(13.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setPathEffect(new CornerPathEffect(am.M(9.66f)));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setPathEffect(new CornerPathEffect(am.M(9.66f)));
        this.b = new xb6(true);
    }

    public final void a(int i, CharSequence charSequence) {
        if (i <= 0) {
            this.x = charSequence;
            return;
        }
        this.e = new StaticLayout(charSequence, this.a, i - am.M(18.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        xb6 xb6Var = this.b;
        xb6Var.rewind();
        int i2 = this.h;
        int i3 = this.n;
        xb6Var.e = i2;
        xb6Var.f = i3;
        if (this.f) {
            xb6Var.e(null, 0, 0.0f, 0.0f);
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
            xb6Var.e(this.e, 0, 0.0f, 0.0f);
            StaticLayout staticLayout = this.e;
            staticLayout.getSelectionPath(0, staticLayout.getText().length(), xb6Var);
            xb6Var.a();
        }
        invalidate();
    }

    public final void b(int i, TL_stars.SavedStarGift savedStarGift) {
        int i2;
        if (savedStarGift != null && savedStarGift.from_id != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            setVisibility(0);
            long e = djc.h(i).e();
            long n = fi3.n(savedStarGift.from_id);
            long n2 = fi3.n(savedStarGift.gift.owner_id);
            if (e == n) {
                if (savedStarGift.gift.crafted) {
                    i2 = 2131749373;
                } else {
                    i2 = 2131749374;
                }
                set(am.V2(jh6.a0(null, null, i2, jh6.r(savedStarGift.date, false))));
                return;
            } else if (e == n2) {
                set(am.V2(jh6.a0(null, null, 2131749340, fi3.r(i, n), jh6.r(savedStarGift.date, false))));
                return;
            } else {
                set(am.V2(jh6.a0(null, null, 2131749339, fi3.r(i, n), fi3.r(i, n2), jh6.r(savedStarGift.date, false))));
                return;
            }
        }
        setVisibility(8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Matrix matrix;
        super.onDraw(canvas);
        if (this.e != null) {
            canvas.save();
            canvas.translate((getWidth() - this.e.getWidth()) / 2.0f, am.M(16.0f));
            Matrix matrix2 = this.s;
            if (matrix2 != null) {
                matrix2.reset();
                this.w.reset();
                n1b n1bVar = this;
                while (true) {
                    matrix = this.w;
                    if (n1bVar == 0) {
                        break;
                    }
                    matrix.postConcat(n1bVar.getMatrix());
                    if (n1bVar.getParent() instanceof View) {
                        n1bVar = (View) n1bVar.getParent();
                    } else {
                        n1bVar = 0;
                    }
                }
                matrix.invert(this.s);
                this.s.preTranslate((-this.h) / 2, -am.M(16.0f));
                this.s.preScale(12.0f, 12.0f);
                this.r.setLocalMatrix(this.s);
            }
            Paint paint = this.c;
            xb6 xb6Var = this.b;
            canvas.drawPath(xb6Var, paint);
            int r1 = jwb.r1(0.35f, -16777216);
            Paint paint2 = this.d;
            paint2.setColor(r1);
            canvas.drawPath(xb6Var, paint2);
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
            a(size, charSequence);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        StaticLayout staticLayout = this.e;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight() + am.M(32.0f);
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        setPivotX(getMeasuredWidth() / 2.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(ca7 ca7Var) {
        TLRPC.Message message;
        int i;
        if (ca7Var != null && (message = ca7Var.k) != null && message.action != null) {
            int i2 = ca7Var.K1;
            long e = djc.h(i2).e();
            TLRPC.MessageAction messageAction = ca7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                setVisibility(8);
                return;
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
                if (peer == null) {
                    setVisibility(8);
                    return;
                }
                long n = fi3.n(peer);
                long n2 = fi3.n(tL_messageActionStarGiftUnique.peer);
                if (e == n) {
                    if (!tL_messageActionStarGiftUnique.craft && !tL_messageActionStarGiftUnique.gift.crafted) {
                        i = 2131749374;
                    } else {
                        i = 2131749373;
                    }
                    set(am.V2(jh6.a0(null, null, i, jh6.r(ca7Var.k.date, false))));
                } else if (e == n2) {
                    set(am.V2(jh6.a0(null, null, 2131749340, fi3.r(i2, n), jh6.r(ca7Var.k.date, false))));
                } else {
                    set(am.V2(jh6.a0(null, null, 2131749339, fi3.r(i2, n), fi3.r(i2, n2), jh6.r(ca7Var.k.date, false))));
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
        a(getMeasuredWidth(), charSequence);
    }
}
