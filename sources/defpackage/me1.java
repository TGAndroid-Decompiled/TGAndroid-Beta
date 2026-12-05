package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class me1 extends c4 {
    public static final Parcelable.Creator<me1> CREATOR;
    public static final zze H = new zze(false);
    public static final l9f I = new l9f(0);
    public static final ke1 J;
    public final boolean E;
    public final zze F;
    public l9f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final m66 d;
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
        new xu7(xu7.Z, xu7.a0, 10000L, null, c3f.a("smallIconDrawableResId"), c3f.a("stopLiveStreamDrawableResId"), c3f.a("pauseDrawableResId"), c3f.a("playDrawableResId"), c3f.a("skipNextDrawableResId"), c3f.a("skipPrevDrawableResId"), c3f.a("forwardDrawableResId"), c3f.a("forward10DrawableResId"), c3f.a("forward30DrawableResId"), c3f.a("rewindDrawableResId"), c3f.a("rewind10DrawableResId"), c3f.a("rewind30DrawableResId"), c3f.a("disconnectDrawableResId"), c3f.a("notificationImageSizeDimenResId"), c3f.a("castingToDeviceStringResId"), c3f.a("stopLiveStreamStringResId"), c3f.a("pauseStringResId"), c3f.a("playStringResId"), c3f.a("skipNextStringResId"), c3f.a("skipPrevStringResId"), c3f.a("forwardStringResId"), c3f.a("forward10StringResId"), c3f.a("forward30StringResId"), c3f.a("rewindStringResId"), c3f.a("rewind10StringResId"), c3f.a("rewind30StringResId"), c3f.a("disconnectStringResId"), null, false, false);
        J = new ke1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new zcf((byte) 7);
    }

    public me1(String str, ArrayList arrayList, boolean z, m66 m66Var, boolean z2, ke1 ke1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, zze zzeVar, l9f l9fVar) {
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
        this.d = m66Var == null ? new m66() : m66Var;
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
        this.F = zzeVar;
        this.G = l9fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.k(parcel, 5, this.d, i);
        q6f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q6f.k(parcel, 7, this.f, i);
        q6f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        q6f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        q6f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        q6f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        q6f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        q6f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        q6f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        q6f.q(parcel, 15, 4);
        parcel.writeInt(0);
        q6f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        q6f.k(parcel, 17, this.F, i);
        q6f.k(parcel, 18, this.G, i);
        q6f.s(parcel, r);
    }
}
