package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class od2 {
    public final boolean a;
    public final ImageReceiver b;
    public final zc0 c;
    public final RectF d;
    public final e61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public pg0 k;
    public int l;
    public pg6 m;
    public boolean n;
    public final float[] o;

    public od2(td2 td2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(td2Var);
        this.b = imageReceiver;
        this.c = new zc0((ewb) null);
        this.d = new RectF();
        this.e = new e61(td2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(am.M(16.0f) / 2);
        if (td2Var.N0) {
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
        int M2 = i - am.M(22.0f);
        this.j = am.M(16.0f);
        StaticLayout Z2 = td2.Z2(M2, td2.Wd, str);
        this.f = Z2;
        if (Z2 != null) {
            int M3 = am.M(4.0f) + td2.P1(Z2);
            M2 -= M3;
            this.j = gp9.w(6.0f, M3, this.j);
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
            zc0 zc0Var = this.c;
            zc0Var.o(tLObject);
            imageReceiver.U(tLObject, zc0Var, null);
            M2 -= am.M(21.0f);
            int i5 = this.j;
            if (this.f == null) {
                i3 = am.M(6.0f);
            } else {
                i3 = 0;
            }
            this.j = gp9.w(21.0f, i3, i5);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder Q3 = td2.Q3(charSequence2);
        int i6 = i / 2;
        if (Q3 == null) {
            M = 0;
        } else {
            M = am.M(4.0f) + Math.min(i6, (int) Math.ceil(td2.Xd.measureText(Q3, 0, Q3.length())));
        }
        StaticLayout Z22 = td2.Z2(M2 - M, textPaint, charSequence);
        this.g = Z22;
        if (Z22 != null) {
            int M4 = am.M(4.0f) + td2.P1(Z22);
            M2 -= M4;
            int i7 = this.j;
            if (this.f == null && !this.i) {
                i2 = am.M(6.0f);
            } else {
                i2 = 0;
            }
            this.j = i2 + M4 + i7;
        }
        if (M2 > am.M(24.0f)) {
            staticLayout = td2.Z2(Math.min(i6, M2), td2.Xd, Q3);
        }
        this.h = staticLayout;
        if (staticLayout != null) {
            int i8 = this.j;
            if (this.f == null && !this.i && this.g == null) {
                i4 = am.M(6.0f);
            }
            this.j = td2.P1(this.h) + i4 + i8;
        } else if (this.g == null && this.f == null) {
        } else {
            this.j -= am.M(4.0f);
        }
    }
}
