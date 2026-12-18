package defpackage;

import android.content.Context;
public final class skb extends xf0 implements r18 {
    public final int K;
    public int L;
    public String M;

    public skb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        v18.f(this.K).b(this, v18.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.K).n(this, v18.A0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skb.v():void");
    }
}
