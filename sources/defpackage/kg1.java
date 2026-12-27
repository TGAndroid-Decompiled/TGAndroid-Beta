package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class kg1 extends c4 {
    public static final Parcelable.Creator<kg1> CREATOR;
    public static final vyg K = new vyg(false);
    public static final i8h L = new i8h(0);
    public static final ig1 M;
    public final boolean H;
    public final vyg I;
    public i8h J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final cf6 d;
    public final boolean e;
    public final ig1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new k48(k48.c0, k48.d0, 10000L, null, q2h.a("smallIconDrawableResId"), q2h.a("stopLiveStreamDrawableResId"), q2h.a("pauseDrawableResId"), q2h.a("playDrawableResId"), q2h.a("skipNextDrawableResId"), q2h.a("skipPrevDrawableResId"), q2h.a("forwardDrawableResId"), q2h.a("forward10DrawableResId"), q2h.a("forward30DrawableResId"), q2h.a("rewindDrawableResId"), q2h.a("rewind10DrawableResId"), q2h.a("rewind30DrawableResId"), q2h.a("disconnectDrawableResId"), q2h.a("notificationImageSizeDimenResId"), q2h.a("castingToDeviceStringResId"), q2h.a("stopLiveStreamStringResId"), q2h.a("pauseStringResId"), q2h.a("playStringResId"), q2h.a("skipNextStringResId"), q2h.a("skipPrevStringResId"), q2h.a("forwardStringResId"), q2h.a("forward10StringResId"), q2h.a("forward30StringResId"), q2h.a("rewindStringResId"), q2h.a("rewind10StringResId"), q2h.a("rewind30StringResId"), q2h.a("disconnectStringResId"), null, false, false);
        M = new ig1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new vbh((byte) 7);
    }

    public kg1(String str, ArrayList arrayList, boolean z, cf6 cf6Var, boolean z2, ig1 ig1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, vyg vygVar, i8h i8hVar) {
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
        this.d = cf6Var == null ? new cf6() : cf6Var;
        this.e = z2;
        this.f = ig1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = vygVar;
        this.J = i8hVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.k(parcel, 5, this.d, i);
        g6h.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        g6h.k(parcel, 7, this.f, i);
        g6h.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        g6h.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        g6h.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        g6h.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        g6h.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        g6h.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        g6h.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        g6h.q(parcel, 15, 4);
        parcel.writeInt(0);
        g6h.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        g6h.k(parcel, 17, this.I, i);
        g6h.k(parcel, 18, this.J, i);
        g6h.s(parcel, r);
    }
}
