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
public final class k88 extends View implements ptb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final stb d;
    public final Drawable e;
    public final nqb f;
    public final oc h;
    public final Paint n;
    public nqb r;
    public int s;
    public boolean w;
    public b98 x;
    public b98 y;

    public k88(int i, long j, stb stbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        zg7 s1 = zg7.s1(i);
        sr srVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !ne2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = stbVar;
        Drawable e = z00.e(context, 2131231797);
        this.e = e;
        vub.x(this, e, xtb.q6, stbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752519;
            } else {
                i2 = 2131752524;
            }
        } else {
            i2 = 2131752503;
        }
        String M02 = pf6.M0(i2, null);
        if (z && !z2 && zg7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            qg7 qg7Var = s1.F3;
            int i4 = Integer.MAX_VALUE;
            if (qg7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, qg7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            yt2 yt2Var = srVar.e2;
            yt2 yt2Var2 = srVar.p2;
            yt2 yt2Var3 = srVar.o2;
            yt2 yt2Var4 = srVar.g2;
            yt2 yt2Var5 = srVar.f2;
            int min3 = Math.min(i4, yt2Var.f());
            int min4 = Math.min(i3, srVar.e2.f());
            qg7 qg7Var2 = s1.G3;
            if (qg7Var2 != null) {
                int min5 = Math.min(min3, qg7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, yt2Var5.f());
            int max4 = Math.max(min4, yt2Var5.f());
            int min7 = Math.min(min6, yt2Var4.f());
            int max5 = Math.max(max4, yt2Var4.f());
            int min8 = Math.min(min7, yt2Var3.f());
            int max6 = Math.max(max5, yt2Var3.f());
            int min9 = Math.min(min8, yt2Var2.f());
            int max7 = Math.max(max6, yt2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new oc(Math.max(i5, min9), stbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new nqb(M02, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int M2;
        int x;
        int measuredWidth;
        int x2;
        int measuredWidth2;
        Paint paint;
        float M3;
        int measuredWidth3;
        int M4 = ol.M(64.0f) / 2;
        if (pf6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        ct3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - ol.M(171.0f);
        int i2 = 0;
        oc ocVar = this.h;
        if (ocVar != null) {
            i = ol.M(8.0f) + ocVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        nqb nqbVar = this.f;
        nqbVar.p = measuredWidth4 - i;
        if (pf6.a0) {
            M = (getMeasuredWidth() - nqbVar.j()) - ol.M(71.0f);
        } else {
            M = ol.M(71.0f);
        }
        nqbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (ocVar != null) {
            int j = (int) (nqbVar.j() + M + ol.M(6.0f));
            ocVar.setBounds(j, 0, j, getHeight());
            ocVar.draw(canvas);
        }
        stb stbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (pf6.a0) {
                measuredWidth3 = ol.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - ol.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - ol.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), measuredWidth3, (ol.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(ol.O(3.0f), xtb.v0(xtb.d6, stbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (pf6.a0) {
                measuredWidth2 = ol.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - ol.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - ol.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), measuredWidth2, (ol.M(11.0f) + getMeasuredHeight()) / 2);
            b98 b98Var = this.y;
            float O = ol.O(3.0f);
            int i3 = xtb.d6;
            b98Var.f(O, xtb.v0(i3, stbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - ol.M(18.0f);
            this.x.setBounds(M5 - ol.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), M5, (ol.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(ol.O(3.0f), xtb.v0(i3, stbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - ol.M(116.0f);
            float j2 = nqbVar.j();
            if (ocVar == null) {
                M2 = 0;
            } else {
                M2 = ol.M(12.0f) + ocVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - ol.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = ol.P;
            if (pf6.a0) {
                x = ol.M(15.0f);
            } else {
                x = ny6.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - ol.M(22.0f)) / 2.0f;
            if (pf6.a0) {
                measuredWidth = ol.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - ol.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (ol.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), this.n);
            nqb nqbVar2 = this.r;
            nqbVar2.p = min;
            if (pf6.a0) {
                x2 = ol.M(24.0f);
            } else {
                x2 = ny6.x(24.0f, getMeasuredWidth(), min2);
            }
            nqbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (stbVar != null) {
                paint = stbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = xtb.j0;
            }
            Paint paint2 = paint;
            if (pf6.a0) {
                M3 = 0.0f;
            } else {
                M3 = ol.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (pf6.a0) {
                i2 = ol.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        b98 b98Var;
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
        pg7 pg7Var = null;
        this.r = new nqb(sx3.m(trim, xtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ol.o());
        b98 b98Var2 = this.x;
        if (b98Var2 != null) {
            b98Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = b98.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            b98Var = new b98(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = b98Var;
        } else {
            if (mhc.n(user) >= 0) {
                b98 c = b98.c(i4, mhc.n(user));
                c.a = ol.M(11.0f);
                c.d();
                b98Var = c;
            } else {
                b98Var = null;
            }
            this.x = b98Var;
        }
        if (b98Var != null) {
            b98Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        stb stbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (stbVar != null) {
                o = stbVar.b();
            } else {
                o = xtb.I.o();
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
            paint.setColor(xtb.p1(0.1f, i));
            b98 b98Var3 = new b98(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            b98Var3.a = ol.M(11.0f);
            b98Var3.d();
            this.y = b98Var3;
            b98Var3.e(this);
            return;
        }
        int f = mhc.f(user);
        if (f < 7) {
            int i7 = xtb.r8[f];
            this.s = i7;
            v0 = xtb.v0(i7, stbVar);
        } else {
            qg7 qg7Var = zg7.s1(ygc.t0).F3;
            if (qg7Var != null) {
                pg7Var = qg7Var.d(f);
            }
            if (pg7Var != null) {
                this.s = -1;
                v0 = pg7Var.f();
            } else {
                int i8 = xtb.r8[0];
                this.s = i8;
                v0 = xtb.v0(i8, stbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(xtb.p1(0.1f, v0));
        b98 a = b98.a(i4, f);
        a.a = ol.M(11.0f);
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
            i = xtb.m6;
        } else {
            i = xtb.q6;
        }
        stb stbVar = this.d;
        int v0 = xtb.v0(i, stbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = xtb.G6;
        } else {
            i2 = xtb.q6;
        }
        this.f.m(xtb.v0(i2, stbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int v02 = xtb.v0(i3, stbVar);
            this.r.m(v02);
            paint.setColor(xtb.p1(0.1f, v02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
