package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class me1 extends c4 {
    public static final Parcelable.Creator<me1> CREATOR;
    public static final bve H = new bve(false);
    public static final o4f I = new o4f(0);
    public static final ke1 J;
    public final boolean E;
    public final bve F;
    public o4f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final c46 d;
    public final boolean e;
    public final ke1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new uq7(uq7.Z, uq7.a0, 10000L, null, xxe.a("smallIconDrawableResId"), xxe.a("stopLiveStreamDrawableResId"), xxe.a("pauseDrawableResId"), xxe.a("playDrawableResId"), xxe.a("skipNextDrawableResId"), xxe.a("skipPrevDrawableResId"), xxe.a("forwardDrawableResId"), xxe.a("forward10DrawableResId"), xxe.a("forward30DrawableResId"), xxe.a("rewindDrawableResId"), xxe.a("rewind10DrawableResId"), xxe.a("rewind30DrawableResId"), xxe.a("disconnectDrawableResId"), xxe.a("notificationImageSizeDimenResId"), xxe.a("castingToDeviceStringResId"), xxe.a("stopLiveStreamStringResId"), xxe.a("pauseStringResId"), xxe.a("playStringResId"), xxe.a("skipNextStringResId"), xxe.a("skipPrevStringResId"), xxe.a("forwardStringResId"), xxe.a("forward10StringResId"), xxe.a("forward30StringResId"), xxe.a("rewindStringResId"), xxe.a("rewind10StringResId"), xxe.a("rewind30StringResId"), xxe.a("disconnectStringResId"), null, false, false);
        J = new ke1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new c8f((byte) 7);
    }

    public me1(String str, ArrayList arrayList, boolean z, c46 c46Var, boolean z2, ke1 ke1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, bve bveVar, o4f o4fVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = c46Var == null ? new c46() : c46Var;
        this.e = z2;
        this.f = ke1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = bveVar;
        this.G = o4fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.k(parcel, 5, this.d, i);
        m1f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.k(parcel, 7, this.f, i);
        m1f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        m1f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        m1f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        m1f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        m1f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        m1f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        m1f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        m1f.q(parcel, 15, 4);
        parcel.writeInt(0);
        m1f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        m1f.k(parcel, 17, this.F, i);
        m1f.k(parcel, 18, this.G, i);
        m1f.s(parcel, r);
    }
}
