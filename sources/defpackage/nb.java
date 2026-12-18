package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nb extends FrameLayout implements c6c {
    public final xf0 a;
    public final t3b b;
    public final t3b c;
    public final ld0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final ck2 r;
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
        this.n = ztc.w0;
        this.d = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z2 = on6.a0;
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
        addView(xf0Var, zdf.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            ck2 ck2Var = new ck2(21, null, context);
            this.r = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            boolean z3 = on6.a0;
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
            addView(ck2Var, zdf.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(17);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar.setGravity(i3 | 48);
        boolean z4 = on6.a0;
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
        addView(t3bVar, zdf.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(14);
        int i11 = j6c.s6;
        m7c.W(t3bVar2, i11, null);
        t3bVar2.setLinkTextColor(j6c.v0(null, j6c.D6, false));
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        t3bVar2.setGravity(i5 | 48);
        boolean z5 = on6.a0;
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
        addView(t3bVar2, zdf.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232285);
        imageView.setOnClickListener(onClickListener);
        int i13 = j6c.c6;
        w2a c0 = j6c.c0(j6c.v0(null, i13, false), 1, -1);
        i7c M = m7c.M(i13);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, null);
        m7c.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = on6.a0;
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
        addView(imageView, zdf.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String k = y40.k(new StringBuilder(), ep7.s1(this.n).S2, "/");
        this.f = chat;
        ld0 ld0Var = this.d;
        ld0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + dg2.K(chat, false));
        spannableStringBuilder.setSpan(new drc("", (a5c) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, ld0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public t3b getNameTextView() {
        return this.b;
    }

    public t3b getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = j6c.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + j6c.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                pj4.g(e, true);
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
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            t3bVar.setLinkTextColor(j6c.v0(null, j6c.D6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
