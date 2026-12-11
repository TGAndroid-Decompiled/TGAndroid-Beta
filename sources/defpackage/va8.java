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
public final class va8 extends View implements bwb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ewb d;
    public final Drawable e;
    public final ysb f;
    public final rc h;
    public final Paint n;
    public ysb r;
    public int s;
    public boolean w;
    public mb8 x;
    public mb8 y;

    public va8(int i, long j, ewb ewbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        li7 s1 = li7.s1(i);
        fs fsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !ve2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = ewbVar;
        Drawable e = j10.e(context, 2131231798);
        this.e = e;
        hxb.x(this, e, jwb.q6, ewbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752521;
            } else {
                i2 = 2131752526;
            }
        } else {
            i2 = 2131752505;
        }
        String M02 = jh6.M0(i2, null);
        if (z && !z2 && li7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            bi7 bi7Var = s1.H3;
            int i4 = Integer.MAX_VALUE;
            if (bi7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, bi7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            gu2 gu2Var = fsVar.f2;
            gu2 gu2Var2 = fsVar.q2;
            gu2 gu2Var3 = fsVar.p2;
            gu2 gu2Var4 = fsVar.h2;
            gu2 gu2Var5 = fsVar.g2;
            int min3 = Math.min(i4, gu2Var.f());
            int min4 = Math.min(i3, fsVar.f2.f());
            bi7 bi7Var2 = s1.I3;
            if (bi7Var2 != null) {
                int min5 = Math.min(min3, bi7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, gu2Var5.f());
            int max4 = Math.max(min4, gu2Var5.f());
            int min7 = Math.min(min6, gu2Var4.f());
            int max5 = Math.max(max4, gu2Var4.f());
            int min8 = Math.min(min7, gu2Var3.f());
            int max6 = Math.max(max5, gu2Var3.f());
            int min9 = Math.min(min8, gu2Var2.f());
            int max7 = Math.max(max6, gu2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new rc(Math.max(i5, min9), ewbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new ysb(M02, 16.0f, null);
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
        int M4 = am.M(64.0f) / 2;
        if (jh6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        kt3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - am.M(171.0f);
        int i2 = 0;
        rc rcVar = this.h;
        if (rcVar != null) {
            i = am.M(8.0f) + rcVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        ysb ysbVar = this.f;
        ysbVar.p = measuredWidth4 - i;
        if (jh6.a0) {
            M = (getMeasuredWidth() - ysbVar.j()) - am.M(71.0f);
        } else {
            M = am.M(71.0f);
        }
        ysbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (rcVar != null) {
            int j = (int) (ysbVar.j() + M + am.M(6.0f));
            rcVar.setBounds(j, 0, j, getHeight());
            rcVar.draw(canvas);
        }
        ewb ewbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (jh6.a0) {
                measuredWidth3 = am.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - am.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - am.M(11.0f), zr8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (am.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(am.O(3.0f), jwb.w0(jwb.d6, ewbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (jh6.a0) {
                measuredWidth2 = am.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - am.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - am.M(11.0f), zr8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (am.M(11.0f) + getMeasuredHeight()) / 2);
            mb8 mb8Var = this.y;
            float O = am.O(3.0f);
            int i3 = jwb.d6;
            mb8Var.f(O, jwb.w0(i3, ewbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - am.M(18.0f);
            this.x.setBounds(M5 - am.M(11.0f), zr8.E(11.0f, getMeasuredHeight(), 2), M5, (am.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(am.O(3.0f), jwb.w0(i3, ewbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - am.M(116.0f);
            float j2 = ysbVar.j();
            if (rcVar == null) {
                M2 = 0;
            } else {
                M2 = am.M(12.0f) + rcVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - am.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = am.P;
            if (jh6.a0) {
                x = am.M(15.0f);
            } else {
                x = xz6.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - am.M(22.0f)) / 2.0f;
            if (jh6.a0) {
                measuredWidth = am.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - am.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (am.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), this.n);
            ysb ysbVar2 = this.r;
            ysbVar2.p = min;
            if (jh6.a0) {
                x2 = am.M(24.0f);
            } else {
                x2 = xz6.x(24.0f, getMeasuredWidth(), min2);
            }
            ysbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (ewbVar != null) {
                paint = ewbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = jwb.j0;
            }
            Paint paint2 = paint;
            if (jh6.a0) {
                M3 = 0.0f;
            } else {
                M3 = am.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (jh6.a0) {
                i2 = am.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        mb8 mb8Var;
        int w0;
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
        ai7 ai7Var = null;
        this.r = new ysb(ay3.m(trim, jwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, am.o());
        mb8 mb8Var2 = this.x;
        if (mb8Var2 != null) {
            mb8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = mb8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            mb8Var = new mb8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = mb8Var;
        } else {
            if (rjc.n(user) >= 0) {
                mb8 c = mb8.c(i4, rjc.n(user));
                c.a = am.M(11.0f);
                c.d();
                mb8Var = c;
            } else {
                mb8Var = null;
            }
            this.x = mb8Var;
        }
        if (mb8Var != null) {
            mb8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        ewb ewbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (ewbVar != null) {
                o = ewbVar.b();
            } else {
                o = jwb.I.o();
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
            paint.setColor(jwb.r1(0.1f, i));
            mb8 mb8Var3 = new mb8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            mb8Var3.a = am.M(11.0f);
            mb8Var3.d();
            this.y = mb8Var3;
            mb8Var3.e(this);
            return;
        }
        int f = rjc.f(user);
        if (f < 7) {
            int i7 = jwb.r8[f];
            this.s = i7;
            w0 = jwb.w0(i7, ewbVar);
        } else {
            bi7 bi7Var = li7.s1(djc.t0).H3;
            if (bi7Var != null) {
                ai7Var = bi7Var.d(f);
            }
            if (ai7Var != null) {
                this.s = -1;
                w0 = ai7Var.f();
            } else {
                int i8 = jwb.r8[0];
                this.s = i8;
                w0 = jwb.w0(i8, ewbVar);
            }
        }
        this.r.m(w0);
        paint.setColor(jwb.r1(0.1f, w0));
        mb8 a = mb8.a(i4, f);
        a.a = am.M(11.0f);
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
            i = jwb.m6;
        } else {
            i = jwb.q6;
        }
        ewb ewbVar = this.d;
        int w0 = jwb.w0(i, ewbVar);
        if (!this.E || this.F != w0) {
            this.E = true;
            this.F = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = jwb.G6;
        } else {
            i2 = jwb.q6;
        }
        this.f.m(jwb.w0(i2, ewbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int w02 = jwb.w0(i3, ewbVar);
            this.r.m(w02);
            paint.setColor(jwb.r1(0.1f, w02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
