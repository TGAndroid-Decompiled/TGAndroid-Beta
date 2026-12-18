package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class qf1 extends c4 {
    public static final Parcelable.Creator<qf1> CREATOR;
    public static final cdf K = new cdf(false);
    public static final omf L = new omf(0);
    public static final of1 M;
    public final boolean H;
    public final cdf I;
    public omf J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final be6 d;
    public final boolean e;
    public final of1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new b38(b38.c0, b38.d0, 10000L, null, tgf.a("smallIconDrawableResId"), tgf.a("stopLiveStreamDrawableResId"), tgf.a("pauseDrawableResId"), tgf.a("playDrawableResId"), tgf.a("skipNextDrawableResId"), tgf.a("skipPrevDrawableResId"), tgf.a("forwardDrawableResId"), tgf.a("forward10DrawableResId"), tgf.a("forward30DrawableResId"), tgf.a("rewindDrawableResId"), tgf.a("rewind10DrawableResId"), tgf.a("rewind30DrawableResId"), tgf.a("disconnectDrawableResId"), tgf.a("notificationImageSizeDimenResId"), tgf.a("castingToDeviceStringResId"), tgf.a("stopLiveStreamStringResId"), tgf.a("pauseStringResId"), tgf.a("playStringResId"), tgf.a("skipNextStringResId"), tgf.a("skipPrevStringResId"), tgf.a("forwardStringResId"), tgf.a("forward10StringResId"), tgf.a("forward30StringResId"), tgf.a("rewindStringResId"), tgf.a("rewind10StringResId"), tgf.a("rewind30StringResId"), tgf.a("disconnectStringResId"), null, false, false);
        M = new of1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new cqf((byte) 7);
    }

    public qf1(String str, ArrayList arrayList, boolean z, be6 be6Var, boolean z2, of1 of1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, cdf cdfVar, omf omfVar) {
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
        this.d = be6Var == null ? new be6() : be6Var;
        this.e = z2;
        this.f = of1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = cdfVar;
        this.J = omfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.k(parcel, 5, this.d, i);
        hkf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.k(parcel, 7, this.f, i);
        hkf.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        hkf.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        hkf.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        hkf.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        hkf.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        hkf.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        hkf.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        hkf.q(parcel, 15, 4);
        parcel.writeInt(0);
        hkf.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        hkf.k(parcel, 17, this.I, i);
        hkf.k(parcel, 18, this.J, i);
        hkf.s(parcel, r);
    }
}
