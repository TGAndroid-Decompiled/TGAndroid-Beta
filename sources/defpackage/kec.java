package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kec extends FrameLayout implements tw7, nb4, h0c {
    public final jec E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final aec K;
    public long L;
    public long M;
    public final mn0 N;
    public qm0 O;
    public qm0 P;
    public float Q;
    public float R;
    public eq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final mn0 a;
    public boolean a0;
    public final mn0 b;
    public int b0;
    public boolean c;
    public int c0;
    public boolean d;
    public Boolean d0;
    public final int e;
    public ValueAnimator e0;
    public final long f;
    public long f0;
    public boolean g0;
    public final k0c h;
    public vpc h0;
    public Runnable i0;
    public vpc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final zv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final ydc y;

    public kec(Activity activity, zv1 zv1Var, int i, long j, boolean z, k0c k0cVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, true);
        this.b = new mn0(1, this, a73Var, 380L, false);
        this.N = new mn0(0, new rdc(this), a73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = zv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = k0cVar;
        long j2 = -j;
        this.n = bf2.p0(pk7.u1(i).M0(Long.valueOf(j2)));
        boolean x = moc.x(pk7.u1(i).Z1(Long.valueOf(j)));
        this.r = x;
        this.w = !j47.v("topics_end_reached_", j2, znc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, n6f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, n6f.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        ydc ydcVar = new ydc(this, activity, i, new vpc(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                kec kecVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z11 = kecVar.r;
                        int i5 = kecVar.e;
                        pk7 u1 = pk7.u1(i5);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i5).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z12 = kecVar.n;
                        int i6 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (kecVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ykc) o40.h(1, arrayList)).z |= 8;
                                            }
                                            jmcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jmcVar.M();
                                        z5 = true;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z12) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        sbc sbcVar3 = sbcVar2;
                        if (z5) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ho4.g(((ykc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z14 = kecVar.n;
                        int i11 = kecVar.e;
                        pk7 u12 = pk7.u1(i11);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i11).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i11).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z15 = kecVar.r;
                        if (!z15) {
                            int i12 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (kecVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jmcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jmcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z8) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i15 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i16 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new rdc(this), new rdc(this), k0cVar);
        this.y = ydcVar;
        ydcVar.M1(new vpc(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                kec kecVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z11 = kecVar.r;
                        int i5 = kecVar.e;
                        pk7 u1 = pk7.u1(i5);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i5).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z12 = kecVar.n;
                        int i6 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (kecVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ykc) o40.h(1, arrayList)).z |= 8;
                                            }
                                            jmcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jmcVar.M();
                                        z5 = true;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z12) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        sbc sbcVar3 = sbcVar2;
                        if (z5) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ho4.g(((ykc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z14 = kecVar.n;
                        int i11 = kecVar.e;
                        pk7 u12 = pk7.u1(i11);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i11).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i11).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z15 = kecVar.r;
                        if (!z15) {
                            int i12 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (kecVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jmcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jmcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z8) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i15 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i16 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        ydcVar.setWillNotDraw(false);
        ydcVar.g3.r = false;
        ydcVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) ydcVar, (byte) 8);
        ydcVar.f3 = wh2Var;
        ydcVar.setLayoutManager(wh2Var);
        frameLayout2.addView(ydcVar, n6f.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        ydcVar.l(new zdc(this, (byte) 0));
        if (x) {
            jec jecVar = new jec(i, k0cVar, activity);
            this.E = jecVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jecVar.c(true, false, z2);
            jecVar.setOnClickListener(new View.OnClickListener(this) {
                public final kec b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.vdc.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(jecVar, n6f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        aec aecVar = new aec(activity, i, new vpc(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                kec kecVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z11 = kecVar.r;
                        int i5 = kecVar.e;
                        pk7 u1 = pk7.u1(i5);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i5).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z12 = kecVar.n;
                        int i6 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (kecVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ykc) o40.h(1, arrayList)).z |= 8;
                                            }
                                            jmcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jmcVar.M();
                                        z5 = true;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z12) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        sbc sbcVar3 = sbcVar2;
                        if (z5) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ho4.g(((ykc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z14 = kecVar.n;
                        int i11 = kecVar.e;
                        pk7 u12 = pk7.u1(i11);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i11).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i11).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z15 = kecVar.r;
                        if (!z15) {
                            int i12 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (kecVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jmcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jmcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z8) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i15 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i16 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new rdc(this), new rdc(this), k0cVar);
        this.K = aecVar;
        aecVar.M1(new vpc(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z7;
                boolean z8;
                int i4;
                long j5;
                long j6;
                long j7;
                boolean z9;
                boolean z10;
                byte b = r2;
                kec kecVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z11 = kecVar.r;
                        int i5 = kecVar.e;
                        pk7 u1 = pk7.u1(i5);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i5).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z12 = kecVar.n;
                        int i6 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (kecVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = m.get(i7);
                                int i8 = i7 + 1;
                                int i9 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z11) {
                                    z6 = z11;
                                    if (tL_forumTopic.id == 1) {
                                        size = i9;
                                        i7 = i8;
                                        z11 = z6;
                                    }
                                } else {
                                    z6 = z11;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ykc) o40.h(1, arrayList)).z |= 8;
                                            }
                                            jmcVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        jmcVar.M();
                                        z5 = true;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z12) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    M2.N(z7);
                                    arrayList.add(M2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        sbc sbcVar3 = sbcVar2;
                        if (z5) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ho4.g(((ykc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z14 = kecVar.n;
                        int i11 = kecVar.e;
                        pk7 u12 = pk7.u1(i11);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i11).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i11).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z15 = kecVar.r;
                        if (!z15) {
                            int i12 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (kecVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = m2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            jmcVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        jmcVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    M8.N(z9);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z8) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i15 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i16 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        aecVar.g3.r = false;
        aecVar.setClipToPadding(false);
        aecVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(aecVar, n6f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        aecVar.l(new zdc(this, (byte) 1));
        ImageView g = g(activity, 2131231896, new View.OnClickListener(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vdc.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231896, new View.OnClickListener(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vdc.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, n6f.e(44, 36, 51));
        viewGroup.addView(g2, n6f.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232371, new View.OnClickListener(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vdc.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232371, new View.OnClickListener(this) {
            public final kec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vdc.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, n6f.e(44, 36, 51));
        viewGroup.addView(g4, n6f.e(64, 48, 51));
        pk7.u1(i).j4.o(3, j2, false);
        SharedPreferences sharedPreferences = pk7.u1(i).a4;
        if (z && j47.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && j47.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.T = z3;
        if (z3) {
            i2 = 2131231898;
        } else {
            i2 = 2131231895;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.T) {
            i3 = 2131231896;
        } else {
            i3 = 2131231898;
        }
        g.setImageResource(i3);
        d(false);
        e();
        m();
        n();
    }

    public static ImageView g(Activity activity, int i, View.OnClickListener onClickListener) {
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setOnClickListener(onClickListener);
        bdf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = xw7.y5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            xw7.f(i3).b(this, i2);
            xw7.f(i3).b(this, 2);
            sbc sbcVar = pk7.u1(i3).j4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = sbcVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            sbcVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = pk7.u1(i3).j4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        xw7.f(i3).n(this, i2);
        xw7.f(i3).n(this, 2);
    }

    public final void a(boolean z) {
        float f;
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.W) {
                this.d0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.T = !this.T;
        }
        this.U = z;
        this.W = true;
        float f2 = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new wlb(this, (byte) 13));
        this.e0.addListener(new uma((byte) 8, this, z));
        this.e0.setInterpolator(bd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t6));
    }

    public final void b() {
        int i = p0c.t6;
        k0c k0cVar = this.h;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.xi, k0cVar);
        int f = fp2.f(1.0f - this.V, u0, u02);
        int f2 = fp2.f(this.V, u0, u02);
        boolean z = this.a0;
        this.a0 = true;
        ImageView imageView = this.H;
        if (imageView != null && (!z || f != this.b0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.b0 = f;
        ImageView imageView2 = this.I;
        if (imageView2 != null && (!z || f2 != this.c0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.c0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.J;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.Q + this.R);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        boolean z2;
        ArrayList m = pk7.u1(this.e).j4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.y5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pk7.w5;
            if ((intValue & 512) > 0) {
                pk7.u1(this.e).j4.z(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + bm.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + bm.M(50.0f)));
            this.P.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.J) {
            canvas.clipPath(this.O.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.P.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        int i;
        int i2;
        int i3;
        mn0 mn0Var = this.N;
        float f = mn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(bm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(bm.V1(0.4f, 1.0f, f));
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        int i5 = 8;
        if (i4 > 0) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(bm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(bm.V1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - mn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(bm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(bm.V1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(bm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(bm.V1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float V1 = bm.V1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.Y1(h(gec.c), bm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + bm.Y1(h(gec.a), -bm.M(43.0f), 0));
    }

    public gec getCurrentTabsPosition() {
        if (this.U) {
            return gec.b;
        }
        if (this.T) {
            return gec.c;
        }
        return gec.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(gec gecVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (gecVar == gec.b) {
            return this.V * f;
        }
        if ((gecVar == gec.a && !this.T) || (gecVar == gec.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                aec aecVar = this.K;
                if (i >= aecVar.getChildCount()) {
                    break;
                }
                ykc G = aecVar.g3.G(RecyclerView.U(aecVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                ydc ydcVar = this.y;
                if (i2 >= ydcVar.getChildCount()) {
                    break;
                }
                ykc G2 = ydcVar.g3.G(RecyclerView.U(ydcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        sbc sbcVar = pk7.u1(this.e).j4;
        long j = this.f;
        if (!sbcVar.f(-j)) {
            sbcVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            vpc vpcVar = this.j0;
            if (vpcVar != null) {
                vpcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        vpc vpcVar2 = this.h0;
        if (vpcVar2 != null) {
            vpcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        zv1 zv1Var;
        TLRPC.Chat chat2;
        final kec kecVar;
        kec kecVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final kec kecVar3;
        String M02;
        int i4;
        g16 g16Var;
        int i5 = this.e;
        final pk7 u1 = pk7.u1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            chat = u1.M0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i6 > 0) {
            user = u1.Z1(Long.valueOf(j));
        } else {
            user = null;
        }
        zv1 zv1Var2 = this.s;
        final g16 L = g16.L(zv1Var2, view);
        if (bf2.p0(chat)) {
            long n = qi3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            g16 g16Var2 = L;
            g16Var2.b(2131232106, wi6.M0(2131752045, null), new zb9(this, g16Var2, n, chat3, (byte) 17), false);
            long j2 = chat3.id;
            if (bf2.p0(chat3) && bf2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = pk7.u1(i5).M0(Long.valueOf(j2));
            TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(n));
            g16 g16Var3 = g16Var2;
            if (Z1 != null) {
                g16Var3 = g16Var2;
                if (bf2.w(2, M03)) {
                    g16Var2.b(2131232342, wi6.M0(2131753712, null), null, false);
                    c8 B = g16Var2.B();
                    B.setVisibility(8);
                    pk7 u12 = pk7.u1(i5);
                    jz5 jz5Var = new jz5(this, B, g16Var2, j2, Z1, M03, (byte) 3);
                    g16Var3 = g16Var2;
                    u12.K0(M03, Z1, jz5Var);
                }
            }
            kecVar3 = this;
            r15 = 1;
            g16Var = g16Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!bf2.y(15, chat4) && !moc.x(user)) {
                kecVar = this;
                zv1Var = zv1Var2;
                chat2 = chat4;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232427;
                    i2 = 2131751408;
                } else {
                    i = 2131232307;
                    i2 = 2131751409;
                }
                int i7 = i;
                zv1Var = zv1Var2;
                chat2 = chat4;
                kecVar = this;
                L.b(i7, wi6.M0(i2, null), new Runnable(kecVar) {
                    public final kec b;

                    {
                        this.b = kecVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var4 = L;
                        kec kecVar4 = this.b;
                        switch (b) {
                            case 0:
                                g16Var4.v();
                                u1.j4.u(-kecVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, kecVar4.s);
                                return;
                            default:
                                g16Var4.v();
                                long j4 = kecVar4.f;
                                pk7 pk7Var = u1;
                                pk7Var.y3(j4, tL_forumTopic3.id);
                                long j5 = kecVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                pk7Var.t3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                en7.a0(kecVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232812, wi6.M0(2131750661, null), new sdc(kecVar, (byte) 1), false);
                }
            }
            if (bf2.y(15, chat2) || moc.x(user)) {
                L.b(2131232522, wi6.M0(2131751172, null), new Runnable(kecVar) {
                    public final kec b;

                    {
                        this.b = kecVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        kec kecVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var4 = L;
                        switch (b) {
                            case 0:
                                g16Var4.v();
                                kecVar4.s.presentFragment(yac.f0(-kecVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g16Var4.v();
                                pk7.u1(kecVar4.e).j4.A(tL_forumTopic3.id, -kecVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g16Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kec kecVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kecVar5.getContext());
                                String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = kecVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = wi6.a0(null, null, 2131751454, pk7.u1(kecVar5.e).j4.g(-kecVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = wi6.M0(2131751453, null);
                                }
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new up1(kecVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = wi6.M0(2131748350, null);
                Runnable runnable = new Runnable(kecVar) {
                    public final kec b;

                    {
                        this.b = kecVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var4 = L;
                        kec kecVar4 = this.b;
                        switch (b) {
                            case 0:
                                g16Var4.v();
                                u1.j4.u(-kecVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, kecVar4.s);
                                return;
                            default:
                                g16Var4.v();
                                long j4 = kecVar4.f;
                                pk7 pk7Var = u1;
                                pk7Var.y3(j4, tL_forumTopic3.id);
                                long j5 = kecVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                pk7Var.t3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                en7.a0(kecVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                kecVar2 = kecVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232229, M04, runnable, false);
            } else {
                kecVar2 = kecVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = zv1Var.getCurrentAccount();
            k0c resourceProvider = zv1Var.getResourceProvider();
            long j5 = kecVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, zv1Var, resourceProvider);
            g16 M = L.M();
            M.b(2131232071, wi6.M0(2131753742, null), new mo1(L, (byte) 0), false);
            zv1 zv1Var3 = zv1Var;
            M.b(2131232417, wi6.M0(2131744830, null), new uh7(L, currentAccount, j5, j4, M, zv1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232272, wi6.M0(2131747970, null), new rw6(L, resourceProvider, currentAccount, ke2Var, (byte) 16), false);
            M.b(2131232120, wi6.M0(2131747510, null), new e05(L, j5, j4, zv1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, zv1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (u1.r2(kecVar2.f, tL_forumTopic2.id, null)) {
                M0 = wi6.M0(2131743326, null);
                i3 = 2131232426;
            } else {
                M0 = wi6.M0(2131747976, null);
                i3 = 2131232270;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            kecVar3 = this;
            final g16 g16Var4 = L;
            g16Var4.b(i8, M0, new y7b(kecVar3, u1, tL_forumTopic, L, M, (byte) 10), false);
            if (bf2.i(i5, chat5, tL_forumTopic) && !moc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = wi6.M0(2131745673, null);
                    i4 = 2131232420;
                } else {
                    M02 = wi6.M0(2131751995, null);
                    i4 = 2131232418;
                }
                g16Var4.b(i4, M02, new Runnable(kecVar3) {
                    public final kec b;

                    {
                        this.b = kecVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        kec kecVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var42 = g16Var4;
                        switch (b) {
                            case 0:
                                g16Var42.v();
                                kecVar4.s.presentFragment(yac.f0(-kecVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g16Var42.v();
                                pk7.u1(kecVar4.e).j4.A(tL_forumTopic3.id, -kecVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g16Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kec kecVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kecVar5.getContext());
                                String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = kecVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = wi6.a0(null, null, 2131751454, pk7.u1(kecVar5.e).j4.g(-kecVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = wi6.M0(2131751453, null);
                                }
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new up1(kecVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            g16Var = g16Var4;
            if (bf2.e(i5, chat5, tL_forumTopic)) {
                g16Var4.b(2131232122, wi6.J0(1, "DeleteTopics"), new Runnable(kecVar3) {
                    public final kec b;

                    {
                        this.b = kecVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        kec kecVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var42 = g16Var4;
                        switch (b) {
                            case 0:
                                g16Var42.v();
                                kecVar4.s.presentFragment(yac.f0(-kecVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g16Var42.v();
                                pk7.u1(kecVar4.e).j4.A(tL_forumTopic3.id, -kecVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g16Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kec kecVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kecVar5.getContext());
                                String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = kecVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = wi6.a0(null, null, 2131751454, pk7.u1(kecVar5.e).j4.g(-kecVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = wi6.M0(2131751453, null);
                                }
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new up1(kecVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                g16Var = g16Var4;
            }
        }
        boolean z2 = view instanceof fec;
        k0c k0cVar = kecVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(p0c.u0(p0c.A8, k0cVar));
            g16Var.Z(drawable);
            g16Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            g16Var.Z(p0c.Z(bm.M(16.0f), p0c.u0(p0c.X5, k0cVar)));
            g16Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = p0c.u0(p0c.X5, k0cVar);
            float f = M2;
            float f2 = M3;
            float[] fArr = new float[8];
            fArr[0] = 0.0f;
            fArr[r15] = 0.0f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(u0);
            g16Var.Z(shapeDrawable);
        }
        g16Var.c0();
        return r15;
    }

    public final void m() {
        eq1 eq1Var = this.S;
        if (eq1Var != null) {
            eq1Var.run();
        }
        f();
        float h = h(gec.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(bm.Y1(h, -bm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = p0c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        k0c k0cVar = this.h;
        r1c.s(imageView, i2, k0cVar, mode);
        r1c.s(this.G, i2, k0cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        ydc ydcVar = this.y;
        boolean canScrollHorizontally = ydcVar.canScrollHorizontally(-1);
        ydcVar.g3.O(true);
        if (!canScrollHorizontally) {
            ydcVar.B0(0);
        }
        aec aecVar = this.K;
        boolean canScrollVertically = aecVar.canScrollVertically(-1);
        aecVar.g3.O(true);
        if (!canScrollVertically) {
            aecVar.B0(0);
        }
        bm.g3(new sdc(this, (byte) 0));
    }

    public final void o(boolean z) {
        boolean z2;
        if (this.c && !this.d) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.b.a(z2, z);
    }

    @Override
    public final void o0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231896);
            this.I.setImageResource(2131231895);
            SharedPreferences.Editor edit = pk7.u1(this.e).a4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    public void setAllTopicsHidden(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        boolean z;
        this.f0 = j;
        ydc ydcVar = this.y;
        ydcVar.g3.O(true);
        ydcVar.invalidate();
        this.K.g3.O(true);
        jec jecVar = this.E;
        if (jecVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            jecVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(vpc vpcVar) {
        this.j0 = vpcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(vpc vpcVar) {
        this.h0 = vpcVar;
    }

    public void setSideMenuBackgroundDrawable(qm0 qm0Var) {
        this.O = qm0Var;
        qm0Var.s(bm.M(16.0f));
        this.O.r(bm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.Q = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.R = f;
        this.J.setTranslationY(f);
        f();
        c();
        invalidate();
    }

    public void setTabsEnabled(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (!z) {
            a(false);
        }
        o(true);
    }

    public void setTopMenuBackgroundDrawable(qm0 qm0Var) {
        this.P = qm0Var;
        qm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        m();
    }
}
