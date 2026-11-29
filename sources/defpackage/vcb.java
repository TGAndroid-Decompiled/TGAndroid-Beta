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
public final class vcb extends FrameLayout implements tqb {
    public boolean E;
    private Path F;
    public Paint G;
    public final wqb a;
    public final rc0 b;
    public final df0 c;
    public final yoa d;
    public final yoa e;
    public final vh2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public vcb(Context context, wqb wqbVar) {
        super(context);
        int i;
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = wqbVar;
        rc0Var.r = hm.L(40.0f);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var);
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        int i2 = brb.j5;
        asb.W(yoaVar, i2, wqbVar);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yoaVar.setGravity(i);
        op7.i(yoaVar);
        addView(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.e = yoaVar2;
        yoaVar2.setTextSize(14);
        asb.W(yoaVar2, i2, wqbVar);
        yoaVar2.setGravity(nd6.a0 ? 5 : 3);
        op7.i(yoaVar2);
        addView(yoaVar2);
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.f = vh2Var;
        int i3 = brb.B5;
        int i4 = brb.j7;
        vh2Var.b(i3, i4, brb.C5);
        vh2Var.setDrawUnchecked(true);
        vh2Var.setDrawBackgroundAsArc(10);
        addView(vh2Var);
        vh2Var.a(false, false);
        vh2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(hm.L(20.0f));
        asb.O(radioButton, i4, brb.E5, wqbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        yoa yoaVar = this.e;
        yoa yoaVar2 = this.d;
        if (charSequence == null) {
            yoaVar2.setTranslationY(0.0f);
            yoaVar.setVisibility(8);
            return;
        }
        yoaVar2.setTranslationY(hm.L(-9.0f));
        yoaVar.setTranslationY(hm.L(12.0f));
        yoaVar.l(charSequence, false);
        yoaVar.setVisibility(0);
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
        rc0 rc0Var = this.b;
        rc0Var.p(chat);
        if (de2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int L = hm.L(f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(chat, rc0Var);
        String str = chat.title;
        yoa yoaVar = this.d;
        yoaVar.l(b10.f(yoaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = de2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = nd6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751323;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = nd6.M0(i4, null);
            }
        } else if (de2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = nd6.H(',', "Subscribers", i - 1);
            } else if (!de2.t0(chat)) {
                lowerCase = nd6.M0(2131752267, null).toLowerCase();
            } else {
                lowerCase = nd6.M0(2131752256, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = nd6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = nd6.M0(2131748364, null);
        } else if (!de2.t0(chat)) {
            lowerCase = nd6.M0(2131748363, null).toLowerCase();
        } else {
            lowerCase = nd6.M0(2131748360, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = brb.n5;
        } else {
            i2 = brb.r5;
        }
        asb.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(brb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        vh2 vh2Var = this.f;
        if (z) {
            if (Math.abs(vh2Var.getAlpha() - f) > 0.1d) {
                vh2Var.animate().cancel();
                vh2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        vh2Var.animate().cancel();
        vh2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.f;
        if (vh2Var.getVisibility() == 0) {
            vh2Var.a(z, z2);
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
        wqb wqbVar = this.a;
        yoa yoaVar = this.d;
        yoa yoaVar2 = this.e;
        rc0 rc0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            yoaVar.l(nd6.M0(2131744150, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nd6.a0(null, null, 2131744146, nec.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744151, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(7);
            rc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            yoaVar.l(nd6.M0(2131744152, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nd6.a0(null, null, 2131744146, nec.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744151, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(4);
            rc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            yoaVar.l(nd6.M0(2131744154, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nec.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744153, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(15);
            rc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            yoaVar.l(nd6.M0(2131744142, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nec.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744141, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(6);
            rc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        df0 df0Var = this.c;
        df0Var.setImageDrawable(rc0Var);
        df0Var.setRoundRadius(hm.L(20.0f));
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
        if (nd6.a0) {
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
        this.c.setLayoutParams(dve.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = nd6.a0;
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
        this.d.setLayoutParams(dve.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = nd6.a0;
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
        this.e.setLayoutParams(dve.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (nd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(dve.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (nd6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(dve.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230876);
        do2 do2Var = new do2(2, drawable);
        drawable.setBounds(0, hm.L(1.0f), hm.L(11.0f), hm.L(12.0f));
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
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
            int v0 = brb.v0(brb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (nd6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(hm.L(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vcb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (nd6.a0) {
                measuredWidth = hm.L(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - hm.L(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (nd6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - hm.L(6.0f));
            this.F.lineTo((f2 * hm.L(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + hm.L(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(hm.N(1.86f));
            this.G.setColor(brb.p1(0.3f, brb.v0(brb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        yoa yoaVar = this.d;
        if (z) {
            yoaVar.setTypeface(hm.o());
            yoaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            yoaVar.setTypeface(hm.o());
            yoaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            yoaVar.setTypeface(null);
            int i2 = -hm.L(52.0f);
            if (nd6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            yoaVar.setTranslationX(i2 * i);
            yoaVar.l((String) obj, false);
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
            i = brb.nk;
        } else {
            i = brb.B5;
        }
        this.f.b(i, brb.j7, brb.C5);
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
        rc0 rc0Var = this.b;
        rc0Var.q(user);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(user, rc0Var);
        String r = nec.r(user);
        yoa yoaVar = this.d;
        int i2 = 0;
        yoaVar.l(b10.f(yoaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        wqb wqbVar = this.a;
        yoa yoaVar2 = this.e;
        if (z) {
            setSubtitle(nd6.M0(2131742969, null));
            asb.W(yoaVar2, brb.r5, wqbVar);
        } else {
            setSubtitle(nd6.d0(aec.t0, user, zArr, null));
            if (zArr[0]) {
                i = brb.n5;
            } else {
                i = brb.r5;
            }
            asb.W(yoaVar2, i, wqbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        vh2 vh2Var = this.f;
        vh2Var.setVisibility(i2);
        vh2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(brb.p1(0.3f, brb.v0(brb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
