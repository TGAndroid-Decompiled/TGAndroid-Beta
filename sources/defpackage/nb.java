package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nb extends FrameLayout implements e8c {
    public final yg0 a;
    public final p5b b;
    public final p5b c;
    public final le0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final fl2 r;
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
        this.n = hwc.w0;
        this.d = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z2 = xo6.a0;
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
        addView(yg0Var, mgf.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            fl2 fl2Var = new fl2(21, null, context);
            this.r = fl2Var;
            fl2Var.b(-1, l8c.X5, l8c.e7);
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(3);
            boolean z3 = xo6.a0;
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
            addView(fl2Var, mgf.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(17);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        p5bVar.setGravity(i3 | 48);
        boolean z4 = xo6.a0;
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
        addView(p5bVar, mgf.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(14);
        int i11 = l8c.s6;
        n9c.W(p5bVar2, i11, null);
        p5bVar2.setLinkTextColor(l8c.v0(null, l8c.D6, false));
        if (xo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        p5bVar2.setGravity(i5 | 48);
        boolean z5 = xo6.a0;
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
        addView(p5bVar2, mgf.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232286);
        imageView.setOnClickListener(onClickListener);
        int i13 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i13, false), 1, -1);
        j9c M = n9c.M(i13);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, null);
        n9c.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = xo6.a0;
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
        addView(imageView, mgf.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = y50.k(new StringBuilder(), pq7.v1(this.n).S2, "/");
        this.f = chat;
        le0 le0Var = this.d;
        le0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + hh2.K(chat, false));
        spannableStringBuilder.setSpan(new ltc("", (c7c) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, le0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public p5b getNameTextView() {
        return this.b;
    }

    public p5b getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = l8c.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + l8c.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                tk4.g(e, true);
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
        p5b p5bVar = this.c;
        if (p5bVar != null) {
            p5bVar.setLinkTextColor(l8c.v0(null, l8c.D6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
