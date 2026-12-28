package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class lb extends FrameLayout implements tie {
    public final cg0 a;
    public final hua b;
    public final hua c;
    public final sd0 d;
    public final ImageView e;
    public tub f;
    public boolean h;
    public final int n;
    public final ji2 r;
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
        this.n = b6f.w0;
        this.d = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z2 = ki6.a0;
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
        addView(cg0Var, nqh.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            ji2 ji2Var = new ji2(21, null, context);
            this.r = ji2Var;
            ji2Var.b(-1, aje.X5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ki6.a0;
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
            addView(ji2Var, nqh.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, null);
        huaVar.setTextSize(17);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        huaVar.setGravity(i3 | 48);
        boolean z4 = ki6.a0;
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
        addView(huaVar, nqh.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(14);
        int i11 = aje.s6;
        cke.W(huaVar2, i11, null);
        huaVar2.setLinkTextColor(aje.v0(null, aje.D6, false));
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        huaVar2.setGravity(i5 | 48);
        boolean z5 = ki6.a0;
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
        addView(huaVar2, nqh.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232286);
        imageView.setOnClickListener(onClickListener);
        int i13 = aje.c6;
        wu9 d0 = aje.d0(aje.v0(null, i13, false), 1, -1);
        yje M = cke.M(i13);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, null);
        cke.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = ki6.a0;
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
        addView(imageView, nqh.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(tub tubVar, boolean z) {
        String k = h50.k(new StringBuilder(), gj7.w1(this.n).S2, "/");
        this.f = tubVar;
        sd0 sd0Var = this.d;
        sd0Var.o(tubVar);
        this.b.l(tubVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + pe2.K(tubVar, false));
        spannableStringBuilder.setSpan(new h3f("", (she) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(tubVar, sd0Var);
        this.h = z;
    }

    public tub getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public hua getNameTextView() {
        return this.b;
    }

    public hua getStatusTextView() {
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
                int[] iArr = aje.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + aje.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            tub tubVar = this.f;
            if (tubVar != null) {
                this.d.o(tubVar);
                this.a.invalidate();
            }
        }
        hua huaVar = this.c;
        if (huaVar != null) {
            huaVar.setLinkTextColor(aje.v0(null, aje.D6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
