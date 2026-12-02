package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class le1 extends c4 {
    public static final Parcelable.Creator<le1> CREATOR;
    public static final jye H = new jye(false);
    public static final w7f I = new w7f(0);
    public static final je1 J;
    public final boolean E;
    public final jye F;
    public w7f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final c66 d;
    public final boolean e;
    public final je1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new kt7(kt7.Z, kt7.a0, 10000L, null, j1f.a("smallIconDrawableResId"), j1f.a("stopLiveStreamDrawableResId"), j1f.a("pauseDrawableResId"), j1f.a("playDrawableResId"), j1f.a("skipNextDrawableResId"), j1f.a("skipPrevDrawableResId"), j1f.a("forwardDrawableResId"), j1f.a("forward10DrawableResId"), j1f.a("forward30DrawableResId"), j1f.a("rewindDrawableResId"), j1f.a("rewind10DrawableResId"), j1f.a("rewind30DrawableResId"), j1f.a("disconnectDrawableResId"), j1f.a("notificationImageSizeDimenResId"), j1f.a("castingToDeviceStringResId"), j1f.a("stopLiveStreamStringResId"), j1f.a("pauseStringResId"), j1f.a("playStringResId"), j1f.a("skipNextStringResId"), j1f.a("skipPrevStringResId"), j1f.a("forwardStringResId"), j1f.a("forward10StringResId"), j1f.a("forward30StringResId"), j1f.a("rewindStringResId"), j1f.a("rewind10StringResId"), j1f.a("rewind30StringResId"), j1f.a("disconnectStringResId"), null, false, false);
        J = new je1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new lbf((byte) 7);
    }

    public le1(String str, ArrayList arrayList, boolean z, c66 c66Var, boolean z2, je1 je1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, jye jyeVar, w7f w7fVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = c66Var == null ? new c66() : c66Var;
        this.e = z2;
        this.f = je1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = jyeVar;
        this.G = w7fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.k(parcel, 5, this.d, i);
        w4f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.k(parcel, 7, this.f, i);
        w4f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        w4f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        w4f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        w4f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        w4f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        w4f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        w4f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        w4f.q(parcel, 15, 4);
        parcel.writeInt(0);
        w4f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        w4f.k(parcel, 17, this.F, i);
        w4f.k(parcel, 18, this.G, i);
        w4f.s(parcel, r);
    }
}
