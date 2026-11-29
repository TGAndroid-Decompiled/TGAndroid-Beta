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
public final class s58 extends View implements tqb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final wqb d;
    public final Drawable e;
    public final qnb f;
    public final id h;
    public final Paint n;
    public qnb r;
    public int s;
    public boolean w;
    public j68 x;
    public j68 y;

    public s58(int i, long j, wqb wqbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        ye7 t1 = ye7.t1(i);
        gs gsVar = t1.m4;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !de2.V(N0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = wqbVar;
        Drawable e = b10.e(context, 2131231795);
        this.e = e;
        asb.x(this, e, brb.q6, wqbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752495;
            } else {
                i2 = 2131752500;
            }
        } else {
            i2 = 2131752479;
        }
        String M0 = nd6.M0(i2, null);
        if (z && !z2 && ye7.t1(i).Y3.getInt("boostingappearance", 0) < 3) {
            pe7 pe7Var = t1.F3;
            int i4 = Integer.MAX_VALUE;
            if (pe7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, pe7Var.e(false));
                int max = Math.max(0, t1.F3.e(false));
                int min2 = Math.min(min, t1.F3.f());
                int max2 = Math.max(max, t1.F3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            jt2 jt2Var = gsVar.d2;
            jt2 jt2Var2 = gsVar.o2;
            jt2 jt2Var3 = gsVar.n2;
            jt2 jt2Var4 = gsVar.f2;
            jt2 jt2Var5 = gsVar.e2;
            int min3 = Math.min(i4, jt2Var.f());
            int min4 = Math.min(i3, gsVar.d2.f());
            pe7 pe7Var2 = t1.G3;
            if (pe7Var2 != null) {
                int min5 = Math.min(min3, pe7Var2.e(false));
                int max3 = Math.max(min4, t1.G3.e(false));
                min3 = Math.min(min5, t1.G3.f());
                min4 = Math.max(max3, t1.G3.f());
            }
            int min6 = Math.min(min3, jt2Var5.f());
            int max4 = Math.max(min4, jt2Var5.f());
            int min7 = Math.min(min6, jt2Var4.f());
            int max5 = Math.max(max4, jt2Var4.f());
            int min8 = Math.min(min7, jt2Var3.f());
            int max6 = Math.max(max5, jt2Var3.f());
            int min9 = Math.min(min8, jt2Var2.f());
            int max7 = Math.max(max6, jt2Var2.f());
            int i5 = N0 != null ? N0.level : 0;
            if (i5 < max7) {
                this.h = new id(Math.max(i5, min9), wqbVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new qnb(M0, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float L;
        int L2;
        int x;
        int measuredWidth;
        int x2;
        int measuredWidth2;
        Paint paint;
        float L3;
        int measuredWidth3;
        int L4 = hm.L(64.0f) / 2;
        if (nd6.a0) {
            L4 = getMeasuredWidth() - L4;
        }
        Drawable drawable = this.e;
        is3.d(drawable, L4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - hm.L(171.0f);
        int i2 = 0;
        id idVar = this.h;
        if (idVar != null) {
            i = hm.L(8.0f) + idVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        qnb qnbVar = this.f;
        qnbVar.p = measuredWidth4 - i;
        if (nd6.a0) {
            L = (getMeasuredWidth() - qnbVar.j()) - hm.L(71.0f);
        } else {
            L = hm.L(71.0f);
        }
        qnbVar.e(canvas, L, getMeasuredHeight() / 2.0f);
        if (idVar != null) {
            int j = (int) (qnbVar.j() + L + hm.L(6.0f));
            idVar.setBounds(j, 0, j, getHeight());
            idVar.draw(canvas);
        }
        wqb wqbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (nd6.a0) {
                measuredWidth3 = hm.L(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - hm.L(24.0f);
            }
            this.y.setBounds(measuredWidth3 - hm.L(11.0f), um8.D(11.0f, getMeasuredHeight(), 2), measuredWidth3, (hm.L(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(hm.N(3.0f), brb.v0(brb.d6, wqbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (nd6.a0) {
                measuredWidth2 = hm.L(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - hm.L(24.0f);
            }
            this.y.setBounds(measuredWidth2 - hm.L(11.0f), um8.D(11.0f, getMeasuredHeight(), 2), measuredWidth2, (hm.L(11.0f) + getMeasuredHeight()) / 2);
            j68 j68Var = this.y;
            float N = hm.N(3.0f);
            int i3 = brb.d6;
            j68Var.f(N, brb.v0(i3, wqbVar));
            this.y.draw(canvas);
            int L5 = measuredWidth2 - hm.L(18.0f);
            this.x.setBounds(L5 - hm.L(11.0f), um8.D(11.0f, getMeasuredHeight(), 2), L5, (hm.L(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(hm.N(3.0f), brb.v0(i3, wqbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - hm.L(116.0f);
            float j2 = qnbVar.j();
            if (idVar == null) {
                L2 = 0;
            } else {
                L2 = hm.L(12.0f) + idVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + L2, getMeasuredWidth() - hm.L(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = hm.P;
            if (nd6.a0) {
                x = hm.L(15.0f);
            } else {
                x = ow6.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - hm.L(22.0f)) / 2.0f;
            if (nd6.a0) {
                measuredWidth = hm.L(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - hm.L(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (hm.L(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), this.n);
            qnb qnbVar2 = this.r;
            qnbVar2.p = min;
            if (nd6.a0) {
                x2 = hm.L(24.0f);
            } else {
                x2 = ow6.x(24.0f, getMeasuredWidth(), min2);
            }
            qnbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (wqbVar != null) {
                paint = wqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = brb.j0;
            }
            Paint paint2 = paint;
            if (nd6.a0) {
                L3 = 0.0f;
            } else {
                L3 = hm.L(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (nd6.a0) {
                i2 = hm.L(71.0f);
            }
            canvas.drawLine(L3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        j68 j68Var;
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
        oe7 oe7Var = null;
        this.r = new qnb(uw3.m(trim, brb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hm.o());
        j68 j68Var2 = this.x;
        if (j68Var2 != null) {
            j68Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = j68.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            j68Var = new j68(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = j68Var;
        } else {
            if (nec.n(user) >= 0) {
                j68 c = j68.c(i4, nec.n(user));
                c.a = hm.L(11.0f);
                c.d();
                j68Var = c;
            } else {
                j68Var = null;
            }
            this.x = j68Var;
        }
        if (j68Var != null) {
            j68Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        wqb wqbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (wqbVar != null) {
                o = wqbVar.a();
            } else {
                o = brb.I.o();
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
            paint.setColor(brb.p1(0.1f, i));
            j68 j68Var3 = new j68(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            j68Var3.a = hm.L(11.0f);
            j68Var3.d();
            this.y = j68Var3;
            j68Var3.e(this);
            return;
        }
        int f = nec.f(user);
        if (f < 7) {
            int i7 = brb.r8[f];
            this.s = i7;
            v0 = brb.v0(i7, wqbVar);
        } else {
            pe7 pe7Var = ye7.t1(aec.t0).F3;
            if (pe7Var != null) {
                oe7Var = pe7Var.d(f);
            }
            if (oe7Var != null) {
                this.s = -1;
                v0 = oe7Var.f();
            } else {
                int i8 = brb.r8[0];
                this.s = i8;
                v0 = brb.v0(i8, wqbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(brb.p1(0.1f, v0));
        j68 a = j68.a(i4, f);
        a.a = hm.L(11.0f);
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
            i = brb.m6;
        } else {
            i = brb.q6;
        }
        wqb wqbVar = this.d;
        int v0 = brb.v0(i, wqbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = brb.G6;
        } else {
            i2 = brb.q6;
        }
        this.f.m(brb.v0(i2, wqbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int v02 = brb.v0(i3, wqbVar);
            this.r.m(v02);
            paint.setColor(brb.p1(0.1f, v02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
