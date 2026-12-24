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
public final class hk8 extends View implements e8c {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final h8c d;
    public final Drawable e;
    public final z4c f;
    public final ud h;
    public final Paint n;
    public z4c r;
    public int s;
    public boolean w;
    public xk8 x;
    public xk8 y;

    public hk8(int i, long j, h8c h8cVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        pq7 v1 = pq7.v1(i);
        ht htVar = v1.r4;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !hh2.V(N0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = h8cVar;
        Drawable e = y50.e(context, 2131231803);
        this.e = e;
        n9c.x(this, e, l8c.k6, h8cVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752489;
            } else {
                i2 = 2131752494;
            }
        } else {
            i2 = 2131752473;
        }
        String M0 = xo6.M0(i2, null);
        if (z && !z2 && pq7.v1(i).d4.getInt("boostingappearance", 0) < 3) {
            gq7 gq7Var = v1.K3;
            int i4 = Integer.MAX_VALUE;
            if (gq7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, gq7Var.e(false));
                int max = Math.max(0, v1.K3.e(false));
                int min2 = Math.min(min, v1.K3.f());
                int max2 = Math.max(max, v1.K3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            cx2 cx2Var = htVar.k2;
            cx2 cx2Var2 = htVar.v2;
            cx2 cx2Var3 = htVar.u2;
            cx2 cx2Var4 = htVar.m2;
            cx2 cx2Var5 = htVar.l2;
            int min3 = Math.min(i4, cx2Var.f());
            int min4 = Math.min(i3, htVar.k2.f());
            gq7 gq7Var2 = v1.L3;
            if (gq7Var2 != null) {
                int min5 = Math.min(min3, gq7Var2.e(false));
                int max3 = Math.max(min4, v1.L3.e(false));
                min3 = Math.min(min5, v1.L3.f());
                min4 = Math.max(max3, v1.L3.f());
            }
            int min6 = Math.min(min3, cx2Var5.f());
            int max4 = Math.max(min4, cx2Var5.f());
            int min7 = Math.min(min6, cx2Var4.f());
            int max5 = Math.max(max4, cx2Var4.f());
            int min8 = Math.min(min7, cx2Var3.f());
            int max6 = Math.max(max5, cx2Var3.f());
            int min9 = Math.min(min8, cx2Var2.f());
            int max7 = Math.max(max6, cx2Var2.f());
            int i5 = N0 != null ? N0.level : 0;
            if (i5 < max7) {
                this.h = new ud(Math.max(i5, min9), h8cVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new z4c(M0, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int M2;
        int y;
        int measuredWidth;
        int y2;
        int measuredWidth2;
        Paint paint;
        float M3;
        int measuredWidth3;
        int M4 = cn.M(64.0f) / 2;
        if (xo6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        yx3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - cn.M(171.0f);
        int i2 = 0;
        ud udVar = this.h;
        if (udVar != null) {
            i = cn.M(8.0f) + udVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        z4c z4cVar = this.f;
        z4cVar.p = measuredWidth4 - i;
        if (xo6.a0) {
            M = (getMeasuredWidth() - z4cVar.j()) - cn.M(71.0f);
        } else {
            M = cn.M(71.0f);
        }
        z4cVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (udVar != null) {
            int j = (int) (z4cVar.j() + M + cn.M(6.0f));
            udVar.setBounds(j, 0, j, getHeight());
            udVar.draw(canvas);
        }
        h8c h8cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (xo6.a0) {
                measuredWidth3 = cn.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - cn.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - cn.M(11.0f), j19.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(cn.O(3.0f), l8c.u0(l8c.X5, h8cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (xo6.a0) {
                measuredWidth2 = cn.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - cn.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - cn.M(11.0f), j19.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            xk8 xk8Var = this.y;
            float O = cn.O(3.0f);
            int i3 = l8c.X5;
            xk8Var.f(O, l8c.u0(i3, h8cVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - cn.M(18.0f);
            this.x.setBounds(M5 - cn.M(11.0f), j19.E(11.0f, getMeasuredHeight(), 2), M5, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(cn.O(3.0f), l8c.u0(i3, h8cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - cn.M(116.0f);
            float j2 = z4cVar.j();
            if (udVar == null) {
                M2 = 0;
            } else {
                M2 = cn.M(12.0f) + udVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - cn.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = cn.P;
            if (xo6.a0) {
                y = cn.M(15.0f);
            } else {
                y = yz6.y(33.0f, getMeasuredWidth(), min2);
            }
            float f = y;
            float measuredHeight = (getMeasuredHeight() - cn.M(22.0f)) / 2.0f;
            if (xo6.a0) {
                measuredWidth = cn.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - cn.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (cn.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), this.n);
            z4c z4cVar2 = this.r;
            z4cVar2.p = min;
            if (xo6.a0) {
                y2 = cn.M(24.0f);
            } else {
                y2 = yz6.y(24.0f, getMeasuredWidth(), min2);
            }
            z4cVar2.e(canvas, y2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = l8c.h0;
            }
            Paint paint2 = paint;
            if (xo6.a0) {
                M3 = 0.0f;
            } else {
                M3 = cn.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (xo6.a0) {
                i2 = cn.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        xk8 xk8Var;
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
        fq7 fq7Var = null;
        this.r = new z4c(u24.m(trim, l8c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
        xk8 xk8Var2 = this.x;
        if (xk8Var2 != null) {
            xk8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = xk8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            xk8Var = new xk8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = xk8Var;
        } else {
            if (uwc.n(user) >= 0) {
                xk8 c = xk8.c(i4, uwc.n(user));
                c.a = cn.M(11.0f);
                c.d();
                xk8Var = c;
            } else {
                xk8Var = null;
            }
            this.x = xk8Var;
        }
        if (xk8Var != null) {
            xk8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        h8c h8cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (h8cVar != null) {
                o = h8cVar.a();
            } else {
                o = l8c.I.o();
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
            paint.setColor(l8c.q1(0.1f, i));
            xk8 xk8Var3 = new xk8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            xk8Var3.a = cn.M(11.0f);
            xk8Var3.d();
            this.y = xk8Var3;
            xk8Var3.e(this);
            return;
        }
        int f = uwc.f(user);
        if (f < 7) {
            int i7 = l8c.l8[f];
            this.s = i7;
            u0 = l8c.u0(i7, h8cVar);
        } else {
            gq7 gq7Var = pq7.v1(hwc.w0).K3;
            if (gq7Var != null) {
                fq7Var = gq7Var.d(f);
            }
            if (fq7Var != null) {
                this.s = -1;
                u0 = fq7Var.f();
            } else {
                int i8 = l8c.l8[0];
                this.s = i8;
                u0 = l8c.u0(i8, h8cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(l8c.q1(0.1f, u0));
        xk8 a = xk8.a(i4, f);
        a.a = cn.M(11.0f);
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
            i = l8c.g6;
        } else {
            i = l8c.k6;
        }
        h8c h8cVar = this.d;
        int u0 = l8c.u0(i, h8cVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = l8c.A6;
        } else {
            i2 = l8c.k6;
        }
        this.f.m(l8c.u0(i2, h8cVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = l8c.u0(i3, h8cVar);
            this.r.m(u02);
            paint.setColor(l8c.q1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
