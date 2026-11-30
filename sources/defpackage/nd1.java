package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class nd1 extends c4 {
    public static final Parcelable.Creator<nd1> CREATOR;
    public static final iwe H = new iwe(false);
    public static final u5f I = new u5f(0);
    public static final ld1 J;
    public final boolean E;
    public final iwe F;
    public u5f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final k46 d;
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
        new rr7(rr7.Z, rr7.a0, 10000L, null, hze.a("smallIconDrawableResId"), hze.a("stopLiveStreamDrawableResId"), hze.a("pauseDrawableResId"), hze.a("playDrawableResId"), hze.a("skipNextDrawableResId"), hze.a("skipPrevDrawableResId"), hze.a("forwardDrawableResId"), hze.a("forward10DrawableResId"), hze.a("forward30DrawableResId"), hze.a("rewindDrawableResId"), hze.a("rewind10DrawableResId"), hze.a("rewind30DrawableResId"), hze.a("disconnectDrawableResId"), hze.a("notificationImageSizeDimenResId"), hze.a("castingToDeviceStringResId"), hze.a("stopLiveStreamStringResId"), hze.a("pauseStringResId"), hze.a("playStringResId"), hze.a("skipNextStringResId"), hze.a("skipPrevStringResId"), hze.a("forwardStringResId"), hze.a("forward10StringResId"), hze.a("forward30StringResId"), hze.a("rewindStringResId"), hze.a("rewind10StringResId"), hze.a("rewind30StringResId"), hze.a("disconnectStringResId"), null, false, false);
        J = new ld1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new i9f((byte) 7);
    }

    public nd1(String str, ArrayList arrayList, boolean z, k46 k46Var, boolean z2, ld1 ld1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, iwe iweVar, u5f u5fVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = k46Var == null ? new k46() : k46Var;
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
        this.F = iweVar;
        this.G = u5fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.k(parcel, 5, this.d, i);
        u2f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u2f.k(parcel, 7, this.f, i);
        u2f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        u2f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        u2f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        u2f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        u2f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        u2f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        u2f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        u2f.q(parcel, 15, 4);
        parcel.writeInt(0);
        u2f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        u2f.k(parcel, 17, this.F, i);
        u2f.k(parcel, 18, this.G, i);
        u2f.s(parcel, r);
    }
}
