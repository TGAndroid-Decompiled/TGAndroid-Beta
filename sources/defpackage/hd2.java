package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hd2 {
    public final boolean a;
    public final ImageReceiver b;
    public final pc0 c;
    public final RectF d;
    public final u51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public fg0 k;
    public int l;
    public we6 m;
    public boolean n;
    public final float[] o;

    public hd2(md2 md2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(md2Var);
        this.b = imageReceiver;
        this.c = new pc0((stb) null);
        this.d = new RectF();
        this.e = new u51(md2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(pl.M(16.0f) / 2);
        if (md2Var.O0) {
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
        int M2 = i - pl.M(22.0f);
        this.j = pl.M(16.0f);
        StaticLayout X2 = md2.X2(M2, md2.Nd, str);
        this.f = X2;
        if (X2 != null) {
            int M3 = pl.M(4.0f) + md2.N1(X2);
            M2 -= M3;
            this.j = ep9.v(6.0f, M3, this.j);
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
            pc0 pc0Var = this.c;
            pc0Var.o(tLObject);
            imageReceiver.U(tLObject, pc0Var, null);
            M2 -= pl.M(21.0f);
            int i5 = this.j;
            if (this.f == null) {
                i3 = pl.M(6.0f);
            } else {
                i3 = 0;
            }
            this.j = ep9.v(21.0f, i3, i5);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder P3 = md2.P3(charSequence2);
        int i6 = i / 2;
        if (P3 == null) {
            M = 0;
        } else {
            M = pl.M(4.0f) + Math.min(i6, (int) Math.ceil(md2.Od.measureText(P3, 0, P3.length())));
        }
        StaticLayout X22 = md2.X2(M2 - M, textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M4 = pl.M(4.0f) + md2.N1(X22);
            M2 -= M4;
            int i7 = this.j;
            if (this.f == null && !this.i) {
                i2 = pl.M(6.0f);
            } else {
                i2 = 0;
            }
            this.j = i2 + M4 + i7;
        }
        if (M2 > pl.M(24.0f)) {
            staticLayout = md2.X2(Math.min(i6, M2), md2.Od, P3);
        }
        this.h = staticLayout;
        if (staticLayout != null) {
            int i8 = this.j;
            if (this.f == null && !this.i && this.g == null) {
                i4 = pl.M(6.0f);
            }
            this.j = md2.N1(this.h) + i4 + i8;
        } else if (this.g == null && this.f == null) {
        } else {
            this.j -= pl.M(4.0f);
        }
    }
}
