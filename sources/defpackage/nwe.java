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
public final class nwe extends FrameLayout implements uv7, kc4, tie {
    public final mwe H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final cwe N;
    public long O;
    public long P;
    public final fo0 Q;
    public in0 R;
    public in0 S;
    public float T;
    public float U;
    public kq1 V;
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
    public final wie h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public w7f k0;
    public Runnable l0;
    public w7f m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final yv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final awe y;

    public nwe(Activity activity, yv1 yv1Var, int i, long j, boolean z, wie wieVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, true);
        this.b = new fo0(1, this, h63Var, 380L, false);
        this.Q = new fo0(0, new tve(this), h63Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = yv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = wieVar;
        long j2 = -j;
        this.n = pe2.p0(gj7.w1(i).O0(Long.valueOf(j2)));
        boolean x = n6f.x(gj7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        this.w = !ss6.y("topics_end_reached_", j2, b6f.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, nqh.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, nqh.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        awe aweVar = new awe(this, activity, i, new w7f(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                tte tteVar;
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
                nwe nweVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z11 = nweVar.r;
                        int i5 = nweVar.e;
                        gj7 w1 = gj7.w1(i5);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b2 = gj7.w1(i5).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i5).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z12 = nweVar.n;
                        int i6 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (nweVar.i0 == 0) {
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((d3f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            o4fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        o4fVar.M();
                                        z5 = true;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z12) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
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
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        tte tteVar3 = tteVar2;
                        if (z5) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b2)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ss6.g(((d3f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z14 = nweVar.n;
                        int i11 = nweVar.e;
                        gj7 w12 = gj7.w1(i11);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b22 = gj7.w1(i11).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i11).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z15 = nweVar.r;
                        if (!z15) {
                            int i12 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (nweVar.i0 == 0) {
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
                                qzc qzcVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = qzcVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = qzcVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            o4fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        o4fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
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
                                    b22 = qzcVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        qzc qzcVar2 = b22;
                        if (z8) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i15 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i16 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        }, new tve(this), new tve(this), wieVar);
        this.y = aweVar;
        aweVar.N1(new w7f(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                tte tteVar;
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
                nwe nweVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z11 = nweVar.r;
                        int i5 = nweVar.e;
                        gj7 w1 = gj7.w1(i5);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b2 = gj7.w1(i5).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i5).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z12 = nweVar.n;
                        int i6 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (nweVar.i0 == 0) {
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((d3f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            o4fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        o4fVar.M();
                                        z5 = true;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z12) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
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
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        tte tteVar3 = tteVar2;
                        if (z5) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b2)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ss6.g(((d3f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z14 = nweVar.n;
                        int i11 = nweVar.e;
                        gj7 w12 = gj7.w1(i11);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b22 = gj7.w1(i11).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i11).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z15 = nweVar.r;
                        if (!z15) {
                            int i12 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (nweVar.i0 == 0) {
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
                                qzc qzcVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = qzcVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = qzcVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            o4fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        o4fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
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
                                    b22 = qzcVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        qzc qzcVar2 = b22;
                        if (z8) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i15 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i16 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        aweVar.setWillNotDraw(false);
        aweVar.j3.r = false;
        aweVar.getContext();
        ih2 ih2Var = new ih2((ViewGroup) aweVar, (byte) 8);
        aweVar.i3 = ih2Var;
        aweVar.setLayoutManager(ih2Var);
        frameLayout2.addView(aweVar, nqh.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        aweVar.l(new bwe(this, (byte) 0));
        if (x) {
            mwe mweVar = new mwe(i, wieVar, activity);
            this.H = mweVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            mweVar.c(true, false, z2);
            mweVar.setOnClickListener(new View.OnClickListener(this) {
                public final nwe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.xve.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(mweVar, nqh.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        cwe cweVar = new cwe(activity, i, new w7f(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                tte tteVar;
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
                nwe nweVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z11 = nweVar.r;
                        int i5 = nweVar.e;
                        gj7 w1 = gj7.w1(i5);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b2 = gj7.w1(i5).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i5).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z12 = nweVar.n;
                        int i6 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (nweVar.i0 == 0) {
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((d3f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            o4fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        o4fVar.M();
                                        z5 = true;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z12) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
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
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        tte tteVar3 = tteVar2;
                        if (z5) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b2)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ss6.g(((d3f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z14 = nweVar.n;
                        int i11 = nweVar.e;
                        gj7 w12 = gj7.w1(i11);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b22 = gj7.w1(i11).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i11).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z15 = nweVar.r;
                        if (!z15) {
                            int i12 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (nweVar.i0 == 0) {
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
                                qzc qzcVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = qzcVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = qzcVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            o4fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        o4fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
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
                                    b22 = qzcVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        qzc qzcVar2 = b22;
                        if (z8) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i15 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i16 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        }, new tve(this), new tve(this), wieVar);
        this.N = cweVar;
        cweVar.N1(new w7f(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                tte tteVar;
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
                nwe nweVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z11 = nweVar.r;
                        int i5 = nweVar.e;
                        gj7 w1 = gj7.w1(i5);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b2 = gj7.w1(i5).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i5).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z12 = nweVar.n;
                        int i6 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (nweVar.i0 == 0) {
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((d3f) h50.g(1, arrayList)).z |= 8;
                                            }
                                            o4fVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        o4fVar.M();
                                        z5 = true;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z12) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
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
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        tte tteVar3 = tteVar2;
                        if (z5) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b2)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ss6.g(((d3f) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z14 = nweVar.n;
                        int i11 = nweVar.e;
                        gj7 w12 = gj7.w1(i11);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b22 = gj7.w1(i11).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i11).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z15 = nweVar.r;
                        if (!z15) {
                            int i12 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (nweVar.i0 == 0) {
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
                                qzc qzcVar = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = qzcVar;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = qzcVar;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            o4fVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        o4fVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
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
                                    b22 = qzcVar;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        qzc qzcVar2 = b22;
                        if (z8) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i15 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i16 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        cweVar.j3.r = false;
        cweVar.setClipToPadding(false);
        cweVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(cweVar, nqh.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        cweVar.l(new bwe(this, (byte) 1));
        ImageView g = g(activity, 2131231897, new View.OnClickListener(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xve.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231897, new View.OnClickListener(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xve.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, nqh.e(44, 36, 51));
        viewGroup.addView(g2, nqh.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xve.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final nwe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.xve.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, nqh.e(44, 36, 51));
        viewGroup.addView(g4, nqh.e(64, 48, 51));
        gj7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = gj7.w1(i).d4;
        if (z && ss6.y("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && ss6.y("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        cxh.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = yv7.z5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            yv7.f(i3).b(this, i2);
            yv7.f(i3).b(this, 2);
            tte tteVar = gj7.w1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = tteVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            tteVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = gj7.w1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        yv7.f(i3).n(this, i2);
        yv7.f(i3).n(this, 2);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        m();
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
        ofFloat.addUpdateListener(new ogb(this, (byte) 16));
        this.h0.addListener(new bpa(this, z, (byte) 7));
        this.h0.setInterpolator(qc2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void a0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231897);
            this.L.setImageResource(2131231896);
            SharedPreferences.Editor edit = gj7.w1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t6));
    }

    public final void b() {
        int i = aje.t6;
        wie wieVar = this.h;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.xi, wieVar);
        int f = ro2.f(1.0f - this.b0, u0, u02);
        int f2 = ro2.f(this.b0, u0, u02);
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
        ArrayList m = gj7.w1(this.e).m4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gj7.A5;
            if ((intValue & 512) > 0) {
                gj7.w1(this.e).m4.z(-j, false);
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
            frameLayout.setTranslationY(((getMeasuredHeight() - nm.M(50.0f)) - this.T) + nm.Y1(h(jwe.c), nm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + nm.Y1(h(jwe.a), -nm.M(43.0f), 0));
    }

    public jwe getCurrentTabsPosition() {
        if (this.a0) {
            return jwe.b;
        }
        if (this.W) {
            return jwe.c;
        }
        return jwe.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(jwe jweVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (jweVar == jwe.b) {
            return this.b0 * f;
        }
        if ((jweVar == jwe.a && !this.W) || (jweVar == jwe.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                cwe cweVar = this.N;
                if (i >= cweVar.getChildCount()) {
                    break;
                }
                d3f G = cweVar.j3.G(RecyclerView.U(cweVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                awe aweVar = this.y;
                if (i2 >= aweVar.getChildCount()) {
                    break;
                }
                d3f G2 = aweVar.j3.G(RecyclerView.U(aweVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        tte tteVar = gj7.w1(this.e).m4;
        long j = this.f;
        if (!tteVar.f(-j)) {
            tteVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            w7f w7fVar = this.m0;
            if (w7fVar != null) {
                w7fVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        w7f w7fVar2 = this.k0;
        if (w7fVar2 != null) {
            w7fVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        tub tubVar;
        qzc qzcVar;
        int i;
        int i2;
        yv1 yv1Var;
        tub tubVar2;
        final nwe nweVar;
        nwe nweVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final nwe nweVar3;
        String M02;
        int i4;
        g16 g16Var;
        int i5 = this.e;
        final gj7 w1 = gj7.w1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            tubVar = w1.O0(Long.valueOf(-j));
        } else {
            tubVar = null;
        }
        if (i6 > 0) {
            qzcVar = w1.b2(Long.valueOf(j));
        } else {
            qzcVar = null;
        }
        yv1 yv1Var2 = this.s;
        final g16 L = g16.L(yv1Var2, view);
        if (pe2.p0(tubVar)) {
            long n = fj3.n(tL_forumTopic.from_id);
            if (n == 0 || !pe2.A(i5, tubVar, 24)) {
                return false;
            }
            tub tubVar3 = tubVar;
            g16 g16Var2 = L;
            g16Var2.b(2131232107, ki6.M0(2131752012, null), new o99(this, g16Var2, n, tubVar3, (byte) 17), false);
            long j2 = tubVar3.id;
            if (pe2.p0(tubVar3) && pe2.A(i5, tubVar3, 24)) {
                long j3 = tubVar3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            tub O0 = gj7.w1(i5).O0(Long.valueOf(j2));
            qzc b2 = gj7.w1(i5).b2(Long.valueOf(n));
            g16 g16Var3 = g16Var2;
            if (b2 != null) {
                g16Var3 = g16Var2;
                if (pe2.w(2, O0)) {
                    g16Var2.b(2131232343, ki6.M0(2131753680, null), null, false);
                    a8 B = g16Var2.B();
                    B.setVisibility(8);
                    gj7 w12 = gj7.w1(i5);
                    nz5 nz5Var = new nz5(this, B, g16Var2, j2, b2, O0, (byte) 3);
                    g16Var3 = g16Var2;
                    w12.M0(O0, b2, nz5Var);
                }
            }
            nweVar3 = this;
            r15 = 1;
            g16Var = g16Var3;
        } else {
            tub tubVar4 = tubVar;
            if (!pe2.y(15, tubVar4) && !n6f.x(qzcVar)) {
                nweVar = this;
                yv1Var = yv1Var2;
                tubVar2 = tubVar4;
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
                tubVar2 = tubVar4;
                nweVar = this;
                L.b(i7, ki6.M0(i2, null), new Runnable(nweVar) {
                    public final nwe b;

                    {
                        this.b = nweVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var4 = L;
                        nwe nweVar4 = this.b;
                        switch (b) {
                            case 0:
                                g16Var4.v();
                                w1.m4.u(-nweVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, nweVar4.s);
                                return;
                            default:
                                g16Var4.v();
                                long j4 = nweVar4.f;
                                gj7 gj7Var = w1;
                                gj7Var.B3(j4, tL_forumTopic3.id);
                                long j5 = nweVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                gj7Var.w3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                xl7.b0(nweVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232813, ki6.M0(2131750628, null), new uve(nweVar, (byte) 1), false);
                }
            }
            if (pe2.y(15, tubVar2) || n6f.x(qzcVar)) {
                L.b(2131232523, ki6.M0(2131751139, null), new Runnable(nweVar) {
                    public final nwe b;

                    {
                        this.b = nweVar;
                    }

                    @Override
                    public final void run() {
                        ?? r4;
                        byte b = r4;
                        nwe nweVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var4 = L;
                        switch (b) {
                            case 0:
                                g16Var4.v();
                                nweVar4.s.presentFragment(zse.n0(-nweVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g16Var4.v();
                                gj7.w1(nweVar4.e).m4.A(tL_forumTopic3.id, -nweVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g16Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                nwe nweVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nweVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = nweVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    zeVar.X = ki6.a0(null, null, 2131751421, gj7.w1(nweVar5.e).m4.g(-nweVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    zeVar.X = ki6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751521, r4), new aq1(nweVar5, arrayList, j4, hashSet, sdVar));
                                alertDialog$Builder.g(ki6.M0(2131752532, r4), new wte((byte) 1));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, r4);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M03 = ki6.M0(2131748320, null);
                Runnable runnable = new Runnable(nweVar) {
                    public final nwe b;

                    {
                        this.b = nweVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var4 = L;
                        nwe nweVar4 = this.b;
                        switch (b) {
                            case 0:
                                g16Var4.v();
                                w1.m4.u(-nweVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, nweVar4.s);
                                return;
                            default:
                                g16Var4.v();
                                long j4 = nweVar4.f;
                                gj7 gj7Var = w1;
                                gj7Var.B3(j4, tL_forumTopic3.id);
                                long j5 = nweVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                gj7Var.w3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                xl7.b0(nweVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                nweVar2 = nweVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232230, M03, runnable, false);
            } else {
                nweVar2 = nweVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = yv1Var.getCurrentAccount();
            wie resourceProvider = yv1Var.getResourceProvider();
            long j5 = nweVar2.f;
            ae2 ae2Var = new ae2(L, currentAccount, j5, j4, yv1Var, resourceProvider);
            g16 M = L.M();
            M.b(2131232072, ki6.M0(2131753710, null), new dp1(L, (byte) 0), false);
            yv1 yv1Var3 = yv1Var;
            M.b(2131232418, ki6.M0(2131744802, null), new og7(L, currentAccount, j5, j4, M, yv1Var3, resourceProvider), false);
            a8 B2 = M.B();
            M.b(2131232273, ki6.M0(2131747942, null), new qv6(L, resourceProvider, currentAccount, ae2Var, (byte) 16), false);
            M.b(2131232121, ki6.M0(2131747482, null), new z05(L, j5, j4, yv1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new be2(L, currentAccount, j5, j4, yv1Var3, resourceProvider), false);
            new ce2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(nweVar2.f, tL_forumTopic2.id, null)) {
                M0 = ki6.M0(2131743298, null);
                i3 = 2131232427;
            } else {
                M0 = ki6.M0(2131747948, null);
                i3 = 2131232271;
            }
            tub tubVar5 = tubVar2;
            int i8 = i3;
            nweVar3 = this;
            final g16 g16Var4 = L;
            g16Var4.b(i8, M0, new n4b(nweVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (pe2.i(i5, tubVar5, tL_forumTopic) && !n6f.w(qzcVar)) {
                if (tL_forumTopic.closed) {
                    M02 = ki6.M0(2131745645, null);
                    i4 = 2131232421;
                } else {
                    M02 = ki6.M0(2131751962, null);
                    i4 = 2131232419;
                }
                g16Var4.b(i4, M02, new Runnable(nweVar3) {
                    public final nwe b;

                    {
                        this.b = nweVar3;
                    }

                    @Override
                    public final void run() {
                        ?? r4;
                        byte b = r4;
                        nwe nweVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var42 = g16Var4;
                        switch (b) {
                            case 0:
                                g16Var42.v();
                                nweVar4.s.presentFragment(zse.n0(-nweVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g16Var42.v();
                                gj7.w1(nweVar4.e).m4.A(tL_forumTopic3.id, -nweVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g16Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                nwe nweVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nweVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = nweVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    zeVar.X = ki6.a0(null, null, 2131751421, gj7.w1(nweVar5.e).m4.g(-nweVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    zeVar.X = ki6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751521, r4), new aq1(nweVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(ki6.M0(2131752532, r4), new wte((byte) 1));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, r4);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            g16Var = g16Var4;
            if (pe2.e(i5, tubVar5, tL_forumTopic)) {
                g16Var4.b(2131232123, ki6.J0(1, "DeleteTopics"), new Runnable(nweVar3) {
                    public final nwe b;

                    {
                        this.b = nweVar3;
                    }

                    @Override
                    public final void run() {
                        ?? r4;
                        byte b = r4;
                        nwe nweVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var42 = g16Var4;
                        switch (b) {
                            case 0:
                                g16Var42.v();
                                nweVar4.s.presentFragment(zse.n0(-nweVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g16Var42.v();
                                gj7.w1(nweVar4.e).m4.A(tL_forumTopic3.id, -nweVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g16Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                nwe nweVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nweVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = nweVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    zeVar.X = ki6.a0(null, null, 2131751421, gj7.w1(nweVar5.e).m4.g(-nweVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    zeVar.X = ki6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751521, r4), new aq1(nweVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(ki6.M0(2131752532, r4), new wte((byte) 1));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, r4);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                g16Var = g16Var4;
            }
        }
        boolean z2 = view instanceof iwe;
        wie wieVar = nweVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(aje.u0(aje.A8, wieVar));
            g16Var.Z(drawable);
            g16Var.d0(nm.M(16.0f), 0.0f);
        } else if (z) {
            g16Var.Z(aje.Z(nm.M(16.0f), aje.u0(aje.X5, wieVar)));
            g16Var.Y(5);
        } else {
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            int u0 = aje.u0(aje.X5, wieVar);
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
        kq1 kq1Var = this.V;
        if (kq1Var != null) {
            kq1Var.run();
        }
        f();
        float h = h(jwe.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(nm.Y1(h, -nm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = aje.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        wie wieVar = this.h;
        cke.s(imageView, i2, wieVar, mode);
        cke.s(this.J, i2, wieVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        awe aweVar = this.y;
        boolean canScrollHorizontally = aweVar.canScrollHorizontally(-1);
        aweVar.j3.O(true);
        if (!canScrollHorizontally) {
            aweVar.B0(0);
        }
        cwe cweVar = this.N;
        boolean canScrollVertically = cweVar.canScrollVertically(-1);
        cweVar.j3.O(true);
        if (!canScrollVertically) {
            cweVar.B0(0);
        }
        nm.h3(new uve(this, (byte) 0));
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
        awe aweVar = this.y;
        aweVar.j3.O(true);
        aweVar.invalidate();
        this.N.j3.O(true);
        mwe mweVar = this.H;
        if (mweVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            mweVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(w7f w7fVar) {
        this.m0 = w7fVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(w7f w7fVar) {
        this.k0 = w7fVar;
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
            tg4.g(e, true);
        }
    }
}
