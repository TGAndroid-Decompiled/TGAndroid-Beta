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
public final class j58 extends View implements hqb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final kqb d;
    public final Drawable e;
    public final enb f;
    public final gc h;
    public final Paint n;
    public enb r;
    public int s;
    public boolean w;
    public a68 x;
    public a68 y;

    public j58(int i, long j, kqb kqbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        ce7 s1 = ce7.s1(i);
        gr grVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !fd2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = kqbVar;
        Drawable e = b00.e(context, 2131231797);
        this.e = e;
        nrb.x(this, e, pqb.q6, kqbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752519;
            } else {
                i2 = 2131752524;
            }
        } else {
            i2 = 2131752503;
        }
        String M02 = sc6.M0(i2, null);
        if (z && !z2 && ce7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            td7 td7Var = s1.F3;
            int i4 = Integer.MAX_VALUE;
            if (td7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, td7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            ms2 ms2Var = grVar.d2;
            ms2 ms2Var2 = grVar.o2;
            ms2 ms2Var3 = grVar.n2;
            ms2 ms2Var4 = grVar.f2;
            ms2 ms2Var5 = grVar.e2;
            int min3 = Math.min(i4, ms2Var.f());
            int min4 = Math.min(i3, grVar.d2.f());
            td7 td7Var2 = s1.G3;
            if (td7Var2 != null) {
                int min5 = Math.min(min3, td7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, ms2Var5.f());
            int max4 = Math.max(min4, ms2Var5.f());
            int min7 = Math.min(min6, ms2Var4.f());
            int max5 = Math.max(max4, ms2Var4.f());
            int min8 = Math.min(min7, ms2Var3.f());
            int max6 = Math.max(max5, ms2Var3.f());
            int min9 = Math.min(min8, ms2Var2.f());
            int max7 = Math.max(max6, ms2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new gc(Math.max(i5, min9), kqbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new enb(M02, 16.0f, null);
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
        int M4 = gl.M(64.0f) / 2;
        if (sc6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        lr3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - gl.M(171.0f);
        int i2 = 0;
        gc gcVar = this.h;
        if (gcVar != null) {
            i = gl.M(8.0f) + gcVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        enb enbVar = this.f;
        enbVar.p = measuredWidth4 - i;
        if (sc6.a0) {
            M = (getMeasuredWidth() - enbVar.j()) - gl.M(71.0f);
        } else {
            M = gl.M(71.0f);
        }
        enbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (gcVar != null) {
            int j = (int) (enbVar.j() + M + gl.M(6.0f));
            gcVar.setBounds(j, 0, j, getHeight());
            gcVar.draw(canvas);
        }
        kqb kqbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (sc6.a0) {
                measuredWidth3 = gl.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - gl.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - gl.M(11.0f), km8.D(11.0f, getMeasuredHeight(), 2), measuredWidth3, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(gl.O(3.0f), pqb.v0(pqb.d6, kqbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (sc6.a0) {
                measuredWidth2 = gl.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - gl.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - gl.M(11.0f), km8.D(11.0f, getMeasuredHeight(), 2), measuredWidth2, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            a68 a68Var = this.y;
            float O = gl.O(3.0f);
            int i3 = pqb.d6;
            a68Var.f(O, pqb.v0(i3, kqbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - gl.M(18.0f);
            this.x.setBounds(M5 - gl.M(11.0f), km8.D(11.0f, getMeasuredHeight(), 2), M5, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(gl.O(3.0f), pqb.v0(i3, kqbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - gl.M(116.0f);
            float j2 = enbVar.j();
            if (gcVar == null) {
                M2 = 0;
            } else {
                M2 = gl.M(12.0f) + gcVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - gl.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = gl.P;
            if (sc6.a0) {
                x = gl.M(15.0f);
            } else {
                x = uv6.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - gl.M(22.0f)) / 2.0f;
            if (sc6.a0) {
                measuredWidth = gl.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - gl.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (gl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.n);
            enb enbVar2 = this.r;
            enbVar2.p = min;
            if (sc6.a0) {
                x2 = gl.M(24.0f);
            } else {
                x2 = uv6.x(24.0f, getMeasuredWidth(), min2);
            }
            enbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (kqbVar != null) {
                paint = kqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = pqb.j0;
            }
            Paint paint2 = paint;
            if (sc6.a0) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (sc6.a0) {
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
        a68 a68Var;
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
        sd7 sd7Var = null;
        this.r = new enb(yv3.m(trim, pqb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
        a68 a68Var2 = this.x;
        if (a68Var2 != null) {
            a68Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = a68.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            a68Var = new a68(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = a68Var;
        } else {
            if (cec.n(user) >= 0) {
                a68 c = a68.c(i4, cec.n(user));
                c.a = gl.M(11.0f);
                c.d();
                a68Var = c;
            } else {
                a68Var = null;
            }
            this.x = a68Var;
        }
        if (a68Var != null) {
            a68Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        kqb kqbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (kqbVar != null) {
                o = kqbVar.a();
            } else {
                o = pqb.I.o();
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
            paint.setColor(pqb.p1(0.1f, i));
            a68 a68Var3 = new a68(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            a68Var3.a = gl.M(11.0f);
            a68Var3.d();
            this.y = a68Var3;
            a68Var3.e(this);
            return;
        }
        int f = cec.f(user);
        if (f < 7) {
            int i7 = pqb.r8[f];
            this.s = i7;
            v0 = pqb.v0(i7, kqbVar);
        } else {
            td7 td7Var = ce7.s1(pdc.t0).F3;
            if (td7Var != null) {
                sd7Var = td7Var.d(f);
            }
            if (sd7Var != null) {
                this.s = -1;
                v0 = sd7Var.f();
            } else {
                int i8 = pqb.r8[0];
                this.s = i8;
                v0 = pqb.v0(i8, kqbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(pqb.p1(0.1f, v0));
        a68 a = a68.a(i4, f);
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
            i = pqb.m6;
        } else {
            i = pqb.q6;
        }
        kqb kqbVar = this.d;
        int v0 = pqb.v0(i, kqbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = pqb.G6;
        } else {
            i2 = pqb.q6;
        }
        this.f.m(pqb.v0(i2, kqbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int v02 = pqb.v0(i3, kqbVar);
            this.r.m(v02);
            paint.setColor(pqb.p1(0.1f, v02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
