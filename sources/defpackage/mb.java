package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mb extends FrameLayout implements kvb {
    public final gf0 a;
    public final tta b;
    public final tta c;
    public final uc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final ii2 r;
    public int s;

    public mb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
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
        this.n = uic.t0;
        this.d = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(24.0f));
        boolean z2 = fg6.a0;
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
        addView(gf0Var, n0f.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            ii2 ii2Var = new ii2(21, null, context);
            this.r = ii2Var;
            ii2Var.b(-1, svb.d6, svb.k7);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fg6.a0;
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
            addView(ii2Var, n0f.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTextSize(17);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ttaVar.setGravity(i3 | 48);
        boolean z4 = fg6.a0;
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
        addView(ttaVar, n0f.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(14);
        int i11 = svb.y6;
        qwb.W(ttaVar2, i11, null);
        ttaVar2.setLinkTextColor(svb.x0(null, svb.J6, false));
        if (fg6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        ttaVar2.setGravity(i5 | 48);
        boolean z5 = fg6.a0;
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
        addView(ttaVar2, n0f.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232279);
        imageView.setOnClickListener(onClickListener);
        int i13 = svb.i6;
        kg0 f0 = svb.f0(svb.x0(null, i13, false), 1, -1);
        mwb M = qwb.M(i13);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, null);
        qwb.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = fg6.a0;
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
        addView(imageView, n0f.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = f10.k(new StringBuilder(), qh7.s1(this.n).P2, "/");
        this.f = chat;
        uc0 uc0Var = this.d;
        uc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + se2.K(chat, false));
        spannableStringBuilder.setSpan(new cgc("", (jub) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, uc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public tta getNameTextView() {
        return this.b;
    }

    public tta getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = svb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + svb.x0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            TLRPC.Chat chat = this.f;
            if (chat != null) {
                this.d.p(chat);
                this.a.invalidate();
            }
        }
        tta ttaVar = this.c;
        if (ttaVar != null) {
            ttaVar.setLinkTextColor(svb.x0(null, svb.J6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
