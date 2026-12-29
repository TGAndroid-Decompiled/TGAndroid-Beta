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
public final class rze extends FrameLayout implements ax7, lc4, rle {
    public final qze H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final hze N;
    public long O;
    public long P;
    public final fo0 Q;
    public in0 R;
    public in0 S;
    public float T;
    public float U;
    public mq1 V;
    public boolean W;
    public final fo0 a;
    public boolean a0;
    public final fo0 b;
    public float b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final int e;
    public int e0;
    public final long f;
    public int f0;
    public Boolean g0;
    public final ule h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public nbf k0;
    public Runnable l0;
    public nbf m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final yv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final fze y;

    public rze(Activity activity, yv1 yv1Var, int i, long j, boolean z, ule uleVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 380L, true);
        this.b = new fo0(1, this, i63Var, 380L, false);
        this.Q = new fo0(0, new xye(this), i63Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = yv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = uleVar;
        long j2 = -j;
        this.n = qe2.p0(mk7.w1(i).O0(Long.valueOf(j2)));
        boolean x = faf.x(mk7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        this.w = !zt6.y("topics_end_reached_", j2, t9f.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, euh.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, euh.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        fze fzeVar = new fze(this, activity, i, new nbf(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                wwe wweVar;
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
                rze rzeVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z11 = rzeVar.r;
                        int i5 = rzeVar.e;
                        mk7 w1 = mk7.w1(i5);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b2 = mk7.w1(i5).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i5).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z12 = rzeVar.n;
                        int i6 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rzeVar.i0 == 0) {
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((v6f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            f8fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        f8fVar.M();
                                        z5 = true;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z12) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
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
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        wwe wweVar3 = wweVar2;
                        if (z5) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b2)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zt6.g(((v6f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z14 = rzeVar.n;
                        int i11 = rzeVar.e;
                        mk7 w12 = mk7.w1(i11);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b22 = mk7.w1(i11).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i11).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z15 = rzeVar.r;
                        if (!z15) {
                            int i12 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rzeVar.i0 == 0) {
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
                                k2d k2dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = k2dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = k2dVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            f8fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        f8fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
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
                                    b22 = k2dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        k2d k2dVar2 = b22;
                        if (z8) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i15 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i16 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        }, new xye(this), new xye(this), uleVar);
        this.y = fzeVar;
        fzeVar.N1(new nbf(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                wwe wweVar;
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
                rze rzeVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z11 = rzeVar.r;
                        int i5 = rzeVar.e;
                        mk7 w1 = mk7.w1(i5);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b2 = mk7.w1(i5).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i5).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z12 = rzeVar.n;
                        int i6 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rzeVar.i0 == 0) {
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((v6f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            f8fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        f8fVar.M();
                                        z5 = true;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z12) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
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
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        wwe wweVar3 = wweVar2;
                        if (z5) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b2)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zt6.g(((v6f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z14 = rzeVar.n;
                        int i11 = rzeVar.e;
                        mk7 w12 = mk7.w1(i11);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b22 = mk7.w1(i11).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i11).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z15 = rzeVar.r;
                        if (!z15) {
                            int i12 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rzeVar.i0 == 0) {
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
                                k2d k2dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = k2dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = k2dVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            f8fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        f8fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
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
                                    b22 = k2dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        k2d k2dVar2 = b22;
                        if (z8) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i15 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i16 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        fzeVar.setWillNotDraw(false);
        fzeVar.j3.r = false;
        fzeVar.getContext();
        jh2 jh2Var = new jh2((ViewGroup) fzeVar, (byte) 8);
        fzeVar.i3 = jh2Var;
        fzeVar.setLayoutManager(jh2Var);
        frameLayout2.addView(fzeVar, euh.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        fzeVar.l(new gze(this, (byte) 0));
        if (x) {
            qze qzeVar = new qze(i, uleVar, activity);
            this.H = qzeVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qzeVar.c(true, false, z2);
            qzeVar.setOnClickListener(new View.OnClickListener(this) {
                public final rze b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(qzeVar, euh.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        hze hzeVar = new hze(activity, i, new nbf(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                wwe wweVar;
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
                rze rzeVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z11 = rzeVar.r;
                        int i5 = rzeVar.e;
                        mk7 w1 = mk7.w1(i5);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b2 = mk7.w1(i5).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i5).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z12 = rzeVar.n;
                        int i6 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rzeVar.i0 == 0) {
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((v6f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            f8fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        f8fVar.M();
                                        z5 = true;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z12) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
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
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        wwe wweVar3 = wweVar2;
                        if (z5) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b2)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zt6.g(((v6f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z14 = rzeVar.n;
                        int i11 = rzeVar.e;
                        mk7 w12 = mk7.w1(i11);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b22 = mk7.w1(i11).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i11).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z15 = rzeVar.r;
                        if (!z15) {
                            int i12 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rzeVar.i0 == 0) {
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
                                k2d k2dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = k2dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = k2dVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            f8fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        f8fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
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
                                    b22 = k2dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        k2d k2dVar2 = b22;
                        if (z8) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i15 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i16 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        }, new xye(this), new xye(this), uleVar);
        this.N = hzeVar;
        hzeVar.N1(new nbf(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                wwe wweVar;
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
                rze rzeVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z11 = rzeVar.r;
                        int i5 = rzeVar.e;
                        mk7 w1 = mk7.w1(i5);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b2 = mk7.w1(i5).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i5).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z12 = rzeVar.n;
                        int i6 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (rzeVar.i0 == 0) {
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((v6f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            f8fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        f8fVar.M();
                                        z5 = true;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z12) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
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
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        wwe wweVar3 = wweVar2;
                        if (z5) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b2)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = zt6.g(((v6f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z14 = rzeVar.n;
                        int i11 = rzeVar.e;
                        mk7 w12 = mk7.w1(i11);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b22 = mk7.w1(i11).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i11).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z15 = rzeVar.r;
                        if (!z15) {
                            int i12 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (rzeVar.i0 == 0) {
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
                                k2d k2dVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = k2dVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = k2dVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            f8fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        f8fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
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
                                    b22 = k2dVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        k2d k2dVar2 = b22;
                        if (z8) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i15 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i16 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        hzeVar.j3.r = false;
        hzeVar.setClipToPadding(false);
        hzeVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(hzeVar, euh.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        hzeVar.l(new gze(this, (byte) 1));
        ImageView g = g(activity, 2131231897, new View.OnClickListener(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231897, new View.OnClickListener(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, euh.e(44, 36, 51));
        viewGroup.addView(g2, euh.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final rze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, euh.e(44, 36, 51));
        viewGroup.addView(g4, euh.e(64, 48, 51));
        mk7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        if (z && zt6.y("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && zt6.y("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.W = z3;
        if (z3) {
            i2 = 2131231899;
        } else {
            i2 = 2131231896;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.W) {
            i3 = 2131231897;
        } else {
            i3 = 2131231899;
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
        u0i.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = ex7.z5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            ex7.f(i3).b(this, i2);
            ex7.f(i3).b(this, 2);
            wwe wweVar = mk7.w1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = wweVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            wweVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = mk7.w1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        ex7.f(i3).n(this, i2);
        ex7.f(i3).n(this, 2);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        m();
    }

    @Override
    public final void V(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231897);
            this.L.setImageResource(2131231896);
            SharedPreferences.Editor edit = mk7.w1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void a(boolean z) {
        float f;
        if (this.a0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.c0) {
                this.g0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.W = !this.W;
        }
        this.a0 = z;
        this.c0 = true;
        float f2 = this.b0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new jib(this, (byte) 16));
        this.h0.addListener(new uqa(this, z, (byte) 7));
        this.h0.setInterpolator(rc2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t6));
    }

    public final void b() {
        int i = yle.t6;
        ule uleVar = this.h;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.xi, uleVar);
        int f = so2.f(1.0f - this.b0, u0, u02);
        int f2 = so2.f(this.b0, u0, u02);
        boolean z = this.d0;
        this.d0 = true;
        ImageView imageView = this.K;
        if (imageView != null && (!z || f != this.e0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.e0 = f;
        ImageView imageView2 = this.L;
        if (imageView2 != null && (!z || f2 != this.f0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.f0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.M;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.T + this.U);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        boolean z2;
        ArrayList m = mk7.w1(this.e).m4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = mk7.A5;
            if ((intValue & 512) > 0) {
                mk7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + nm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + nm.M(50.0f)));
            this.S.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.M) {
            canvas.clipPath(this.R.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.S.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        int i;
        int i2;
        int i3;
        fo0 fo0Var = this.Q;
        float f = fo0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(nm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(nm.V1(0.4f, 1.0f, f));
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        int i5 = 8;
        if (i4 > 0) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(nm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(nm.V1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - fo0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(nm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(nm.V1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(nm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(nm.V1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float V1 = nm.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        if ((1.0f - this.b.e) * (1.0f - this.b0) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - nm.M(50.0f)) - this.T) + nm.Y1(h(nze.c), nm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + nm.Y1(h(nze.a), -nm.M(43.0f), 0));
    }

    public nze getCurrentTabsPosition() {
        if (this.a0) {
            return nze.b;
        }
        if (this.W) {
            return nze.c;
        }
        return nze.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(nze nzeVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (nzeVar == nze.b) {
            return this.b0 * f;
        }
        if ((nzeVar == nze.a && !this.W) || (nzeVar == nze.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                hze hzeVar = this.N;
                if (i >= hzeVar.getChildCount()) {
                    break;
                }
                v6f G = hzeVar.j3.G(RecyclerView.U(hzeVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                fze fzeVar = this.y;
                if (i2 >= fzeVar.getChildCount()) {
                    break;
                }
                v6f G2 = fzeVar.j3.G(RecyclerView.U(fzeVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        wwe wweVar = mk7.w1(this.e).m4;
        long j = this.f;
        if (!wweVar.f(-j)) {
            wweVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            nbf nbfVar = this.m0;
            if (nbfVar != null) {
                nbfVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        nbf nbfVar2 = this.k0;
        if (nbfVar2 != null) {
            nbfVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        bxb bxbVar;
        k2d k2dVar;
        int i;
        int i2;
        yv1 yv1Var;
        bxb bxbVar2;
        final rze rzeVar;
        rze rzeVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final rze rzeVar3;
        String M02;
        int i4;
        h16 h16Var;
        int i5 = this.e;
        final mk7 w1 = mk7.w1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            bxbVar = w1.O0(Long.valueOf(-j));
        } else {
            bxbVar = null;
        }
        if (i6 > 0) {
            k2dVar = w1.b2(Long.valueOf(j));
        } else {
            k2dVar = null;
        }
        yv1 yv1Var2 = this.s;
        final h16 L = h16.L(yv1Var2, view);
        if (qe2.p0(bxbVar)) {
            long n = gj3.n(tL_forumTopic.from_id);
            if (n == 0 || !qe2.A(i5, bxbVar, 24)) {
                return false;
            }
            bxb bxbVar3 = bxbVar;
            h16 h16Var2 = L;
            h16Var2.b(2131232107, fj6.M0(2131752012, null), new hb9(this, h16Var2, n, bxbVar3, (byte) 17), false);
            long j2 = bxbVar3.id;
            if (qe2.p0(bxbVar3) && qe2.A(i5, bxbVar3, 24)) {
                long j3 = bxbVar3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            bxb O0 = mk7.w1(i5).O0(Long.valueOf(j2));
            k2d b2 = mk7.w1(i5).b2(Long.valueOf(n));
            h16 h16Var3 = h16Var2;
            if (b2 != null) {
                h16Var3 = h16Var2;
                if (qe2.w(2, O0)) {
                    h16Var2.b(2131232343, fj6.M0(2131753680, null), null, false);
                    a8 B = h16Var2.B();
                    B.setVisibility(8);
                    mk7 w12 = mk7.w1(i5);
                    pz5 pz5Var = new pz5(this, B, h16Var2, j2, b2, O0, (byte) 3);
                    h16Var3 = h16Var2;
                    w12.M0(O0, b2, pz5Var);
                }
            }
            rzeVar3 = this;
            r15 = 1;
            h16Var = h16Var3;
        } else {
            bxb bxbVar4 = bxbVar;
            if (!qe2.y(15, bxbVar4) && !faf.x(k2dVar)) {
                rzeVar = this;
                yv1Var = yv1Var2;
                bxbVar2 = bxbVar4;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232428;
                    i2 = 2131751375;
                } else {
                    i = 2131232308;
                    i2 = 2131751376;
                }
                int i7 = i;
                yv1Var = yv1Var2;
                bxbVar2 = bxbVar4;
                rzeVar = this;
                L.b(i7, fj6.M0(i2, null), new Runnable(rzeVar) {
                    public final rze b;

                    {
                        this.b = rzeVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var4 = L;
                        rze rzeVar4 = this.b;
                        switch (b) {
                            case 0:
                                h16Var4.v();
                                w1.m4.u(-rzeVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rzeVar4.s);
                                return;
                            default:
                                h16Var4.v();
                                long j4 = rzeVar4.f;
                                mk7 mk7Var = w1;
                                mk7Var.z3(j4, tL_forumTopic3.id);
                                long j5 = rzeVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                mk7Var.u3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                cn7.c0(rzeVar4.e).l2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232813, fj6.M0(2131750628, null), new yye(rzeVar, (byte) 1), false);
                }
            }
            if (qe2.y(15, bxbVar2) || faf.x(k2dVar)) {
                L.b(2131232523, fj6.M0(2131751139, null), new Runnable(rzeVar) {
                    public final rze b;

                    {
                        this.b = rzeVar;
                    }

                    @Override
                    public final void run() {
                        byte b;
                        ?? r152;
                        byte b3 = r4;
                        rze rzeVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var4 = L;
                        switch (b3) {
                            case 0:
                                h16Var4.v();
                                rzeVar4.s.presentFragment(cwe.n0(-rzeVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                h16Var4.v();
                                mk7.w1(rzeVar4.e).m4.A(tL_forumTopic3.id, -rzeVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                h16Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                rze rzeVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rzeVar5.getContext());
                                String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = rzeVar5.i0;
                                if (hashSet.size() == 1) {
                                    b = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.a0(null, null, 2131751421, mk7.w1(rzeVar5.e).m4.g(-rzeVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(fj6.M0(2131751521, r152), new cq1(rzeVar5, arrayList, j4, hashSet, sdVar));
                                alertDialog$Builder.g(fj6.M0(2131752532, r152), new cze(b));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, r152);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M03 = fj6.M0(2131748287, null);
                Runnable runnable = new Runnable(rzeVar) {
                    public final rze b;

                    {
                        this.b = rzeVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var4 = L;
                        rze rzeVar4 = this.b;
                        switch (b) {
                            case 0:
                                h16Var4.v();
                                w1.m4.u(-rzeVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rzeVar4.s);
                                return;
                            default:
                                h16Var4.v();
                                long j4 = rzeVar4.f;
                                mk7 mk7Var = w1;
                                mk7Var.z3(j4, tL_forumTopic3.id);
                                long j5 = rzeVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                mk7Var.u3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                cn7.c0(rzeVar4.e).l2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                rzeVar2 = rzeVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232230, M03, runnable, false);
            } else {
                rzeVar2 = rzeVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = yv1Var.getCurrentAccount();
            ule resourceProvider = yv1Var.getResourceProvider();
            long j5 = rzeVar2.f;
            be2 be2Var = new be2(L, currentAccount, j5, j4, yv1Var, resourceProvider);
            h16 M = L.M();
            M.b(2131232072, fj6.M0(2131753710, null), new hp1(L, (byte) 0), false);
            yv1 yv1Var3 = yv1Var;
            M.b(2131232418, fj6.M0(2131744769, null), new uh7(L, currentAccount, j5, j4, M, yv1Var3, resourceProvider), false);
            a8 B2 = M.B();
            M.b(2131232273, fj6.M0(2131747909, null), new ww6(L, resourceProvider, currentAccount, be2Var, (byte) 16), false);
            M.b(2131232121, fj6.M0(2131747449, null), new a15(L, j5, j4, yv1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new ce2(L, currentAccount, j5, j4, yv1Var3, resourceProvider), false);
            new de2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(rzeVar2.f, tL_forumTopic2.id, null)) {
                M0 = fj6.M0(2131743264, null);
                i3 = 2131232427;
            } else {
                M0 = fj6.M0(2131747915, null);
                i3 = 2131232271;
            }
            bxb bxbVar5 = bxbVar2;
            int i8 = i3;
            rzeVar3 = this;
            final h16 h16Var4 = L;
            h16Var4.b(i8, M0, new g6b(rzeVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (qe2.i(i5, bxbVar5, tL_forumTopic) && !faf.w(k2dVar)) {
                if (tL_forumTopic.closed) {
                    M02 = fj6.M0(2131745612, null);
                    i4 = 2131232421;
                } else {
                    M02 = fj6.M0(2131751962, null);
                    i4 = 2131232419;
                }
                h16Var4.b(i4, M02, new Runnable(rzeVar3) {
                    public final rze b;

                    {
                        this.b = rzeVar3;
                    }

                    @Override
                    public final void run() {
                        byte b;
                        ?? r152;
                        byte b3 = r4;
                        rze rzeVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var42 = h16Var4;
                        switch (b3) {
                            case 0:
                                h16Var42.v();
                                rzeVar4.s.presentFragment(cwe.n0(-rzeVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                h16Var42.v();
                                mk7.w1(rzeVar4.e).m4.A(tL_forumTopic3.id, -rzeVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                h16Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                rze rzeVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rzeVar5.getContext());
                                String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rzeVar5.i0;
                                if (hashSet.size() == 1) {
                                    b = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.a0(null, null, 2131751421, mk7.w1(rzeVar5.e).m4.g(-rzeVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(fj6.M0(2131751521, r152), new cq1(rzeVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(fj6.M0(2131752532, r152), new cze(b));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, r152);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            h16Var = h16Var4;
            if (qe2.e(i5, bxbVar5, tL_forumTopic)) {
                h16Var4.b(2131232123, fj6.J0(1, "DeleteTopics"), new Runnable(rzeVar3) {
                    public final rze b;

                    {
                        this.b = rzeVar3;
                    }

                    @Override
                    public final void run() {
                        byte b;
                        ?? r152;
                        byte b3 = r4;
                        rze rzeVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var42 = h16Var4;
                        switch (b3) {
                            case 0:
                                h16Var42.v();
                                rzeVar4.s.presentFragment(cwe.n0(-rzeVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                h16Var42.v();
                                mk7.w1(rzeVar4.e).m4.A(tL_forumTopic3.id, -rzeVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                h16Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                rze rzeVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rzeVar5.getContext());
                                String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rzeVar5.i0;
                                if (hashSet.size() == 1) {
                                    b = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.a0(null, null, 2131751421, mk7.w1(rzeVar5.e).m4.g(-rzeVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(fj6.M0(2131751521, r152), new cq1(rzeVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(fj6.M0(2131752532, r152), new cze(b));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, r152);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                h16Var = h16Var4;
            }
        }
        boolean z2 = view instanceof mze;
        ule uleVar = rzeVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(yle.u0(yle.A8, uleVar));
            h16Var.Z(drawable);
            h16Var.d0(nm.M(16.0f), 0.0f);
        } else if (z) {
            h16Var.Z(yle.Z(nm.M(16.0f), yle.u0(yle.X5, uleVar)));
            h16Var.Y(5);
        } else {
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            int u0 = yle.u0(yle.X5, uleVar);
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
            h16Var.Z(shapeDrawable);
        }
        h16Var.c0();
        return r15;
    }

    public final void m() {
        mq1 mq1Var = this.V;
        if (mq1Var != null) {
            mq1Var.run();
        }
        f();
        float h = h(nze.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(nm.Y1(h, -nm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = yle.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        ule uleVar = this.h;
        ane.s(imageView, i2, uleVar, mode);
        ane.s(this.J, i2, uleVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        fze fzeVar = this.y;
        boolean canScrollHorizontally = fzeVar.canScrollHorizontally(-1);
        fzeVar.j3.O(true);
        if (!canScrollHorizontally) {
            fzeVar.B0(0);
        }
        hze hzeVar = this.N;
        boolean canScrollVertically = hzeVar.canScrollVertically(-1);
        hzeVar.j3.O(true);
        if (!canScrollVertically) {
            hzeVar.B0(0);
        }
        nm.h3(new yye(this, (byte) 0));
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
        if (this.n0 != z) {
            this.n0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        boolean z;
        this.i0 = j;
        fze fzeVar = this.y;
        fzeVar.j3.O(true);
        fzeVar.invalidate();
        this.N.j3.O(true);
        qze qzeVar = this.H;
        if (qzeVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            qzeVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(nbf nbfVar) {
        this.m0 = nbfVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(nbf nbfVar) {
        this.k0 = nbfVar;
    }

    public void setSideMenuBackgroundDrawable(in0 in0Var) {
        this.R = in0Var;
        in0Var.s(nm.M(16.0f));
        this.R.r(nm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.T = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.U = f;
        this.M.setTranslationY(f);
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

    public void setTopMenuBackgroundDrawable(in0 in0Var) {
        this.S = in0Var;
        in0Var.s(nm.M(18.0f));
        this.S.r(nm.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
