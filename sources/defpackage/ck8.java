package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ck8 extends View implements hrd {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final krd d;
    public final Drawable e;
    public final eod f;
    public final ud h;
    public final Paint n;
    public eod r;
    public int s;
    public boolean w;
    public sk8 x;
    public sk8 y;

    public ck8(int i, long j, krd krdVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        kq7 w1 = kq7.w1(i);
        ft ftVar = w1.r4;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !yg2.V(O0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = krdVar;
        Drawable e = w50.e(context, 2131231803);
        this.e = e;
        qsd.x(this, e, ord.k6, krdVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752489;
            } else {
                i2 = 2131752494;
            }
        } else {
            i2 = 2131752473;
        }
        String M0 = qo6.M0(i2, null);
        if (z && !z2 && kq7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            bq7 bq7Var = w1.K3;
            int i4 = Integer.MAX_VALUE;
            if (bq7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, bq7Var.e(false));
                int max = Math.max(0, w1.K3.e(false));
                int min2 = Math.min(min, w1.K3.f());
                int max2 = Math.max(max, w1.K3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            uw2 uw2Var = ftVar.m2;
            uw2 uw2Var2 = ftVar.x2;
            uw2 uw2Var3 = ftVar.w2;
            uw2 uw2Var4 = ftVar.o2;
            uw2 uw2Var5 = ftVar.n2;
            int min3 = Math.min(i4, uw2Var.f());
            int min4 = Math.min(i3, ftVar.m2.f());
            bq7 bq7Var2 = w1.L3;
            if (bq7Var2 != null) {
                int min5 = Math.min(min3, bq7Var2.e(false));
                int max3 = Math.max(min4, w1.L3.e(false));
                min3 = Math.min(min5, w1.L3.f());
                min4 = Math.max(max3, w1.L3.f());
            }
            int min6 = Math.min(min3, uw2Var5.f());
            int max4 = Math.max(min4, uw2Var5.f());
            int min7 = Math.min(min6, uw2Var4.f());
            int max5 = Math.max(max4, uw2Var4.f());
            int min8 = Math.min(min7, uw2Var3.f());
            int max6 = Math.max(max5, uw2Var3.f());
            int min9 = Math.min(min8, uw2Var2.f());
            int max7 = Math.max(max6, uw2Var2.f());
            int i5 = O0 != null ? O0.level : 0;
            if (i5 < max7) {
                this.h = new ud(Math.max(i5, min9), krdVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new eod(M0, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int M2;
        int z;
        int measuredWidth;
        int z2;
        int measuredWidth2;
        Paint paint;
        float M3;
        int measuredWidth3;
        int M4 = an.M(64.0f) / 2;
        if (qo6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        sx3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - an.M(171.0f);
        int i2 = 0;
        ud udVar = this.h;
        if (udVar != null) {
            i = an.M(8.0f) + udVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        eod eodVar = this.f;
        eodVar.p = measuredWidth4 - i;
        if (qo6.a0) {
            M = (getMeasuredWidth() - eodVar.j()) - an.M(71.0f);
        } else {
            M = an.M(71.0f);
        }
        eodVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (udVar != null) {
            int j = (int) (eodVar.j() + M + an.M(6.0f));
            udVar.setBounds(j, 0, j, getHeight());
            udVar.draw(canvas);
        }
        krd krdVar = this.d;
        boolean z3 = this.c;
        if (z3 && this.y != null) {
            if (qo6.a0) {
                measuredWidth3 = an.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - an.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - an.M(11.0f), g19.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (an.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(an.O(3.0f), ord.u0(ord.X5, krdVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (qo6.a0) {
                measuredWidth2 = an.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - an.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - an.M(11.0f), g19.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (an.M(11.0f) + getMeasuredHeight()) / 2);
            sk8 sk8Var = this.y;
            float O = an.O(3.0f);
            int i3 = ord.X5;
            sk8Var.f(O, ord.u0(i3, krdVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - an.M(18.0f);
            this.x.setBounds(M5 - an.M(11.0f), g19.E(11.0f, getMeasuredHeight(), 2), M5, (an.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(an.O(3.0f), ord.u0(i3, krdVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z3) {
            float measuredWidth5 = getMeasuredWidth() - an.M(116.0f);
            float j2 = eodVar.j();
            if (udVar == null) {
                M2 = 0;
            } else {
                M2 = an.M(12.0f) + udVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - an.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = an.P;
            if (qo6.a0) {
                z = an.M(15.0f);
            } else {
                z = qz6.z(33.0f, getMeasuredWidth(), min2);
            }
            float f = z;
            float measuredHeight = (getMeasuredHeight() - an.M(22.0f)) / 2.0f;
            if (qo6.a0) {
                measuredWidth = an.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - an.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (an.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), this.n);
            eod eodVar2 = this.r;
            eodVar2.p = min;
            if (qo6.a0) {
                z2 = an.M(24.0f);
            } else {
                z2 = qz6.z(24.0f, getMeasuredWidth(), min2);
            }
            eodVar2.e(canvas, z2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (krdVar != null) {
                paint = krdVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ord.h0;
            }
            Paint paint2 = paint;
            if (qo6.a0) {
                M3 = 0.0f;
            } else {
                M3 = an.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (qo6.a0) {
                i2 = an.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        sk8 sk8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        if (user == null) {
            return;
        }
        String str = user.first_name;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        aq7 aq7Var = null;
        this.r = new eod(p24.m(trim, ord.i2.getFontMetricsInt(), false, null, 0), 13.0f, an.o());
        sk8 sk8Var2 = this.x;
        if (sk8Var2 != null) {
            sk8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = sk8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            sk8Var = new sk8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = sk8Var;
        } else {
            if (zfe.n(user) >= 0) {
                sk8 c = sk8.c(i4, zfe.n(user));
                c.a = an.M(11.0f);
                c.d();
                sk8Var = c;
            } else {
                sk8Var = null;
            }
            this.x = sk8Var;
        }
        if (sk8Var != null) {
            sk8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        krd krdVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (krdVar != null) {
                o = krdVar.a();
            } else {
                o = ord.I.o();
            }
            if (o && (tL_peerColorCollectible.flags & 1) != 0) {
                i = tL_peerColorCollectible.dark_accent_color;
            } else {
                i = tL_peerColorCollectible.accent_color;
            }
            if (!o || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            if (arrayList.size() >= 2) {
                i2 = arrayList.get(1).intValue() | (-16777216);
            } else {
                i2 = intValue;
            }
            if (arrayList.size() >= 3) {
                i3 = arrayList.get(2).intValue() | (-16777216);
            } else {
                i3 = intValue;
            }
            this.r.m(i);
            paint.setColor(ord.q1(0.1f, i));
            sk8 sk8Var3 = new sk8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            sk8Var3.a = an.M(11.0f);
            sk8Var3.d();
            this.y = sk8Var3;
            sk8Var3.e(this);
            return;
        }
        int f = zfe.f(user);
        if (f < 7) {
            int i7 = ord.l8[f];
            this.s = i7;
            u0 = ord.u0(i7, krdVar);
        } else {
            bq7 bq7Var = kq7.w1(mfe.w0).K3;
            if (bq7Var != null) {
                aq7Var = bq7Var.d(f);
            }
            if (aq7Var != null) {
                this.s = -1;
                u0 = aq7Var.f();
            } else {
                int i8 = ord.l8[0];
                this.s = i8;
                u0 = ord.u0(i8, krdVar);
            }
        }
        this.r.m(u0);
        paint.setColor(ord.q1(0.1f, u0));
        sk8 a = sk8.a(i4, f);
        a.a = an.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        Paint paint;
        int i3;
        boolean z = this.b;
        if (z) {
            i = ord.g6;
        } else {
            i = ord.k6;
        }
        krd krdVar = this.d;
        int u0 = ord.u0(i, krdVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = ord.A6;
        } else {
            i2 = ord.k6;
        }
        this.f.m(ord.u0(i2, krdVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = ord.u0(i3, krdVar);
            this.r.m(u02);
            paint.setColor(ord.q1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
