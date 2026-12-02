package defpackage;

import android.content.Context;
public final class u8b extends af0 implements as7 {
    public final int H;
    public int I;
    public String J;

    public u8b(Context context, int i) {
        super(context);
        this.J = "tg_placeholders_android";
        this.H = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y0) {
            if (this.J.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        es7.f(this.H).b(this, es7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.H).n(this, es7.y0);
    }

    public void setStickerNum(int i) {
        if (this.I != i) {
            this.I = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.J = str;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8b.v():void");
    }
}
