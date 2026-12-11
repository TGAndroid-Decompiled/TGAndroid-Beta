package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ve1 extends c4 {
    public static final Parcelable.Creator<ve1> CREATOR;
    public static final o0f H = new o0f(false);
    public static final baf I = new baf(0);
    public static final te1 J;
    public final boolean E;
    public final o0f F;
    public baf G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final w76 d;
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
        new xv7(xv7.Z, xv7.a0, 10000L, null, s3f.a("smallIconDrawableResId"), s3f.a("stopLiveStreamDrawableResId"), s3f.a("pauseDrawableResId"), s3f.a("playDrawableResId"), s3f.a("skipNextDrawableResId"), s3f.a("skipPrevDrawableResId"), s3f.a("forwardDrawableResId"), s3f.a("forward10DrawableResId"), s3f.a("forward30DrawableResId"), s3f.a("rewindDrawableResId"), s3f.a("rewind10DrawableResId"), s3f.a("rewind30DrawableResId"), s3f.a("disconnectDrawableResId"), s3f.a("notificationImageSizeDimenResId"), s3f.a("castingToDeviceStringResId"), s3f.a("stopLiveStreamStringResId"), s3f.a("pauseStringResId"), s3f.a("playStringResId"), s3f.a("skipNextStringResId"), s3f.a("skipPrevStringResId"), s3f.a("forwardStringResId"), s3f.a("forward10StringResId"), s3f.a("forward30StringResId"), s3f.a("rewindStringResId"), s3f.a("rewind10StringResId"), s3f.a("rewind30StringResId"), s3f.a("disconnectStringResId"), null, false, false);
        J = new te1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new qdf((byte) 7);
    }

    public ve1(String str, ArrayList arrayList, boolean z, w76 w76Var, boolean z2, te1 te1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, o0f o0fVar, baf bafVar) {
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
        this.d = w76Var == null ? new w76() : w76Var;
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
        this.F = o0fVar;
        this.G = bafVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.k(parcel, 5, this.d, i);
        i7f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        i7f.k(parcel, 7, this.f, i);
        i7f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        i7f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        i7f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        i7f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        i7f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        i7f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        i7f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        i7f.q(parcel, 15, 4);
        parcel.writeInt(0);
        i7f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        i7f.k(parcel, 17, this.F, i);
        i7f.k(parcel, 18, this.G, i);
        i7f.s(parcel, r);
    }
}
