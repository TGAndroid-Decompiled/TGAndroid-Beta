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
public final class e3b extends View {
    public final TextPaint a;
    public final yc6 b;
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

    public e3b(Context context) {
        super(context);
        this.h = bm.M(6.0f);
        this.n = bm.M(2.0f);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setPathEffect(new CornerPathEffect(bm.M(9.66f)));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setPathEffect(new CornerPathEffect(bm.M(9.66f)));
        this.b = new yc6(true);
    }

    public final void a(int i, CharSequence charSequence) {
        if (i <= 0) {
            this.x = charSequence;
            return;
        }
        this.e = new StaticLayout(charSequence, this.a, i - bm.M(18.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        yc6 yc6Var = this.b;
        yc6Var.rewind();
        int i2 = this.h;
        int i3 = this.n;
        yc6Var.e = i2;
        yc6Var.f = i3;
        if (this.f) {
            yc6Var.e(null, 0, 0.0f, 0.0f);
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
            yc6Var.e(this.e, 0, 0.0f, 0.0f);
            StaticLayout staticLayout = this.e;
            staticLayout.getSelectionPath(0, staticLayout.getText().length(), yc6Var);
            yc6Var.a();
        }
        invalidate();
    }

    public final void b(int i, TL_stars.SavedStarGift savedStarGift) {
        int i2;
        if (savedStarGift != null && savedStarGift.from_id != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            setVisibility(0);
            long e = ilc.h(i).e();
            long n = si3.n(savedStarGift.from_id);
            long n2 = si3.n(savedStarGift.gift.owner_id);
            if (e == n) {
                if (savedStarGift.gift.crafted) {
                    i2 = 2131749364;
                } else {
                    i2 = 2131749365;
                }
                set(bm.V2(ki6.a0(null, null, i2, ki6.r(savedStarGift.date, false))));
                return;
            } else if (e == n2) {
                set(bm.V2(ki6.a0(null, null, 2131749331, si3.r(i, n), ki6.r(savedStarGift.date, false))));
                return;
            } else {
                set(bm.V2(ki6.a0(null, null, 2131749330, si3.r(i, n), si3.r(i, n2), ki6.r(savedStarGift.date, false))));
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
            canvas.translate((getWidth() - this.e.getWidth()) / 2.0f, bm.M(16.0f));
            Matrix matrix2 = this.s;
            if (matrix2 != null) {
                matrix2.reset();
                this.w.reset();
                e3b e3bVar = this;
                while (true) {
                    matrix = this.w;
                    if (e3bVar == 0) {
                        break;
                    }
                    matrix.postConcat(e3bVar.getMatrix());
                    if (e3bVar.getParent() instanceof View) {
                        e3bVar = (View) e3bVar.getParent();
                    } else {
                        e3bVar = 0;
                    }
                }
                matrix.invert(this.s);
                this.s.preTranslate((-this.h) / 2, -bm.M(16.0f));
                this.s.preScale(12.0f, 12.0f);
                this.r.setLocalMatrix(this.s);
            }
            Paint paint = this.c;
            yc6 yc6Var = this.b;
            canvas.drawPath(yc6Var, paint);
            int p1 = gyb.p1(0.35f, -16777216);
            Paint paint2 = this.d;
            paint2.setColor(p1);
            canvas.drawPath(yc6Var, paint2);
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
            height = staticLayout.getHeight() + bm.M(32.0f);
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        setPivotX(getMeasuredWidth() / 2.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(db7 db7Var) {
        TLRPC.Message message;
        int i;
        if (db7Var != null && (message = db7Var.k) != null && message.action != null) {
            int i2 = db7Var.K1;
            long e = ilc.h(i2).e();
            TLRPC.MessageAction messageAction = db7Var.k.action;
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
                long n = si3.n(peer);
                long n2 = si3.n(tL_messageActionStarGiftUnique.peer);
                if (e == n) {
                    if (!tL_messageActionStarGiftUnique.craft && !tL_messageActionStarGiftUnique.gift.crafted) {
                        i = 2131749365;
                    } else {
                        i = 2131749364;
                    }
                    set(bm.V2(ki6.a0(null, null, i, ki6.r(db7Var.k.date, false))));
                } else if (e == n2) {
                    set(bm.V2(ki6.a0(null, null, 2131749331, si3.r(i2, n), ki6.r(db7Var.k.date, false))));
                } else {
                    set(bm.V2(ki6.a0(null, null, 2131749330, si3.r(i2, n), si3.r(i2, n2), ki6.r(db7Var.k.date, false))));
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
