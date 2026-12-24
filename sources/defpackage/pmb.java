package defpackage;

import android.content.Context;
public final class pmb extends yg0 implements f38 {
    public final int K;
    public int L;
    public String M;

    public pmb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        j38.f(this.K).b(this, j38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.K).n(this, j38.A0);
    }

    public void setStickerNum(int i) {
        if (this.L != i) {
            this.L = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.M = str;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmb.v():void");
    }
}
