package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
public final class tdb extends FrameLayout implements qrb {
    public boolean E;
    private Path F;
    public Paint G;
    public final trb a;
    public final rb0 b;
    public final de0 c;
    public final xpa d;
    public final xpa e;
    public final yg2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public tdb(Context context, trb trbVar) {
        super(context);
        int i;
        rb0 rb0Var = new rb0((trb) null);
        this.b = rb0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = trbVar;
        rb0Var.r = hl.M(40.0f);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(20.0f));
        addView(de0Var);
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        int i2 = xrb.j5;
        vsb.W(xpaVar, i2, trbVar);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xpaVar.setGravity(i);
        lq7.i(xpaVar);
        addView(xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.e = xpaVar2;
        xpaVar2.setTextSize(14);
        vsb.W(xpaVar2, i2, trbVar);
        xpaVar2.setGravity(xd6.a0 ? 5 : 3);
        lq7.i(xpaVar2);
        addView(xpaVar2);
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.f = yg2Var;
        int i3 = xrb.B5;
        int i4 = xrb.j7;
        yg2Var.b(i3, i4, xrb.C5);
        yg2Var.setDrawUnchecked(true);
        yg2Var.setDrawBackgroundAsArc(10);
        addView(yg2Var);
        yg2Var.a(false, false);
        yg2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(hl.M(20.0f));
        vsb.O(radioButton, i4, xrb.E5, trbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        xpa xpaVar = this.e;
        xpa xpaVar2 = this.d;
        if (charSequence == null) {
            xpaVar2.setTranslationY(0.0f);
            xpaVar.setVisibility(8);
            return;
        }
        xpaVar2.setTranslationY(hl.M(-9.0f));
        xpaVar.setTranslationY(hl.M(12.0f));
        xpaVar.l(charSequence, false);
        xpaVar.setVisibility(0);
    }

    public final void a(int i, TLRPC.Chat chat) {
        long j;
        float f;
        String lowerCase;
        int i2;
        int i3;
        float f2;
        int i4;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        this.y = j;
        rb0 rb0Var = this.b;
        rb0Var.p(chat);
        if (gd2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = hl.M(f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(chat, rb0Var);
        String str = chat.title;
        xpa xpaVar = this.d;
        xpaVar.l(b00.f(xpaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = gd2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = xd6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751347;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = xd6.M0(i4, null);
            }
        } else if (gd2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = xd6.H(',', "Subscribers", i - 1);
            } else if (!gd2.t0(chat)) {
                lowerCase = xd6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = xd6.M0(2131752280, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = xd6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = xd6.M0(2131748388, null);
        } else if (!gd2.t0(chat)) {
            lowerCase = xd6.M0(2131748387, null).toLowerCase();
        } else {
            lowerCase = xd6.M0(2131748384, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = xrb.n5;
        } else {
            i2 = xrb.r5;
        }
        vsb.W(this.e, i2, this.a);
        if (this.s) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.f.setVisibility(i3);
        this.h.setVisibility(8);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        b(false, f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        yg2 yg2Var = this.f;
        if (z) {
            if (Math.abs(yg2Var.getAlpha() - f) > 0.1d) {
                yg2Var.animate().cancel();
                yg2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        yg2Var.animate().cancel();
        yg2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        yg2 yg2Var = this.f;
        if (yg2Var.getVisibility() == 0) {
            yg2Var.a(z, z2);
        }
        RadioButton radioButton = this.h;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, z2);
        }
    }

    public final void d(boolean z, boolean z2) {
        boolean z3;
        this.r = z;
        if (z2 != this.s) {
            this.s = z2;
            f();
        }
        if (!this.s) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
        }
        if (!this.E && (this.s || !this.r)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
    }

    public final void e(int i, int i2, TLRPC.User user) {
        trb trbVar = this.a;
        xpa xpaVar = this.d;
        xpa xpaVar2 = this.e;
        rb0 rb0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            xpaVar.l(xd6.M0(2131744174, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, xd6.a0(null, null, 2131744170, jfc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744175, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(7);
            rb0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            xpaVar.l(xd6.M0(2131744176, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, xd6.a0(null, null, 2131744170, jfc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744175, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(4);
            rb0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            xpaVar.l(xd6.M0(2131744178, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, jfc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744177, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(15);
            rb0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            xpaVar.l(xd6.M0(2131744166, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, jfc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744165, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(6);
            rb0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        de0 de0Var = this.c;
        de0Var.setImageDrawable(rb0Var);
        de0Var.setRoundRadius(hl.M(20.0f));
    }

    public final void f() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        int i6;
        int i7;
        int i8 = 3;
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        int i9 = i | 16;
        boolean z = this.s;
        if (z) {
            f = 53.0f;
        } else {
            f = 16.0f;
        }
        if (z) {
            f2 = 53.0f;
        } else {
            f2 = 16.0f;
        }
        this.c.setLayoutParams(rwe.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = xd6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i10 = i2 | 16;
        int i11 = 68;
        float f6 = 20.0f;
        if (z2) {
            f3 = 20.0f;
        } else {
            if (this.s) {
                i3 = 105;
            } else {
                i3 = 68;
            }
            f3 = i3;
        }
        if (z2) {
            if (this.s) {
                i7 = 105;
            } else {
                i7 = 68;
            }
            f4 = i7;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(rwe.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = xd6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i12 = i4 | 16;
        if (z3) {
            f5 = 20.0f;
        } else {
            if (this.s) {
                i5 = 105;
            } else {
                i5 = 68;
            }
            f5 = i5;
        }
        if (z3) {
            if (this.s) {
                i11 = 105;
            }
            f6 = i11;
        }
        this.e.setLayoutParams(rwe.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (xd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(rwe.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (xd6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(rwe.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        gn2 gn2Var = new gn2(2, drawable);
        drawable.setBounds(0, hl.M(1.0f), hl.M(11.0f), hl.M(12.0f));
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.E) {
            int v0 = xrb.v0(xrb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (xd6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - hl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(hl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.F;
        if (path != null && (paint = this.G) != null && !this.s && this.r && this.w) {
            canvas2.drawPath(path, paint);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tdb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int measuredWidth;
        float f2;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.r && !this.s) {
            f = 62.0f;
        } else {
            f = 56.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (xd6.a0) {
                measuredWidth = hl.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - hl.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (xd6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - hl.M(6.0f));
            this.F.lineTo((f2 * hl.M(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + hl.M(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(hl.O(1.86f));
            this.G.setColor(xrb.p1(0.3f, xrb.v0(xrb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        xpa xpaVar = this.d;
        if (z) {
            xpaVar.setTypeface(hl.o());
            xpaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            xpaVar.setTypeface(hl.o());
            xpaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            xpaVar.setTypeface(null);
            int i2 = -hl.M(52.0f);
            if (xd6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            xpaVar.setTranslationX(i2 * i);
            xpaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        boolean z2;
        this.E = z;
        if (!z && (this.s || !this.r)) {
            z2 = true;
        } else {
            z2 = false;
        }
        setWillNotDraw(z2);
    }

    public void setRedCheckbox(boolean z) {
        int i;
        if (z) {
            i = xrb.nk;
        } else {
            i = xrb.B5;
        }
        this.f.b(i, xrb.j7, xrb.C5);
    }

    public void setUser(TLRPC.User user) {
        long j;
        int i;
        if (user == null) {
            j = 0;
        } else {
            j = user.id;
        }
        this.y = j;
        rb0 rb0Var = this.b;
        rb0Var.q(user);
        int M = hl.M(20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(user, rb0Var);
        String r = jfc.r(user);
        xpa xpaVar = this.d;
        int i2 = 0;
        xpaVar.l(b00.f(xpaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        trb trbVar = this.a;
        xpa xpaVar2 = this.e;
        if (z) {
            setSubtitle(xd6.M0(2131742993, null));
            vsb.W(xpaVar2, xrb.r5, trbVar);
        } else {
            setSubtitle(xd6.d0(wec.t0, user, zArr, null));
            if (zArr[0]) {
                i = xrb.n5;
            } else {
                i = xrb.r5;
            }
            vsb.W(xpaVar2, i, trbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        yg2 yg2Var = this.f;
        yg2Var.setVisibility(i2);
        yg2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(xrb.p1(0.3f, xrb.v0(xrb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
