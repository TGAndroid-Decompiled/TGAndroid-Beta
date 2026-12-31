package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ne1 extends e4 {
    public static final Parcelable.Creator<ne1> CREATOR;
    public static final k0i K = new k0i(false);
    public static final x9i L = new x9i(0);
    public static final le1 M;
    public final boolean H;
    public final k0i I;
    public x9i J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final t56 d;
    public final boolean e;
    public final le1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new cu7(cu7.c0, cu7.d0, 10000L, null, d5i.a("smallIconDrawableResId"), d5i.a("stopLiveStreamDrawableResId"), d5i.a("pauseDrawableResId"), d5i.a("playDrawableResId"), d5i.a("skipNextDrawableResId"), d5i.a("skipPrevDrawableResId"), d5i.a("forwardDrawableResId"), d5i.a("forward10DrawableResId"), d5i.a("forward30DrawableResId"), d5i.a("rewindDrawableResId"), d5i.a("rewind10DrawableResId"), d5i.a("rewind30DrawableResId"), d5i.a("disconnectDrawableResId"), d5i.a("notificationImageSizeDimenResId"), d5i.a("castingToDeviceStringResId"), d5i.a("stopLiveStreamStringResId"), d5i.a("pauseStringResId"), d5i.a("playStringResId"), d5i.a("skipNextStringResId"), d5i.a("skipPrevStringResId"), d5i.a("forwardStringResId"), d5i.a("forward10StringResId"), d5i.a("forward30StringResId"), d5i.a("rewindStringResId"), d5i.a("rewind10StringResId"), d5i.a("rewind30StringResId"), d5i.a("disconnectStringResId"), null, false, false);
        M = new le1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new kdi((byte) 7);
    }

    public ne1(String str, ArrayList arrayList, boolean z, t56 t56Var, boolean z2, le1 le1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, k0i k0iVar, x9i x9iVar) {
        int size;
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = t56Var == null ? new t56() : t56Var;
        this.e = z2;
        this.f = le1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = k0iVar;
        this.J = x9iVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.k(parcel, 5, this.d, i);
        o8i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o8i.k(parcel, 7, this.f, i);
        o8i.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        o8i.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        o8i.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        o8i.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        o8i.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        o8i.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        o8i.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        o8i.q(parcel, 15, 4);
        parcel.writeInt(0);
        o8i.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        o8i.k(parcel, 17, this.I, i);
        o8i.k(parcel, 18, this.J, i);
        o8i.s(parcel, r);
    }
}
