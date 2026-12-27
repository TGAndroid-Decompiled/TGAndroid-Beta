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
public final class mje extends View {
    public final hp a;
    public final hp b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final go h;
    public final int[] n;

    public mje(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        d93 d93Var = d93.h;
        this.h = new go(this, 0L, 300L, d93Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        hp hpVar = new hp(true, false, false);
        this.a = hpVar;
        hpVar.n(0.4f, 360L, d93Var);
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.u(-1);
        hpVar.w(an.O(10.6f));
        hpVar.setCallback(this);
        hpVar.b = 17;
        hp hpVar2 = new hp(true, false, false);
        this.b = hpVar2;
        hpVar2.n(0.2f, 360L, d93Var);
        hpVar2.x(an.r1("fonts/num.otf"));
        hpVar2.u(-1);
        hpVar2.w(an.O(8.6f));
        hpVar2.setCallback(this);
        hpVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        hpVar2.a.setXfermode(new PorterDuffXfermode(mode));
        hpVar2.N = an.q.x;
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
        hp hpVar = this.b;
        hp hpVar2 = this.a;
        if (z2) {
            hpVar2.t("GIF", true, true);
            hpVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            hpVar2.t(str, true, true);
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
                hpVar.t("", true, true);
            } else if (length == 6) {
                hpVar.t("2K", TextUtils.isEmpty(hpVar.i), true);
            } else if (length == 7) {
                hpVar.t("4K", TextUtils.isEmpty(hpVar.i), true);
            } else {
                hpVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(hpVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float B = ayb.B(this.h.e(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(an.O(1.33f));
        float O = an.O(21.33f);
        float O2 = an.O(6.0f);
        hp hpVar = this.a;
        float max = Math.max(O, hpVar.c() + O2);
        float O3 = an.O(17.33f);
        RectF rectF = an.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, an.O(4.0f), an.O(4.0f), paint);
        Rect rect = an.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        hpVar.setBounds(rect);
        hpVar.C = i;
        hpVar.draw(canvas);
        hp hpVar2 = this.b;
        float c = hpVar2.c() + (an.O(2.0f) * hpVar2.i());
        float O4 = an.O(8.33f);
        rect.set((int) ((an.O(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - an.O(14.0f)), (int) (an.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - an.O(14.0f)) + O4));
        rectF.set(rect);
        rectF.inset(-an.O(1.33f), -an.O(1.33f));
        canvas.drawRoundRect(rectF, an.O(1.66f), an.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (hpVar2.i() * B));
        canvas.drawRoundRect(rectF, an.O(1.66f), an.O(1.66f), paint2);
        rect.offset((int) (-an.O(1.33f)), 0);
        canvas.save();
        hpVar2.setBounds(rect);
        hpVar2.draw(canvas);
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
