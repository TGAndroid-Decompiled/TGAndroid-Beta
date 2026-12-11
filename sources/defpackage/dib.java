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
public final class dib extends FrameLayout implements bwb {
    public boolean E;
    private Path F;
    public Paint G;
    public final ewb a;
    public final zc0 b;
    public final lf0 c;
    public final kua d;
    public final kua e;
    public final mi2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public dib(Context context, ewb ewbVar) {
        super(context);
        int i;
        zc0 zc0Var = new zc0((ewb) null);
        this.b = zc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = ewbVar;
        zc0Var.r = am.M(40.0f);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(20.0f));
        addView(lf0Var);
        kua kuaVar = new kua(context);
        this.d = kuaVar;
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(16);
        int i2 = jwb.j5;
        hxb.W(kuaVar, i2, ewbVar);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kuaVar.setGravity(i);
        ru7.i(kuaVar);
        addView(kuaVar);
        kua kuaVar2 = new kua(context);
        this.e = kuaVar2;
        kuaVar2.setTextSize(14);
        hxb.W(kuaVar2, i2, ewbVar);
        kuaVar2.setGravity(jh6.a0 ? 5 : 3);
        ru7.i(kuaVar2);
        addView(kuaVar2);
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.f = mi2Var;
        int i3 = jwb.B5;
        int i4 = jwb.j7;
        mi2Var.b(i3, i4, jwb.C5);
        mi2Var.setDrawUnchecked(true);
        mi2Var.setDrawBackgroundAsArc(10);
        addView(mi2Var);
        mi2Var.a(false, false);
        mi2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(am.M(20.0f));
        hxb.O(radioButton, i4, jwb.E5, ewbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        kua kuaVar = this.e;
        kua kuaVar2 = this.d;
        if (charSequence == null) {
            kuaVar2.setTranslationY(0.0f);
            kuaVar.setVisibility(8);
            return;
        }
        kuaVar2.setTranslationY(am.M(-9.0f));
        kuaVar.setTranslationY(am.M(12.0f));
        kuaVar.l(charSequence, false);
        kuaVar.setVisibility(0);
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
        zc0 zc0Var = this.b;
        zc0Var.p(chat);
        if (ve2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = am.M(f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(chat, zc0Var);
        String str = chat.title;
        kua kuaVar = this.d;
        kuaVar.l(j10.f(kuaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = ve2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = jh6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751349;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = jh6.M0(i4, null);
            }
        } else if (ve2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = jh6.H(',', "Subscribers", i - 1);
            } else if (!ve2.t0(chat)) {
                lowerCase = jh6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = jh6.M0(2131752282, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = jh6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = jh6.M0(2131748369, null);
        } else if (!ve2.t0(chat)) {
            lowerCase = jh6.M0(2131748368, null).toLowerCase();
        } else {
            lowerCase = jh6.M0(2131748365, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = jwb.n5;
        } else {
            i2 = jwb.r5;
        }
        hxb.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(jwb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        mi2 mi2Var = this.f;
        if (z) {
            if (Math.abs(mi2Var.getAlpha() - f) > 0.1d) {
                mi2Var.animate().cancel();
                mi2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        mi2Var.animate().cancel();
        mi2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        mi2 mi2Var = this.f;
        if (mi2Var.getVisibility() == 0) {
            mi2Var.a(z, z2);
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
        ewb ewbVar = this.a;
        kua kuaVar = this.d;
        kua kuaVar2 = this.e;
        zc0 zc0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            kuaVar.l(jh6.M0(2131744101, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(j10.f(kuaVar2, jh6.a0(null, null, 2131744097, rjc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(jh6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(jh6.M0(2131744102, null)));
            }
            hxb.W(kuaVar2, jwb.n5, ewbVar);
            zc0Var.f(7);
            zc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            kuaVar.l(jh6.M0(2131744103, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(j10.f(kuaVar2, jh6.a0(null, null, 2131744097, rjc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(jh6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(jh6.M0(2131744102, null)));
            }
            hxb.W(kuaVar2, jwb.n5, ewbVar);
            zc0Var.f(4);
            zc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            kuaVar.l(jh6.M0(2131744105, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(j10.f(kuaVar2, rjc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(jh6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(jh6.M0(2131744104, null)));
            }
            hxb.W(kuaVar2, jwb.n5, ewbVar);
            zc0Var.f(15);
            zc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            kuaVar.l(jh6.M0(2131744093, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(j10.f(kuaVar2, rjc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(jh6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(jh6.M0(2131744092, null)));
            }
            hxb.W(kuaVar2, jwb.n5, ewbVar);
            zc0Var.f(6);
            zc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        lf0 lf0Var = this.c;
        lf0Var.setImageDrawable(zc0Var);
        lf0Var.setRoundRadius(am.M(20.0f));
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
        if (jh6.a0) {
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
        this.c.setLayoutParams(b1f.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = jh6.a0;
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
        this.d.setLayoutParams(b1f.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = jh6.a0;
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
        this.e.setLayoutParams(b1f.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (jh6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(b1f.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (jh6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(b1f.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        wo2 wo2Var = new wo2(2, drawable);
        drawable.setBounds(0, am.M(1.0f), am.M(11.0f), am.M(12.0f));
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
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
            int w0 = jwb.w0(jwb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(w0);
            if (jh6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - am.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(am.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dib.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(am.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (jh6.a0) {
                measuredWidth = am.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - am.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (jh6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - am.M(6.0f));
            this.F.lineTo((f2 * am.M(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + am.M(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(am.O(1.86f));
            this.G.setColor(jwb.r1(0.3f, jwb.w0(jwb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        kua kuaVar = this.d;
        if (z) {
            kuaVar.setTypeface(am.o());
            kuaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            kuaVar.setTypeface(am.o());
            kuaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            kuaVar.setTypeface(null);
            int i2 = -am.M(52.0f);
            if (jh6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            kuaVar.setTranslationX(i2 * i);
            kuaVar.l((String) obj, false);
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
            i = jwb.lk;
        } else {
            i = jwb.B5;
        }
        this.f.b(i, jwb.j7, jwb.C5);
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
        zc0 zc0Var = this.b;
        zc0Var.q(user);
        int M = am.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(user, zc0Var);
        String r = rjc.r(user);
        kua kuaVar = this.d;
        int i2 = 0;
        kuaVar.l(j10.f(kuaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        ewb ewbVar = this.a;
        kua kuaVar2 = this.e;
        if (z) {
            setSubtitle(jh6.M0(2131742920, null));
            hxb.W(kuaVar2, jwb.r5, ewbVar);
        } else {
            setSubtitle(jh6.d0(djc.t0, user, zArr, null));
            if (zArr[0]) {
                i = jwb.n5;
            } else {
                i = jwb.r5;
            }
            hxb.W(kuaVar2, i, ewbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        mi2 mi2Var = this.f;
        mi2Var.setVisibility(i2);
        mi2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(jwb.r1(0.3f, jwb.w0(jwb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
