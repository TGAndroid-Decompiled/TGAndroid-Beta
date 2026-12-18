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
public final class trb extends FrameLayout implements c6c {
    public boolean H;
    private Path I;
    public Paint J;
    public final f6c a;
    public final ld0 b;
    public final xf0 c;
    public final t3b d;
    public final t3b e;
    public final ck2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public trb(Context context, f6c f6cVar) {
        super(context);
        int i;
        ld0 ld0Var = new ld0((f6c) null);
        this.b = ld0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = f6cVar;
        ld0Var.r = cm.M(40.0f);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(20.0f));
        addView(xf0Var);
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        int i2 = j6c.d5;
        m7c.W(t3bVar, i2, f6cVar);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t3bVar.setGravity(i);
        v18.i(t3bVar);
        addView(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.e = t3bVar2;
        t3bVar2.setTextSize(14);
        m7c.W(t3bVar2, i2, f6cVar);
        t3bVar2.setGravity(on6.a0 ? 5 : 3);
        v18.i(t3bVar2);
        addView(t3bVar2);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.f = ck2Var;
        int i3 = j6c.v5;
        int i4 = j6c.d7;
        ck2Var.b(i3, i4, j6c.w5);
        ck2Var.setDrawUnchecked(true);
        ck2Var.setDrawBackgroundAsArc(10);
        addView(ck2Var);
        ck2Var.a(false, false);
        ck2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(cm.M(20.0f));
        m7c.O(radioButton, i4, j6c.y5, f6cVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        t3b t3bVar = this.e;
        t3b t3bVar2 = this.d;
        if (charSequence == null) {
            t3bVar2.setTranslationY(0.0f);
            t3bVar.setVisibility(8);
            return;
        }
        t3bVar2.setTranslationY(cm.M(-9.0f));
        t3bVar.setTranslationY(cm.M(12.0f));
        t3bVar.l(charSequence, false);
        t3bVar.setVisibility(0);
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
        ld0 ld0Var = this.b;
        ld0Var.p(chat);
        if (dg2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = cm.M(f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(chat, ld0Var);
        String str = chat.title;
        t3b t3bVar = this.d;
        t3bVar.l(y40.f(t3bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = dg2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = on6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751349;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = on6.M0(i4, null);
            }
        } else if (dg2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = on6.H(',', "Subscribers", i - 1);
            } else if (!dg2.t0(chat)) {
                lowerCase = on6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = on6.M0(2131752282, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = on6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = on6.M0(2131748324, null);
        } else if (!dg2.t0(chat)) {
            lowerCase = on6.M0(2131748323, null).toLowerCase();
        } else {
            lowerCase = on6.M0(2131748320, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = j6c.h5;
        } else {
            i2 = j6c.l5;
        }
        m7c.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(j6c.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ck2 ck2Var = this.f;
        if (z) {
            if (Math.abs(ck2Var.getAlpha() - f) > 0.1d) {
                ck2Var.animate().cancel();
                ck2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        ck2Var.animate().cancel();
        ck2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.f;
        if (ck2Var.getVisibility() == 0) {
            ck2Var.a(z, z2);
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
        f6c f6cVar = this.a;
        t3b t3bVar = this.d;
        t3b t3bVar2 = this.e;
        ld0 ld0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            t3bVar.l(on6.M0(2131744049, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, on6.a0(null, null, 2131744045, muc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744050, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(7);
            ld0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            t3bVar.l(on6.M0(2131744051, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, on6.a0(null, null, 2131744045, muc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744050, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(4);
            ld0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            t3bVar.l(on6.M0(2131744053, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, muc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744052, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(15);
            ld0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            t3bVar.l(on6.M0(2131744041, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, muc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744040, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(6);
            ld0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        xf0 xf0Var = this.c;
        xf0Var.setImageDrawable(ld0Var);
        xf0Var.setRoundRadius(cm.M(20.0f));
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
        if (on6.a0) {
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
        this.c.setLayoutParams(zdf.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = on6.a0;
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
        this.d.setLayoutParams(zdf.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = on6.a0;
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
        this.e.setLayoutParams(zdf.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (on6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(zdf.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (on6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(zdf.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        mq2 mq2Var = new mq2(2, drawable);
        drawable.setBounds(0, cm.M(1.0f), cm.M(11.0f), cm.M(12.0f));
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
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
            int u0 = j6c.u0(j6c.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (on6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - cm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(cm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.I;
            if (path == null) {
                this.I = new Path();
            } else {
                path.rewind();
            }
            if (on6.a0) {
                measuredWidth = cm.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - cm.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (on6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.I.moveTo(f3, measuredHeight - cm.M(6.0f));
            this.I.lineTo((f2 * cm.M(6.0f)) + f3, measuredHeight);
            this.I.lineTo(f3, measuredHeight + cm.M(6.0f));
            if (this.J == null) {
                Paint paint = new Paint(1);
                this.J = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.J.setStrokeCap(Paint.Cap.ROUND);
            }
            this.J.setStrokeWidth(cm.O(1.86f));
            this.J.setColor(j6c.p1(0.3f, j6c.u0(j6c.A6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        t3b t3bVar = this.d;
        if (z) {
            t3bVar.setTypeface(cm.o());
            t3bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            t3bVar.setTypeface(cm.o());
            t3bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            t3bVar.setTypeface(null);
            int i2 = -cm.M(52.0f);
            if (on6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            t3bVar.setTranslationX(i2 * i);
            t3bVar.l((String) obj, false);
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
            i = j6c.fk;
        } else {
            i = j6c.v5;
        }
        this.f.b(i, j6c.d7, j6c.w5);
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
        ld0 ld0Var = this.b;
        ld0Var.q(user);
        int M = cm.M(20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(user, ld0Var);
        String r = muc.r(user);
        t3b t3bVar = this.d;
        int i2 = 0;
        t3bVar.l(y40.f(t3bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        f6c f6cVar = this.a;
        t3b t3bVar2 = this.e;
        if (z) {
            setSubtitle(on6.M0(2131742867, null));
            m7c.W(t3bVar2, j6c.l5, f6cVar);
        } else {
            setSubtitle(on6.d0(ztc.w0, user, zArr, null));
            if (zArr[0]) {
                i = j6c.h5;
            } else {
                i = j6c.l5;
            }
            m7c.W(t3bVar2, i, f6cVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        ck2 ck2Var = this.f;
        ck2Var.setVisibility(i2);
        ck2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(j6c.p1(0.3f, j6c.u0(j6c.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
