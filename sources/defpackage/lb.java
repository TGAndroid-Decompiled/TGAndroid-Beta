package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class lb extends FrameLayout implements rle {
    public final cg0 a;
    public final bwa b;
    public final bwa c;
    public final sd0 d;
    public final ImageView e;
    public bxb f;
    public boolean h;
    public final int n;
    public final ki2 r;
    public int s;

    public lb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        int i5;
        int i6;
        float f5;
        float f6;
        float f7;
        int i7;
        float f8;
        float f9;
        this.n = t9f.w0;
        this.d = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z2 = fj6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i8 = i2 | 48;
        if (z2) {
            f = 0.0f;
        } else {
            f = i + 12;
        }
        if (z2) {
            f2 = i + 12;
        } else {
            f2 = 0.0f;
        }
        addView(cg0Var, euh.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            ki2 ki2Var = new ki2(21, null, context);
            this.r = ki2Var;
            ki2Var.b(-1, yle.X5, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fj6.a0;
            if (z3) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i9 = i7 | 48;
            if (z3) {
                f8 = 0.0f;
            } else {
                f8 = i + 42;
            }
            if (z3) {
                f9 = i + 42;
            } else {
                f9 = 0.0f;
            }
            addView(ki2Var, euh.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(17);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        bwaVar.setGravity(i3 | 48);
        boolean z4 = fj6.a0;
        if (z4) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i10 = i4 | 48;
        if (z4) {
            f3 = 62;
        } else {
            f3 = i + 73;
        }
        float f10 = f3;
        if (z4) {
            f4 = i + 73;
        } else {
            f4 = 62;
        }
        addView(bwaVar, euh.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.c = bwaVar2;
        bwaVar2.setTextSize(14);
        int i11 = yle.s6;
        ane.W(bwaVar2, i11, null);
        bwaVar2.setLinkTextColor(yle.v0(null, yle.D6, false));
        if (fj6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        bwaVar2.setGravity(i5 | 48);
        boolean z5 = fj6.a0;
        if (z5) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i12 = i6 | 48;
        if (z5) {
            f5 = 62;
        } else {
            f5 = i + 73;
        }
        addView(bwaVar2, euh.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232286);
        imageView.setOnClickListener(onClickListener);
        int i13 = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i13, false), 1, -1);
        wme M = ane.M(i13);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        ane.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = fj6.a0;
        int i14 = (z6 ? 3 : 5) | 48;
        if (z6) {
            f6 = 7.0f;
        } else {
            f6 = 0.0f;
        }
        if (z6) {
            f7 = 0.0f;
        } else {
            f7 = 7.0f;
        }
        addView(imageView, euh.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(bxb bxbVar, boolean z) {
        String k = h50.k(new StringBuilder(), mk7.w1(this.n).S2, "/");
        this.f = bxbVar;
        sd0 sd0Var = this.d;
        sd0Var.o(bxbVar);
        this.b.l(bxbVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + qe2.K(bxbVar, false));
        spannableStringBuilder.setSpan(new z6f("", (oke) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(bxbVar, sd0Var);
        this.h = z;
    }

    public bxb getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public bwa getNameTextView() {
        return this.b;
    }

    public bwa getStatusTextView() {
        return this.c;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.h) {
            i3 = 12;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = yle.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + yle.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            bxb bxbVar = this.f;
            if (bxbVar != null) {
                this.d.o(bxbVar);
                this.a.invalidate();
            }
        }
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            bwaVar.setLinkTextColor(yle.v0(null, yle.D6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
