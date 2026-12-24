package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class qg1 extends c4 {
    public static final Parcelable.Creator<qg1> CREATOR;
    public static final pff K = new pff(false);
    public static final bpf L = new bpf(0);
    public static final og1 M;
    public final boolean H;
    public final pff I;
    public bpf J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final kf6 d;
    public final boolean e;
    public final og1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new p48(p48.c0, p48.d0, 10000L, null, gjf.a("smallIconDrawableResId"), gjf.a("stopLiveStreamDrawableResId"), gjf.a("pauseDrawableResId"), gjf.a("playDrawableResId"), gjf.a("skipNextDrawableResId"), gjf.a("skipPrevDrawableResId"), gjf.a("forwardDrawableResId"), gjf.a("forward10DrawableResId"), gjf.a("forward30DrawableResId"), gjf.a("rewindDrawableResId"), gjf.a("rewind10DrawableResId"), gjf.a("rewind30DrawableResId"), gjf.a("disconnectDrawableResId"), gjf.a("notificationImageSizeDimenResId"), gjf.a("castingToDeviceStringResId"), gjf.a("stopLiveStreamStringResId"), gjf.a("pauseStringResId"), gjf.a("playStringResId"), gjf.a("skipNextStringResId"), gjf.a("skipPrevStringResId"), gjf.a("forwardStringResId"), gjf.a("forward10StringResId"), gjf.a("forward30StringResId"), gjf.a("rewindStringResId"), gjf.a("rewind10StringResId"), gjf.a("rewind30StringResId"), gjf.a("disconnectStringResId"), null, false, false);
        M = new og1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new psf((byte) 7);
    }

    public qg1(String str, ArrayList arrayList, boolean z, kf6 kf6Var, boolean z2, og1 og1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, pff pffVar, bpf bpfVar) {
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
        this.d = kf6Var == null ? new kf6() : kf6Var;
        this.e = z2;
        this.f = og1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = pffVar;
        this.J = bpfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.k(parcel, 5, this.d, i);
        umf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.k(parcel, 7, this.f, i);
        umf.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        umf.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        umf.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        umf.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        umf.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        umf.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        umf.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        umf.q(parcel, 15, 4);
        parcel.writeInt(0);
        umf.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        umf.k(parcel, 17, this.I, i);
        umf.k(parcel, 18, this.J, i);
        umf.s(parcel, r);
    }
}
