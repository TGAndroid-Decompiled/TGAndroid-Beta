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
public final class nhb extends FrameLayout implements kvb {
    public boolean E;
    private Path F;
    public Paint G;
    public final nvb a;
    public final uc0 b;
    public final gf0 c;
    public final tta d;
    public final tta e;
    public final ii2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public nhb(Context context, nvb nvbVar) {
        super(context);
        int i;
        uc0 uc0Var = new uc0((nvb) null);
        this.b = uc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = nvbVar;
        uc0Var.r = ul.M(40.0f);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var);
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        int i2 = svb.j5;
        qwb.W(ttaVar, i2, nvbVar);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ttaVar.setGravity(i);
        yt7.i(ttaVar);
        addView(ttaVar);
        tta ttaVar2 = new tta(context);
        this.e = ttaVar2;
        ttaVar2.setTextSize(14);
        qwb.W(ttaVar2, i2, nvbVar);
        ttaVar2.setGravity(fg6.a0 ? 5 : 3);
        yt7.i(ttaVar2);
        addView(ttaVar2);
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.f = ii2Var;
        int i3 = svb.B5;
        int i4 = svb.j7;
        ii2Var.b(i3, i4, svb.C5);
        ii2Var.setDrawUnchecked(true);
        ii2Var.setDrawBackgroundAsArc(10);
        addView(ii2Var);
        ii2Var.a(false, false);
        ii2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(ul.M(20.0f));
        qwb.O(radioButton, i4, svb.E5, nvbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        tta ttaVar = this.e;
        tta ttaVar2 = this.d;
        if (charSequence == null) {
            ttaVar2.setTranslationY(0.0f);
            ttaVar.setVisibility(8);
            return;
        }
        ttaVar2.setTranslationY(ul.M(-9.0f));
        ttaVar.setTranslationY(ul.M(12.0f));
        ttaVar.l(charSequence, false);
        ttaVar.setVisibility(0);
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
        uc0 uc0Var = this.b;
        uc0Var.p(chat);
        if (se2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = ul.M(f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(chat, uc0Var);
        String str = chat.title;
        tta ttaVar = this.d;
        ttaVar.l(f10.f(ttaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = se2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = fg6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751348;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = fg6.M0(i4, null);
            }
        } else if (se2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = fg6.H(',', "Subscribers", i - 1);
            } else if (!se2.t0(chat)) {
                lowerCase = fg6.M0(2131752292, null).toLowerCase();
            } else {
                lowerCase = fg6.M0(2131752281, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = fg6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = fg6.M0(2131748386, null);
        } else if (!se2.t0(chat)) {
            lowerCase = fg6.M0(2131748385, null).toLowerCase();
        } else {
            lowerCase = fg6.M0(2131748382, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = svb.n5;
        } else {
            i2 = svb.r5;
        }
        qwb.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(svb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ii2 ii2Var = this.f;
        if (z) {
            if (Math.abs(ii2Var.getAlpha() - f) > 0.1d) {
                ii2Var.animate().cancel();
                ii2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        ii2Var.animate().cancel();
        ii2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.f;
        if (ii2Var.getVisibility() == 0) {
            ii2Var.a(z, z2);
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
        nvb nvbVar = this.a;
        tta ttaVar = this.d;
        tta ttaVar2 = this.e;
        uc0 uc0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            ttaVar.l(fg6.M0(2131744124, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, fg6.a0(null, null, 2131744120, ijc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744125, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(7);
            uc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            ttaVar.l(fg6.M0(2131744126, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, fg6.a0(null, null, 2131744120, ijc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744125, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(4);
            uc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            ttaVar.l(fg6.M0(2131744128, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, ijc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744127, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(15);
            uc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            ttaVar.l(fg6.M0(2131744116, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, ijc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744115, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(6);
            uc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        gf0 gf0Var = this.c;
        gf0Var.setImageDrawable(uc0Var);
        gf0Var.setRoundRadius(ul.M(20.0f));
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
        if (fg6.a0) {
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
        this.c.setLayoutParams(n0f.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = fg6.a0;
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
        this.d.setLayoutParams(n0f.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = fg6.a0;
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
        this.e.setLayoutParams(n0f.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (fg6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(n0f.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (fg6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(n0f.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        ro2 ro2Var = new ro2(2, drawable);
        drawable.setBounds(0, ul.M(1.0f), ul.M(11.0f), ul.M(12.0f));
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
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
            int w0 = svb.w0(svb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(w0);
            if (fg6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - ul.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(ul.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (fg6.a0) {
                measuredWidth = ul.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - ul.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (fg6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - ul.M(6.0f));
            this.F.lineTo((f2 * ul.M(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + ul.M(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(ul.O(1.86f));
            this.G.setColor(svb.r1(0.3f, svb.w0(svb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        tta ttaVar = this.d;
        if (z) {
            ttaVar.setTypeface(ul.o());
            ttaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            ttaVar.setTypeface(ul.o());
            ttaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            ttaVar.setTypeface(null);
            int i2 = -ul.M(52.0f);
            if (fg6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            ttaVar.setTranslationX(i2 * i);
            ttaVar.l((String) obj, false);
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
            i = svb.lk;
        } else {
            i = svb.B5;
        }
        this.f.b(i, svb.j7, svb.C5);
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
        uc0 uc0Var = this.b;
        uc0Var.q(user);
        int M = ul.M(20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(user, uc0Var);
        String r = ijc.r(user);
        tta ttaVar = this.d;
        int i2 = 0;
        ttaVar.l(f10.f(ttaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        nvb nvbVar = this.a;
        tta ttaVar2 = this.e;
        if (z) {
            setSubtitle(fg6.M0(2131742943, null));
            qwb.W(ttaVar2, svb.r5, nvbVar);
        } else {
            setSubtitle(fg6.d0(uic.t0, user, zArr, null));
            if (zArr[0]) {
                i = svb.n5;
            } else {
                i = svb.r5;
            }
            qwb.W(ttaVar2, i, nvbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        ii2 ii2Var = this.f;
        ii2Var.setVisibility(i2);
        ii2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(svb.r1(0.3f, svb.w0(svb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
