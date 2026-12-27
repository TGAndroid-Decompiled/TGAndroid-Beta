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
public final class m5e extends FrameLayout implements a38, ag4, hrd {
    public final l5e H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final c5e N;
    public long O;
    public long P;
    public final bp0 Q;
    public eo0 R;
    public eo0 S;
    public float T;
    public float U;
    public vr1 V;
    public boolean W;
    public final bp0 a;
    public boolean a0;
    public final bp0 b;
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
    public final krd h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public jhe k0;
    public Runnable l0;
    public jhe m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final rx1 s;
    public final boolean w;
    public final FrameLayout x;
    public final a5e y;

    public m5e(Activity activity, rx1 rx1Var, int i, long j, boolean z, krd krdVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, true);
        this.b = new bp0(1, this, d93Var, 380L, false);
        this.Q = new bp0(0, new t4e(this), d93Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = rx1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = krdVar;
        long j2 = -j;
        this.n = yg2.p0(kq7.w1(i).O0(Long.valueOf(j2)));
        boolean x = zfe.x(kq7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        this.w = !qz6.x("topics_end_reached_", j2, mfe.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, tzg.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, tzg.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        a5e a5eVar = new a5e(this, activity, i, new jhe(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                u2e u2eVar;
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
                m5e m5eVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z11 = m5eVar.r;
                        int i5 = m5eVar.e;
                        kq7 w1 = kq7.w1(i5);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i5).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z12 = m5eVar.n;
                        int i6 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (m5eVar.i0 == 0) {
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((lce) w50.g(1, arrayList)).z |= 8;
                                            }
                                            wdeVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        wdeVar.M();
                                        z5 = true;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z12) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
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
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        u2e u2eVar3 = u2eVar2;
                        if (z5) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b2)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = qz6.f(((lce) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z14 = m5eVar.n;
                        int i11 = m5eVar.e;
                        kq7 w12 = kq7.w1(i11);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = kq7.w1(i11).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i11).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z15 = m5eVar.r;
                        if (!z15) {
                            int i12 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (m5eVar.i0 == 0) {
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
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            wdeVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        wdeVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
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
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i15 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i16 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        }, new t4e(this), new t4e(this), krdVar);
        this.y = a5eVar;
        a5eVar.N1(new jhe(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                u2e u2eVar;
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
                m5e m5eVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z11 = m5eVar.r;
                        int i5 = m5eVar.e;
                        kq7 w1 = kq7.w1(i5);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i5).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z12 = m5eVar.n;
                        int i6 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (m5eVar.i0 == 0) {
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((lce) w50.g(1, arrayList)).z |= 8;
                                            }
                                            wdeVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        wdeVar.M();
                                        z5 = true;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z12) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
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
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        u2e u2eVar3 = u2eVar2;
                        if (z5) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b2)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = qz6.f(((lce) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z14 = m5eVar.n;
                        int i11 = m5eVar.e;
                        kq7 w12 = kq7.w1(i11);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = kq7.w1(i11).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i11).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z15 = m5eVar.r;
                        if (!z15) {
                            int i12 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (m5eVar.i0 == 0) {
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
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            wdeVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        wdeVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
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
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i15 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i16 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        a5eVar.setWillNotDraw(false);
        a5eVar.j3.r = false;
        a5eVar.getContext();
        uj2 uj2Var = new uj2((ViewGroup) a5eVar, (byte) 8);
        a5eVar.i3 = uj2Var;
        a5eVar.setLayoutManager(uj2Var);
        frameLayout2.addView(a5eVar, tzg.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        a5eVar.l(new b5e(this, (byte) 0));
        if (x) {
            l5e l5eVar = new l5e(i, krdVar, activity);
            this.H = l5eVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            l5eVar.c(true, false, z2);
            l5eVar.setOnClickListener(new View.OnClickListener(this) {
                public final m5e b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.x4e.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(l5eVar, tzg.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        c5e c5eVar = new c5e(activity, i, new jhe(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                u2e u2eVar;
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
                m5e m5eVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z11 = m5eVar.r;
                        int i5 = m5eVar.e;
                        kq7 w1 = kq7.w1(i5);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i5).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z12 = m5eVar.n;
                        int i6 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (m5eVar.i0 == 0) {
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((lce) w50.g(1, arrayList)).z |= 8;
                                            }
                                            wdeVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        wdeVar.M();
                                        z5 = true;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z12) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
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
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        u2e u2eVar3 = u2eVar2;
                        if (z5) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b2)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = qz6.f(((lce) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z14 = m5eVar.n;
                        int i11 = m5eVar.e;
                        kq7 w12 = kq7.w1(i11);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = kq7.w1(i11).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i11).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z15 = m5eVar.r;
                        if (!z15) {
                            int i12 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (m5eVar.i0 == 0) {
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
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            wdeVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        wdeVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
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
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i15 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i16 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        }, new t4e(this), new t4e(this), krdVar);
        this.N = c5eVar;
        c5eVar.N1(new jhe(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                u2e u2eVar;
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
                m5e m5eVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z11 = m5eVar.r;
                        int i5 = m5eVar.e;
                        kq7 w1 = kq7.w1(i5);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i5).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z12 = m5eVar.n;
                        int i6 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (m5eVar.i0 == 0) {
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((lce) w50.g(1, arrayList)).z |= 8;
                                            }
                                            wdeVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        wdeVar.M();
                                        z5 = true;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z12) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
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
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        u2e u2eVar3 = u2eVar2;
                        if (z5) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b2)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = qz6.f(((lce) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z14 = m5eVar.n;
                        int i11 = m5eVar.e;
                        kq7 w12 = kq7.w1(i11);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b22 = kq7.w1(i11).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i11).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z15 = m5eVar.r;
                        if (!z15) {
                            int i12 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (m5eVar.i0 == 0) {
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
                                TLRPC.User user = b22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            wdeVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        wdeVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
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
                                    b22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = b22;
                        if (z8) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i15 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i16 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        c5eVar.j3.r = false;
        c5eVar.setClipToPadding(false);
        c5eVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(c5eVar, tzg.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        c5eVar.l(new b5e(this, (byte) 1));
        ImageView g = g(activity, 2131231897, new View.OnClickListener(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x4e.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231897, new View.OnClickListener(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x4e.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, tzg.e(44, 36, 51));
        viewGroup.addView(g2, tzg.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x4e.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final m5e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x4e.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, tzg.e(44, 36, 51));
        viewGroup.addView(g4, tzg.e(64, 48, 51));
        kq7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = kq7.w1(i).d4;
        if (z && qz6.x("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && qz6.x("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        m6h.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = e38.z5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            e38.f(i3).b(this, i2);
            e38.f(i3).b(this, 2);
            u2e u2eVar = kq7.w1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = u2eVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            u2eVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = kq7.w1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        e38.f(i3).n(this, i2);
        e38.f(i3).n(this, 2);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
        ofFloat.addUpdateListener(new yrb(this, (byte) 16));
        this.h0.addListener(new sza((byte) 7, this, z));
        this.h0.setInterpolator(ye2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t6));
    }

    public final void b() {
        int i = ord.t6;
        krd krdVar = this.h;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.xi, krdVar);
        int f = gr2.f(1.0f - this.b0, u0, u02);
        int f2 = gr2.f(this.b0, u0, u02);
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
        ArrayList m = kq7.w1(this.e).m4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kq7.A5;
            if ((intValue & 512) > 0) {
                kq7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + an.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + an.M(50.0f)));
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
        bp0 bp0Var = this.Q;
        float f = bp0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(an.V1(0.4f, 1.0f, f));
        imageView.setScaleY(an.V1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(an.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(an.V1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - bp0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(an.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(an.V1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(an.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(an.V1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    @Override
    public final void e0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231897);
            this.L.setImageResource(2131231896);
            SharedPreferences.Editor edit = kq7.w1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void f() {
        int i;
        float V1 = an.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        if ((1.0f - this.b.e) * (1.0f - this.b0) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - an.M(50.0f)) - this.T) + an.Y1(h(i5e.c), an.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + an.Y1(h(i5e.a), -an.M(43.0f), 0));
    }

    public i5e getCurrentTabsPosition() {
        if (this.a0) {
            return i5e.b;
        }
        if (this.W) {
            return i5e.c;
        }
        return i5e.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(i5e i5eVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (i5eVar == i5e.b) {
            return this.b0 * f;
        }
        if ((i5eVar == i5e.a && !this.W) || (i5eVar == i5e.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                c5e c5eVar = this.N;
                if (i >= c5eVar.getChildCount()) {
                    break;
                }
                lce G = c5eVar.j3.G(RecyclerView.U(c5eVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                a5e a5eVar = this.y;
                if (i2 >= a5eVar.getChildCount()) {
                    break;
                }
                lce G2 = a5eVar.j3.G(RecyclerView.U(a5eVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        u2e u2eVar = kq7.w1(this.e).m4;
        long j = this.f;
        if (!u2eVar.f(-j)) {
            u2eVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            jhe jheVar = this.m0;
            if (jheVar != null) {
                jheVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        jhe jheVar2 = this.k0;
        if (jheVar2 != null) {
            jheVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        rx1 rx1Var;
        TLRPC.Chat chat2;
        final m5e m5eVar;
        m5e m5eVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final m5e m5eVar3;
        String M02;
        int i4;
        y66 y66Var;
        int i5 = this.e;
        final kq7 w1 = kq7.w1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            chat = w1.O0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i6 > 0) {
            user = w1.b2(Long.valueOf(j));
        } else {
            user = null;
        }
        rx1 rx1Var2 = this.s;
        final y66 L = y66.L(rx1Var2, view);
        if (yg2.p0(chat)) {
            long n = dm3.n(tL_forumTopic.from_id);
            if (n == 0 || !yg2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            y66 y66Var2 = L;
            y66Var2.b(2131232107, qo6.M0(2131752012, null), new ni9(this, y66Var2, n, chat3, (byte) 17), false);
            long j2 = chat3.id;
            if (yg2.p0(chat3) && yg2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat O0 = kq7.w1(i5).O0(Long.valueOf(j2));
            TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(n));
            y66 y66Var3 = y66Var2;
            if (b2 != null) {
                y66Var3 = y66Var2;
                if (yg2.w(2, O0)) {
                    y66Var2.b(2131232343, qo6.M0(2131753680, null), null, false);
                    c8 B = y66Var2.B();
                    B.setVisibility(8);
                    kq7 w12 = kq7.w1(i5);
                    b56 b56Var = new b56(this, B, y66Var2, j2, b2, O0, (byte) 3);
                    y66Var3 = y66Var2;
                    w12.M0(O0, b2, b56Var);
                }
            }
            m5eVar3 = this;
            r15 = 1;
            y66Var = y66Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!yg2.y(15, chat4) && !zfe.x(user)) {
                m5eVar = this;
                rx1Var = rx1Var2;
                chat2 = chat4;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232428;
                    i2 = 2131751375;
                } else {
                    i = 2131232308;
                    i2 = 2131751376;
                }
                int i7 = i;
                rx1Var = rx1Var2;
                chat2 = chat4;
                m5eVar = this;
                L.b(i7, qo6.M0(i2, null), new Runnable(m5eVar) {
                    public final m5e b;

                    {
                        this.b = m5eVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var4 = L;
                        m5e m5eVar4 = this.b;
                        switch (b) {
                            case 0:
                                y66Var4.v();
                                w1.m4.u(-m5eVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, m5eVar4.s);
                                return;
                            default:
                                y66Var4.v();
                                long j4 = m5eVar4.f;
                                kq7 kq7Var = w1;
                                kq7Var.B3(j4, tL_forumTopic3.id);
                                long j5 = m5eVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                kq7Var.w3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                at7.b0(m5eVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232813, qo6.M0(2131750628, null), new u4e(m5eVar, (byte) 1), false);
                }
            }
            if (yg2.y(15, chat2) || zfe.x(user)) {
                L.b(2131232523, qo6.M0(2131751139, null), new Runnable(m5eVar) {
                    public final m5e b;

                    {
                        this.b = m5eVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        m5e m5eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var4 = L;
                        switch (b) {
                            case 0:
                                y66Var4.v();
                                m5eVar4.s.presentFragment(a2e.n0(-m5eVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                y66Var4.v();
                                kq7.w1(m5eVar4.e).m4.A(tL_forumTopic3.id, -m5eVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                y66Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                m5e m5eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m5eVar5.getContext());
                                String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = m5eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = qo6.a0(null, null, 2131751421, kq7.w1(m5eVar5.e).m4.g(-m5eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = qo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new lr1(m5eVar5, arrayList, j4, hashSet, wdVar));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M03 = qo6.M0(2131748320, null);
                Runnable runnable = new Runnable(m5eVar) {
                    public final m5e b;

                    {
                        this.b = m5eVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var4 = L;
                        m5e m5eVar4 = this.b;
                        switch (b) {
                            case 0:
                                y66Var4.v();
                                w1.m4.u(-m5eVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, m5eVar4.s);
                                return;
                            default:
                                y66Var4.v();
                                long j4 = m5eVar4.f;
                                kq7 kq7Var = w1;
                                kq7Var.B3(j4, tL_forumTopic3.id);
                                long j5 = m5eVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                kq7Var.w3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                at7.b0(m5eVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                m5eVar2 = m5eVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232230, M03, runnable, false);
            } else {
                m5eVar2 = m5eVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = rx1Var.getCurrentAccount();
            krd resourceProvider = rx1Var.getResourceProvider();
            long j5 = m5eVar2.f;
            ig2 ig2Var = new ig2(L, currentAccount, j5, j4, rx1Var, resourceProvider);
            y66 M = L.M();
            M.b(2131232072, qo6.M0(2131753710, null), new sq1(L, (byte) 0), false);
            rx1 rx1Var3 = rx1Var;
            M.b(2131232418, qo6.M0(2131744802, null), new hn7(L, currentAccount, j5, j4, M, rx1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232273, qo6.M0(2131747942, null), new n27(L, resourceProvider, currentAccount, ig2Var, (byte) 16), false);
            M.b(2131232121, qo6.M0(2131747482, null), new a55(L, j5, j4, rx1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new jg2(L, currentAccount, j5, j4, rx1Var3, resourceProvider), false);
            new kg2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(m5eVar2.f, tL_forumTopic2.id, null)) {
                M0 = qo6.M0(2131743298, null);
                i3 = 2131232427;
            } else {
                M0 = qo6.M0(2131747948, null);
                i3 = 2131232271;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            m5eVar3 = this;
            final y66 y66Var4 = L;
            y66Var4.b(i8, M0, new pfb(m5eVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (yg2.i(i5, chat5, tL_forumTopic) && !zfe.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = qo6.M0(2131745645, null);
                    i4 = 2131232421;
                } else {
                    M02 = qo6.M0(2131751962, null);
                    i4 = 2131232419;
                }
                y66Var4.b(i4, M02, new Runnable(m5eVar3) {
                    public final m5e b;

                    {
                        this.b = m5eVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        m5e m5eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var42 = y66Var4;
                        switch (b) {
                            case 0:
                                y66Var42.v();
                                m5eVar4.s.presentFragment(a2e.n0(-m5eVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                y66Var42.v();
                                kq7.w1(m5eVar4.e).m4.A(tL_forumTopic3.id, -m5eVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                y66Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                m5e m5eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m5eVar5.getContext());
                                String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = m5eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = qo6.a0(null, null, 2131751421, kq7.w1(m5eVar5.e).m4.g(-m5eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = qo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new lr1(m5eVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            y66Var = y66Var4;
            if (yg2.e(i5, chat5, tL_forumTopic)) {
                y66Var4.b(2131232123, qo6.J0(1, "DeleteTopics"), new Runnable(m5eVar3) {
                    public final m5e b;

                    {
                        this.b = m5eVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        m5e m5eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var42 = y66Var4;
                        switch (b) {
                            case 0:
                                y66Var42.v();
                                m5eVar4.s.presentFragment(a2e.n0(-m5eVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                y66Var42.v();
                                kq7.w1(m5eVar4.e).m4.A(tL_forumTopic3.id, -m5eVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                y66Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                m5e m5eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m5eVar5.getContext());
                                String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = m5eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = qo6.a0(null, null, 2131751421, kq7.w1(m5eVar5.e).m4.g(-m5eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = qo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new lr1(m5eVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                y66Var = y66Var4;
            }
        }
        boolean z2 = view instanceof h5e;
        krd krdVar = m5eVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(ord.u0(ord.A8, krdVar));
            y66Var.Z(drawable);
            y66Var.d0(an.M(16.0f), 0.0f);
        } else if (z) {
            y66Var.Z(ord.Z(an.M(16.0f), ord.u0(ord.X5, krdVar)));
            y66Var.Y(5);
        } else {
            int M2 = an.M(5.0f);
            int M3 = an.M(5.0f);
            int u0 = ord.u0(ord.X5, krdVar);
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
            y66Var.Z(shapeDrawable);
        }
        y66Var.c0();
        return r15;
    }

    public final void m() {
        vr1 vr1Var = this.V;
        if (vr1Var != null) {
            vr1Var.run();
        }
        f();
        float h = h(i5e.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(an.Y1(h, -an.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = ord.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        krd krdVar = this.h;
        qsd.s(imageView, i2, krdVar, mode);
        qsd.s(this.J, i2, krdVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        a5e a5eVar = this.y;
        boolean canScrollHorizontally = a5eVar.canScrollHorizontally(-1);
        a5eVar.j3.O(true);
        if (!canScrollHorizontally) {
            a5eVar.B0(0);
        }
        c5e c5eVar = this.N;
        boolean canScrollVertically = c5eVar.canScrollVertically(-1);
        c5eVar.j3.O(true);
        if (!canScrollVertically) {
            c5eVar.B0(0);
        }
        an.h3(new u4e(this, (byte) 0));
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
        a5e a5eVar = this.y;
        a5eVar.j3.O(true);
        a5eVar.invalidate();
        this.N.j3.O(true);
        l5e l5eVar = this.H;
        if (l5eVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            l5eVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(jhe jheVar) {
        this.m0 = jheVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(jhe jheVar) {
        this.k0 = jheVar;
    }

    public void setSideMenuBackgroundDrawable(eo0 eo0Var) {
        this.R = eo0Var;
        eo0Var.s(an.M(16.0f));
        this.R.r(an.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(eo0 eo0Var) {
        this.S = eo0Var;
        eo0Var.s(an.M(18.0f));
        this.S.r(an.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
