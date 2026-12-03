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
public final class rfb extends FrameLayout implements ptb {
    public boolean E;
    private Path F;
    public Paint G;
    public final stb a;
    public final pc0 b;
    public final bf0 c;
    public final ura d;
    public final ura e;
    public final ei2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public rfb(Context context, stb stbVar) {
        super(context);
        int i;
        pc0 pc0Var = new pc0((stb) null);
        this.b = pc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = stbVar;
        pc0Var.r = pl.M(40.0f);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(20.0f));
        addView(bf0Var);
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(16);
        int i2 = wtb.j5;
        uub.W(uraVar, i2, stbVar);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        uraVar.setGravity(i);
        es7.i(uraVar);
        addView(uraVar);
        ura uraVar2 = new ura(context);
        this.e = uraVar2;
        uraVar2.setTextSize(14);
        uub.W(uraVar2, i2, stbVar);
        uraVar2.setGravity(qf6.a0 ? 5 : 3);
        es7.i(uraVar2);
        addView(uraVar2);
        ei2 ei2Var = new ei2(21, stbVar, context);
        this.f = ei2Var;
        int i3 = wtb.B5;
        int i4 = wtb.j7;
        ei2Var.b(i3, i4, wtb.C5);
        ei2Var.setDrawUnchecked(true);
        ei2Var.setDrawBackgroundAsArc(10);
        addView(ei2Var);
        ei2Var.a(false, false);
        ei2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(pl.M(20.0f));
        uub.O(radioButton, i4, wtb.E5, stbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        ura uraVar = this.e;
        ura uraVar2 = this.d;
        if (charSequence == null) {
            uraVar2.setTranslationY(0.0f);
            uraVar.setVisibility(8);
            return;
        }
        uraVar2.setTranslationY(pl.M(-9.0f));
        uraVar.setTranslationY(pl.M(12.0f));
        uraVar.l(charSequence, false);
        uraVar.setVisibility(0);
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
        pc0 pc0Var = this.b;
        pc0Var.p(chat);
        if (oe2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = pl.M(f);
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M);
        bf0Var.g(chat, pc0Var);
        String str = chat.title;
        ura uraVar = this.d;
        uraVar.l(a10.f(uraVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = oe2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = qf6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751347;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = qf6.M0(i4, null);
            }
        } else if (oe2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = qf6.H(',', "Subscribers", i - 1);
            } else if (!oe2.t0(chat)) {
                lowerCase = qf6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = qf6.M0(2131752280, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = qf6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = qf6.M0(2131748385, null);
        } else if (!oe2.t0(chat)) {
            lowerCase = qf6.M0(2131748384, null).toLowerCase();
        } else {
            lowerCase = qf6.M0(2131748381, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = wtb.n5;
        } else {
            i2 = wtb.r5;
        }
        uub.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(wtb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ei2 ei2Var = this.f;
        if (z) {
            if (Math.abs(ei2Var.getAlpha() - f) > 0.1d) {
                ei2Var.animate().cancel();
                ei2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        ei2Var.animate().cancel();
        ei2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        ei2 ei2Var = this.f;
        if (ei2Var.getVisibility() == 0) {
            ei2Var.a(z, z2);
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
        stb stbVar = this.a;
        ura uraVar = this.d;
        ura uraVar2 = this.e;
        pc0 pc0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            uraVar.l(qf6.M0(2131744166, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(uraVar2, qf6.a0(null, null, 2131744162, mhc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qf6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(qf6.M0(2131744167, null)));
            }
            uub.W(uraVar2, wtb.n5, stbVar);
            pc0Var.f(7);
            pc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            uraVar.l(qf6.M0(2131744168, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(uraVar2, qf6.a0(null, null, 2131744162, mhc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qf6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(qf6.M0(2131744167, null)));
            }
            uub.W(uraVar2, wtb.n5, stbVar);
            pc0Var.f(4);
            pc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            uraVar.l(qf6.M0(2131744170, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(uraVar2, mhc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qf6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(qf6.M0(2131744169, null)));
            }
            uub.W(uraVar2, wtb.n5, stbVar);
            pc0Var.f(15);
            pc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            uraVar.l(qf6.M0(2131744158, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(uraVar2, mhc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qf6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(qf6.M0(2131744157, null)));
            }
            uub.W(uraVar2, wtb.n5, stbVar);
            pc0Var.f(6);
            pc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        bf0 bf0Var = this.c;
        bf0Var.setImageDrawable(pc0Var);
        bf0Var.setRoundRadius(pl.M(20.0f));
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
        if (qf6.a0) {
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
        this.c.setLayoutParams(sye.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = qf6.a0;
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
        this.d.setLayoutParams(sye.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = qf6.a0;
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
        this.e.setLayoutParams(sye.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (qf6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(sye.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (qf6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(sye.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        no2 no2Var = new no2(2, drawable);
        drawable.setBounds(0, pl.M(1.0f), pl.M(11.0f), pl.M(12.0f));
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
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
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (qf6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(pl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (qf6.a0) {
                measuredWidth = pl.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - pl.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (qf6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - pl.M(6.0f));
            this.F.lineTo((f2 * pl.M(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + pl.M(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(pl.O(1.86f));
            this.G.setColor(wtb.p1(0.3f, wtb.v0(wtb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        ura uraVar = this.d;
        if (z) {
            uraVar.setTypeface(pl.o());
            uraVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            uraVar.setTypeface(pl.o());
            uraVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            uraVar.setTypeface(null);
            int i2 = -pl.M(52.0f);
            if (qf6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            uraVar.setTranslationX(i2 * i);
            uraVar.l((String) obj, false);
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
            i = wtb.nk;
        } else {
            i = wtb.B5;
        }
        this.f.b(i, wtb.j7, wtb.C5);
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
        pc0 pc0Var = this.b;
        pc0Var.q(user);
        int M = pl.M(20.0f);
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M);
        bf0Var.g(user, pc0Var);
        String r = mhc.r(user);
        ura uraVar = this.d;
        int i2 = 0;
        uraVar.l(a10.f(uraVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        stb stbVar = this.a;
        ura uraVar2 = this.e;
        if (z) {
            setSubtitle(qf6.M0(2131742985, null));
            uub.W(uraVar2, wtb.r5, stbVar);
        } else {
            setSubtitle(qf6.d0(ygc.t0, user, zArr, null));
            if (zArr[0]) {
                i = wtb.n5;
            } else {
                i = wtb.r5;
            }
            uub.W(uraVar2, i, stbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        ei2 ei2Var = this.f;
        ei2Var.setVisibility(i2);
        ei2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(wtb.p1(0.3f, wtb.v0(wtb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
