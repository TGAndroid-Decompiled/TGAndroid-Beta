package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ve1 extends c4 {
    public static final Parcelable.Creator<ve1> CREATOR;
    public static final d6f H = new d6f(false);
    public static final qff I = new qff(0);
    public static final te1 J;
    public final boolean E;
    public final d6f F;
    public qff G;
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
        new dy7(dy7.Z, dy7.a0, 10000L, null, g9f.a("smallIconDrawableResId"), g9f.a("stopLiveStreamDrawableResId"), g9f.a("pauseDrawableResId"), g9f.a("playDrawableResId"), g9f.a("skipNextDrawableResId"), g9f.a("skipPrevDrawableResId"), g9f.a("forwardDrawableResId"), g9f.a("forward10DrawableResId"), g9f.a("forward30DrawableResId"), g9f.a("rewindDrawableResId"), g9f.a("rewind10DrawableResId"), g9f.a("rewind30DrawableResId"), g9f.a("disconnectDrawableResId"), g9f.a("notificationImageSizeDimenResId"), g9f.a("castingToDeviceStringResId"), g9f.a("stopLiveStreamStringResId"), g9f.a("pauseStringResId"), g9f.a("playStringResId"), g9f.a("skipNextStringResId"), g9f.a("skipPrevStringResId"), g9f.a("forwardStringResId"), g9f.a("forward10StringResId"), g9f.a("forward30StringResId"), g9f.a("rewindStringResId"), g9f.a("rewind10StringResId"), g9f.a("rewind30StringResId"), g9f.a("disconnectStringResId"), null, false, false);
        J = new te1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new ejf((byte) 7);
    }

    public ve1(String str, ArrayList arrayList, boolean z, j96 j96Var, boolean z2, te1 te1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, d6f d6fVar, qff qffVar) {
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
        this.F = d6fVar;
        this.G = qffVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.k(parcel, 5, this.d, i);
        ucf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        ucf.k(parcel, 7, this.f, i);
        ucf.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        ucf.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        ucf.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        ucf.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        ucf.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        ucf.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        ucf.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        ucf.q(parcel, 15, 4);
        parcel.writeInt(0);
        ucf.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        ucf.k(parcel, 17, this.F, i);
        ucf.k(parcel, 18, this.G, i);
        ucf.s(parcel, r);
    }
}
