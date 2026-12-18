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
public final class ui8 extends View implements c6c {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final f6c d;
    public final Drawable e;
    public final y2c f;
    public final sc h;
    public final Paint n;
    public y2c r;
    public int s;
    public boolean w;
    public kj8 x;
    public kj8 y;

    public ui8(int i, long j, f6c f6cVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        ep7 s1 = ep7.s1(i);
        hs hsVar = s1.q4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !dg2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = f6cVar;
        Drawable e = y40.e(context, 2131231802);
        this.e = e;
        m7c.x(this, e, j6c.k6, f6cVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752521;
            } else {
                i2 = 2131752526;
            }
        } else {
            i2 = 2131752505;
        }
        String M02 = on6.M0(i2, null);
        if (z && !z2 && ep7.s1(i).d4.getInt("boostingappearance", 0) < 3) {
            vo7 vo7Var = s1.K3;
            int i4 = Integer.MAX_VALUE;
            if (vo7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, vo7Var.e(false));
                int max = Math.max(0, s1.K3.e(false));
                int min2 = Math.min(min, s1.K3.f());
                int max2 = Math.max(max, s1.K3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            zv2 zv2Var = hsVar.f2;
            zv2 zv2Var2 = hsVar.q2;
            zv2 zv2Var3 = hsVar.p2;
            zv2 zv2Var4 = hsVar.h2;
            zv2 zv2Var5 = hsVar.g2;
            int min3 = Math.min(i4, zv2Var.f());
            int min4 = Math.min(i3, hsVar.f2.f());
            vo7 vo7Var2 = s1.L3;
            if (vo7Var2 != null) {
                int min5 = Math.min(min3, vo7Var2.e(false));
                int max3 = Math.max(min4, s1.L3.e(false));
                min3 = Math.min(min5, s1.L3.f());
                min4 = Math.max(max3, s1.L3.f());
            }
            int min6 = Math.min(min3, zv2Var5.f());
            int max4 = Math.max(min4, zv2Var5.f());
            int min7 = Math.min(min6, zv2Var4.f());
            int max5 = Math.max(max4, zv2Var4.f());
            int min8 = Math.min(min7, zv2Var3.f());
            int max6 = Math.max(max5, zv2Var3.f());
            int min9 = Math.min(min8, zv2Var2.f());
            int max7 = Math.max(max6, zv2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new sc(Math.max(i5, min9), f6cVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new y2c(M02, 16.0f, null);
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
        int M4 = cm.M(64.0f) / 2;
        if (on6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        rw3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - cm.M(171.0f);
        int i2 = 0;
        sc scVar = this.h;
        if (scVar != null) {
            i = cm.M(8.0f) + scVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        y2c y2cVar = this.f;
        y2cVar.p = measuredWidth4 - i;
        if (on6.a0) {
            M = (getMeasuredWidth() - y2cVar.j()) - cm.M(71.0f);
        } else {
            M = cm.M(71.0f);
        }
        y2cVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (y2cVar.j() + M + cm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        f6c f6cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (on6.a0) {
                measuredWidth3 = cm.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - cm.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - cm.M(11.0f), wz8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (cm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(cm.O(3.0f), j6c.u0(j6c.X5, f6cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (on6.a0) {
                measuredWidth2 = cm.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - cm.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - cm.M(11.0f), wz8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (cm.M(11.0f) + getMeasuredHeight()) / 2);
            kj8 kj8Var = this.y;
            float O = cm.O(3.0f);
            int i3 = j6c.X5;
            kj8Var.f(O, j6c.u0(i3, f6cVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - cm.M(18.0f);
            this.x.setBounds(M5 - cm.M(11.0f), wz8.E(11.0f, getMeasuredHeight(), 2), M5, (cm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(cm.O(3.0f), j6c.u0(i3, f6cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - cm.M(116.0f);
            float j2 = y2cVar.j();
            if (scVar == null) {
                M2 = 0;
            } else {
                M2 = cm.M(12.0f) + scVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - cm.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = cm.P;
            if (on6.a0) {
                y = cm.M(15.0f);
            } else {
                y = ny6.y(33.0f, getMeasuredWidth(), min2);
            }
            float f = y;
            float measuredHeight = (getMeasuredHeight() - cm.M(22.0f)) / 2.0f;
            if (on6.a0) {
                measuredWidth = cm.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - cm.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (cm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), this.n);
            y2c y2cVar2 = this.r;
            y2cVar2.p = min;
            if (on6.a0) {
                y2 = cm.M(24.0f);
            } else {
                y2 = ny6.y(24.0f, getMeasuredWidth(), min2);
            }
            y2cVar2.e(canvas, y2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = j6c.h0;
            }
            Paint paint2 = paint;
            if (on6.a0) {
                M3 = 0.0f;
            } else {
                M3 = cm.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (on6.a0) {
                i2 = cm.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        kj8 kj8Var;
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
        uo7 uo7Var = null;
        this.r = new y2c(m14.m(trim, j6c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cm.o());
        kj8 kj8Var2 = this.x;
        if (kj8Var2 != null) {
            kj8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = kj8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            kj8Var = new kj8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = kj8Var;
        } else {
            if (muc.n(user) >= 0) {
                kj8 c = kj8.c(i4, muc.n(user));
                c.a = cm.M(11.0f);
                c.d();
                kj8Var = c;
            } else {
                kj8Var = null;
            }
            this.x = kj8Var;
        }
        if (kj8Var != null) {
            kj8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        f6c f6cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (f6cVar != null) {
                o = f6cVar.a();
            } else {
                o = j6c.I.o();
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
            paint.setColor(j6c.p1(0.1f, i));
            kj8 kj8Var3 = new kj8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            kj8Var3.a = cm.M(11.0f);
            kj8Var3.d();
            this.y = kj8Var3;
            kj8Var3.e(this);
            return;
        }
        int f = muc.f(user);
        if (f < 7) {
            int i7 = j6c.l8[f];
            this.s = i7;
            u0 = j6c.u0(i7, f6cVar);
        } else {
            vo7 vo7Var = ep7.s1(ztc.w0).K3;
            if (vo7Var != null) {
                uo7Var = vo7Var.d(f);
            }
            if (uo7Var != null) {
                this.s = -1;
                u0 = uo7Var.f();
            } else {
                int i8 = j6c.l8[0];
                this.s = i8;
                u0 = j6c.u0(i8, f6cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(j6c.p1(0.1f, u0));
        kj8 a = kj8.a(i4, f);
        a.a = cm.M(11.0f);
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
            i = j6c.g6;
        } else {
            i = j6c.k6;
        }
        f6c f6cVar = this.d;
        int u0 = j6c.u0(i, f6cVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = j6c.A6;
        } else {
            i2 = j6c.k6;
        }
        this.f.m(j6c.u0(i2, f6cVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = j6c.u0(i3, f6cVar);
            this.r.m(u02);
            paint.setColor(j6c.p1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
