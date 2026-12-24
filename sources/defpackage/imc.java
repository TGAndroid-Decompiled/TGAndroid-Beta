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
public final class imc extends FrameLayout implements f38, hg4, e8c {
    public final hmc H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final ylc N;
    public long O;
    public long P;
    public final fp0 Q;
    public io0 R;
    public io0 S;
    public float T;
    public float U;
    public bs1 V;
    public boolean W;
    public final fp0 a;
    public boolean a0;
    public final fp0 b;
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
    public final h8c h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public dyc k0;
    public Runnable l0;
    public dyc m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final yx1 s;
    public final boolean w;
    public final FrameLayout x;
    public final wlc y;

    public imc(Activity activity, yx1 yx1Var, int i, long j, boolean z, h8c h8cVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 380L, true);
        this.b = new fp0(1, this, m93Var, 380L, false);
        this.Q = new fp0(0, new plc(this), m93Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = yx1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = h8cVar;
        long j2 = -j;
        this.n = hh2.p0(pq7.v1(i).N0(Long.valueOf(j2)));
        boolean x = uwc.x(pq7.v1(i).a2(Long.valueOf(j)));
        this.r = x;
        this.w = !yz6.w("topics_end_reached_", j2, hwc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, mgf.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, mgf.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        wlc wlcVar = new wlc(this, activity, i, new dyc(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                qjc qjcVar;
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
                imc imcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        suc sucVar = (suc) obj2;
                        boolean z11 = imcVar.r;
                        int i5 = imcVar.e;
                        pq7 v1 = pq7.v1(i5);
                        long j8 = imcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = v1.N0(Long.valueOf(j9));
                        TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(j8));
                        qjc qjcVar2 = pq7.v1(i5).m4;
                        ArrayList m = qjcVar2.m(j9);
                        boolean z12 = imcVar.n;
                        int i6 = cmc.b;
                        htc M = htc.M(cmc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (imcVar.i0 == 0) {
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
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((htc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            sucVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        sucVar.M();
                                        z5 = true;
                                    }
                                    htc M2 = htc.M(cmc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = km3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = imcVar.i0;
                                    if (z12) {
                                        qjcVar = qjcVar2;
                                        j4 = km3.n(tL_forumTopic.from_id);
                                    } else {
                                        qjcVar = qjcVar2;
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
                                    qjcVar2 = qjcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        qjc qjcVar3 = qjcVar2;
                        if (z5) {
                            sucVar.L();
                        }
                        if (m != null && !m.isEmpty() && !qjcVar3.f(j9) && imcVar.w) {
                            htc M3 = htc.M(cmc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            htc M4 = htc.M(cmc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            htc M5 = htc.M(cmc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && hh2.w(15, N0)) || uwc.x(a2)) {
                                htc M6 = htc.M(cmc.class);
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
                        long j11 = imcVar.f;
                        qjc qjcVar4 = pq7.v1(imcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = yz6.e(((htc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        qjcVar4.x(arrayList3, j12);
                        qjcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        suc sucVar2 = (suc) obj2;
                        boolean z14 = imcVar.n;
                        int i11 = imcVar.e;
                        pq7 v12 = pq7.v1(i11);
                        long j13 = imcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = v12.N0(Long.valueOf(j14));
                        TLRPC.User a22 = pq7.v1(i11).a2(Long.valueOf(j13));
                        qjc qjcVar5 = pq7.v1(i11).m4;
                        ArrayList m2 = qjcVar5.m(j14);
                        boolean z15 = imcVar.r;
                        if (!z15) {
                            int i12 = gmc.b;
                            htc M7 = htc.M(gmc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (imcVar.i0 == 0) {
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
                                TLRPC.User user = a22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        a22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    a22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            sucVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        sucVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = gmc.b;
                                    htc M8 = htc.M(gmc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = km3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = imcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = km3.n(tL_forumTopic2.from_id);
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
                                    a22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = a22;
                        if (z8) {
                            sucVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !qjcVar5.f(j14) && imcVar.w) {
                            int i15 = gmc.b;
                            htc M9 = htc.M(gmc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            htc M10 = htc.M(gmc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            htc M11 = htc.M(gmc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && hh2.w(15, N02)) || uwc.x(user2)) {
                                int i16 = gmc.b;
                                htc M12 = htc.M(gmc.class);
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
        }, new plc(this), new plc(this), h8cVar);
        this.y = wlcVar;
        wlcVar.M1(new dyc(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                qjc qjcVar;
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
                imc imcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        suc sucVar = (suc) obj2;
                        boolean z11 = imcVar.r;
                        int i5 = imcVar.e;
                        pq7 v1 = pq7.v1(i5);
                        long j8 = imcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = v1.N0(Long.valueOf(j9));
                        TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(j8));
                        qjc qjcVar2 = pq7.v1(i5).m4;
                        ArrayList m = qjcVar2.m(j9);
                        boolean z12 = imcVar.n;
                        int i6 = cmc.b;
                        htc M = htc.M(cmc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (imcVar.i0 == 0) {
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
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((htc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            sucVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        sucVar.M();
                                        z5 = true;
                                    }
                                    htc M2 = htc.M(cmc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = km3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = imcVar.i0;
                                    if (z12) {
                                        qjcVar = qjcVar2;
                                        j4 = km3.n(tL_forumTopic.from_id);
                                    } else {
                                        qjcVar = qjcVar2;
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
                                    qjcVar2 = qjcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        qjc qjcVar3 = qjcVar2;
                        if (z5) {
                            sucVar.L();
                        }
                        if (m != null && !m.isEmpty() && !qjcVar3.f(j9) && imcVar.w) {
                            htc M3 = htc.M(cmc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            htc M4 = htc.M(cmc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            htc M5 = htc.M(cmc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && hh2.w(15, N0)) || uwc.x(a2)) {
                                htc M6 = htc.M(cmc.class);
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
                        long j11 = imcVar.f;
                        qjc qjcVar4 = pq7.v1(imcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = yz6.e(((htc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        qjcVar4.x(arrayList3, j12);
                        qjcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        suc sucVar2 = (suc) obj2;
                        boolean z14 = imcVar.n;
                        int i11 = imcVar.e;
                        pq7 v12 = pq7.v1(i11);
                        long j13 = imcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = v12.N0(Long.valueOf(j14));
                        TLRPC.User a22 = pq7.v1(i11).a2(Long.valueOf(j13));
                        qjc qjcVar5 = pq7.v1(i11).m4;
                        ArrayList m2 = qjcVar5.m(j14);
                        boolean z15 = imcVar.r;
                        if (!z15) {
                            int i12 = gmc.b;
                            htc M7 = htc.M(gmc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (imcVar.i0 == 0) {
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
                                TLRPC.User user = a22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        a22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    a22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            sucVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        sucVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = gmc.b;
                                    htc M8 = htc.M(gmc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = km3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = imcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = km3.n(tL_forumTopic2.from_id);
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
                                    a22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = a22;
                        if (z8) {
                            sucVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !qjcVar5.f(j14) && imcVar.w) {
                            int i15 = gmc.b;
                            htc M9 = htc.M(gmc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            htc M10 = htc.M(gmc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            htc M11 = htc.M(gmc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && hh2.w(15, N02)) || uwc.x(user2)) {
                                int i16 = gmc.b;
                                htc M12 = htc.M(gmc.class);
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
        wlcVar.setWillNotDraw(false);
        wlcVar.j3.r = false;
        wlcVar.getContext();
        dk2 dk2Var = new dk2((ViewGroup) wlcVar, (byte) 8);
        wlcVar.i3 = dk2Var;
        wlcVar.setLayoutManager(dk2Var);
        frameLayout2.addView(wlcVar, mgf.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        wlcVar.l(new xlc(this, (byte) 0));
        if (x) {
            hmc hmcVar = new hmc(i, h8cVar, activity);
            this.H = hmcVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hmcVar.c(true, false, z2);
            hmcVar.setOnClickListener(new View.OnClickListener(this) {
                public final imc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.tlc.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(hmcVar, mgf.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        ylc ylcVar = new ylc(activity, i, new dyc(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                qjc qjcVar;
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
                imc imcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        suc sucVar = (suc) obj2;
                        boolean z11 = imcVar.r;
                        int i5 = imcVar.e;
                        pq7 v1 = pq7.v1(i5);
                        long j8 = imcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = v1.N0(Long.valueOf(j9));
                        TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(j8));
                        qjc qjcVar2 = pq7.v1(i5).m4;
                        ArrayList m = qjcVar2.m(j9);
                        boolean z12 = imcVar.n;
                        int i6 = cmc.b;
                        htc M = htc.M(cmc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (imcVar.i0 == 0) {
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
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((htc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            sucVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        sucVar.M();
                                        z5 = true;
                                    }
                                    htc M2 = htc.M(cmc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = km3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = imcVar.i0;
                                    if (z12) {
                                        qjcVar = qjcVar2;
                                        j4 = km3.n(tL_forumTopic.from_id);
                                    } else {
                                        qjcVar = qjcVar2;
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
                                    qjcVar2 = qjcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        qjc qjcVar3 = qjcVar2;
                        if (z5) {
                            sucVar.L();
                        }
                        if (m != null && !m.isEmpty() && !qjcVar3.f(j9) && imcVar.w) {
                            htc M3 = htc.M(cmc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            htc M4 = htc.M(cmc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            htc M5 = htc.M(cmc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && hh2.w(15, N0)) || uwc.x(a2)) {
                                htc M6 = htc.M(cmc.class);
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
                        long j11 = imcVar.f;
                        qjc qjcVar4 = pq7.v1(imcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = yz6.e(((htc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        qjcVar4.x(arrayList3, j12);
                        qjcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        suc sucVar2 = (suc) obj2;
                        boolean z14 = imcVar.n;
                        int i11 = imcVar.e;
                        pq7 v12 = pq7.v1(i11);
                        long j13 = imcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = v12.N0(Long.valueOf(j14));
                        TLRPC.User a22 = pq7.v1(i11).a2(Long.valueOf(j13));
                        qjc qjcVar5 = pq7.v1(i11).m4;
                        ArrayList m2 = qjcVar5.m(j14);
                        boolean z15 = imcVar.r;
                        if (!z15) {
                            int i12 = gmc.b;
                            htc M7 = htc.M(gmc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (imcVar.i0 == 0) {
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
                                TLRPC.User user = a22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        a22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    a22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            sucVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        sucVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = gmc.b;
                                    htc M8 = htc.M(gmc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = km3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = imcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = km3.n(tL_forumTopic2.from_id);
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
                                    a22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = a22;
                        if (z8) {
                            sucVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !qjcVar5.f(j14) && imcVar.w) {
                            int i15 = gmc.b;
                            htc M9 = htc.M(gmc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            htc M10 = htc.M(gmc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            htc M11 = htc.M(gmc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && hh2.w(15, N02)) || uwc.x(user2)) {
                                int i16 = gmc.b;
                                htc M12 = htc.M(gmc.class);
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
        }, new plc(this), new plc(this), h8cVar);
        this.N = ylcVar;
        ylcVar.M1(new dyc(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                qjc qjcVar;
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
                imc imcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        suc sucVar = (suc) obj2;
                        boolean z11 = imcVar.r;
                        int i5 = imcVar.e;
                        pq7 v1 = pq7.v1(i5);
                        long j8 = imcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = v1.N0(Long.valueOf(j9));
                        TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(j8));
                        qjc qjcVar2 = pq7.v1(i5).m4;
                        ArrayList m = qjcVar2.m(j9);
                        boolean z12 = imcVar.n;
                        int i6 = cmc.b;
                        htc M = htc.M(cmc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (imcVar.i0 == 0) {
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
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((htc) y50.g(1, arrayList)).z |= 8;
                                            }
                                            sucVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        sucVar.M();
                                        z5 = true;
                                    }
                                    htc M2 = htc.M(cmc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = km3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = imcVar.i0;
                                    if (z12) {
                                        qjcVar = qjcVar2;
                                        j4 = km3.n(tL_forumTopic.from_id);
                                    } else {
                                        qjcVar = qjcVar2;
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
                                    qjcVar2 = qjcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        qjc qjcVar3 = qjcVar2;
                        if (z5) {
                            sucVar.L();
                        }
                        if (m != null && !m.isEmpty() && !qjcVar3.f(j9) && imcVar.w) {
                            htc M3 = htc.M(cmc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            htc M4 = htc.M(cmc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            htc M5 = htc.M(cmc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && hh2.w(15, N0)) || uwc.x(a2)) {
                                htc M6 = htc.M(cmc.class);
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
                        long j11 = imcVar.f;
                        qjc qjcVar4 = pq7.v1(imcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = yz6.e(((htc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        qjcVar4.x(arrayList3, j12);
                        qjcVar4.z(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        suc sucVar2 = (suc) obj2;
                        boolean z14 = imcVar.n;
                        int i11 = imcVar.e;
                        pq7 v12 = pq7.v1(i11);
                        long j13 = imcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = v12.N0(Long.valueOf(j14));
                        TLRPC.User a22 = pq7.v1(i11).a2(Long.valueOf(j13));
                        qjc qjcVar5 = pq7.v1(i11).m4;
                        ArrayList m2 = qjcVar5.m(j14);
                        boolean z15 = imcVar.r;
                        if (!z15) {
                            int i12 = gmc.b;
                            htc M7 = htc.M(gmc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (imcVar.i0 == 0) {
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
                                TLRPC.User user = a22;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        a22 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (imcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    a22 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            sucVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        sucVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = gmc.b;
                                    htc M8 = htc.M(gmc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = km3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = imcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = km3.n(tL_forumTopic2.from_id);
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
                                    a22 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = a22;
                        if (z8) {
                            sucVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !qjcVar5.f(j14) && imcVar.w) {
                            int i15 = gmc.b;
                            htc M9 = htc.M(gmc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            htc M10 = htc.M(gmc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            htc M11 = htc.M(gmc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && hh2.w(15, N02)) || uwc.x(user2)) {
                                int i16 = gmc.b;
                                htc M12 = htc.M(gmc.class);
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
        ylcVar.j3.r = false;
        ylcVar.setClipToPadding(false);
        ylcVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(ylcVar, mgf.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        ylcVar.l(new xlc(this, (byte) 1));
        ImageView g = g(activity, 2131231897, new View.OnClickListener(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tlc.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231897, new View.OnClickListener(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tlc.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, mgf.e(44, 36, 51));
        viewGroup.addView(g2, mgf.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tlc.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232372, new View.OnClickListener(this) {
            public final imc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tlc.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, mgf.e(44, 36, 51));
        viewGroup.addView(g4, mgf.e(64, 48, 51));
        pq7.v1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = pq7.v1(i).d4;
        if (z && yz6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && yz6.w("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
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
        anf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = j38.z5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            j38.f(i3).b(this, i2);
            j38.f(i3).b(this, 2);
            qjc qjcVar = pq7.v1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = qjcVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            qjcVar.z(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = pq7.v1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        j38.f(i3).n(this, i2);
        j38.f(i3).n(this, 2);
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
        ofFloat.addUpdateListener(new usb(this, (byte) 15));
        this.h0.addListener(new kua((byte) 8, this, z));
        this.h0.setInterpolator(gf2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    public final void b() {
        int i = l8c.t6;
        h8c h8cVar = this.h;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.xi, h8cVar);
        int f = or2.f(1.0f - this.b0, u0, u02);
        int f2 = or2.f(this.b0, u0, u02);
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
        ArrayList m = pq7.v1(this.e).m4.m(-this.f);
        if (m != null && !m.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pq7.A5;
            if ((intValue & 512) > 0) {
                pq7.v1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + cn.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + cn.M(50.0f)));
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
        fp0 fp0Var = this.Q;
        float f = fp0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(cn.V1(0.4f, 1.0f, f));
        imageView.setScaleY(cn.V1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(cn.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(cn.V1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - fp0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(cn.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(cn.V1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(cn.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(cn.V1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float V1 = cn.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        if ((1.0f - this.b.e) * (1.0f - this.b0) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - cn.M(50.0f)) - this.T) + cn.Y1(h(emc.c), cn.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + cn.Y1(h(emc.a), -cn.M(43.0f), 0));
    }

    public emc getCurrentTabsPosition() {
        if (this.a0) {
            return emc.b;
        }
        if (this.W) {
            return emc.c;
        }
        return emc.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(emc emcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (emcVar == emc.b) {
            return this.b0 * f;
        }
        if ((emcVar == emc.a && !this.W) || (emcVar == emc.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                ylc ylcVar = this.N;
                if (i >= ylcVar.getChildCount()) {
                    break;
                }
                htc G = ylcVar.j3.G(RecyclerView.U(ylcVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                wlc wlcVar = this.y;
                if (i2 >= wlcVar.getChildCount()) {
                    break;
                }
                htc G2 = wlcVar.j3.G(RecyclerView.U(wlcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        qjc qjcVar = pq7.v1(this.e).m4;
        long j = this.f;
        if (!qjcVar.f(-j)) {
            qjcVar.p(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            dyc dycVar = this.m0;
            if (dycVar != null) {
                dycVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        dyc dycVar2 = this.k0;
        if (dycVar2 != null) {
            dycVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        yx1 yx1Var;
        TLRPC.Chat chat2;
        final imc imcVar;
        imc imcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final imc imcVar3;
        String M02;
        int i4;
        g76 g76Var;
        int i5 = this.e;
        final pq7 v1 = pq7.v1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            chat = v1.N0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i6 > 0) {
            user = v1.a2(Long.valueOf(j));
        } else {
            user = null;
        }
        yx1 yx1Var2 = this.s;
        final g76 L = g76.L(yx1Var2, view);
        if (hh2.p0(chat)) {
            long n = km3.n(tL_forumTopic.from_id);
            if (n == 0 || !hh2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            g76 g76Var2 = L;
            g76Var2.b(2131232107, xo6.M0(2131752012, null), new ti9(this, g76Var2, n, chat3, (byte) 17), false);
            long j2 = chat3.id;
            if (hh2.p0(chat3) && hh2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat N0 = pq7.v1(i5).N0(Long.valueOf(j2));
            TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(n));
            g76 g76Var3 = g76Var2;
            if (a2 != null) {
                g76Var3 = g76Var2;
                if (hh2.w(2, N0)) {
                    g76Var2.b(2131232343, xo6.M0(2131753680, null), null, false);
                    c8 B = g76Var2.B();
                    B.setVisibility(8);
                    pq7 v12 = pq7.v1(i5);
                    j56 j56Var = new j56(this, B, g76Var2, j2, a2, N0, (byte) 3);
                    g76Var3 = g76Var2;
                    v12.L0(N0, a2, j56Var);
                }
            }
            imcVar3 = this;
            r15 = 1;
            g76Var = g76Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!hh2.y(15, chat4) && !uwc.x(user)) {
                imcVar = this;
                yx1Var = yx1Var2;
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
                yx1Var = yx1Var2;
                chat2 = chat4;
                imcVar = this;
                L.b(i7, xo6.M0(i2, null), new Runnable(imcVar) {
                    public final imc b;

                    {
                        this.b = imcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g76 g76Var4 = L;
                        imc imcVar4 = this.b;
                        switch (b) {
                            case 0:
                                g76Var4.v();
                                v1.m4.u(-imcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, imcVar4.s);
                                return;
                            default:
                                g76Var4.v();
                                long j4 = imcVar4.f;
                                pq7 pq7Var = v1;
                                pq7Var.A3(j4, tL_forumTopic3.id);
                                long j5 = imcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                pq7Var.v3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                et7.a0(imcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232813, xo6.M0(2131750628, null), new qlc(imcVar, (byte) 1), false);
                }
            }
            if (hh2.y(15, chat2) || uwc.x(user)) {
                L.b(2131232523, xo6.M0(2131751139, null), new Runnable(imcVar) {
                    public final imc b;

                    {
                        this.b = imcVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        imc imcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g76 g76Var4 = L;
                        switch (b) {
                            case 0:
                                g76Var4.v();
                                imcVar4.s.presentFragment(wic.m0(-imcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g76Var4.v();
                                pq7.v1(imcVar4.e).m4.A(tL_forumTopic3.id, -imcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g76Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                imc imcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(imcVar5.getContext());
                                String J0 = xo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = imcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = xo6.a0(null, null, 2131751421, pq7.v1(imcVar5.e).m4.g(-imcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = xo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(xo6.M0(2131751521, null), new rr1(imcVar5, arrayList, j4, hashSet, wdVar));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), new w5c((byte) 6));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M03 = xo6.M0(2131748317, null);
                Runnable runnable = new Runnable(imcVar) {
                    public final imc b;

                    {
                        this.b = imcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g76 g76Var4 = L;
                        imc imcVar4 = this.b;
                        switch (b) {
                            case 0:
                                g76Var4.v();
                                v1.m4.u(-imcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, imcVar4.s);
                                return;
                            default:
                                g76Var4.v();
                                long j4 = imcVar4.f;
                                pq7 pq7Var = v1;
                                pq7Var.A3(j4, tL_forumTopic3.id);
                                long j5 = imcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                pq7Var.v3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                et7.a0(imcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                imcVar2 = imcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232230, M03, runnable, false);
            } else {
                imcVar2 = imcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = yx1Var.getCurrentAccount();
            h8c resourceProvider = yx1Var.getResourceProvider();
            long j5 = imcVar2.f;
            rg2 rg2Var = new rg2(L, currentAccount, j5, j4, yx1Var, resourceProvider);
            g76 M = L.M();
            M.b(2131232072, xo6.M0(2131753710, null), new yq1(L, (byte) 0), false);
            yx1 yx1Var3 = yx1Var;
            M.b(2131232418, xo6.M0(2131744799, null), new wn7(L, currentAccount, j5, j4, M, yx1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232273, xo6.M0(2131747939, null), new u27(L, resourceProvider, currentAccount, rg2Var, (byte) 16), false);
            M.b(2131232121, xo6.M0(2131747479, null), new f55(L, j5, j4, yx1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new sg2(L, currentAccount, j5, j4, yx1Var3, resourceProvider), false);
            new tg2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (v1.s2(imcVar2.f, tL_forumTopic2.id, null)) {
                M0 = xo6.M0(2131743295, null);
                i3 = 2131232427;
            } else {
                M0 = xo6.M0(2131747945, null);
                i3 = 2131232271;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            imcVar3 = this;
            final g76 g76Var4 = L;
            g76Var4.b(i8, M0, new vfb(imcVar3, v1, tL_forumTopic, L, M, (byte) 10), false);
            if (hh2.i(i5, chat5, tL_forumTopic) && !uwc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = xo6.M0(2131745642, null);
                    i4 = 2131232421;
                } else {
                    M02 = xo6.M0(2131751962, null);
                    i4 = 2131232419;
                }
                g76Var4.b(i4, M02, new Runnable(imcVar3) {
                    public final imc b;

                    {
                        this.b = imcVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        imc imcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g76 g76Var42 = g76Var4;
                        switch (b) {
                            case 0:
                                g76Var42.v();
                                imcVar4.s.presentFragment(wic.m0(-imcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g76Var42.v();
                                pq7.v1(imcVar4.e).m4.A(tL_forumTopic3.id, -imcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g76Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                imc imcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(imcVar5.getContext());
                                String J0 = xo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = imcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = xo6.a0(null, null, 2131751421, pq7.v1(imcVar5.e).m4.g(-imcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = xo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(xo6.M0(2131751521, null), new rr1(imcVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), new w5c((byte) 6));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            g76Var = g76Var4;
            if (hh2.e(i5, chat5, tL_forumTopic)) {
                g76Var4.b(2131232123, xo6.J0(1, "DeleteTopics"), new Runnable(imcVar3) {
                    public final imc b;

                    {
                        this.b = imcVar3;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        imc imcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g76 g76Var42 = g76Var4;
                        switch (b) {
                            case 0:
                                g76Var42.v();
                                imcVar4.s.presentFragment(wic.m0(-imcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                g76Var42.v();
                                pq7.v1(imcVar4.e).m4.A(tL_forumTopic3.id, -imcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                g76Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                imc imcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(imcVar5.getContext());
                                String J0 = xo6.J0(hashSet.size(), "DeleteTopics");
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = imcVar5.i0;
                                if (hashSet.size() == 1) {
                                    efVar.X = xo6.a0(null, null, 2131751421, pq7.v1(imcVar5.e).m4.g(-imcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    efVar.X = xo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(xo6.M0(2131751521, null), new rr1(imcVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), new w5c((byte) 6));
                                efVar.show();
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                g76Var = g76Var4;
            }
        }
        boolean z2 = view instanceof dmc;
        h8c h8cVar = imcVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(l8c.u0(l8c.A8, h8cVar));
            g76Var.Z(drawable);
            g76Var.d0(cn.M(16.0f), 0.0f);
        } else if (z) {
            g76Var.Z(l8c.Z(cn.M(16.0f), l8c.u0(l8c.X5, h8cVar)));
            g76Var.Y(5);
        } else {
            int M2 = cn.M(5.0f);
            int M3 = cn.M(5.0f);
            int u0 = l8c.u0(l8c.X5, h8cVar);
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
            g76Var.Z(shapeDrawable);
        }
        g76Var.c0();
        return r15;
    }

    public final void m() {
        bs1 bs1Var = this.V;
        if (bs1Var != null) {
            bs1Var.run();
        }
        f();
        float h = h(emc.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(cn.Y1(h, -cn.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = l8c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        h8c h8cVar = this.h;
        n9c.s(imageView, i2, h8cVar, mode);
        n9c.s(this.J, i2, h8cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        wlc wlcVar = this.y;
        boolean canScrollHorizontally = wlcVar.canScrollHorizontally(-1);
        wlcVar.j3.O(true);
        if (!canScrollHorizontally) {
            wlcVar.B0(0);
        }
        ylc ylcVar = this.N;
        boolean canScrollVertically = ylcVar.canScrollVertically(-1);
        ylcVar.j3.O(true);
        if (!canScrollVertically) {
            ylcVar.B0(0);
        }
        cn.g3(new qlc(this, (byte) 0));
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
        wlc wlcVar = this.y;
        wlcVar.j3.O(true);
        wlcVar.invalidate();
        this.N.j3.O(true);
        hmc hmcVar = this.H;
        if (hmcVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            hmcVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(dyc dycVar) {
        this.m0 = dycVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(dyc dycVar) {
        this.k0 = dycVar;
    }

    public void setSideMenuBackgroundDrawable(io0 io0Var) {
        this.R = io0Var;
        io0Var.s(cn.M(16.0f));
        this.R.r(cn.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(io0 io0Var) {
        this.S = io0Var;
        io0Var.s(cn.M(18.0f));
        this.S.r(cn.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void v0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231897);
            this.L.setImageResource(2131231896);
            SharedPreferences.Editor edit = pq7.v1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        m();
    }
}
