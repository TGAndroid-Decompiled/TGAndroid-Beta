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
public final class bc8 extends View implements xxb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ayb d;
    public final Drawable e;
    public final vub f;
    public final sc h;
    public final Paint n;
    public vub r;
    public int s;
    public boolean w;
    public sc8 x;
    public sc8 y;

    public bc8(int i, long j, ayb aybVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        mj7 s1 = mj7.s1(i);
        gs gsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !bf2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = aybVar;
        Drawable e = o40.e(context, 2131231798);
        this.e = e;
        gzb.x(this, e, eyb.k6, aybVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752521;
            } else {
                i2 = 2131752526;
            }
        } else {
            i2 = 2131752505;
        }
        String M02 = ii6.M0(i2, null);
        if (z && !z2 && mj7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            cj7 cj7Var = s1.H3;
            int i4 = Integer.MAX_VALUE;
            if (cj7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, cj7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            su2 su2Var = gsVar.e2;
            su2 su2Var2 = gsVar.p2;
            su2 su2Var3 = gsVar.o2;
            su2 su2Var4 = gsVar.g2;
            su2 su2Var5 = gsVar.f2;
            int min3 = Math.min(i4, su2Var.f());
            int min4 = Math.min(i3, gsVar.e2.f());
            cj7 cj7Var2 = s1.I3;
            if (cj7Var2 != null) {
                int min5 = Math.min(min3, cj7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, su2Var5.f());
            int max4 = Math.max(min4, su2Var5.f());
            int min7 = Math.min(min6, su2Var4.f());
            int max5 = Math.max(max4, su2Var4.f());
            int min8 = Math.min(min7, su2Var3.f());
            int max6 = Math.max(max5, su2Var3.f());
            int min9 = Math.min(min8, su2Var2.f());
            int max7 = Math.max(max6, su2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new sc(Math.max(i5, min9), aybVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new vub(M02, 16.0f, null);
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
        int M4 = bm.M(64.0f) / 2;
        if (ii6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        bu3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - bm.M(171.0f);
        int i2 = 0;
        sc scVar = this.h;
        if (scVar != null) {
            i = bm.M(8.0f) + scVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        vub vubVar = this.f;
        vubVar.p = measuredWidth4 - i;
        if (ii6.a0) {
            M = (getMeasuredWidth() - vubVar.j()) - bm.M(71.0f);
        } else {
            M = bm.M(71.0f);
        }
        vubVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (vubVar.j() + M + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        ayb aybVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (ii6.a0) {
                measuredWidth3 = bm.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - bm.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - bm.M(11.0f), dt8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), eyb.u0(eyb.X5, aybVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (ii6.a0) {
                measuredWidth2 = bm.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - bm.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - bm.M(11.0f), dt8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            sc8 sc8Var = this.y;
            float O = bm.O(3.0f);
            int i3 = eyb.X5;
            sc8Var.f(O, eyb.u0(i3, aybVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), dt8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), eyb.u0(i3, aybVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - bm.M(116.0f);
            float j2 = vubVar.j();
            if (scVar == null) {
                M2 = 0;
            } else {
                M2 = bm.M(12.0f) + scVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - bm.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = bm.P;
            if (ii6.a0) {
                x = bm.M(15.0f);
            } else {
                x = e37.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - bm.M(22.0f)) / 2.0f;
            if (ii6.a0) {
                measuredWidth = bm.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - bm.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            vub vubVar2 = this.r;
            vubVar2.p = min;
            if (ii6.a0) {
                x2 = bm.M(24.0f);
            } else {
                x2 = e37.x(24.0f, getMeasuredWidth(), min2);
            }
            vubVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (aybVar != null) {
                paint = aybVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = eyb.h0;
            }
            Paint paint2 = paint;
            if (ii6.a0) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (ii6.a0) {
                i2 = bm.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        sc8 sc8Var;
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
        bj7 bj7Var = null;
        this.r = new vub(ry3.m(trim, eyb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        sc8 sc8Var2 = this.x;
        if (sc8Var2 != null) {
            sc8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = sc8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            sc8Var = new sc8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = sc8Var;
        } else {
            if (tlc.n(user) >= 0) {
                sc8 c = sc8.c(i4, tlc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                sc8Var = c;
            } else {
                sc8Var = null;
            }
            this.x = sc8Var;
        }
        if (sc8Var != null) {
            sc8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        ayb aybVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (aybVar != null) {
                o = aybVar.a();
            } else {
                o = eyb.I.o();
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
            paint.setColor(eyb.p1(0.1f, i));
            sc8 sc8Var3 = new sc8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            sc8Var3.a = bm.M(11.0f);
            sc8Var3.d();
            this.y = sc8Var3;
            sc8Var3.e(this);
            return;
        }
        int f = tlc.f(user);
        if (f < 7) {
            int i7 = eyb.l8[f];
            this.s = i7;
            u0 = eyb.u0(i7, aybVar);
        } else {
            cj7 cj7Var = mj7.s1(glc.t0).H3;
            if (cj7Var != null) {
                bj7Var = cj7Var.d(f);
            }
            if (bj7Var != null) {
                this.s = -1;
                u0 = bj7Var.f();
            } else {
                int i8 = eyb.l8[0];
                this.s = i8;
                u0 = eyb.u0(i8, aybVar);
            }
        }
        this.r.m(u0);
        paint.setColor(eyb.p1(0.1f, u0));
        sc8 a = sc8.a(i4, f);
        a.a = bm.M(11.0f);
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
            i = eyb.g6;
        } else {
            i = eyb.k6;
        }
        ayb aybVar = this.d;
        int u0 = eyb.u0(i, aybVar);
        if (!this.E || this.F != u0) {
            this.E = true;
            this.F = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = eyb.A6;
        } else {
            i2 = eyb.k6;
        }
        this.f.m(eyb.u0(i2, aybVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = eyb.u0(i3, aybVar);
            this.r.m(u02);
            paint.setColor(eyb.p1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
