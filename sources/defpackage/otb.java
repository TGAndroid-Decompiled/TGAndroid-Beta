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
public final class otb extends FrameLayout implements hrd {
    public boolean H;
    private Path I;
    public Paint J;
    public final krd a;
    public final je0 b;
    public final vg0 c;
    public final i5b d;
    public final i5b e;
    public final wk2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public otb(Context context, krd krdVar) {
        super(context);
        int i;
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = krdVar;
        je0Var.r = an.M(40.0f);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var);
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        int i2 = ord.d5;
        qsd.W(i5bVar, i2, krdVar);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        i5bVar.setGravity(i);
        e38.i(i5bVar);
        addView(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.e = i5bVar2;
        i5bVar2.setTextSize(14);
        qsd.W(i5bVar2, i2, krdVar);
        i5bVar2.setGravity(qo6.a0 ? 5 : 3);
        e38.i(i5bVar2);
        addView(i5bVar2);
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.f = wk2Var;
        int i3 = ord.v5;
        int i4 = ord.d7;
        wk2Var.b(i3, i4, ord.w5);
        wk2Var.setDrawUnchecked(true);
        wk2Var.setDrawBackgroundAsArc(10);
        addView(wk2Var);
        wk2Var.a(false, false);
        wk2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(an.M(20.0f));
        qsd.O(radioButton, i4, ord.y5, krdVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        i5b i5bVar = this.e;
        i5b i5bVar2 = this.d;
        if (charSequence == null) {
            i5bVar2.setTranslationY(0.0f);
            i5bVar.setVisibility(8);
            return;
        }
        i5bVar2.setTranslationY(an.M(-9.0f));
        i5bVar.setTranslationY(an.M(12.0f));
        i5bVar.l(charSequence, false);
        i5bVar.setVisibility(0);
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
        je0 je0Var = this.b;
        je0Var.p(chat);
        if (yg2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = an.M(f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(chat, je0Var);
        String str = chat.title;
        i5b i5bVar = this.d;
        i5bVar.l(w50.f(i5bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = yg2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = qo6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751313;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = qo6.M0(i4, null);
            }
        } else if (yg2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = qo6.H(',', "Subscribers", i - 1);
            } else if (!yg2.t0(chat)) {
                lowerCase = qo6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = qo6.M0(2131752247, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = qo6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = qo6.M0(2131748281, null);
        } else if (!yg2.t0(chat)) {
            lowerCase = qo6.M0(2131748280, null).toLowerCase();
        } else {
            lowerCase = qo6.M0(2131748277, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = ord.h5;
        } else {
            i2 = ord.l5;
        }
        qsd.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(ord.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        wk2 wk2Var = this.f;
        if (z) {
            if (Math.abs(wk2Var.getAlpha() - f) > 0.1d) {
                wk2Var.animate().cancel();
                wk2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        wk2Var.animate().cancel();
        wk2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.f;
        if (wk2Var.getVisibility() == 0) {
            wk2Var.a(z, z2);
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
        if (!this.H && (this.s || !this.r)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
    }

    public final void e(int i, int i2, TLRPC.User user) {
        krd krdVar = this.a;
        i5b i5bVar = this.d;
        i5b i5bVar2 = this.e;
        je0 je0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            i5bVar.l(qo6.M0(2131743978, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, qo6.a0(null, null, 2131743974, zfe.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743979, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(7);
            je0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            i5bVar.l(qo6.M0(2131743980, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, qo6.a0(null, null, 2131743974, zfe.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743979, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(4);
            je0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            i5bVar.l(qo6.M0(2131743982, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, zfe.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743981, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(15);
            je0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            i5bVar.l(qo6.M0(2131743970, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, zfe.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743969, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(6);
            je0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        vg0 vg0Var = this.c;
        vg0Var.setImageDrawable(je0Var);
        vg0Var.setRoundRadius(an.M(20.0f));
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
        if (qo6.a0) {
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
        this.c.setLayoutParams(tzg.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = qo6.a0;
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
        this.d.setLayoutParams(tzg.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = qo6.a0;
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
        this.e.setLayoutParams(tzg.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (qo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(tzg.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (qo6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(tzg.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        hr2 hr2Var = new hr2(2, drawable);
        drawable.setBounds(0, an.M(1.0f), an.M(11.0f), an.M(12.0f));
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.H) {
            int u0 = ord.u0(ord.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (qo6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(an.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.I;
        if (path != null && (paint = this.J) != null && !this.s && this.r && this.w) {
            canvas2.drawPath(path, paint);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.otb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.I;
            if (path == null) {
                this.I = new Path();
            } else {
                path.rewind();
            }
            if (qo6.a0) {
                measuredWidth = an.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - an.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (qo6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.I.moveTo(f3, measuredHeight - an.M(6.0f));
            this.I.lineTo((f2 * an.M(6.0f)) + f3, measuredHeight);
            this.I.lineTo(f3, measuredHeight + an.M(6.0f));
            if (this.J == null) {
                Paint paint = new Paint(1);
                this.J = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.J.setStrokeCap(Paint.Cap.ROUND);
            }
            this.J.setStrokeWidth(an.O(1.86f));
            this.J.setColor(ord.q1(0.3f, ord.u0(ord.A6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        i5b i5bVar = this.d;
        if (z) {
            i5bVar.setTypeface(an.o());
            i5bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            i5bVar.setTypeface(an.o());
            i5bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            i5bVar.setTypeface(null);
            int i2 = -an.M(52.0f);
            if (qo6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            i5bVar.setTranslationX(i2 * i);
            i5bVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        boolean z2;
        this.H = z;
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
            i = ord.fk;
        } else {
            i = ord.v5;
        }
        this.f.b(i, ord.d7, ord.w5);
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
        je0 je0Var = this.b;
        je0Var.q(user);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(user, je0Var);
        String r = zfe.r(user);
        i5b i5bVar = this.d;
        int i2 = 0;
        i5bVar.l(w50.f(i5bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        krd krdVar = this.a;
        i5b i5bVar2 = this.e;
        if (z) {
            setSubtitle(qo6.M0(2131742794, null));
            qsd.W(i5bVar2, ord.l5, krdVar);
        } else {
            setSubtitle(qo6.d0(mfe.w0, user, zArr, null));
            if (zArr[0]) {
                i = ord.h5;
            } else {
                i = ord.l5;
            }
            qsd.W(i5bVar2, i, krdVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        wk2 wk2Var = this.f;
        wk2Var.setVisibility(i2);
        wk2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(ord.q1(0.3f, ord.u0(ord.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
