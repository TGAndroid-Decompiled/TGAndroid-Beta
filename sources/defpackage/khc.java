package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class khc extends View {
    public final io a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final mn h;
    public final int[] n;

    public khc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        r53 r53Var = r53.h;
        this.h = new mn(this, 0L, 300L, r53Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        io ioVar = new io(true, false, false);
        this.a = ioVar;
        ioVar.n(0.4f, 360L, r53Var);
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.u(-1);
        ioVar.w(hm.N(10.6f));
        ioVar.setCallback(this);
        ioVar.b = 17;
        io ioVar2 = new io(true, false, false);
        this.b = ioVar2;
        ioVar2.n(0.2f, 360L, r53Var);
        ioVar2.x(hm.n1("fonts/num.otf"));
        ioVar2.u(-1);
        ioVar2.w(hm.N(8.6f));
        ioVar2.setCallback(this);
        ioVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ioVar2.a.setXfermode(new PorterDuffXfermode(mode));
        ioVar2.N = hm.q.x;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(mode));
    }

    public final void a(int i, boolean z, boolean z2) {
        boolean z3;
        String str;
        if (z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f = z3;
        io ioVar = this.b;
        io ioVar2 = this.a;
        if (z2) {
            ioVar2.t("GIF", true, true);
            ioVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            ioVar2.t(str, true, true);
            int[] iArr = this.n;
            int length = iArr.length - 1;
            while (true) {
                if (length >= 0) {
                    if (i >= iArr[length]) {
                        break;
                    }
                    length--;
                } else {
                    length = -1;
                    break;
                }
            }
            if (length < 0) {
                ioVar.t("", true, true);
            } else if (length == 6) {
                ioVar.t("2K", TextUtils.isEmpty(ioVar.i), true);
            } else if (length == 7) {
                ioVar.t("4K", TextUtils.isEmpty(ioVar.i), true);
            } else {
                ioVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(ioVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float B = yqb.B(this.h.d(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(hm.N(1.33f));
        float N = hm.N(21.33f);
        float N2 = hm.N(6.0f);
        io ioVar = this.a;
        float max = Math.max(N, ioVar.c() + N2);
        float N3 = hm.N(17.33f);
        RectF rectF = hm.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - N3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + N3) / 2.0f);
        canvas.drawRoundRect(rectF, hm.N(4.0f), hm.N(4.0f), paint);
        Rect rect = hm.Q;
        rect.set(0, (int) ((getHeight() - N3) / 2.0f), getWidth(), (int) ((getHeight() + N3) / 2.0f));
        ioVar.setBounds(rect);
        ioVar.C = i;
        ioVar.draw(canvas);
        io ioVar2 = this.b;
        float c = ioVar2.c() + (hm.N(2.0f) * ioVar2.i());
        float N4 = hm.N(8.33f);
        rect.set((int) ((hm.N(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - hm.N(14.0f)), (int) (hm.N(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - hm.N(14.0f)) + N4));
        rectF.set(rect);
        rectF.inset(-hm.N(1.33f), -hm.N(1.33f));
        canvas.drawRoundRect(rectF, hm.N(1.66f), hm.N(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (ioVar2.i() * B));
        canvas.drawRoundRect(rectF, hm.N(1.66f), hm.N(1.66f), paint2);
        rect.offset((int) (-hm.N(1.33f)), 0);
        canvas.save();
        ioVar2.setBounds(rect);
        ioVar2.draw(canvas);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    public void setPhotoState(boolean z) {
        String str;
        this.f = false;
        if (z) {
            str = "HD";
        } else {
            str = "SD";
        }
        this.a.t(str, true, true);
        this.b.t("", false, true);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.a != drawable && this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
