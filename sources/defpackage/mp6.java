package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class mp6 extends View {
    public final float H;
    public float I;
    public StaticLayout J;
    public float K;
    public float L;
    public final int M;
    public final int N;
    public boolean O;
    public boolean P;
    public float Q;
    public float R;
    public final RectF S;
    private final Path T;
    public final hn U;
    public int a;
    public String b;
    public boolean c;
    public final RectF d;
    public final TextPaint e;
    public final Paint f;
    public final Drawable h;
    public boolean n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public TLRPC.Document w;
    public TLRPC.Document x;
    public boolean y;

    public mp6(Context context, float f) {
        super(context);
        this.b = "";
        this.d = new RectF(4.0f, 4.33f, 7.66f, 3.0f);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.I = 1.0f;
        this.S = new RectF();
        this.T = new Path();
        this.U = new hn(350L, this, i83.h);
        this.H = f;
        imageReceiver.E0 = true;
        imageReceiver.N0 = true;
        imageReceiver2.E0 = true;
        imageReceiver2.N0 = true;
        int i = (int) (3.0f * f);
        this.M = i;
        int i2 = (int) (1.0f * f);
        this.N = i2;
        setPadding(i, i2, i, i2);
        this.h = y40.e(context, 2131231657);
        textPaint.setTextSize(f * 24.0f);
        textPaint.setTypeface(cm.q1("fonts/rcondensedbold.ttf"));
        v18.i(this);
    }

    public static org.telegram.tgnet.TLRPC.Document b(org.telegram.tgnet.TLRPC.TL_messages_stickerSet r8, java.lang.String r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp6.b(org.telegram.tgnet.TLRPC$TL_messages_stickerSet, java.lang.String):org.telegram.tgnet.TLRPC$Document");
    }

    public static or5 c(String str) {
        i14 f = m14.f(str);
        if (f instanceof l14) {
            ((l14) f).a = false;
        }
        if (f == null) {
            return null;
        }
        return new or5(f, (byte) 6);
    }

    public final void a(Canvas canvas) {
        float f;
        f();
        if (this.J == null) {
            return;
        }
        int i = this.M;
        float f2 = i;
        int i2 = this.N;
        float f3 = i2;
        RectF rectF = this.S;
        rectF.set(f2, f3, this.Q + f2, this.R + f3);
        float f4 = this.R * 0.2f;
        canvas.drawRoundRect(rectF, f4, f4, this.f);
        boolean z = this.n;
        float f5 = this.H;
        RectF rectF2 = this.d;
        if (z) {
            float d = this.U.d(this.P);
            if (d > 0.0f) {
                float e = cyb.e(rectF2.left, 2.25f, f5, f2);
                float f6 = f5 * 21.33f;
                float x = fr1.x(this.R, f6, 2.0f, f3);
                ImageReceiver imageReceiver = this.s;
                imageReceiver.h0(e, x, f6, f6);
                canvas.save();
                canvas.scale(1.2f, 1.2f, imageReceiver.q(), imageReceiver.r());
                imageReceiver.setAlpha(d);
                imageReceiver.g(canvas);
                canvas.restore();
            }
            if (d < 1.0f) {
                float e2 = cyb.e(rectF2.left, 2.25f, f5, f2);
                float f7 = f5 * 21.33f;
                float x2 = fr1.x(this.R, f7, 2.0f, f3);
                ImageReceiver imageReceiver2 = this.r;
                imageReceiver2.h0(e2, x2, f7, f7);
                canvas.save();
                canvas.scale(1.2f, 1.2f, imageReceiver2.q(), imageReceiver2.r());
                imageReceiver2.setAlpha(1.0f - d);
                imageReceiver2.g(canvas);
                canvas.restore();
            }
        } else if (!this.y) {
            float f8 = rectF2.left;
            float f9 = this.R;
            float f10 = f5 * 21.33f;
            Drawable drawable = this.h;
            drawable.setBounds(((int) (f8 * f5)) + i, ((int) ((f9 - f10) / 2.0f)) + i2, i + ((int) ((f8 + 21.33f) * f5)), i2 + ((int) ((f10 + f9) / 2.0f)));
            drawable.draw(canvas);
        }
        canvas.save();
        float f11 = rectF2.left;
        if (!this.n && !this.y) {
            f = 0.0f;
        } else {
            f = 2.25f;
        }
        canvas.translate(((f11 + f + 21.33f + 3.25f) * f5) + f2, (this.R / 2.0f) + f3);
        float f12 = this.I;
        canvas.scale(f12, f12);
        canvas.translate(-this.L, (-this.J.getHeight()) / 2.0f);
        this.J.draw(canvas);
        canvas.restore();
    }

    public final void d(int i, final String str) {
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(str);
        ImageReceiver imageReceiver = this.s;
        ImageReceiver imageReceiver2 = this.r;
        if (isEmpty) {
            this.n = false;
            this.w = null;
            this.x = null;
            imageReceiver2.f();
            imageReceiver.f();
            z = true;
        } else {
            this.n = true;
            this.w = null;
            this.x = null;
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "StaticEmoji";
            l47.d0(i).m0(tL_inputStickerSetShortName, 0, false, false, new yvc(this) {
                public final mp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r3;
                    String str2 = str;
                    mp6 mp6Var = this.b;
                    switch (b) {
                        case 0:
                            mp6Var.getClass();
                            TLRPC.Document b2 = mp6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            mp6Var.w = b2;
                            mp6Var.r.c0(qy5.b(b2), "80_80", mp6.c(str2), null, null, 0);
                            mp6Var.s.X(qy5.b(mp6Var.x), "80_80", qy5.b(mp6Var.w), "80_80", null, null, mp6.c(str2), 0L, null, null, 0);
                            return;
                        default:
                            mp6Var.getClass();
                            TLRPC.Document b3 = mp6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            mp6Var.x = b3;
                            if (b3 != null) {
                                mp6Var.s.X(qy5.b(b3), "80_80", qy5.b(mp6Var.w), "80_80", null, null, mp6.c(str2), 0L, null, null, 0);
                                return;
                            }
                            return;
                    }
                }
            });
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName2 = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName2.short_name = "RestrictedEmoji";
            l47.d0(i).m0(tL_inputStickerSetShortName2, 0, false, false, new yvc(this) {
                public final mp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r3;
                    String str2 = str;
                    mp6 mp6Var = this.b;
                    switch (b) {
                        case 0:
                            mp6Var.getClass();
                            TLRPC.Document b2 = mp6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            mp6Var.w = b2;
                            mp6Var.r.c0(qy5.b(b2), "80_80", mp6.c(str2), null, null, 0);
                            mp6Var.s.X(qy5.b(mp6Var.x), "80_80", qy5.b(mp6Var.w), "80_80", null, null, mp6.c(str2), 0L, null, null, 0);
                            return;
                        default:
                            mp6Var.getClass();
                            TLRPC.Document b3 = mp6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            mp6Var.x = b3;
                            if (b3 != null) {
                                mp6Var.s.X(qy5.b(b3), "80_80", qy5.b(mp6Var.w), "80_80", null, null, mp6.c(str2), 0L, null, null, 0);
                                return;
                            }
                            return;
                    }
                }
            });
            z = true;
            imageReceiver2.c0(qy5.b(this.w), "80_80", c(str), null, null, 0);
            imageReceiver.X(qy5.b(this.x), "80_80", qy5.b(this.w), "80_80", null, null, c(str), 0L, null, null, 0);
        }
        this.c = z;
        requestLayout();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a(canvas);
    }

    public final void e(int i, int i2) {
        int i3 = -16777216;
        Paint paint = this.f;
        Drawable drawable = this.h;
        TextPaint textPaint = this.e;
        if (i == 0) {
            paint.setColor(-16777216);
            textPaint.setColor(-1);
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (i == 1) {
            paint.setColor(1275068416);
            textPaint.setColor(-1);
            drawable.setColorFilter(null);
        } else if (i == 2) {
            paint.setColor(-1);
            textPaint.setColor(-16777216);
            drawable.setColorFilter(null);
        } else {
            paint.setColor(i2);
            if (cm.B(i2) < 0.721f) {
                i3 = -1;
            }
            textPaint.setColor(i3);
            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }

    public final void f() {
        float f;
        float f2;
        float min;
        if (!this.c) {
            return;
        }
        String str = this.b;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        int i = this.a;
        int i2 = this.M;
        float f3 = (i - i2) - i2;
        RectF rectF = this.d;
        float f4 = rectF.left;
        float f5 = 2.25f;
        if (!this.n && !this.y) {
            f = 0.0f;
        } else {
            f = 2.25f;
        }
        float f6 = this.H;
        float f7 = f3 - (((((f4 + f) + 21.33f) + 3.25f) + rectF.right) * f6);
        float min2 = Math.min(1.0f, f7 / measureText);
        this.I = min2;
        if (min2 < 0.4f) {
            f2 = 1.0f;
            String str2 = this.b;
            this.J = new StaticLayout(str2, textPaint, pr5.a(str2, textPaint), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        } else {
            f2 = 1.0f;
            this.J = new StaticLayout(this.b, textPaint, (int) Math.ceil(measureText), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        this.K = 0.0f;
        this.L = Float.MAX_VALUE;
        for (int i3 = 0; i3 < this.J.getLineCount(); i3++) {
            this.K = Math.max(this.K, this.J.getLineWidth(i3));
            this.L = Math.min(this.L, this.J.getLineLeft(i3));
        }
        if (this.J.getLineCount() > 2) {
            min = 0.3f;
            this.I = 0.3f;
        } else {
            min = Math.min(f2, f7 / this.K);
            this.I = min;
        }
        float f8 = rectF.left;
        if (!this.n && !this.y) {
            f5 = 0.0f;
        }
        this.Q = (this.K * min) + ((f8 + f5 + 21.33f + 3.25f + rectF.right) * f6);
        this.R = Math.max(f6 * 21.33f, this.J.getHeight() * this.I) + ((rectF.top + rectF.bottom) * f6);
        this.c = false;
    }

    public TLRPC.Document getCodeEmojiDocument() {
        TLRPC.Document document;
        if (this.P && (document = this.x) != null) {
            return document;
        }
        return this.w;
    }

    public int getHeightInternal() {
        int round = Math.round(this.R);
        int i = this.N;
        return round + i + i;
    }

    public float getRadius() {
        return this.R * 0.2f;
    }

    public String getText() {
        return this.b;
    }

    public int getTypesCount() {
        return 4;
    }

    public int getWidthInternal() {
        int round = Math.round(this.Q);
        int i = this.M;
        return round + i + i;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        if (this.P) {
            this.s.H();
        } else {
            this.r.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.r.J();
        this.s.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        f();
        setMeasuredDimension(getWidthInternal(), getHeightInternal());
    }

    public void setIsVideo(boolean z) {
        if (this.P != z && this.O) {
            ImageReceiver imageReceiver = this.s;
            ImageReceiver imageReceiver2 = this.r;
            if (z) {
                imageReceiver2.J();
                imageReceiver.H();
            } else {
                imageReceiver2.H();
                imageReceiver.J();
            }
        }
        this.P = z;
        invalidate();
    }

    public void setMaxWidth(int i) {
        this.a = i;
        this.c = true;
    }

    public void setText(String str) {
        this.b = str;
        this.c = true;
        requestLayout();
    }
}
