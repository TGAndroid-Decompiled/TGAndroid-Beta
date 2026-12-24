package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ve1 extends c4 {
    public static final Parcelable.Creator<ve1> CREATOR;
    public static final e6f H = new e6f(false);
    public static final rff I = new rff(0);
    public static final te1 J;
    public final boolean E;
    public final e6f F;
    public rff G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final j96 d;
    public final boolean e;
    public final te1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new dy7(dy7.Z, dy7.a0, 10000L, null, h9f.a("smallIconDrawableResId"), h9f.a("stopLiveStreamDrawableResId"), h9f.a("pauseDrawableResId"), h9f.a("playDrawableResId"), h9f.a("skipNextDrawableResId"), h9f.a("skipPrevDrawableResId"), h9f.a("forwardDrawableResId"), h9f.a("forward10DrawableResId"), h9f.a("forward30DrawableResId"), h9f.a("rewindDrawableResId"), h9f.a("rewind10DrawableResId"), h9f.a("rewind30DrawableResId"), h9f.a("disconnectDrawableResId"), h9f.a("notificationImageSizeDimenResId"), h9f.a("castingToDeviceStringResId"), h9f.a("stopLiveStreamStringResId"), h9f.a("pauseStringResId"), h9f.a("playStringResId"), h9f.a("skipNextStringResId"), h9f.a("skipPrevStringResId"), h9f.a("forwardStringResId"), h9f.a("forward10StringResId"), h9f.a("forward30StringResId"), h9f.a("rewindStringResId"), h9f.a("rewind10StringResId"), h9f.a("rewind30StringResId"), h9f.a("disconnectStringResId"), null, false, false);
        J = new te1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new fjf((byte) 7);
    }

    public ve1(String str, ArrayList arrayList, boolean z, j96 j96Var, boolean z2, te1 te1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, e6f e6fVar, rff rffVar) {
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
        this.d = j96Var == null ? new j96() : j96Var;
        this.e = z2;
        this.f = te1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = e6fVar;
        this.G = rffVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        vcf.k(parcel, 5, this.d, i);
        vcf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        vcf.k(parcel, 7, this.f, i);
        vcf.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        vcf.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        vcf.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        vcf.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        vcf.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        vcf.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        vcf.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        vcf.q(parcel, 15, 4);
        parcel.writeInt(0);
        vcf.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        vcf.k(parcel, 17, this.F, i);
        vcf.k(parcel, 18, this.G, i);
        vcf.s(parcel, r);
    }
}
