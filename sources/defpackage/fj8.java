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
public final class fj8 extends View implements w6c {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final z6c d;
    public final Drawable e;
    public final t3c f;
    public final ud h;
    public final Paint n;
    public t3c r;
    public int s;
    public boolean w;
    public wj8 x;
    public wj8 y;

    public fj8(int i, long j, z6c z6cVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        cq7 w1 = cq7.w1(i);
        ht htVar = w1.r4;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !fh2.V(O0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = z6cVar;
        Drawable e = y50.e(context, 2131231803);
        this.e = e;
        f8c.x(this, e, d7c.k6, z6cVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752489;
            } else {
                i2 = 2131752494;
            }
        } else {
            i2 = 2131752473;
        }
        String M0 = uo6.M0(i2, null);
        if (z && !z2 && cq7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            tp7 tp7Var = w1.K3;
            int i4 = Integer.MAX_VALUE;
            if (tp7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, tp7Var.e(false));
                int max = Math.max(0, w1.K3.e(false));
                int min2 = Math.min(min, w1.K3.f());
                int max2 = Math.max(max, w1.K3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            ax2 ax2Var = htVar.k2;
            ax2 ax2Var2 = htVar.v2;
            ax2 ax2Var3 = htVar.u2;
            ax2 ax2Var4 = htVar.m2;
            ax2 ax2Var5 = htVar.l2;
            int min3 = Math.min(i4, ax2Var.f());
            int min4 = Math.min(i3, htVar.k2.f());
            tp7 tp7Var2 = w1.L3;
            if (tp7Var2 != null) {
                int min5 = Math.min(min3, tp7Var2.e(false));
                int max3 = Math.max(min4, w1.L3.e(false));
                min3 = Math.min(min5, w1.L3.f());
                min4 = Math.max(max3, w1.L3.f());
            }
            int min6 = Math.min(min3, ax2Var5.f());
            int max4 = Math.max(min4, ax2Var5.f());
            int min7 = Math.min(min6, ax2Var4.f());
            int max5 = Math.max(max4, ax2Var4.f());
            int min8 = Math.min(min7, ax2Var3.f());
            int max6 = Math.max(max5, ax2Var3.f());
            int min9 = Math.min(min8, ax2Var2.f());
            int max7 = Math.max(max6, ax2Var2.f());
            int i5 = O0 != null ? O0.level : 0;
            if (i5 < max7) {
                this.h = new ud(Math.max(i5, min9), z6cVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new t3c(M0, 16.0f, null);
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
        int M4 = cn.M(64.0f) / 2;
        if (uo6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        wx3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - cn.M(171.0f);
        int i2 = 0;
        ud udVar = this.h;
        if (udVar != null) {
            i = cn.M(8.0f) + udVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        t3c t3cVar = this.f;
        t3cVar.p = measuredWidth4 - i;
        if (uo6.a0) {
            M = (getMeasuredWidth() - t3cVar.j()) - cn.M(71.0f);
        } else {
            M = cn.M(71.0f);
        }
        t3cVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (udVar != null) {
            int j = (int) (t3cVar.j() + M + cn.M(6.0f));
            udVar.setBounds(j, 0, j, getHeight());
            udVar.draw(canvas);
        }
        z6c z6cVar = this.d;
        boolean z3 = this.c;
        if (z3 && this.y != null) {
            if (uo6.a0) {
                measuredWidth3 = cn.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - cn.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - cn.M(11.0f), k09.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(cn.O(3.0f), d7c.u0(d7c.X5, z6cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (uo6.a0) {
                measuredWidth2 = cn.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - cn.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - cn.M(11.0f), k09.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            wj8 wj8Var = this.y;
            float O = cn.O(3.0f);
            int i3 = d7c.X5;
            wj8Var.f(O, d7c.u0(i3, z6cVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - cn.M(18.0f);
            this.x.setBounds(M5 - cn.M(11.0f), k09.E(11.0f, getMeasuredHeight(), 2), M5, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(cn.O(3.0f), d7c.u0(i3, z6cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z3) {
            float measuredWidth5 = getMeasuredWidth() - cn.M(116.0f);
            float j2 = t3cVar.j();
            if (udVar == null) {
                M2 = 0;
            } else {
                M2 = cn.M(12.0f) + udVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - cn.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = cn.P;
            if (uo6.a0) {
                z = cn.M(15.0f);
            } else {
                z = jz6.z(33.0f, getMeasuredWidth(), min2);
            }
            float f = z;
            float measuredHeight = (getMeasuredHeight() - cn.M(22.0f)) / 2.0f;
            if (uo6.a0) {
                measuredWidth = cn.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - cn.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (cn.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), this.n);
            t3c t3cVar2 = this.r;
            t3cVar2.p = min;
            if (uo6.a0) {
                z2 = cn.M(24.0f);
            } else {
                z2 = jz6.z(24.0f, getMeasuredWidth(), min2);
            }
            t3cVar2.e(canvas, z2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = d7c.h0;
            }
            Paint paint2 = paint;
            if (uo6.a0) {
                M3 = 0.0f;
            } else {
                M3 = cn.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (uo6.a0) {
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
        wj8 wj8Var;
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
        sp7 sp7Var = null;
        this.r = new t3c(s24.m(trim, d7c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
        wj8 wj8Var2 = this.x;
        if (wj8Var2 != null) {
            wj8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = wj8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            wj8Var = new wj8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = wj8Var;
        } else {
            if (lvc.n(user) >= 0) {
                wj8 c = wj8.c(i4, lvc.n(user));
                c.a = cn.M(11.0f);
                c.d();
                wj8Var = c;
            } else {
                wj8Var = null;
            }
            this.x = wj8Var;
        }
        if (wj8Var != null) {
            wj8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        z6c z6cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (z6cVar != null) {
                o = z6cVar.a();
            } else {
                o = d7c.I.o();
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
            paint.setColor(d7c.q1(0.1f, i));
            wj8 wj8Var3 = new wj8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            wj8Var3.a = cn.M(11.0f);
            wj8Var3.d();
            this.y = wj8Var3;
            wj8Var3.e(this);
            return;
        }
        int f = lvc.f(user);
        if (f < 7) {
            int i7 = d7c.l8[f];
            this.s = i7;
            u0 = d7c.u0(i7, z6cVar);
        } else {
            tp7 tp7Var = cq7.w1(yuc.w0).K3;
            if (tp7Var != null) {
                sp7Var = tp7Var.d(f);
            }
            if (sp7Var != null) {
                this.s = -1;
                u0 = sp7Var.f();
            } else {
                int i8 = d7c.l8[0];
                this.s = i8;
                u0 = d7c.u0(i8, z6cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(d7c.q1(0.1f, u0));
        wj8 a = wj8.a(i4, f);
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
            i = d7c.g6;
        } else {
            i = d7c.k6;
        }
        z6c z6cVar = this.d;
        int u0 = d7c.u0(i, z6cVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = d7c.A6;
        } else {
            i2 = d7c.k6;
        }
        this.f.m(d7c.u0(i2, z6cVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = d7c.u0(i3, z6cVar);
            this.r.m(u02);
            paint.setColor(d7c.q1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
