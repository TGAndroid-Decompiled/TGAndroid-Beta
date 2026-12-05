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
public final class ehb extends FrameLayout implements evb {
    public boolean E;
    private Path F;
    public Paint G;
    public final hvb a;
    public final pc0 b;
    public final bf0 c;
    public final gta d;
    public final gta e;
    public final di2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public ehb(Context context, hvb hvbVar) {
        super(context);
        int i;
        pc0 pc0Var = new pc0((hvb) null);
        this.b = pc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = hvbVar;
        pc0Var.r = pl.M(40.0f);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(20.0f));
        addView(bf0Var);
        gta gtaVar = new gta(context);
        this.d = gtaVar;
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(16);
        int i2 = lvb.j5;
        jwb.W(gtaVar, i2, hvbVar);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gtaVar.setGravity(i);
        rt7.i(gtaVar);
        addView(gtaVar);
        gta gtaVar2 = new gta(context);
        this.e = gtaVar2;
        gtaVar2.setTextSize(14);
        jwb.W(gtaVar2, i2, hvbVar);
        gtaVar2.setGravity(ag6.a0 ? 5 : 3);
        rt7.i(gtaVar2);
        addView(gtaVar2);
        di2 di2Var = new di2(21, hvbVar, context);
        this.f = di2Var;
        int i3 = lvb.B5;
        int i4 = lvb.j7;
        di2Var.b(i3, i4, lvb.C5);
        di2Var.setDrawUnchecked(true);
        di2Var.setDrawBackgroundAsArc(10);
        addView(di2Var);
        di2Var.a(false, false);
        di2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(pl.M(20.0f));
        jwb.O(radioButton, i4, lvb.E5, hvbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        gta gtaVar = this.e;
        gta gtaVar2 = this.d;
        if (charSequence == null) {
            gtaVar2.setTranslationY(0.0f);
            gtaVar.setVisibility(8);
            return;
        }
        gtaVar2.setTranslationY(pl.M(-9.0f));
        gtaVar.setTranslationY(pl.M(12.0f));
        gtaVar.l(charSequence, false);
        gtaVar.setVisibility(0);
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
        if (ne2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = pl.M(f);
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M);
        bf0Var.g(chat, pc0Var);
        String str = chat.title;
        gta gtaVar = this.d;
        gtaVar.l(a10.f(gtaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = ne2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = ag6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751347;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = ag6.M0(i4, null);
            }
        } else if (ne2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = ag6.H(',', "Subscribers", i - 1);
            } else if (!ne2.t0(chat)) {
                lowerCase = ag6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = ag6.M0(2131752280, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = ag6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = ag6.M0(2131748385, null);
        } else if (!ne2.t0(chat)) {
            lowerCase = ag6.M0(2131748384, null).toLowerCase();
        } else {
            lowerCase = ag6.M0(2131748381, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = lvb.n5;
        } else {
            i2 = lvb.r5;
        }
        jwb.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(lvb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        di2 di2Var = this.f;
        if (z) {
            if (Math.abs(di2Var.getAlpha() - f) > 0.1d) {
                di2Var.animate().cancel();
                di2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        di2Var.animate().cancel();
        di2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.f;
        if (di2Var.getVisibility() == 0) {
            di2Var.a(z, z2);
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
        hvb hvbVar = this.a;
        gta gtaVar = this.d;
        gta gtaVar2 = this.e;
        pc0 pc0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            gtaVar.l(ag6.M0(2131744123, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, ag6.a0(null, null, 2131744119, bjc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744124, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(7);
            pc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            gtaVar.l(ag6.M0(2131744125, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, ag6.a0(null, null, 2131744119, bjc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744124, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(4);
            pc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            gtaVar.l(ag6.M0(2131744127, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, bjc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744126, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(15);
            pc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            gtaVar.l(ag6.M0(2131744115, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, bjc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744114, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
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
        if (ag6.a0) {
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
        this.c.setLayoutParams(j0f.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = ag6.a0;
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
        this.d.setLayoutParams(j0f.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = ag6.a0;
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
        this.e.setLayoutParams(j0f.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (ag6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(j0f.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (ag6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(j0f.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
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
            int v0 = lvb.v0(lvb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (ag6.a0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
            if (ag6.a0) {
                measuredWidth = pl.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - pl.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (ag6.a0) {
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
            this.G.setColor(lvb.p1(0.3f, lvb.v0(lvb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        gta gtaVar = this.d;
        if (z) {
            gtaVar.setTypeface(pl.o());
            gtaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            gtaVar.setTypeface(pl.o());
            gtaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            gtaVar.setTypeface(null);
            int i2 = -pl.M(52.0f);
            if (ag6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            gtaVar.setTranslationX(i2 * i);
            gtaVar.l((String) obj, false);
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
            i = lvb.nk;
        } else {
            i = lvb.B5;
        }
        this.f.b(i, lvb.j7, lvb.C5);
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
        String r = bjc.r(user);
        gta gtaVar = this.d;
        int i2 = 0;
        gtaVar.l(a10.f(gtaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        hvb hvbVar = this.a;
        gta gtaVar2 = this.e;
        if (z) {
            setSubtitle(ag6.M0(2131742942, null));
            jwb.W(gtaVar2, lvb.r5, hvbVar);
        } else {
            setSubtitle(ag6.d0(nic.t0, user, zArr, null));
            if (zArr[0]) {
                i = lvb.n5;
            } else {
                i = lvb.r5;
            }
            jwb.W(gtaVar2, i, hvbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        di2 di2Var = this.f;
        di2Var.setVisibility(i2);
        di2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(lvb.p1(0.3f, lvb.v0(lvb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
