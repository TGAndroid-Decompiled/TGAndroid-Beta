package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sd2 {
    public final boolean a;
    public final ImageReceiver b;
    public final ad0 c;
    public final RectF d;
    public final b61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public StaticLayout i;
    public int j;
    public int[] k;
    public int[] l;
    public boolean m;
    public int n;
    public int o;
    public tx9 p;
    public int q;
    public ci6 r;
    public boolean s;
    public final float[] t;
    public final yd2 u;

    public sd2(yd2 yd2Var, boolean z) {
        this.u = yd2Var;
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.b = imageReceiver;
        this.c = new ad0((k0c) null);
        this.d = new RectF();
        this.e = new b61(yd2Var);
        this.t = new float[8];
        this.a = z;
        imageReceiver.o0(bm.M(16.0f) / 2);
        if (yd2Var.O0) {
            imageReceiver.H();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i, boolean z) {
        int M;
        int P1;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        int min;
        int i2;
        int i3;
        int i4;
        int i5;
        StaticLayout staticLayout;
        int i6;
        StaticLayout staticLayout2;
        int i7;
        int i8;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (z) {
            M = 0;
        } else {
            M = bm.M(22.0f);
        }
        int i9 = i - M;
        int i10 = i - i9;
        this.o = bm.M(16.0f);
        StaticLayout h3 = yd2.h3(i9, yd2.we, str);
        this.f = h3;
        if (h3 != null) {
            int M2 = bm.M(4.0f) + yd2.O1(h3);
            i9 -= M2;
            this.o = nu9.w(6.0f, M2, this.o);
        }
        yd2 yd2Var = this.u;
        boolean z4 = this.a;
        if (z4) {
            P1 = 0;
        } else {
            P1 = yd2Var.P1(tLObject);
        }
        this.n = P1;
        if (z4 && tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null) : !((userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m = z2;
        ImageReceiver imageReceiver = this.b;
        if (z2) {
            ad0 ad0Var = this.c;
            ad0Var.o(tLObject);
            imageReceiver.S(tLObject, ad0Var, null);
            i9 -= bm.M(21.0f);
            int i11 = this.o;
            if (this.f == null) {
                i8 = bm.M(6.0f);
            } else {
                i8 = 0;
            }
            this.o = nu9.w(21.0f, i8, i11);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder d4 = yd2.d4(charSequence2);
        int i12 = i / 2;
        if (d4 == null) {
            f = 6.0f;
            f2 = 4.0f;
            z3 = z4;
            min = 0;
        } else {
            f = 6.0f;
            f2 = 4.0f;
            z3 = z4;
            min = Math.min(i12, (int) Math.ceil(yd2.xe.measureText(d4, 0, d4.length())));
        }
        xd2 xd2Var = yd2Var.N6;
        if (xd2Var == null && !z3) {
            i2 = (int) (i * 0.3f);
        } else {
            i2 = Integer.MAX_VALUE;
        }
        if (d4 == null) {
            min = 0;
        } else if (!z3 && xd2Var == null) {
            min = Math.min(min, bm.M(48.0f));
        }
        if (!z3 && spannableStringBuilder != null && spannableStringBuilder.length() > 14) {
            int i13 = 13;
            if (Character.isLowSurrogate(spannableStringBuilder.charAt(13)) && Character.isHighSurrogate(spannableStringBuilder.charAt(12))) {
                i13 = 12;
            }
            if (spannableStringBuilder instanceof Spanned) {
                Spanned spanned = (Spanned) spannableStringBuilder;
                Object[] spans = spanned.getSpans(0, spannableStringBuilder.length(), Object.class);
                int length = spans.length;
                int i14 = 0;
                while (i14 < length) {
                    Object obj = spans[i14];
                    int i15 = i9;
                    int spanStart = spanned.getSpanStart(obj);
                    int spanEnd = spanned.getSpanEnd(obj);
                    if (spanStart < i13 && spanEnd > i13) {
                        i13 = spanStart;
                    }
                    i14++;
                    i9 = i15;
                }
            }
            i3 = i9;
            while (true) {
                if (i13 > 0) {
                    if (Character.isWhitespace(spannableStringBuilder.charAt(i13 - 1))) {
                        i13--;
                    } else {
                        spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, i13)).append((char) 8230);
                        break;
                    }
                } else {
                    break;
                }
            }
        } else {
            i3 = i9;
        }
        if (d4 != null) {
            i4 = bm.M(f2) + min;
        } else {
            i4 = 0;
        }
        StaticLayout h32 = yd2.h3(Math.min(i2, i3 - i4), textPaint, spannableStringBuilder);
        this.g = h32;
        if (h32 != null) {
            int M3 = bm.M(f2) + yd2.O1(h32);
            i5 = i3 - M3;
            int i16 = this.o;
            if (this.f == null && !this.m) {
                i7 = bm.M(f);
            } else {
                i7 = 0;
            }
            this.o = i7 + M3 + i16;
        } else {
            i5 = i3;
        }
        this.i = null;
        this.j = 0;
        if (!z3 && yd2Var.N6 == null && d4 != null && this.g != null && i5 > bm.M(24.0f)) {
            int M4 = bm.M(f2) + yd2.O1(this.g) + i5;
            int e = j47.e(f2, yd2.O1(this.g), 1);
            this.j = e;
            this.k = new int[]{e, 0};
            int[] iArr = {0, Math.max(0, Math.min(j47.x(16.0f, bm.M(60.0f), i10), M4 / 2))};
            this.l = iArr;
            StaticLayout x = yd2.x(d4, yd2.xe, M4, this.k, iArr);
            this.h = x;
            if (x.getLineCount() > 1) {
                this.i = this.h;
            }
        } else {
            if (i5 > bm.M(24.0f)) {
                TextPaint textPaint2 = yd2.xe;
                if (yd2Var.N6 == null) {
                    i5 = Math.min(i12, i5);
                }
                staticLayout = yd2.h3(i5, textPaint2, d4);
            } else {
                staticLayout = null;
            }
            this.h = staticLayout;
        }
        if (this.h != null) {
            int i17 = this.o;
            if (this.f == null && !this.m && this.g == null) {
                i6 = bm.M(f);
            } else {
                i6 = 0;
            }
            int i18 = i17 + i6;
            int i19 = this.j;
            StaticLayout staticLayout3 = this.h;
            if (i19 > 0) {
                int ceil = ((int) Math.ceil(staticLayout3.getLineWidth(0))) + i18;
                this.o = ceil;
                if (this.i != null) {
                    this.o = Math.max(ceil, (i18 - this.j) + ((int) Math.ceil(staticLayout2.getLineWidth(1))));
                    return;
                }
                return;
            }
            this.o = yd2.O1(staticLayout3) + i18;
        } else if (this.g == null && this.f == null) {
        } else {
            this.o -= bm.M(4.0f);
        }
    }
}
