package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class nd1 extends c4 {
    public static final Parcelable.Creator<nd1> CREATOR;
    public static final pue H = new pue(false);
    public static final c4f I = new c4f(0);
    public static final ld1 J;
    public final boolean E;
    public final pue F;
    public c4f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final h36 d;
    public final boolean e;
    public final ld1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new kq7(kq7.Z, kq7.a0, 10000L, null, lxe.a("smallIconDrawableResId"), lxe.a("stopLiveStreamDrawableResId"), lxe.a("pauseDrawableResId"), lxe.a("playDrawableResId"), lxe.a("skipNextDrawableResId"), lxe.a("skipPrevDrawableResId"), lxe.a("forwardDrawableResId"), lxe.a("forward10DrawableResId"), lxe.a("forward30DrawableResId"), lxe.a("rewindDrawableResId"), lxe.a("rewind10DrawableResId"), lxe.a("rewind30DrawableResId"), lxe.a("disconnectDrawableResId"), lxe.a("notificationImageSizeDimenResId"), lxe.a("castingToDeviceStringResId"), lxe.a("stopLiveStreamStringResId"), lxe.a("pauseStringResId"), lxe.a("playStringResId"), lxe.a("skipNextStringResId"), lxe.a("skipPrevStringResId"), lxe.a("forwardStringResId"), lxe.a("forward10StringResId"), lxe.a("forward30StringResId"), lxe.a("rewindStringResId"), lxe.a("rewind10StringResId"), lxe.a("rewind30StringResId"), lxe.a("disconnectStringResId"), null, false, false);
        J = new ld1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new q7f((byte) 7);
    }

    public nd1(String str, ArrayList arrayList, boolean z, h36 h36Var, boolean z2, ld1 ld1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, pue pueVar, c4f c4fVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = h36Var == null ? new h36() : h36Var;
        this.e = z2;
        this.f = ld1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = pueVar;
        this.G = c4fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.k(parcel, 5, this.d, i);
        a1f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.k(parcel, 7, this.f, i);
        a1f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        a1f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        a1f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        a1f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        a1f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        a1f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        a1f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        a1f.q(parcel, 15, 4);
        parcel.writeInt(0);
        a1f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        a1f.k(parcel, 17, this.F, i);
        a1f.k(parcel, 18, this.G, i);
        a1f.s(parcel, r);
    }
}
