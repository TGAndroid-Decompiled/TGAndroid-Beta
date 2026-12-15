package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class td2 {
    public final boolean a;
    public final ImageReceiver b;
    public final ad0 c;
    public final RectF d;
    public final e61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public tv9 k;
    public int l;
    public lh6 m;
    public boolean n;
    public final float[] o;
    public final yd2 p;

    public td2(yd2 yd2Var, boolean z) {
        this.p = yd2Var;
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.b = imageReceiver;
        this.c = new ad0((rxb) null);
        this.d = new RectF();
        this.e = new e61(yd2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(bm.M(16.0f) / 2);
        if (yd2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        boolean z;
        int M;
        int i2;
        int i3;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M2 = i - bm.M(22.0f);
        this.j = bm.M(16.0f);
        StaticLayout X2 = yd2.X2(M2, yd2.he, str);
        this.f = X2;
        if (X2 != null) {
            int M3 = bm.M(4.0f) + yd2.M1(X2);
            M2 -= M3;
            this.j = ms9.v(6.0f, M3, this.j);
        }
        int i4 = 0;
        if (tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null) : !((userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null))) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        StaticLayout staticLayout = null;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            ad0 ad0Var = this.c;
            ad0Var.o(tLObject);
            imageReceiver.U(tLObject, ad0Var, null);
            M2 -= bm.M(21.0f);
            int i5 = this.j;
            if (this.f == null) {
                i3 = bm.M(6.0f);
            } else {
                i3 = 0;
            }
            this.j = ms9.v(21.0f, i3, i5);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder S3 = yd2.S3(charSequence2);
        int i6 = i / 2;
        if (S3 == null) {
            M = 0;
        } else {
            M = bm.M(4.0f) + Math.min(i6, (int) Math.ceil(yd2.ie.measureText(S3, 0, S3.length())));
        }
        StaticLayout X22 = yd2.X2(M2 - M, textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M4 = bm.M(4.0f) + yd2.M1(X22);
            M2 -= M4;
            int i7 = this.j;
            if (this.f == null && !this.i) {
                i2 = bm.M(6.0f);
            } else {
                i2 = 0;
            }
            this.j = i2 + M4 + i7;
        }
        if (M2 > bm.M(24.0f)) {
            TextPaint textPaint2 = yd2.ie;
            if (this.p.N6 == null) {
                M2 = Math.min(i6, M2);
            }
            staticLayout = yd2.X2(M2, textPaint2, S3);
        }
        this.h = staticLayout;
        if (staticLayout != null) {
            int i8 = this.j;
            if (this.f == null && !this.i && this.g == null) {
                i4 = bm.M(6.0f);
            }
            this.j = yd2.M1(this.h) + i4 + i8;
        } else if (this.g == null && this.f == null) {
        } else {
            this.j -= bm.M(4.0f);
        }
    }
}
