package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class og1 extends c4 {
    public static final Parcelable.Creator<og1> CREATOR;
    public static final gef K = new gef(false);
    public static final snf L = new snf(0);
    public static final mg1 M;
    public final boolean H;
    public final gef I;
    public snf J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final hf6 d;
    public final boolean e;
    public final mg1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new b48(b48.c0, b48.d0, 10000L, null, bif.a("smallIconDrawableResId"), bif.a("stopLiveStreamDrawableResId"), bif.a("pauseDrawableResId"), bif.a("playDrawableResId"), bif.a("skipNextDrawableResId"), bif.a("skipPrevDrawableResId"), bif.a("forwardDrawableResId"), bif.a("forward10DrawableResId"), bif.a("forward30DrawableResId"), bif.a("rewindDrawableResId"), bif.a("rewind10DrawableResId"), bif.a("rewind30DrawableResId"), bif.a("disconnectDrawableResId"), bif.a("notificationImageSizeDimenResId"), bif.a("castingToDeviceStringResId"), bif.a("stopLiveStreamStringResId"), bif.a("pauseStringResId"), bif.a("playStringResId"), bif.a("skipNextStringResId"), bif.a("skipPrevStringResId"), bif.a("forwardStringResId"), bif.a("forward10StringResId"), bif.a("forward30StringResId"), bif.a("rewindStringResId"), bif.a("rewind10StringResId"), bif.a("rewind30StringResId"), bif.a("disconnectStringResId"), null, false, false);
        M = new mg1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new grf((byte) 7);
    }

    public og1(String str, ArrayList arrayList, boolean z, hf6 hf6Var, boolean z2, mg1 mg1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, gef gefVar, snf snfVar) {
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
        this.d = hf6Var == null ? new hf6() : hf6Var;
        this.e = z2;
        this.f = mg1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = gefVar;
        this.J = snfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.k(parcel, 5, this.d, i);
        nlf.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        nlf.k(parcel, 7, this.f, i);
        nlf.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        nlf.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        nlf.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        nlf.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        nlf.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        nlf.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        nlf.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        nlf.q(parcel, 15, 4);
        parcel.writeInt(0);
        nlf.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        nlf.k(parcel, 17, this.I, i);
        nlf.k(parcel, 18, this.J, i);
        nlf.s(parcel, r);
    }
}
