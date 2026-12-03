package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class me1 extends c4 {
    public static final Parcelable.Creator<me1> CREATOR;
    public static final iye H = new iye(false);
    public static final v7f I = new v7f(0);
    public static final ke1 J;
    public final boolean E;
    public final iye F;
    public v7f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final d66 d;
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
        new kt7(kt7.Z, kt7.a0, 10000L, null, i1f.a("smallIconDrawableResId"), i1f.a("stopLiveStreamDrawableResId"), i1f.a("pauseDrawableResId"), i1f.a("playDrawableResId"), i1f.a("skipNextDrawableResId"), i1f.a("skipPrevDrawableResId"), i1f.a("forwardDrawableResId"), i1f.a("forward10DrawableResId"), i1f.a("forward30DrawableResId"), i1f.a("rewindDrawableResId"), i1f.a("rewind10DrawableResId"), i1f.a("rewind30DrawableResId"), i1f.a("disconnectDrawableResId"), i1f.a("notificationImageSizeDimenResId"), i1f.a("castingToDeviceStringResId"), i1f.a("stopLiveStreamStringResId"), i1f.a("pauseStringResId"), i1f.a("playStringResId"), i1f.a("skipNextStringResId"), i1f.a("skipPrevStringResId"), i1f.a("forwardStringResId"), i1f.a("forward10StringResId"), i1f.a("forward30StringResId"), i1f.a("rewindStringResId"), i1f.a("rewind10StringResId"), i1f.a("rewind30StringResId"), i1f.a("disconnectStringResId"), null, false, false);
        J = new ke1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new kbf((byte) 7);
    }

    public me1(String str, ArrayList arrayList, boolean z, d66 d66Var, boolean z2, ke1 ke1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, iye iyeVar, v7f v7fVar) {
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
        this.d = d66Var == null ? new d66() : d66Var;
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
        this.F = iyeVar;
        this.G = v7fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.k(parcel, 5, this.d, i);
        v4f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        v4f.k(parcel, 7, this.f, i);
        v4f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        v4f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        v4f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        v4f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        v4f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        v4f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        v4f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        v4f.q(parcel, 15, 4);
        parcel.writeInt(0);
        v4f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        v4f.k(parcel, 17, this.F, i);
        v4f.k(parcel, 18, this.G, i);
        v4f.s(parcel, r);
    }
}
