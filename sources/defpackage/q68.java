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
public final class q68 extends View implements qrb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final trb d;
    public final Drawable e;
    public final mob f;
    public final hc h;
    public final Paint n;
    public mob r;
    public int s;
    public boolean w;
    public h78 x;
    public h78 y;

    public q68(int i, long j, trb trbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        ef7 s1 = ef7.s1(i);
        gr grVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !gd2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = trbVar;
        Drawable e = b00.e(context, 2131231797);
        this.e = e;
        vsb.x(this, e, xrb.q6, trbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752519;
            } else {
                i2 = 2131752524;
            }
        } else {
            i2 = 2131752503;
        }
        String M02 = xd6.M0(i2, null);
        if (z && !z2 && ef7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            ve7 ve7Var = s1.F3;
            int i4 = Integer.MAX_VALUE;
            if (ve7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, ve7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            ns2 ns2Var = grVar.e2;
            ns2 ns2Var2 = grVar.p2;
            ns2 ns2Var3 = grVar.o2;
            ns2 ns2Var4 = grVar.g2;
            ns2 ns2Var5 = grVar.f2;
            int min3 = Math.min(i4, ns2Var.f());
            int min4 = Math.min(i3, grVar.e2.f());
            ve7 ve7Var2 = s1.G3;
            if (ve7Var2 != null) {
                int min5 = Math.min(min3, ve7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, ns2Var5.f());
            int max4 = Math.max(min4, ns2Var5.f());
            int min7 = Math.min(min6, ns2Var4.f());
            int max5 = Math.max(max4, ns2Var4.f());
            int min8 = Math.min(min7, ns2Var3.f());
            int max6 = Math.max(max5, ns2Var3.f());
            int min9 = Math.min(min8, ns2Var2.f());
            int max7 = Math.max(max6, ns2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new hc(Math.max(i5, min9), trbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new mob(M02, 16.0f, null);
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
        int M4 = hl.M(64.0f) / 2;
        if (xd6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        or3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - hl.M(171.0f);
        int i2 = 0;
        hc hcVar = this.h;
        if (hcVar != null) {
            i = hl.M(8.0f) + hcVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        mob mobVar = this.f;
        mobVar.p = measuredWidth4 - i;
        if (xd6.a0) {
            M = (getMeasuredWidth() - mobVar.j()) - hl.M(71.0f);
        } else {
            M = hl.M(71.0f);
        }
        mobVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (hcVar != null) {
            int j = (int) (mobVar.j() + M + hl.M(6.0f));
            hcVar.setBounds(j, 0, j, getHeight());
            hcVar.draw(canvas);
        }
        trb trbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (xd6.a0) {
                measuredWidth3 = hl.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - hl.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - hl.M(11.0f), tn8.D(11.0f, getMeasuredHeight(), 2), measuredWidth3, (hl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(hl.O(3.0f), xrb.v0(xrb.d6, trbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (xd6.a0) {
                measuredWidth2 = hl.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - hl.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - hl.M(11.0f), tn8.D(11.0f, getMeasuredHeight(), 2), measuredWidth2, (hl.M(11.0f) + getMeasuredHeight()) / 2);
            h78 h78Var = this.y;
            float O = hl.O(3.0f);
            int i3 = xrb.d6;
            h78Var.f(O, xrb.v0(i3, trbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - hl.M(18.0f);
            this.x.setBounds(M5 - hl.M(11.0f), tn8.D(11.0f, getMeasuredHeight(), 2), M5, (hl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(hl.O(3.0f), xrb.v0(i3, trbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - hl.M(116.0f);
            float j2 = mobVar.j();
            if (hcVar == null) {
                M2 = 0;
            } else {
                M2 = hl.M(12.0f) + hcVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - hl.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = hl.P;
            if (xd6.a0) {
                y = hl.M(15.0f);
            } else {
                y = uv6.y(33.0f, getMeasuredWidth(), min2);
            }
            float f = y;
            float measuredHeight = (getMeasuredHeight() - hl.M(22.0f)) / 2.0f;
            if (xd6.a0) {
                measuredWidth = hl.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - hl.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (hl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), this.n);
            mob mobVar2 = this.r;
            mobVar2.p = min;
            if (xd6.a0) {
                y2 = hl.M(24.0f);
            } else {
                y2 = uv6.y(24.0f, getMeasuredWidth(), min2);
            }
            mobVar2.e(canvas, y2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (trbVar != null) {
                paint = trbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = xrb.j0;
            }
            Paint paint2 = paint;
            if (xd6.a0) {
                M3 = 0.0f;
            } else {
                M3 = hl.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (xd6.a0) {
                i2 = hl.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        h78 h78Var;
        int v0;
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
        ue7 ue7Var = null;
        this.r = new mob(bw3.m(trim, xrb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hl.o());
        h78 h78Var2 = this.x;
        if (h78Var2 != null) {
            h78Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = h78.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            h78Var = new h78(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = h78Var;
        } else {
            if (jfc.n(user) >= 0) {
                h78 c = h78.c(i4, jfc.n(user));
                c.a = hl.M(11.0f);
                c.d();
                h78Var = c;
            } else {
                h78Var = null;
            }
            this.x = h78Var;
        }
        if (h78Var != null) {
            h78Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        trb trbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (trbVar != null) {
                o = trbVar.a();
            } else {
                o = xrb.I.o();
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
            paint.setColor(xrb.p1(0.1f, i));
            h78 h78Var3 = new h78(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            h78Var3.a = hl.M(11.0f);
            h78Var3.d();
            this.y = h78Var3;
            h78Var3.e(this);
            return;
        }
        int f = jfc.f(user);
        if (f < 7) {
            int i7 = xrb.r8[f];
            this.s = i7;
            v0 = xrb.v0(i7, trbVar);
        } else {
            ve7 ve7Var = ef7.s1(wec.t0).F3;
            if (ve7Var != null) {
                ue7Var = ve7Var.d(f);
            }
            if (ue7Var != null) {
                this.s = -1;
                v0 = ue7Var.f();
            } else {
                int i8 = xrb.r8[0];
                this.s = i8;
                v0 = xrb.v0(i8, trbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(xrb.p1(0.1f, v0));
        h78 a = h78.a(i4, f);
        a.a = hl.M(11.0f);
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
            i = xrb.m6;
        } else {
            i = xrb.q6;
        }
        trb trbVar = this.d;
        int v0 = xrb.v0(i, trbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = xrb.G6;
        } else {
            i2 = xrb.q6;
        }
        this.f.m(xrb.v0(i2, trbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int v02 = xrb.v0(i3, trbVar);
            this.r.m(v02);
            paint.setColor(xrb.p1(0.1f, v02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
