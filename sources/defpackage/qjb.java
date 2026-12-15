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
public final class qjb extends FrameLayout implements oxb {
    public boolean E;
    private Path F;
    public Paint G;
    public final rxb a;
    public final ad0 b;
    public final mf0 c;
    public final sva d;
    public final sva e;
    public final yi2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public qjb(Context context, rxb rxbVar) {
        super(context);
        int i;
        ad0 ad0Var = new ad0((rxb) null);
        this.b = ad0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = rxbVar;
        ad0Var.r = bm.M(40.0f);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var);
        sva svaVar = new sva(context);
        this.d = svaVar;
        svaVar.setTypeface(bm.o());
        svaVar.setTextSize(16);
        int i2 = vxb.d5;
        xyb.W(svaVar, i2, rxbVar);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        svaVar.setGravity(i);
        ov7.i(svaVar);
        addView(svaVar);
        sva svaVar2 = new sva(context);
        this.e = svaVar2;
        svaVar2.setTextSize(14);
        xyb.W(svaVar2, i2, rxbVar);
        svaVar2.setGravity(fi6.a0 ? 5 : 3);
        ov7.i(svaVar2);
        addView(svaVar2);
        yi2 yi2Var = new yi2(21, rxbVar, context);
        this.f = yi2Var;
        int i3 = vxb.v5;
        int i4 = vxb.d7;
        yi2Var.b(i3, i4, vxb.w5);
        yi2Var.setDrawUnchecked(true);
        yi2Var.setDrawBackgroundAsArc(10);
        addView(yi2Var);
        yi2Var.a(false, false);
        yi2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(bm.M(20.0f));
        xyb.O(radioButton, i4, vxb.y5, rxbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        sva svaVar = this.e;
        sva svaVar2 = this.d;
        if (charSequence == null) {
            svaVar2.setTranslationY(0.0f);
            svaVar.setVisibility(8);
            return;
        }
        svaVar2.setTranslationY(bm.M(-9.0f));
        svaVar.setTranslationY(bm.M(12.0f));
        svaVar.l(charSequence, false);
        svaVar.setVisibility(0);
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
        ad0 ad0Var = this.b;
        ad0Var.p(chat);
        if (bf2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = bm.M(f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(chat, ad0Var);
        String str = chat.title;
        sva svaVar = this.d;
        svaVar.l(o40.f(svaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = bf2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = fi6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751349;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = fi6.M0(i4, null);
            }
        } else if (bf2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = fi6.H(',', "Subscribers", i - 1);
            } else if (!bf2.t0(chat)) {
                lowerCase = fi6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = fi6.M0(2131752282, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = fi6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = fi6.M0(2131748360, null);
        } else if (!bf2.t0(chat)) {
            lowerCase = fi6.M0(2131748359, null).toLowerCase();
        } else {
            lowerCase = fi6.M0(2131748356, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = vxb.h5;
        } else {
            i2 = vxb.l5;
        }
        xyb.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(vxb.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        yi2 yi2Var = this.f;
        if (z) {
            if (Math.abs(yi2Var.getAlpha() - f) > 0.1d) {
                yi2Var.animate().cancel();
                yi2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        yi2Var.animate().cancel();
        yi2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.f;
        if (yi2Var.getVisibility() == 0) {
            yi2Var.a(z, z2);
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
        rxb rxbVar = this.a;
        sva svaVar = this.d;
        sva svaVar2 = this.e;
        ad0 ad0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            svaVar.l(fi6.M0(2131744085, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(svaVar2, fi6.a0(null, null, 2131744081, klc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fi6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fi6.M0(2131744086, null)));
            }
            xyb.W(svaVar2, vxb.h5, rxbVar);
            ad0Var.f(7);
            ad0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            svaVar.l(fi6.M0(2131744087, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(svaVar2, fi6.a0(null, null, 2131744081, klc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fi6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fi6.M0(2131744086, null)));
            }
            xyb.W(svaVar2, vxb.h5, rxbVar);
            ad0Var.f(4);
            ad0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            svaVar.l(fi6.M0(2131744089, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(svaVar2, klc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fi6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fi6.M0(2131744088, null)));
            }
            xyb.W(svaVar2, vxb.h5, rxbVar);
            ad0Var.f(15);
            ad0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            svaVar.l(fi6.M0(2131744077, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(svaVar2, klc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fi6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fi6.M0(2131744076, null)));
            }
            xyb.W(svaVar2, vxb.h5, rxbVar);
            ad0Var.f(6);
            ad0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        mf0 mf0Var = this.c;
        mf0Var.setImageDrawable(ad0Var);
        mf0Var.setRoundRadius(bm.M(20.0f));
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
        if (fi6.a0) {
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
        this.c.setLayoutParams(x2f.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = fi6.a0;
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
        this.d.setLayoutParams(x2f.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = fi6.a0;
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
        this.e.setLayoutParams(x2f.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (fi6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(x2f.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (fi6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(x2f.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        ip2 ip2Var = new ip2(2, drawable);
        drawable.setBounds(0, bm.M(1.0f), bm.M(11.0f), bm.M(12.0f));
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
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
            int u0 = vxb.u0(vxb.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (fi6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(bm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qjb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (fi6.a0) {
                measuredWidth = bm.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - bm.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (fi6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - bm.M(6.0f));
            this.F.lineTo((f2 * bm.M(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + bm.M(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(bm.O(1.86f));
            this.G.setColor(vxb.p1(0.3f, vxb.u0(vxb.A6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        sva svaVar = this.d;
        if (z) {
            svaVar.setTypeface(bm.o());
            svaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            svaVar.setTypeface(bm.o());
            svaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            svaVar.setTypeface(null);
            int i2 = -bm.M(52.0f);
            if (fi6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            svaVar.setTranslationX(i2 * i);
            svaVar.l((String) obj, false);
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
            i = vxb.fk;
        } else {
            i = vxb.v5;
        }
        this.f.b(i, vxb.d7, vxb.w5);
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
        ad0 ad0Var = this.b;
        ad0Var.q(user);
        int M = bm.M(20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(user, ad0Var);
        String r = klc.r(user);
        sva svaVar = this.d;
        int i2 = 0;
        svaVar.l(o40.f(svaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        rxb rxbVar = this.a;
        sva svaVar2 = this.e;
        if (z) {
            setSubtitle(fi6.M0(2131742903, null));
            xyb.W(svaVar2, vxb.l5, rxbVar);
        } else {
            setSubtitle(fi6.d0(wkc.t0, user, zArr, null));
            if (zArr[0]) {
                i = vxb.h5;
            } else {
                i = vxb.l5;
            }
            xyb.W(svaVar2, i, rxbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        yi2 yi2Var = this.f;
        yi2Var.setVisibility(i2);
        yi2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(vxb.p1(0.3f, vxb.u0(vxb.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
