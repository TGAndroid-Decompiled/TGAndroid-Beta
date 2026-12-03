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
public final class jkc extends View {
    public final un a;
    public final un b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final um h;
    public final int[] n;

    public jkc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        k63 k63Var = k63.h;
        this.h = new um(this, 0L, 300L, k63Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        un unVar = new un(true, false, false);
        this.a = unVar;
        unVar.n(0.4f, 360L, k63Var);
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.u(-1);
        unVar.w(pl.O(10.6f));
        unVar.setCallback(this);
        unVar.b = 17;
        un unVar2 = new un(true, false, false);
        this.b = unVar2;
        unVar2.n(0.2f, 360L, k63Var);
        unVar2.x(pl.p1("fonts/num.otf"));
        unVar2.u(-1);
        unVar2.w(pl.O(8.6f));
        unVar2.setCallback(this);
        unVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        unVar2.a.setXfermode(new PorterDuffXfermode(mode));
        unVar2.N = pl.q.x;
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
        un unVar = this.b;
        un unVar2 = this.a;
        if (z2) {
            unVar2.t("GIF", true, true);
            unVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            unVar2.t(str, true, true);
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
                unVar.t("", true, true);
            } else if (length == 6) {
                unVar.t("2K", TextUtils.isEmpty(unVar.i), true);
            } else if (length == 7) {
                unVar.t("4K", TextUtils.isEmpty(unVar.i), true);
            } else {
                unVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(unVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float z = zzb.z(this.h.d(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) z;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(pl.O(1.33f));
        float O = pl.O(21.33f);
        float O2 = pl.O(6.0f);
        un unVar = this.a;
        float max = Math.max(O, unVar.c() + O2);
        float O3 = pl.O(17.33f);
        RectF rectF = pl.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, pl.O(4.0f), pl.O(4.0f), paint);
        Rect rect = pl.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        unVar.setBounds(rect);
        unVar.C = i;
        unVar.draw(canvas);
        un unVar2 = this.b;
        float c = unVar2.c() + (pl.O(2.0f) * unVar2.i());
        float O4 = pl.O(8.33f);
        rect.set((int) ((pl.O(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - pl.O(14.0f)), (int) (pl.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - pl.O(14.0f)) + O4));
        rectF.set(rect);
        rectF.inset(-pl.O(1.33f), -pl.O(1.33f));
        canvas.drawRoundRect(rectF, pl.O(1.66f), pl.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (unVar2.i() * z));
        canvas.drawRoundRect(rectF, pl.O(1.66f), pl.O(1.66f), paint2);
        rect.offset((int) (-pl.O(1.33f)), 0);
        canvas.save();
        unVar2.setBounds(rect);
        unVar2.draw(canvas);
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
