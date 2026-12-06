package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class re1 extends c4 {
    public static final Parcelable.Creator<re1> CREATOR;
    public static final d0f H = new d0f(false);
    public static final q9f I = new q9f(0);
    public static final pe1 J;
    public final boolean E;
    public final d0f F;
    public q9f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final r66 d;
    public final boolean e;
    public final pe1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new ev7(ev7.Z, ev7.a0, 10000L, null, g3f.a("smallIconDrawableResId"), g3f.a("stopLiveStreamDrawableResId"), g3f.a("pauseDrawableResId"), g3f.a("playDrawableResId"), g3f.a("skipNextDrawableResId"), g3f.a("skipPrevDrawableResId"), g3f.a("forwardDrawableResId"), g3f.a("forward10DrawableResId"), g3f.a("forward30DrawableResId"), g3f.a("rewindDrawableResId"), g3f.a("rewind10DrawableResId"), g3f.a("rewind30DrawableResId"), g3f.a("disconnectDrawableResId"), g3f.a("notificationImageSizeDimenResId"), g3f.a("castingToDeviceStringResId"), g3f.a("stopLiveStreamStringResId"), g3f.a("pauseStringResId"), g3f.a("playStringResId"), g3f.a("skipNextStringResId"), g3f.a("skipPrevStringResId"), g3f.a("forwardStringResId"), g3f.a("forward10StringResId"), g3f.a("forward30StringResId"), g3f.a("rewindStringResId"), g3f.a("rewind10StringResId"), g3f.a("rewind30StringResId"), g3f.a("disconnectStringResId"), null, false, false);
        J = new pe1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new fdf((byte) 7);
    }

    public re1(String str, ArrayList arrayList, boolean z, r66 r66Var, boolean z2, pe1 pe1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, d0f d0fVar, q9f q9fVar) {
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
        this.d = r66Var == null ? new r66() : r66Var;
        this.e = z2;
        this.f = pe1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = d0fVar;
        this.G = q9fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.k(parcel, 5, this.d, i);
        u6f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.k(parcel, 7, this.f, i);
        u6f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        u6f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        u6f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        u6f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        u6f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        u6f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        u6f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        u6f.q(parcel, 15, 4);
        parcel.writeInt(0);
        u6f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        u6f.k(parcel, 17, this.F, i);
        u6f.k(parcel, 18, this.G, i);
        u6f.s(parcel, r);
    }
}
