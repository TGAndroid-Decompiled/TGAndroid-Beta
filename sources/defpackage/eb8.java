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
public final class eb8 extends View implements fwb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final iwb d;
    public final Drawable e;
    public final dtb f;
    public final sc h;
    public final Paint n;
    public dtb r;
    public int s;
    public boolean w;
    public vb8 x;
    public vb8 y;

    public eb8(int i, long j, iwb iwbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        xi7 s1 = xi7.s1(i);
        fs fsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !we2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = iwbVar;
        Drawable e = k10.e(context, 2131231798);
        this.e = e;
        lxb.x(this, e, nwb.q6, iwbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752520;
            } else {
                i2 = 2131752525;
            }
        } else {
            i2 = 2131752504;
        }
        String M02 = kh6.M0(i2, null);
        if (z && !z2 && xi7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            oi7 oi7Var = s1.H3;
            int i4 = Integer.MAX_VALUE;
            if (oi7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, oi7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            hu2 hu2Var = fsVar.g2;
            hu2 hu2Var2 = fsVar.r2;
            hu2 hu2Var3 = fsVar.q2;
            hu2 hu2Var4 = fsVar.i2;
            hu2 hu2Var5 = fsVar.h2;
            int min3 = Math.min(i4, hu2Var.f());
            int min4 = Math.min(i3, fsVar.g2.f());
            oi7 oi7Var2 = s1.I3;
            if (oi7Var2 != null) {
                int min5 = Math.min(min3, oi7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, hu2Var5.f());
            int max4 = Math.max(min4, hu2Var5.f());
            int min7 = Math.min(min6, hu2Var4.f());
            int max5 = Math.max(max4, hu2Var4.f());
            int min8 = Math.min(min7, hu2Var3.f());
            int max6 = Math.max(max5, hu2Var3.f());
            int min9 = Math.min(min8, hu2Var2.f());
            int max7 = Math.max(max6, hu2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new sc(Math.max(i5, min9), iwbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new dtb(M02, 16.0f, null);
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
        if (kh6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        mt3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - bm.M(171.0f);
        int i2 = 0;
        sc scVar = this.h;
        if (scVar != null) {
            i = bm.M(8.0f) + scVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        dtb dtbVar = this.f;
        dtbVar.p = measuredWidth4 - i;
        if (kh6.a0) {
            M = (getMeasuredWidth() - dtbVar.j()) - bm.M(71.0f);
        } else {
            M = bm.M(71.0f);
        }
        dtbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (dtbVar.j() + M + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        iwb iwbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (kh6.a0) {
                measuredWidth3 = bm.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - bm.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - bm.M(11.0f), js8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), nwb.w0(nwb.d6, iwbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (kh6.a0) {
                measuredWidth2 = bm.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - bm.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - bm.M(11.0f), js8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            vb8 vb8Var = this.y;
            float O = bm.O(3.0f);
            int i3 = nwb.d6;
            vb8Var.f(O, nwb.w0(i3, iwbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), js8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), nwb.w0(i3, iwbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - bm.M(116.0f);
            float j2 = dtbVar.j();
            if (scVar == null) {
                M2 = 0;
            } else {
                M2 = bm.M(12.0f) + scVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - bm.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = bm.P;
            if (kh6.a0) {
                x = bm.M(15.0f);
            } else {
                x = j07.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - bm.M(22.0f)) / 2.0f;
            if (kh6.a0) {
                measuredWidth = bm.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - bm.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            dtb dtbVar2 = this.r;
            dtbVar2.p = min;
            if (kh6.a0) {
                x2 = bm.M(24.0f);
            } else {
                x2 = j07.x(24.0f, getMeasuredWidth(), min2);
            }
            dtbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (kh6.a0) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (kh6.a0) {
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
        vb8 vb8Var;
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
        ni7 ni7Var = null;
        this.r = new dtb(dy3.m(trim, nwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        vb8 vb8Var2 = this.x;
        if (vb8Var2 != null) {
            vb8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = vb8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            vb8Var = new vb8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = vb8Var;
        } else {
            if (bkc.n(user) >= 0) {
                vb8 c = vb8.c(i4, bkc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                vb8Var = c;
            } else {
                vb8Var = null;
            }
            this.x = vb8Var;
        }
        if (vb8Var != null) {
            vb8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        iwb iwbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (iwbVar != null) {
                o = iwbVar.b();
            } else {
                o = nwb.I.o();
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
            paint.setColor(nwb.r1(0.1f, i));
            vb8 vb8Var3 = new vb8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            vb8Var3.a = bm.M(11.0f);
            vb8Var3.d();
            this.y = vb8Var3;
            vb8Var3.e(this);
            return;
        }
        int f = bkc.f(user);
        if (f < 7) {
            int i7 = nwb.r8[f];
            this.s = i7;
            w0 = nwb.w0(i7, iwbVar);
        } else {
            oi7 oi7Var = xi7.s1(njc.t0).H3;
            if (oi7Var != null) {
                ni7Var = oi7Var.d(f);
            }
            if (ni7Var != null) {
                this.s = -1;
                w0 = ni7Var.f();
            } else {
                int i8 = nwb.r8[0];
                this.s = i8;
                w0 = nwb.w0(i8, iwbVar);
            }
        }
        this.r.m(w0);
        paint.setColor(nwb.r1(0.1f, w0));
        vb8 a = vb8.a(i4, f);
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
            i = nwb.m6;
        } else {
            i = nwb.q6;
        }
        iwb iwbVar = this.d;
        int w0 = nwb.w0(i, iwbVar);
        if (!this.E || this.F != w0) {
            this.E = true;
            this.F = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = nwb.G6;
        } else {
            i2 = nwb.q6;
        }
        this.f.m(nwb.w0(i2, iwbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int w02 = nwb.w0(i3, iwbVar);
            this.r.m(w02);
            paint.setColor(nwb.r1(0.1f, w02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
