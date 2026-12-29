package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class cf1 extends c4 {
    public static final Parcelable.Creator<cf1> CREATOR;
    public static final wsh K = new wsh(false);
    public static final j2i L = new j2i(0);
    public static final af1 M;
    public final boolean H;
    public final wsh I;
    public j2i J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final e96 d;
    public final boolean e;
    public final af1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new ky7(ky7.c0, ky7.d0, 10000L, null, bxh.a("smallIconDrawableResId"), bxh.a("stopLiveStreamDrawableResId"), bxh.a("pauseDrawableResId"), bxh.a("playDrawableResId"), bxh.a("skipNextDrawableResId"), bxh.a("skipPrevDrawableResId"), bxh.a("forwardDrawableResId"), bxh.a("forward10DrawableResId"), bxh.a("forward30DrawableResId"), bxh.a("rewindDrawableResId"), bxh.a("rewind10DrawableResId"), bxh.a("rewind30DrawableResId"), bxh.a("disconnectDrawableResId"), bxh.a("notificationImageSizeDimenResId"), bxh.a("castingToDeviceStringResId"), bxh.a("stopLiveStreamStringResId"), bxh.a("pauseStringResId"), bxh.a("playStringResId"), bxh.a("skipNextStringResId"), bxh.a("skipPrevStringResId"), bxh.a("forwardStringResId"), bxh.a("forward10StringResId"), bxh.a("forward30StringResId"), bxh.a("rewindStringResId"), bxh.a("rewind10StringResId"), bxh.a("rewind30StringResId"), bxh.a("disconnectStringResId"), null, false, false);
        M = new af1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new w5i((byte) 7);
    }

    public cf1(String str, ArrayList arrayList, boolean z, e96 e96Var, boolean z2, af1 af1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, wsh wshVar, j2i j2iVar) {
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
        this.d = e96Var == null ? new e96() : e96Var;
        this.e = z2;
        this.f = af1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = wshVar;
        this.J = j2iVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.k(parcel, 5, this.d, i);
        n0i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.k(parcel, 7, this.f, i);
        n0i.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        n0i.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        n0i.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        n0i.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        n0i.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        n0i.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        n0i.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        n0i.q(parcel, 15, 4);
        parcel.writeInt(0);
        n0i.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        n0i.k(parcel, 17, this.I, i);
        n0i.k(parcel, 18, this.J, i);
        n0i.s(parcel, r);
    }
}
