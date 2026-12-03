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
    public final pc h;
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
        ah7 s1 = ah7.s1(i);
        tr trVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !oe2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = stbVar;
        Drawable e = a10.e(context, 2131231797);
        this.e = e;
        uub.x(this, e, wtb.q6, stbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752519;
            } else {
                i2 = 2131752524;
            }
        } else {
            i2 = 2131752503;
        }
        String M02 = qf6.M0(i2, null);
        if (z && !z2 && ah7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            rg7 rg7Var = s1.H3;
            int i4 = Integer.MAX_VALUE;
            if (rg7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, rg7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            yt2 yt2Var = trVar.f2;
            yt2 yt2Var2 = trVar.q2;
            yt2 yt2Var3 = trVar.p2;
            yt2 yt2Var4 = trVar.h2;
            yt2 yt2Var5 = trVar.g2;
            int min3 = Math.min(i4, yt2Var.f());
            int min4 = Math.min(i3, trVar.f2.f());
            rg7 rg7Var2 = s1.I3;
            if (rg7Var2 != null) {
                int min5 = Math.min(min3, rg7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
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
                this.h = new pc(Math.max(i5, min9), stbVar, context, true);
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
        int M4 = pl.M(64.0f) / 2;
        if (qf6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        dt3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - pl.M(171.0f);
        int i2 = 0;
        pc pcVar = this.h;
        if (pcVar != null) {
            i = pl.M(8.0f) + pcVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        nqb nqbVar = this.f;
        nqbVar.p = measuredWidth4 - i;
        if (qf6.a0) {
            M = (getMeasuredWidth() - nqbVar.j()) - pl.M(71.0f);
        } else {
            M = pl.M(71.0f);
        }
        nqbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (pcVar != null) {
            int j = (int) (nqbVar.j() + M + pl.M(6.0f));
            pcVar.setBounds(j, 0, j, getHeight());
            pcVar.draw(canvas);
        }
        stb stbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (qf6.a0) {
                measuredWidth3 = pl.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - pl.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - pl.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), measuredWidth3, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(pl.O(3.0f), wtb.v0(wtb.d6, stbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (qf6.a0) {
                measuredWidth2 = pl.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - pl.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - pl.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), measuredWidth2, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            b98 b98Var = this.y;
            float O = pl.O(3.0f);
            int i3 = wtb.d6;
            b98Var.f(O, wtb.v0(i3, stbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - pl.M(18.0f);
            this.x.setBounds(M5 - pl.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), M5, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(pl.O(3.0f), wtb.v0(i3, stbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - pl.M(116.0f);
            float j2 = nqbVar.j();
            if (pcVar == null) {
                M2 = 0;
            } else {
                M2 = pl.M(12.0f) + pcVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - pl.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = pl.P;
            if (qf6.a0) {
                x = pl.M(15.0f);
            } else {
                x = x07.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - pl.M(22.0f)) / 2.0f;
            if (qf6.a0) {
                measuredWidth = pl.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - pl.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (pl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), this.n);
            nqb nqbVar2 = this.r;
            nqbVar2.p = min;
            if (qf6.a0) {
                x2 = pl.M(24.0f);
            } else {
                x2 = x07.x(24.0f, getMeasuredWidth(), min2);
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
                paint = wtb.j0;
            }
            Paint paint2 = paint;
            if (qf6.a0) {
                M3 = 0.0f;
            } else {
                M3 = pl.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (qf6.a0) {
                i2 = pl.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(50.0f) + (this.w ? 1 : 0), 1073741824));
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
        qg7 qg7Var = null;
        this.r = new nqb(tx3.m(trim, wtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, pl.o());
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
                c.a = pl.M(11.0f);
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
                o = wtb.I.o();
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
            paint.setColor(wtb.p1(0.1f, i));
            b98 b98Var3 = new b98(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            b98Var3.a = pl.M(11.0f);
            b98Var3.d();
            this.y = b98Var3;
            b98Var3.e(this);
            return;
        }
        int f = mhc.f(user);
        if (f < 7) {
            int i7 = wtb.r8[f];
            this.s = i7;
            v0 = wtb.v0(i7, stbVar);
        } else {
            rg7 rg7Var = ah7.s1(ygc.t0).H3;
            if (rg7Var != null) {
                qg7Var = rg7Var.d(f);
            }
            if (qg7Var != null) {
                this.s = -1;
                v0 = qg7Var.f();
            } else {
                int i8 = wtb.r8[0];
                this.s = i8;
                v0 = wtb.v0(i8, stbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(wtb.p1(0.1f, v0));
        b98 a = b98.a(i4, f);
        a.a = pl.M(11.0f);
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
            i = wtb.m6;
        } else {
            i = wtb.q6;
        }
        stb stbVar = this.d;
        int v0 = wtb.v0(i, stbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = wtb.G6;
        } else {
            i2 = wtb.q6;
        }
        this.f.m(wtb.v0(i2, stbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int v02 = wtb.v0(i3, stbVar);
            this.r.m(v02);
            paint.setColor(wtb.p1(0.1f, v02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
