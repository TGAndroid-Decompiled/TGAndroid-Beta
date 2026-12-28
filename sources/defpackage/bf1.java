package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class bf1 extends c4 {
    public static final Parcelable.Creator<bf1> CREATOR;
    public static final cph K = new cph(false);
    public static final pyh L = new pyh(0);
    public static final ze1 M;
    public final boolean H;
    public final cph I;
    public pyh J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final a96 d;
    public final boolean e;
    public final ze1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new ex7(ex7.c0, ex7.d0, 10000L, null, ith.a("smallIconDrawableResId"), ith.a("stopLiveStreamDrawableResId"), ith.a("pauseDrawableResId"), ith.a("playDrawableResId"), ith.a("skipNextDrawableResId"), ith.a("skipPrevDrawableResId"), ith.a("forwardDrawableResId"), ith.a("forward10DrawableResId"), ith.a("forward30DrawableResId"), ith.a("rewindDrawableResId"), ith.a("rewind10DrawableResId"), ith.a("rewind30DrawableResId"), ith.a("disconnectDrawableResId"), ith.a("notificationImageSizeDimenResId"), ith.a("castingToDeviceStringResId"), ith.a("stopLiveStreamStringResId"), ith.a("pauseStringResId"), ith.a("playStringResId"), ith.a("skipNextStringResId"), ith.a("skipPrevStringResId"), ith.a("forwardStringResId"), ith.a("forward10StringResId"), ith.a("forward30StringResId"), ith.a("rewindStringResId"), ith.a("rewind10StringResId"), ith.a("rewind30StringResId"), ith.a("disconnectStringResId"), null, false, false);
        M = new ze1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new d2i((byte) 7);
    }

    public bf1(String str, ArrayList arrayList, boolean z, a96 a96Var, boolean z2, ze1 ze1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, cph cphVar, pyh pyhVar) {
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
        this.d = a96Var == null ? new a96() : a96Var;
        this.e = z2;
        this.f = ze1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = cphVar;
        this.J = pyhVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.k(parcel, 5, this.d, i);
        wwh.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        wwh.k(parcel, 7, this.f, i);
        wwh.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        wwh.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        wwh.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        wwh.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        wwh.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        wwh.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        wwh.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        wwh.q(parcel, 15, 4);
        parcel.writeInt(0);
        wwh.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        wwh.k(parcel, 17, this.I, i);
        wwh.k(parcel, 18, this.J, i);
        wwh.s(parcel, r);
    }
}
