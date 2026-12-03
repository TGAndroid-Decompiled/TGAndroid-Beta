package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kb extends FrameLayout implements ptb {
    public final bf0 a;
    public final ura b;
    public final ura c;
    public final pc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final ei2 r;
    public int s;

    public kb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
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
        this.n = ygc.t0;
        this.d = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z2 = qf6.a0;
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
        addView(bf0Var, sye.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            ei2 ei2Var = new ei2(21, null, context);
            this.r = ei2Var;
            ei2Var.b(-1, wtb.d6, wtb.k7);
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(3);
            boolean z3 = qf6.a0;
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
            addView(ei2Var, sye.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        ura uraVar = new ura(context);
        this.b = uraVar;
        uub.W(uraVar, wtb.G6, null);
        uraVar.setTextSize(17);
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        uraVar.setGravity(i3 | 48);
        boolean z4 = qf6.a0;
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
        addView(uraVar, sye.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(14);
        int i11 = wtb.y6;
        uub.W(uraVar2, i11, null);
        uraVar2.setLinkTextColor(wtb.w0(null, wtb.J6, false));
        if (qf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        uraVar2.setGravity(i5 | 48);
        boolean z5 = qf6.a0;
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
        addView(uraVar2, sye.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232279);
        imageView.setOnClickListener(onClickListener);
        int i13 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.w0(null, i13, false), 1, -1);
        qub M = uub.M(i13);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, null);
        uub.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = qf6.a0;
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
        addView(imageView, sye.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = a10.k(new StringBuilder(), ah7.s1(this.n).P2, "/");
        this.f = chat;
        pc0 pc0Var = this.d;
        pc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + oe2.K(chat, false));
        spannableStringBuilder.setSpan(new gec("", (psb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, pc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public ura getNameTextView() {
        return this.b;
    }

    public ura getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = wtb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + wtb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ve4.g(e, true);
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
        ura uraVar = this.c;
        if (uraVar != null) {
            uraVar.setLinkTextColor(wtb.w0(null, wtb.J6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
