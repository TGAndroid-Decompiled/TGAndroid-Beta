package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kb extends FrameLayout implements tqb {
    public final df0 a;
    public final yoa b;
    public final yoa c;
    public final rc0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final vh2 r;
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
        this.n = aec.t0;
        this.d = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z2 = nd6.a0;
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
        addView(df0Var, dve.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            vh2 vh2Var = new vh2(21, null, context);
            this.r = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = nd6.a0;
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
            addView(vh2Var, dve.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(17);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar.setGravity(i3 | 48);
        boolean z4 = nd6.a0;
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
        addView(yoaVar, dve.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(14);
        int i11 = brb.y6;
        asb.W(yoaVar2, i11, null);
        yoaVar2.setLinkTextColor(brb.w0(null, brb.J6, false));
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yoaVar2.setGravity(i5 | 48);
        boolean z5 = nd6.a0;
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
        addView(yoaVar2, dve.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232277);
        imageView.setOnClickListener(onClickListener);
        int i13 = brb.i6;
        hg0 f0 = brb.f0(brb.w0(null, i13, false), 1, -1);
        wrb M = asb.M(i13);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, null);
        asb.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = nd6.a0;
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
        addView(imageView, dve.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = b10.k(new StringBuilder(), ye7.t1(this.n).N2, "/");
        this.f = chat;
        rc0 rc0Var = this.d;
        rc0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + de2.K(chat, false));
        spannableStringBuilder.setSpan(new ibc("", (spb) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, rc0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public yoa getNameTextView() {
        return this.b;
    }

    public yoa getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = brb.p8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + brb.w0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                fd4.g(e, true);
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
        yoa yoaVar = this.c;
        if (yoaVar != null) {
            yoaVar.setLinkTextColor(brb.w0(null, brb.J6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
