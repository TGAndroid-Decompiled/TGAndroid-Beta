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
import org.telegram.ui.Components.RadioButton;
public final class scb extends FrameLayout implements tue {
    public boolean H;
    private Path I;
    public Paint J;
    public final wue a;
    public final nd0 b;
    public final wf0 c;
    public final kpa d;
    public final kpa e;
    public final xg2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public scb(Context context, wue wueVar) {
        super(context);
        int i;
        nd0 nd0Var = new nd0((wue) null);
        this.b = nd0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = wueVar;
        nd0Var.r = pm.M(40.0f);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var);
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        int i2 = ave.d5;
        bwe.W(kpaVar, i2, wueVar);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpaVar.setGravity(i);
        ws7.i(kpaVar);
        addView(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.e = kpaVar2;
        kpaVar2.setTextSize(14);
        bwe.W(kpaVar2, i2, wueVar);
        kpaVar2.setGravity(rf6.a0 ? 5 : 3);
        ws7.i(kpaVar2);
        addView(kpaVar2);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.f = xg2Var;
        int i3 = ave.v5;
        int i4 = ave.d7;
        xg2Var.b(i3, i4, ave.w5);
        xg2Var.setDrawUnchecked(true);
        xg2Var.setDrawBackgroundAsArc(10);
        addView(xg2Var);
        xg2Var.a(false, false);
        xg2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, i4, ave.y5, wueVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        kpa kpaVar = this.e;
        kpa kpaVar2 = this.d;
        if (charSequence == null) {
            kpaVar2.setTranslationY(0.0f);
            kpaVar.setVisibility(8);
            return;
        }
        kpaVar2.setTranslationY(pm.M(-9.0f));
        kpaVar.setTranslationY(pm.M(12.0f));
        kpaVar.l(charSequence, false);
        kpaVar.setVisibility(0);
    }

    public final void a(int i, iqb iqbVar) {
        long j;
        float f;
        String lowerCase;
        int i2;
        int i3;
        float f2;
        int i4;
        if (iqbVar == null) {
            j = 0;
        } else {
            j = -iqbVar.id;
        }
        this.y = j;
        nd0 nd0Var = this.b;
        nd0Var.o(iqbVar);
        if (gd2.c0(iqbVar)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = pm.M(f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(iqbVar, nd0Var);
        String str = iqbVar.title;
        kpa kpaVar = this.d;
        kpaVar.l(c50.f(kpaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = iqbVar.participants_count;
            }
            boolean V = gd2.V(iqbVar);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = rf6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751313;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = rf6.M0(i4, null);
            }
        } else if (gd2.T(iqbVar) && !iqbVar.megagroup) {
            if (i >= 1) {
                lowerCase = rf6.H(',', "Subscribers", i - 1);
            } else if (!gd2.t0(iqbVar)) {
                lowerCase = rf6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = rf6.M0(2131752247, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = rf6.H(',', "Members", i - 1);
        } else if (iqbVar.has_geo) {
            lowerCase = rf6.M0(2131748248, null);
        } else if (!gd2.t0(iqbVar)) {
            lowerCase = rf6.M0(2131748247, null).toLowerCase();
        } else {
            lowerCase = rf6.M0(2131748244, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = ave.h5;
        } else {
            i2 = ave.l5;
        }
        bwe.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(ave.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        xg2 xg2Var = this.f;
        if (z) {
            if (Math.abs(xg2Var.getAlpha() - f) > 0.1d) {
                xg2Var.animate().cancel();
                xg2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        xg2Var.animate().cancel();
        xg2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.f;
        if (xg2Var.getVisibility() == 0) {
            xg2Var.a(z, z2);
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

    public final void e(int i, int i2, s8d s8dVar) {
        wue wueVar = this.a;
        kpa kpaVar = this.d;
        kpa kpaVar2 = this.e;
        nd0 nd0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            kpaVar.l(rf6.M0(2131743942, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, rf6.a0(null, null, 2131743938, iif.r(s8dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743943, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(7);
            nd0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            kpaVar.l(rf6.M0(2131743944, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, rf6.a0(null, null, 2131743938, iif.r(s8dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743943, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(4);
            nd0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            kpaVar.l(rf6.M0(2131743946, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, iif.r(s8dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743945, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(15);
            nd0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            kpaVar.l(rf6.M0(2131743934, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, iif.r(s8dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743933, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(6);
            nd0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        wf0 wf0Var = this.c;
        wf0Var.setImageDrawable(nd0Var);
        wf0Var.setRoundRadius(pm.M(20.0f));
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
        if (rf6.a0) {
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
        this.c.setLayoutParams(g2i.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = rf6.a0;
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
        this.d.setLayoutParams(g2i.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = rf6.a0;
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
        this.e.setLayoutParams(g2i.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (rf6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(g2i.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (rf6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(g2i.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        fn2 fn2Var = new fn2(2, drawable);
        drawable.setBounds(0, pm.M(1.0f), pm.M(11.0f), pm.M(12.0f));
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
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
            int u0 = ave.u0(ave.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (rf6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(pm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.scb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.I;
            if (path == null) {
                this.I = new Path();
            } else {
                path.rewind();
            }
            if (rf6.a0) {
                measuredWidth = pm.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - pm.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (rf6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.I.moveTo(f3, measuredHeight - pm.M(6.0f));
            this.I.lineTo((f2 * pm.M(6.0f)) + f3, measuredHeight);
            this.I.lineTo(f3, measuredHeight + pm.M(6.0f));
            if (this.J == null) {
                Paint paint = new Paint(1);
                this.J = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.J.setStrokeCap(Paint.Cap.ROUND);
            }
            this.J.setStrokeWidth(pm.O(1.86f));
            this.J.setColor(ave.q1(0.3f, ave.u0(ave.A6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof s8d;
        kpa kpaVar = this.d;
        if (z) {
            kpaVar.setTypeface(pm.o());
            kpaVar.setTranslationX(0.0f);
            setUser((s8d) obj);
        } else if (obj instanceof iqb) {
            kpaVar.setTypeface(pm.o());
            kpaVar.setTranslationX(0.0f);
            a(0, (iqb) obj);
        } else if (obj instanceof String) {
            kpaVar.setTypeface(null);
            int i2 = -pm.M(52.0f);
            if (rf6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            kpaVar.setTranslationX(i2 * i);
            kpaVar.l((String) obj, false);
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
            i = ave.fk;
        } else {
            i = ave.v5;
        }
        this.f.b(i, ave.d7, ave.w5);
    }

    public void setUser(s8d s8dVar) {
        long j;
        int i;
        if (s8dVar == null) {
            j = 0;
        } else {
            j = s8dVar.id;
        }
        this.y = j;
        nd0 nd0Var = this.b;
        nd0Var.p(s8dVar);
        int M = pm.M(20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(s8dVar, nd0Var);
        String r = iif.r(s8dVar);
        kpa kpaVar = this.d;
        int i2 = 0;
        kpaVar.l(c50.f(kpaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        wue wueVar = this.a;
        kpa kpaVar2 = this.e;
        if (z) {
            setSubtitle(rf6.M0(2131742757, null));
            bwe.W(kpaVar2, ave.l5, wueVar);
        } else {
            setSubtitle(rf6.d0(zhf.w0, s8dVar, zArr, null));
            if (zArr[0]) {
                i = ave.h5;
            } else {
                i = ave.l5;
            }
            bwe.W(kpaVar2, i, wueVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        xg2 xg2Var = this.f;
        xg2Var.setVisibility(i2);
        xg2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(ave.q1(0.3f, ave.u0(ave.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
