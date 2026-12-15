package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nb extends FrameLayout implements zxb {
    public final mf0 a;
    public final yva b;
    public final yva c;
    public final ad0 d;
    public final ImageView e;
    public TLRPC.Chat f;
    public boolean h;
    public final int n;
    public final yi2 r;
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
        this.n = ilc.t0;
        this.d = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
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
        addView(mf0Var, l3f.d(48, 48.0f, i8, f, 6.0f, f2, 6.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.r = yi2Var;
            yi2Var.b(-1, gyb.X5, gyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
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
            addView(yi2Var, l3f.d(24, 24.0f, i9, f8, 32.0f, f9, 0.0f));
        }
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        izb.W(yvaVar, gyb.A6, null);
        yvaVar.setTextSize(17);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yvaVar.setGravity(i3 | 48);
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
        addView(yvaVar, l3f.d(-1, 20.0f, i10, f10, 9.5f, f4, 0.0f));
        yva yvaVar2 = new yva(context);
        this.c = yvaVar2;
        yvaVar2.setTextSize(14);
        int i11 = gyb.s6;
        izb.W(yvaVar2, i11, null);
        yvaVar2.setLinkTextColor(gyb.v0(null, gyb.D6, false));
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yvaVar2.setGravity(i5 | 48);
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
        addView(yvaVar2, l3f.d(-1, 20.0f, i12, f5, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232281);
        imageView.setOnClickListener(onClickListener);
        int i13 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.v0(null, i13, false), 1, -1);
        ezb M = izb.M(i13);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, null);
        izb.s(imageView, i11, null, PorterDuff.Mode.MULTIPLY);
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
        addView(imageView, l3f.d(48, 48.0f, i14, f6, 6.0f, f7, 0.0f));
    }

    public final void a(TLRPC.Chat chat, boolean z) {
        String l = o40.l(new StringBuilder(), oj7.s1(this.n).P2, "/");
        this.f = chat;
        ad0 ad0Var = this.d;
        ad0Var.p(chat);
        this.b.l(chat.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l + bf2.K(chat, false));
        spannableStringBuilder.setSpan(new oic("", (zwb) null), l.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(chat, ad0Var);
        this.h = z;
    }

    public TLRPC.Chat getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public yva getNameTextView() {
        return this.b;
    }

    public yva getStatusTextView() {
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(i3 + 60), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = gyb.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + gyb.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                cg4.g(e, true);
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
        yva yvaVar = this.c;
        if (yvaVar != null) {
            yvaVar.setLinkTextColor(gyb.v0(null, gyb.D6, false));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
