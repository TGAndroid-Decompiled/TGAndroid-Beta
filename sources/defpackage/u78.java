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
public final class u78 extends View implements xsb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final atb d;
    public final Drawable e;
    public final upb f;
    public final gc h;
    public final Paint n;
    public upb r;
    public int s;
    public boolean w;
    public l88 x;
    public l88 y;

    public u78(int i, long j, atb atbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        fg7 s1 = fg7.s1(i);
        fr frVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !ae2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = atbVar;
        Drawable e = m00.e(context, 2131231797);
        this.e = e;
        cub.x(this, e, etb.q6, atbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752519;
            } else {
                i2 = 2131752524;
            }
        } else {
            i2 = 2131752503;
        }
        String M02 = ue6.M0(i2, null);
        if (z && !z2 && fg7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            wf7 wf7Var = s1.F3;
            int i4 = Integer.MAX_VALUE;
            if (wf7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, wf7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            gt2 gt2Var = frVar.e2;
            gt2 gt2Var2 = frVar.p2;
            gt2 gt2Var3 = frVar.o2;
            gt2 gt2Var4 = frVar.g2;
            gt2 gt2Var5 = frVar.f2;
            int min3 = Math.min(i4, gt2Var.f());
            int min4 = Math.min(i3, frVar.e2.f());
            wf7 wf7Var2 = s1.G3;
            if (wf7Var2 != null) {
                int min5 = Math.min(min3, wf7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, gt2Var5.f());
            int max4 = Math.max(min4, gt2Var5.f());
            int min7 = Math.min(min6, gt2Var4.f());
            int max5 = Math.max(max4, gt2Var4.f());
            int min8 = Math.min(min7, gt2Var3.f());
            int max6 = Math.max(max5, gt2Var3.f());
            int min9 = Math.min(min8, gt2Var2.f());
            int max7 = Math.max(max6, gt2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new gc(Math.max(i5, min9), atbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new upb(M02, 16.0f, null);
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
        int M4 = gl.M(64.0f) / 2;
        if (ue6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        is3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - gl.M(171.0f);
        int i2 = 0;
        gc gcVar = this.h;
        if (gcVar != null) {
            i = gl.M(8.0f) + gcVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        upb upbVar = this.f;
        upbVar.p = measuredWidth4 - i;
        if (ue6.a0) {
            M = (getMeasuredWidth() - upbVar.j()) - gl.M(71.0f);
        } else {
            M = gl.M(71.0f);
        }
        upbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (gcVar != null) {
            int j = (int) (upbVar.j() + M + gl.M(6.0f));
            gcVar.setBounds(j, 0, j, getHeight());
            gcVar.draw(canvas);
        }
        atb atbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (ue6.a0) {
                measuredWidth3 = gl.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - gl.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - gl.M(11.0f), zo8.D(11.0f, getMeasuredHeight(), 2), measuredWidth3, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(gl.O(3.0f), etb.v0(etb.d6, atbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (ue6.a0) {
                measuredWidth2 = gl.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - gl.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - gl.M(11.0f), zo8.D(11.0f, getMeasuredHeight(), 2), measuredWidth2, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            l88 l88Var = this.y;
            float O = gl.O(3.0f);
            int i3 = etb.d6;
            l88Var.f(O, etb.v0(i3, atbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - gl.M(18.0f);
            this.x.setBounds(M5 - gl.M(11.0f), zo8.D(11.0f, getMeasuredHeight(), 2), M5, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(gl.O(3.0f), etb.v0(i3, atbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - gl.M(116.0f);
            float j2 = upbVar.j();
            if (gcVar == null) {
                M2 = 0;
            } else {
                M2 = gl.M(12.0f) + gcVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - gl.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = gl.P;
            if (ue6.a0) {
                y = gl.M(15.0f);
            } else {
                y = rw6.y(33.0f, getMeasuredWidth(), min2);
            }
            float f = y;
            float measuredHeight = (getMeasuredHeight() - gl.M(22.0f)) / 2.0f;
            if (ue6.a0) {
                measuredWidth = gl.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - gl.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (gl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.n);
            upb upbVar2 = this.r;
            upbVar2.p = min;
            if (ue6.a0) {
                y2 = gl.M(24.0f);
            } else {
                y2 = rw6.y(24.0f, getMeasuredWidth(), min2);
            }
            upbVar2.e(canvas, y2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (atbVar != null) {
                paint = atbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = etb.j0;
            }
            Paint paint2 = paint;
            if (ue6.a0) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (ue6.a0) {
                i2 = gl.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        l88 l88Var;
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
        vf7 vf7Var = null;
        this.r = new upb(yw3.m(trim, etb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
        l88 l88Var2 = this.x;
        if (l88Var2 != null) {
            l88Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = l88.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            l88Var = new l88(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = l88Var;
        } else {
            if (rgc.n(user) >= 0) {
                l88 c = l88.c(i4, rgc.n(user));
                c.a = gl.M(11.0f);
                c.d();
                l88Var = c;
            } else {
                l88Var = null;
            }
            this.x = l88Var;
        }
        if (l88Var != null) {
            l88Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        atb atbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (atbVar != null) {
                o = atbVar.b();
            } else {
                o = etb.I.o();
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
            paint.setColor(etb.p1(0.1f, i));
            l88 l88Var3 = new l88(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            l88Var3.a = gl.M(11.0f);
            l88Var3.d();
            this.y = l88Var3;
            l88Var3.e(this);
            return;
        }
        int f = rgc.f(user);
        if (f < 7) {
            int i7 = etb.r8[f];
            this.s = i7;
            v0 = etb.v0(i7, atbVar);
        } else {
            wf7 wf7Var = fg7.s1(dgc.t0).F3;
            if (wf7Var != null) {
                vf7Var = wf7Var.d(f);
            }
            if (vf7Var != null) {
                this.s = -1;
                v0 = vf7Var.f();
            } else {
                int i8 = etb.r8[0];
                this.s = i8;
                v0 = etb.v0(i8, atbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(etb.p1(0.1f, v0));
        l88 a = l88.a(i4, f);
        a.a = gl.M(11.0f);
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
            i = etb.m6;
        } else {
            i = etb.q6;
        }
        atb atbVar = this.d;
        int v0 = etb.v0(i, atbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = etb.G6;
        } else {
            i2 = etb.q6;
        }
        this.f.m(etb.v0(i2, atbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int v02 = etb.v0(i3, atbVar);
            this.r.m(v02);
            paint.setColor(etb.p1(0.1f, v02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
