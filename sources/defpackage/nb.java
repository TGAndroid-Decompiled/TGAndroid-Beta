package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class nb extends FrameLayout implements tue {
    public final wf0 a;
    public final kpa b;
    public final kpa c;
    public final nd0 d;
    public final ImageView e;
    public iqb f;
    public boolean h;
    public final int n;
    public final xg2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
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
        this.n = zhf.w0;
        this.d = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z2 = rf6.a0;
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
        addView(wf0Var, g2i.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            xg2 xg2Var = new xg2(21, null, context);
            this.r = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = rf6.a0;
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
            addView(xg2Var, g2i.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTextSize(17);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar.setGravity(i3 | 48);
        boolean z4 = rf6.a0;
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
        addView(kpaVar, g2i.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(14);
        int i11 = ave.s6;
        bwe.W(kpaVar2, i11, null);
        kpaVar2.setLinkTextColor(ave.v0(null, ave.D6, false));
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        kpaVar2.setGravity(i5 | 48);
        boolean z5 = rf6.a0;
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
        addView(kpaVar2, g2i.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232286);
        imageView.setOnClickListener(onClickListener);
        int i13 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i13, false), 1, -1);
        xve M = bwe.M(i13);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        bwe.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = rf6.a0;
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
        addView(imageView, g2i.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(boolean z, iqb iqbVar) {
        String k = c50.k(new StringBuilder(), gg7.w1(this.n).S2, "/");
        this.f = iqbVar;
        nd0 nd0Var = this.d;
        nd0Var.o(iqbVar);
        this.b.l(iqbVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + gd2.K(false, iqbVar));
        spannableStringBuilder.setSpan(new eff("", (qte) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(iqbVar, nd0Var);
        this.h = z;
    }

    public iqb getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public kpa getNameTextView() {
        return this.b;
    }

    public kpa getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = ave.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + ave.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            iqb iqbVar = this.f;
            if (iqbVar != null) {
                this.d.o(iqbVar);
                this.a.invalidate();
            }
        }
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            kpaVar.setLinkTextColor(ave.v0(null, ave.D6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
