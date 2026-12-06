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
public final class fmc extends View {
    public final zn a;
    public final zn b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final zm h;
    public final int[] n;

    public fmc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        n63 n63Var = n63.h;
        this.h = new zm(this, 0L, 300L, n63Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        zn znVar = new zn(true, false, false);
        this.a = znVar;
        znVar.n(0.4f, 360L, n63Var);
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.u(-1);
        znVar.w(ul.O(10.6f));
        znVar.setCallback(this);
        znVar.b = 17;
        zn znVar2 = new zn(true, false, false);
        this.b = znVar2;
        znVar2.n(0.2f, 360L, n63Var);
        znVar2.x(ul.p1("fonts/num.otf"));
        znVar2.u(-1);
        znVar2.w(ul.O(8.6f));
        znVar2.setCallback(this);
        znVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        znVar2.a.setXfermode(new PorterDuffXfermode(mode));
        znVar2.N = ul.q.x;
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
        zn znVar = this.b;
        zn znVar2 = this.a;
        if (z2) {
            znVar2.t("GIF", true, true);
            znVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            znVar2.t(str, true, true);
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
                znVar.t("", true, true);
            } else if (length == 6) {
                znVar.t("2K", TextUtils.isEmpty(znVar.i), true);
            } else if (length == 7) {
                znVar.t("4K", TextUtils.isEmpty(znVar.i), true);
            } else {
                znVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(znVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float B = pvb.B(this.h.d(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(ul.O(1.33f));
        float O = ul.O(21.33f);
        float O2 = ul.O(6.0f);
        zn znVar = this.a;
        float max = Math.max(O, znVar.c() + O2);
        float O3 = ul.O(17.33f);
        RectF rectF = ul.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, ul.O(4.0f), ul.O(4.0f), paint);
        Rect rect = ul.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        znVar.setBounds(rect);
        znVar.C = i;
        znVar.draw(canvas);
        zn znVar2 = this.b;
        float c = znVar2.c() + (ul.O(2.0f) * znVar2.i());
        float O4 = ul.O(8.33f);
        rect.set((int) ((ul.O(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - ul.O(14.0f)), (int) (ul.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - ul.O(14.0f)) + O4));
        rectF.set(rect);
        rectF.inset(-ul.O(1.33f), -ul.O(1.33f));
        canvas.drawRoundRect(rectF, ul.O(1.66f), ul.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (znVar2.i() * B));
        canvas.drawRoundRect(rectF, ul.O(1.66f), ul.O(1.66f), paint2);
        rect.offset((int) (-ul.O(1.33f)), 0);
        canvas.save();
        znVar2.setBounds(rect);
        znVar2.draw(canvas);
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
