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
public final class sd8 extends View implements h0c {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final k0c d;
    public final Drawable e;
    public final dxb f;
    public final sc h;
    public final Paint n;
    public dxb r;
    public int s;
    public boolean w;
    public ie8 x;
    public ie8 y;

    public sd8(int i, long j, k0c k0cVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        pk7 u1 = pk7.u1(i);
        gs gsVar = u1.n4;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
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
        this.d = k0cVar;
        Drawable e = o40.e(context, 2131231802);
        this.e = e;
        r1c.x(this, e, p0c.k6, k0cVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752521;
            } else {
                i2 = 2131752526;
            }
        } else {
            i2 = 2131752505;
        }
        String M02 = wi6.M0(i2, null);
        if (z && !z2 && pk7.u1(i).a4.getInt("boostingappearance", 0) < 3) {
            gk7 gk7Var = u1.H3;
            int i4 = Integer.MAX_VALUE;
            if (gk7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, gk7Var.e(false));
                int max = Math.max(0, u1.H3.e(false));
                int min2 = Math.min(min, u1.H3.f());
                int max2 = Math.max(max, u1.H3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            qu2 qu2Var = gsVar.k2;
            qu2 qu2Var2 = gsVar.v2;
            qu2 qu2Var3 = gsVar.u2;
            qu2 qu2Var4 = gsVar.m2;
            qu2 qu2Var5 = gsVar.l2;
            int min3 = Math.min(i4, qu2Var.f());
            int min4 = Math.min(i3, gsVar.k2.f());
            gk7 gk7Var2 = u1.I3;
            if (gk7Var2 != null) {
                int min5 = Math.min(min3, gk7Var2.e(false));
                int max3 = Math.max(min4, u1.I3.e(false));
                min3 = Math.min(min5, u1.I3.f());
                min4 = Math.max(max3, u1.I3.f());
            }
            int min6 = Math.min(min3, qu2Var5.f());
            int max4 = Math.max(min4, qu2Var5.f());
            int min7 = Math.min(min6, qu2Var4.f());
            int max5 = Math.max(max4, qu2Var4.f());
            int min8 = Math.min(min7, qu2Var3.f());
            int max6 = Math.max(max5, qu2Var3.f());
            int min9 = Math.min(min8, qu2Var2.f());
            int max7 = Math.max(max6, qu2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new sc(Math.max(i5, min9), k0cVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new dxb(M02, 16.0f, null);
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
        if (wi6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        eu3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - bm.M(171.0f);
        int i2 = 0;
        sc scVar = this.h;
        if (scVar != null) {
            i = bm.M(8.0f) + scVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        dxb dxbVar = this.f;
        dxbVar.p = measuredWidth4 - i;
        if (wi6.a0) {
            M = (getMeasuredWidth() - dxbVar.j()) - bm.M(71.0f);
        } else {
            M = bm.M(71.0f);
        }
        dxbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (dxbVar.j() + M + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        k0c k0cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (wi6.a0) {
                measuredWidth3 = bm.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - bm.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - bm.M(11.0f), vu8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), p0c.u0(p0c.X5, k0cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (wi6.a0) {
                measuredWidth2 = bm.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - bm.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - bm.M(11.0f), vu8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            ie8 ie8Var = this.y;
            float O = bm.O(3.0f);
            int i3 = p0c.X5;
            ie8Var.f(O, p0c.u0(i3, k0cVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), vu8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), p0c.u0(i3, k0cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - bm.M(116.0f);
            float j2 = dxbVar.j();
            if (scVar == null) {
                M2 = 0;
            } else {
                M2 = bm.M(12.0f) + scVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - bm.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = bm.P;
            if (wi6.a0) {
                x = bm.M(15.0f);
            } else {
                x = j47.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - bm.M(22.0f)) / 2.0f;
            if (wi6.a0) {
                measuredWidth = bm.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - bm.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            dxb dxbVar2 = this.r;
            dxbVar2.p = min;
            if (wi6.a0) {
                x2 = bm.M(24.0f);
            } else {
                x2 = j47.x(24.0f, getMeasuredWidth(), min2);
            }
            dxbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (k0cVar != null) {
                paint = k0cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = p0c.h0;
            }
            Paint paint2 = paint;
            if (wi6.a0) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (wi6.a0) {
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
        ie8 ie8Var;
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
        fk7 fk7Var = null;
        this.r = new dxb(sy3.m(trim, p0c.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        ie8 ie8Var2 = this.x;
        if (ie8Var2 != null) {
            ie8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = ie8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            ie8Var = new ie8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = ie8Var;
        } else {
            if (moc.n(user) >= 0) {
                ie8 c = ie8.c(i4, moc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                ie8Var = c;
            } else {
                ie8Var = null;
            }
            this.x = ie8Var;
        }
        if (ie8Var != null) {
            ie8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        k0c k0cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (k0cVar != null) {
                o = k0cVar.a();
            } else {
                o = p0c.I.o();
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
            paint.setColor(p0c.p1(0.1f, i));
            ie8 ie8Var3 = new ie8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            ie8Var3.a = bm.M(11.0f);
            ie8Var3.d();
            this.y = ie8Var3;
            ie8Var3.e(this);
            return;
        }
        int f = moc.f(user);
        if (f < 7) {
            int i7 = p0c.l8[f];
            this.s = i7;
            u0 = p0c.u0(i7, k0cVar);
        } else {
            gk7 gk7Var = pk7.u1(znc.t0).H3;
            if (gk7Var != null) {
                fk7Var = gk7Var.d(f);
            }
            if (fk7Var != null) {
                this.s = -1;
                u0 = fk7Var.f();
            } else {
                int i8 = p0c.l8[0];
                this.s = i8;
                u0 = p0c.u0(i8, k0cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(p0c.p1(0.1f, u0));
        ie8 a = ie8.a(i4, f);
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
            i = p0c.g6;
        } else {
            i = p0c.k6;
        }
        k0c k0cVar = this.d;
        int u0 = p0c.u0(i, k0cVar);
        if (!this.E || this.F != u0) {
            this.E = true;
            this.F = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = p0c.A6;
        } else {
            i2 = p0c.k6;
        }
        this.f.m(p0c.u0(i2, k0cVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = p0c.u0(i3, k0cVar);
            this.r.m(u02);
            paint.setColor(p0c.p1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
