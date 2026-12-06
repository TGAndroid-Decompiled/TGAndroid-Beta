package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ld2 {
    public final boolean a;
    public final ImageReceiver b;
    public final uc0 c;
    public final RectF d;
    public final z51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public kg0 k;
    public int l;
    public lf6 m;
    public boolean n;
    public final float[] o;

    public ld2(qd2 qd2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(qd2Var);
        this.b = imageReceiver;
        this.c = new uc0((nvb) null);
        this.d = new RectF();
        this.e = new z51(qd2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(ul.M(16.0f) / 2);
        if (qd2Var.N0) {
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
        int M2 = i - ul.M(22.0f);
        this.j = ul.M(16.0f);
        StaticLayout V2 = qd2.V2(M2, qd2.Ld, str);
        this.f = V2;
        if (V2 != null) {
            int M3 = ul.M(4.0f) + qd2.M1(V2);
            M2 -= M3;
            this.j = to9.w(6.0f, M3, this.j);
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
            uc0 uc0Var = this.c;
            uc0Var.o(tLObject);
            imageReceiver.U(tLObject, uc0Var, null);
            M2 -= ul.M(21.0f);
            int i5 = this.j;
            if (this.f == null) {
                i3 = ul.M(6.0f);
            } else {
                i3 = 0;
            }
            this.j = to9.w(21.0f, i3, i5);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder M32 = qd2.M3(charSequence2);
        int i6 = i / 2;
        if (M32 == null) {
            M = 0;
        } else {
            M = ul.M(4.0f) + Math.min(i6, (int) Math.ceil(qd2.Md.measureText(M32, 0, M32.length())));
        }
        StaticLayout V22 = qd2.V2(M2 - M, textPaint, charSequence);
        this.g = V22;
        if (V22 != null) {
            int M4 = ul.M(4.0f) + qd2.M1(V22);
            M2 -= M4;
            int i7 = this.j;
            if (this.f == null && !this.i) {
                i2 = ul.M(6.0f);
            } else {
                i2 = 0;
            }
            this.j = i2 + M4 + i7;
        }
        if (M2 > ul.M(24.0f)) {
            staticLayout = qd2.V2(Math.min(i6, M2), qd2.Md, M32);
        }
        this.h = staticLayout;
        if (staticLayout != null) {
            int i8 = this.j;
            if (this.f == null && !this.i && this.g == null) {
                i4 = ul.M(6.0f);
            }
            this.j = qd2.M1(this.h) + i4 + i8;
        } else if (this.g == null && this.f == null) {
        } else {
            this.j -= ul.M(4.0f);
        }
    }
}
