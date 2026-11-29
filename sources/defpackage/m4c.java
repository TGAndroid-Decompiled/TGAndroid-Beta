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
public final class m4c extends FrameLayout implements kp7, v94, tqb {
    public final l4c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final c4c K;
    public long L;
    public long M;
    public final fn0 N;
    public jm0 O;
    public jm0 P;
    public float Q;
    public float R;
    public zp1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final fn0 a;
    public boolean a0;
    public final fn0 b;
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
    public final wqb h;
    public kfc h0;
    public Runnable i0;
    public kfc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final zv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final a4c y;

    public m4c(Activity activity, zv1 zv1Var, int i, long j, boolean z, wqb wqbVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 380L, true);
        this.b = new fn0(1, this, r53Var, 380L, false);
        this.N = new fn0(0, new u3c(this), r53Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = zv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = wqbVar;
        long j2 = -j;
        this.n = de2.p0(ye7.t1(i).N0(Long.valueOf(j2)));
        boolean x = nec.x(ye7.t1(i).Y1(Long.valueOf(j)));
        this.r = x;
        this.w = !ow6.v("topics_end_reached_", j2, aec.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, dve.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.J = frameLayout3;
        addView(frameLayout3, dve.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        a4c a4cVar = new a4c(this, activity, i, new kfc(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s1c s1cVar;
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
                m4c m4cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ncc nccVar = (ncc) obj2;
                        boolean z11 = m4cVar.r;
                        int i5 = m4cVar.e;
                        ye7 t1 = ye7.t1(i5);
                        long j8 = m4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = t1.N0(Long.valueOf(j9));
                        TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(j8));
                        s1c s1cVar2 = ye7.t1(i5).h4;
                        ArrayList l = s1cVar2.l(j9);
                        boolean z12 = m4cVar.n;
                        int i6 = g4c.b;
                        ebc K = ebc.K(g4c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (m4cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ebc) b10.g(1, arrayList)).z |= 8;
                                            }
                                            nccVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        nccVar.M();
                                        z5 = true;
                                    }
                                    ebc K2 = ebc.K(g4c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = fh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m4cVar.f0;
                                    if (z12) {
                                        s1cVar = s1cVar2;
                                        j4 = fh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s1cVar = s1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s1cVar2 = s1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s1c s1cVar3 = s1cVar2;
                        if (z5) {
                            nccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s1cVar3.e(j9) && m4cVar.w) {
                            ebc K3 = ebc.K(g4c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            ebc K4 = ebc.K(g4c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            ebc K5 = ebc.K(g4c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && de2.w(15, N0)) || nec.x(Y1)) {
                                ebc K6 = ebc.K(g4c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = m4cVar.f;
                        s1c s1cVar4 = ye7.t1(m4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = te4.g(((ebc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s1cVar4.w(arrayList3, j12);
                        s1cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ncc nccVar2 = (ncc) obj2;
                        boolean z14 = m4cVar.n;
                        int i11 = m4cVar.e;
                        ye7 t12 = ye7.t1(i11);
                        long j13 = m4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = t12.N0(Long.valueOf(j14));
                        TLRPC.User Y12 = ye7.t1(i11).Y1(Long.valueOf(j13));
                        s1c s1cVar5 = ye7.t1(i11).h4;
                        ArrayList l2 = s1cVar5.l(j14);
                        boolean z15 = m4cVar.r;
                        if (!z15) {
                            int i12 = k4c.b;
                            ebc K7 = ebc.K(k4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (m4cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Y12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Y12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Y12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            nccVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        nccVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k4c.b;
                                    ebc K8 = ebc.K(k4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = fh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m4cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
                                    Y12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Y12;
                        if (z8) {
                            nccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s1cVar5.e(j14) && m4cVar.w) {
                            int i15 = k4c.b;
                            ebc K9 = ebc.K(k4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            ebc K10 = ebc.K(k4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            ebc K11 = ebc.K(k4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && de2.w(15, N02)) || nec.x(user2)) {
                                int i16 = k4c.b;
                                ebc K12 = ebc.K(k4c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new u3c(this), new u3c(this), wqbVar);
        this.y = a4cVar;
        a4cVar.G1(new kfc(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s1c s1cVar;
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
                m4c m4cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ncc nccVar = (ncc) obj2;
                        boolean z11 = m4cVar.r;
                        int i5 = m4cVar.e;
                        ye7 t1 = ye7.t1(i5);
                        long j8 = m4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = t1.N0(Long.valueOf(j9));
                        TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(j8));
                        s1c s1cVar2 = ye7.t1(i5).h4;
                        ArrayList l = s1cVar2.l(j9);
                        boolean z12 = m4cVar.n;
                        int i6 = g4c.b;
                        ebc K = ebc.K(g4c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (m4cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ebc) b10.g(1, arrayList)).z |= 8;
                                            }
                                            nccVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        nccVar.M();
                                        z5 = true;
                                    }
                                    ebc K2 = ebc.K(g4c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = fh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m4cVar.f0;
                                    if (z12) {
                                        s1cVar = s1cVar2;
                                        j4 = fh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s1cVar = s1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s1cVar2 = s1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s1c s1cVar3 = s1cVar2;
                        if (z5) {
                            nccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s1cVar3.e(j9) && m4cVar.w) {
                            ebc K3 = ebc.K(g4c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            ebc K4 = ebc.K(g4c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            ebc K5 = ebc.K(g4c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && de2.w(15, N0)) || nec.x(Y1)) {
                                ebc K6 = ebc.K(g4c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = m4cVar.f;
                        s1c s1cVar4 = ye7.t1(m4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = te4.g(((ebc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s1cVar4.w(arrayList3, j12);
                        s1cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ncc nccVar2 = (ncc) obj2;
                        boolean z14 = m4cVar.n;
                        int i11 = m4cVar.e;
                        ye7 t12 = ye7.t1(i11);
                        long j13 = m4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = t12.N0(Long.valueOf(j14));
                        TLRPC.User Y12 = ye7.t1(i11).Y1(Long.valueOf(j13));
                        s1c s1cVar5 = ye7.t1(i11).h4;
                        ArrayList l2 = s1cVar5.l(j14);
                        boolean z15 = m4cVar.r;
                        if (!z15) {
                            int i12 = k4c.b;
                            ebc K7 = ebc.K(k4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (m4cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Y12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Y12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Y12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            nccVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        nccVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k4c.b;
                                    ebc K8 = ebc.K(k4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = fh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m4cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
                                    Y12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Y12;
                        if (z8) {
                            nccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s1cVar5.e(j14) && m4cVar.w) {
                            int i15 = k4c.b;
                            ebc K9 = ebc.K(k4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            ebc K10 = ebc.K(k4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            ebc K11 = ebc.K(k4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && de2.w(15, N02)) || nec.x(user2)) {
                                int i16 = k4c.b;
                                ebc K12 = ebc.K(k4c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        a4cVar.setWillNotDraw(false);
        a4cVar.g3.r = false;
        a4cVar.getContext();
        ug2 ug2Var = new ug2((ViewGroup) a4cVar, (byte) 8);
        a4cVar.f3 = ug2Var;
        a4cVar.setLayoutManager(ug2Var);
        frameLayout2.addView(a4cVar, dve.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        a4cVar.j(new b4c(this, (byte) 0));
        if (x) {
            l4c l4cVar = new l4c(i, wqbVar, activity);
            this.E = l4cVar;
            if (this.f0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            l4cVar.c(true, false, z2);
            l4cVar.setOnClickListener(new View.OnClickListener(this) {
                public final m4c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.x3c.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(l4cVar, dve.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.E = null;
        }
        ViewGroup viewGroup = frameLayout;
        c4c c4cVar = new c4c(activity, i, new kfc(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s1c s1cVar;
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
                m4c m4cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ncc nccVar = (ncc) obj2;
                        boolean z11 = m4cVar.r;
                        int i5 = m4cVar.e;
                        ye7 t1 = ye7.t1(i5);
                        long j8 = m4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = t1.N0(Long.valueOf(j9));
                        TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(j8));
                        s1c s1cVar2 = ye7.t1(i5).h4;
                        ArrayList l = s1cVar2.l(j9);
                        boolean z12 = m4cVar.n;
                        int i6 = g4c.b;
                        ebc K = ebc.K(g4c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (m4cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ebc) b10.g(1, arrayList)).z |= 8;
                                            }
                                            nccVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        nccVar.M();
                                        z5 = true;
                                    }
                                    ebc K2 = ebc.K(g4c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = fh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m4cVar.f0;
                                    if (z12) {
                                        s1cVar = s1cVar2;
                                        j4 = fh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s1cVar = s1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s1cVar2 = s1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s1c s1cVar3 = s1cVar2;
                        if (z5) {
                            nccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s1cVar3.e(j9) && m4cVar.w) {
                            ebc K3 = ebc.K(g4c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            ebc K4 = ebc.K(g4c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            ebc K5 = ebc.K(g4c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && de2.w(15, N0)) || nec.x(Y1)) {
                                ebc K6 = ebc.K(g4c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = m4cVar.f;
                        s1c s1cVar4 = ye7.t1(m4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = te4.g(((ebc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s1cVar4.w(arrayList3, j12);
                        s1cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ncc nccVar2 = (ncc) obj2;
                        boolean z14 = m4cVar.n;
                        int i11 = m4cVar.e;
                        ye7 t12 = ye7.t1(i11);
                        long j13 = m4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = t12.N0(Long.valueOf(j14));
                        TLRPC.User Y12 = ye7.t1(i11).Y1(Long.valueOf(j13));
                        s1c s1cVar5 = ye7.t1(i11).h4;
                        ArrayList l2 = s1cVar5.l(j14);
                        boolean z15 = m4cVar.r;
                        if (!z15) {
                            int i12 = k4c.b;
                            ebc K7 = ebc.K(k4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (m4cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Y12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Y12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Y12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            nccVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        nccVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k4c.b;
                                    ebc K8 = ebc.K(k4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = fh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m4cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
                                    Y12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Y12;
                        if (z8) {
                            nccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s1cVar5.e(j14) && m4cVar.w) {
                            int i15 = k4c.b;
                            ebc K9 = ebc.K(k4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            ebc K10 = ebc.K(k4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            ebc K11 = ebc.K(k4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && de2.w(15, N02)) || nec.x(user2)) {
                                int i16 = k4c.b;
                                ebc K12 = ebc.K(k4c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, new u3c(this), new u3c(this), wqbVar);
        this.K = c4cVar;
        c4cVar.G1(new kfc(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                s1c s1cVar;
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
                m4c m4cVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ncc nccVar = (ncc) obj2;
                        boolean z11 = m4cVar.r;
                        int i5 = m4cVar.e;
                        ye7 t1 = ye7.t1(i5);
                        long j8 = m4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat N0 = t1.N0(Long.valueOf(j9));
                        TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(j8));
                        s1c s1cVar2 = ye7.t1(i5).h4;
                        ArrayList l = s1cVar2.l(j9);
                        boolean z12 = m4cVar.n;
                        int i6 = g4c.b;
                        ebc K = ebc.K(g4c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z12;
                        if (m4cVar.f0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        K.L(z4);
                        arrayList.add(K);
                        if (l != null) {
                            int size = l.size();
                            int i7 = 0;
                            z5 = false;
                            while (i7 < size) {
                                Object obj3 = l.get(i7);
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
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((ebc) b10.g(1, arrayList)).z |= 8;
                                            }
                                            nccVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        nccVar.M();
                                        z5 = true;
                                    }
                                    ebc K2 = ebc.K(g4c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        K2.C = fh3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m4cVar.f0;
                                    if (z12) {
                                        s1cVar = s1cVar2;
                                        j4 = fh3.n(tL_forumTopic.from_id);
                                    } else {
                                        s1cVar = s1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    if (j10 == j4) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    K2.L(z7);
                                    arrayList.add(K2);
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                    s1cVar2 = s1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        s1c s1cVar3 = s1cVar2;
                        if (z5) {
                            nccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s1cVar3.e(j9) && m4cVar.w) {
                            ebc K3 = ebc.K(g4c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            ebc K4 = ebc.K(g4c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            ebc K5 = ebc.K(g4c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z13 && !z12) {
                            if ((N0 != null && de2.w(15, N0)) || nec.x(Y1)) {
                                ebc K6 = ebc.K(g4c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = m4cVar.f;
                        s1c s1cVar4 = ye7.t1(m4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = te4.g(((ebc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s1cVar4.w(arrayList3, j12);
                        s1cVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ncc nccVar2 = (ncc) obj2;
                        boolean z14 = m4cVar.n;
                        int i11 = m4cVar.e;
                        ye7 t12 = ye7.t1(i11);
                        long j13 = m4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat N02 = t12.N0(Long.valueOf(j14));
                        TLRPC.User Y12 = ye7.t1(i11).Y1(Long.valueOf(j13));
                        s1c s1cVar5 = ye7.t1(i11).h4;
                        ArrayList l2 = s1cVar5.l(j14);
                        boolean z15 = m4cVar.r;
                        if (!z15) {
                            int i12 = k4c.b;
                            ebc K7 = ebc.K(k4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z14;
                            K7.z = z15 ? 1 : 0;
                            if (m4cVar.f0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            K7.L(z10);
                            arrayList4.add(K7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Y12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Y12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (m4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Y12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            nccVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        nccVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = k4c.b;
                                    ebc K8 = ebc.K(k4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        K8.C = fh3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m4cVar.f0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = fh3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    if (j6 == j7) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    K8.L(z9);
                                    arrayList4.add(K8);
                                    Y12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = Y12;
                        if (z8) {
                            nccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s1cVar5.e(j14) && m4cVar.w) {
                            int i15 = k4c.b;
                            ebc K9 = ebc.K(k4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            ebc K10 = ebc.K(k4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            ebc K11 = ebc.K(k4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z15 && !z14) {
                            if ((N02 != null && de2.w(15, N02)) || nec.x(user2)) {
                                int i16 = k4c.b;
                                ebc K12 = ebc.K(k4c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        }, false);
        c4cVar.g3.r = false;
        c4cVar.setClipToPadding(false);
        c4cVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(c4cVar, dve.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        c4cVar.j(new b4c(this, (byte) 1));
        ImageView g = g(activity, 2131231889, new View.OnClickListener(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x3c.onClick(android.view.View):void");
            }
        });
        this.H = g;
        ImageView g2 = g(activity, 2131231889, new View.OnClickListener(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x3c.onClick(android.view.View):void");
            }
        });
        this.I = g2;
        frameLayout2.addView(g, dve.e(44, 36, 51));
        viewGroup.addView(g2, dve.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232363, new View.OnClickListener(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x3c.onClick(android.view.View):void");
            }
        });
        this.F = g3;
        ImageView g4 = g(activity, 2131232363, new View.OnClickListener(this) {
            public final m4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.x3c.onClick(android.view.View):void");
            }
        });
        this.G = g4;
        frameLayout2.addView(g3, dve.e(44, 36, 51));
        viewGroup.addView(g4, dve.e(64, 48, 51));
        ye7.t1(i).h4.n(3, j2, false);
        SharedPreferences sharedPreferences = ye7.t1(i).Y3;
        if (z && ow6.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z3 = (z && ow6.v("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.T = z3;
        if (z3) {
            i2 = 2131231891;
        } else {
            i2 = 2131231888;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.T) {
            i3 = 2131231889;
        } else {
            i3 = 2131231891;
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
        s1f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = 0;
        int i2 = op7.t5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            op7.f(i3).b(this, i2);
            op7.f(i3).b(this, 2);
            s1c s1cVar = ye7.t1(i3).h4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = s1cVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            s1cVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = ye7.t1(i3).h4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        op7.f(i3).n(this, i2);
        op7.f(i3).n(this, 2);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        m();
    }

    @Override
    public final void X(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(2131231889);
            this.I.setImageResource(2131231888);
            SharedPreferences.Editor edit = ye7.t1(this.e).Y3.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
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
        ofFloat.addUpdateListener(new w1c(this, (byte) 3));
        this.e0.addListener(new b4a((byte) 9, this, z));
        this.e0.setInterpolator(fc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z6));
    }

    public final void b() {
        int i = brb.z6;
        wqb wqbVar = this.h;
        int v0 = brb.v0(i, wqbVar);
        int v02 = brb.v0(brb.Fi, wqbVar);
        int f = co2.f(1.0f - this.V, v0, v02);
        int f2 = co2.f(this.V, v0, v02);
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
        ArrayList l = ye7.t1(this.e).h4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.k0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ye7.t5;
            if ((intValue & 512) > 0) {
                ye7.t1(this.e).h4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + hm.L(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + hm.L(50.0f)));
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
        fn0 fn0Var = this.N;
        float f = fn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(hm.R1(0.4f, 1.0f, f));
        imageView.setScaleY(hm.R1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(hm.R1(0.4f, 1.0f, f));
        imageView2.setScaleY(hm.R1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - fn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(hm.R1(0.4f, 1.0f, f2));
        imageView3.setScaleY(hm.R1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(hm.R1(0.4f, 1.0f, f2));
        imageView4.setScaleY(hm.R1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float R1 = hm.R1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(R1);
        if ((1.0f - this.b.e) * (1.0f - this.V) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - hm.L(50.0f)) - this.Q) + hm.U1(h(i4c.c), hm.L(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.R + hm.U1(h(i4c.a), -hm.L(43.0f), 0));
    }

    public i4c getCurrentTabsPosition() {
        if (this.U) {
            return i4c.b;
        }
        if (this.T) {
            return i4c.c;
        }
        return i4c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(i4c i4cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (i4cVar == i4c.b) {
            return this.V * f;
        }
        if ((i4cVar == i4c.a && !this.T) || (i4cVar == i4c.c && this.T)) {
            return (1.0f - this.V) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.V > 0.5f) {
            int i = 0;
            while (true) {
                c4c c4cVar = this.K;
                if (i >= c4cVar.getChildCount()) {
                    break;
                }
                ebc G = c4cVar.g3.G(RecyclerView.S(c4cVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                a4c a4cVar = this.y;
                if (i2 >= a4cVar.getChildCount()) {
                    break;
                }
                ebc G2 = a4cVar.g3.G(RecyclerView.S(a4cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        s1c s1cVar = ye7.t1(this.e).h4;
        long j = this.f;
        if (!s1cVar.e(-j)) {
            s1cVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            kfc kfcVar = this.j0;
            if (kfcVar != null) {
                kfcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        kfc kfcVar2 = this.h0;
        if (kfcVar2 != null) {
            kfcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        ye7 ye7Var;
        final m4c m4cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final m4c m4cVar2;
        boolean z2;
        int i5;
        String M02;
        int i6;
        bw5 bw5Var;
        int i7 = this.e;
        ye7 t1 = ye7.t1(i7);
        long j = this.f;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i8 < 0) {
            chat = t1.N0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i8 > 0) {
            user = t1.Y1(Long.valueOf(j));
        } else {
            user = null;
        }
        zv1 zv1Var = this.s;
        final bw5 J = bw5.J(zv1Var, view);
        if (de2.p0(chat)) {
            long n = fh3.n(tL_forumTopic.from_id);
            if (n == 0 || !de2.A(i7, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = chat;
            bw5 bw5Var2 = J;
            bw5Var2.b(2131232098, nd6.M0(2131752022, null), new o39(this, bw5Var2, n, chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (de2.p0(chat2) && de2.A(i7, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat N0 = ye7.t1(i7).N0(Long.valueOf(j2));
            TLRPC.User Y1 = ye7.t1(i7).Y1(Long.valueOf(n));
            bw5 bw5Var3 = bw5Var2;
            if (Y1 != null) {
                bw5Var3 = bw5Var2;
                if (de2.w(2, N0)) {
                    bw5Var2.b(2131232334, nd6.M0(2131753687, null), null, false);
                    a8 z3 = bw5Var2.z();
                    z3.setVisibility(8);
                    ye7 t12 = ye7.t1(i7);
                    fu5 fu5Var = new fu5(this, z3, bw5Var2, j2, Y1, N0, (byte) 3);
                    bw5Var3 = bw5Var2;
                    t12.L0(N0, Y1, fu5Var);
                }
            }
            m4cVar2 = this;
            bw5Var = bw5Var3;
        } else {
            if (!de2.y(15, chat) && !nec.x(user)) {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                ye7Var = t1;
                m4cVar = this;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232419;
                    i2 = 2131751385;
                } else {
                    i = 2131232299;
                    i2 = 2131751386;
                }
                ye7Var = t1;
                m4cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                J.b(i, nd6.M0(i2, null), new gwa(this, J, ye7Var, tL_forumTopic, (byte) 14), false);
                if (tL_forumTopic2.pinned && !z) {
                    J.b(2131232798, nd6.M0(2131750638, null), new v3c(m4cVar, (byte) 1), false);
                }
                i3 = 15;
            }
            if (de2.y(i3, chat) || nec.x(user)) {
                J.b(2131232509, nd6.M0(2131751149, null), new Runnable(m4cVar) {
                    public final m4c b;

                    {
                        this.b = m4cVar;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        m4c m4cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        bw5 bw5Var4 = J;
                        switch (b) {
                            case 0:
                                bw5Var4.u();
                                m4cVar3.s.presentFragment(y0c.f0(-m4cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                bw5Var4.u();
                                ye7.t1(m4cVar3.e).h4.z(tL_forumTopic3.id, -m4cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                bw5Var4.u();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                kd kdVar = new kd((byte) 10);
                                m4c m4cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m4cVar4.getContext());
                                String J0 = nd6.J0(hashSet.size(), "DeleteTopics");
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = m4cVar4.f0;
                                if (hashSet.size() == 1) {
                                    ieVar.U = nd6.a0(null, null, 2131751431, ye7.t1(m4cVar4.e).h4.f(-m4cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    ieVar.U = nd6.M0(2131751430, null);
                                }
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new op1(m4cVar4, arrayList, j4, hashSet, kdVar));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), new okb((byte) 13));
                                ieVar.show();
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = zv1Var.getCurrentAccount();
            wqb resourceProvider = zv1Var.getResourceProvider();
            long j5 = m4cVar.f;
            md2 md2Var = new md2(J, currentAccount, j5, j4, zv1Var, resourceProvider);
            bw5 K = J.K();
            K.b(2131232063, nd6.M0(2131753717, null), new vo1(J, (byte) 0), false);
            K.b(2131232409, nd6.M0(2131744971, null), new lc7(J, currentAccount, j5, j4, K, zv1Var, resourceProvider), false);
            a8 z4 = K.z();
            K.b(2131232264, nd6.M0(2131748030, null), new er6(J, resourceProvider, currentAccount, md2Var, (byte) 16), false);
            K.b(2131232112, nd6.M0(2131747612, null), new zw4(J, j5, j4, zv1Var, resourceProvider, (byte) 3), false);
            K.b(0, "", new nd2(J, currentAccount, j5, j4, zv1Var, resourceProvider), false);
            new od2(currentAccount, j5, j4, K.z(), z4).run();
            long j6 = m4cVar.f;
            ye7 ye7Var2 = ye7Var;
            if (ye7Var2.q2(j6, tL_forumTopic2.id, null)) {
                M0 = nd6.M0(2131743472, null);
                i4 = 2131232418;
            } else {
                M0 = nd6.M0(2131748036, null);
                i4 = 2131232262;
            }
            int i9 = i4;
            TLRPC.Chat chat3 = chat;
            m4cVar2 = this;
            final bw5 bw5Var4 = J;
            bw5Var4.b(i9, M0, new pza(m4cVar2, ye7Var2, tL_forumTopic, J, K, (byte) 7), false);
            if (de2.i(i7, chat3, tL_forumTopic) && !nec.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = nd6.M0(2131745779, null);
                    i6 = 2131232412;
                } else {
                    M02 = nd6.M0(2131751972, null);
                    i6 = 2131232410;
                }
                i5 = 1;
                z2 = false;
                bw5Var4.b(i6, M02, new Runnable(m4cVar2) {
                    public final m4c b;

                    {
                        this.b = m4cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        m4c m4cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        bw5 bw5Var42 = bw5Var4;
                        switch (b) {
                            case 0:
                                bw5Var42.u();
                                m4cVar3.s.presentFragment(y0c.f0(-m4cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                bw5Var42.u();
                                ye7.t1(m4cVar3.e).h4.z(tL_forumTopic3.id, -m4cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                bw5Var42.u();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                kd kdVar = new kd((byte) 10);
                                m4c m4cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m4cVar4.getContext());
                                String J0 = nd6.J0(hashSet.size(), "DeleteTopics");
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = m4cVar4.f0;
                                if (hashSet.size() == 1) {
                                    ieVar.U = nd6.a0(null, null, 2131751431, ye7.t1(m4cVar4.e).h4.f(-m4cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    ieVar.U = nd6.M0(2131751430, null);
                                }
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new op1(m4cVar4, arrayList, j42, hashSet, kdVar));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), new okb((byte) 13));
                                ieVar.show();
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            } else {
                z2 = false;
                i5 = 1;
            }
            bw5Var = bw5Var4;
            if (de2.e(i7, chat3, tL_forumTopic)) {
                bw5Var4.b(2131232114, nd6.J0(i5, "DeleteTopics"), new Runnable(m4cVar2) {
                    public final m4c b;

                    {
                        this.b = m4cVar2;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        m4c m4cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        bw5 bw5Var42 = bw5Var4;
                        switch (b) {
                            case 0:
                                bw5Var42.u();
                                m4cVar3.s.presentFragment(y0c.f0(-m4cVar3.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                bw5Var42.u();
                                ye7.t1(m4cVar3.e).h4.z(tL_forumTopic3.id, -m4cVar3.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                bw5Var42.u();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                kd kdVar = new kd((byte) 10);
                                m4c m4cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m4cVar4.getContext());
                                String J0 = nd6.J0(hashSet.size(), "DeleteTopics");
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = m4cVar4.f0;
                                if (hashSet.size() == 1) {
                                    ieVar.U = nd6.a0(null, null, 2131751431, ye7.t1(m4cVar4.e).h4.f(-m4cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    ieVar.U = nd6.M0(2131751430, null);
                                }
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new op1(m4cVar4, arrayList, j42, hashSet, kdVar));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), new okb((byte) 13));
                                ieVar.show();
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, z2);
                bw5Var = bw5Var4;
            }
        }
        boolean z5 = view instanceof h4c;
        wqb wqbVar = m4cVar2.h;
        if (z5) {
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(brb.v0(brb.G8, wqbVar));
            bw5Var.X(drawable);
            bw5Var.b0(hm.L(16.0f), 0.0f);
        } else if (z) {
            bw5Var.X(brb.b0(hm.L(16.0f), brb.v0(brb.d6, wqbVar)));
            bw5Var.W(5);
        } else {
            int L = hm.L(5.0f);
            int L2 = hm.L(5.0f);
            int v0 = brb.v0(brb.d6, wqbVar);
            float f = L;
            float f2 = L2;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            bw5Var.X(shapeDrawable);
        }
        bw5Var.a0();
        return true;
    }

    public final void m() {
        zp1 zp1Var = this.S;
        if (zp1Var != null) {
            zp1Var.run();
        }
        f();
        float h = h(i4c.b);
        int i = 0;
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(hm.U1(h, -hm.L(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = brb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        wqb wqbVar = this.h;
        asb.s(imageView, i2, wqbVar, mode);
        asb.s(this.G, i2, wqbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        a4c a4cVar = this.y;
        boolean canScrollHorizontally = a4cVar.canScrollHorizontally(-1);
        a4cVar.g3.O(true);
        if (!canScrollHorizontally) {
            a4cVar.x0(0);
        }
        c4c c4cVar = this.K;
        boolean canScrollVertically = c4cVar.canScrollVertically(-1);
        c4cVar.g3.O(true);
        if (!canScrollVertically) {
            c4cVar.x0(0);
        }
        hm.c3(new v3c(this, (byte) 0));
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
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        boolean z;
        this.f0 = j;
        a4c a4cVar = this.y;
        a4cVar.g3.O(true);
        a4cVar.invalidate();
        this.K.g3.O(true);
        l4c l4cVar = this.E;
        if (l4cVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            l4cVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(kfc kfcVar) {
        this.j0 = kfcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(kfc kfcVar) {
        this.h0 = kfcVar;
    }

    public void setSideMenuBackgroundDrawable(jm0 jm0Var) {
        this.O = jm0Var;
        jm0Var.s(hm.L(16.0f));
        this.O.r(hm.L(7.0f));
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

    public void setTopMenuBackgroundDrawable(jm0 jm0Var) {
        this.P = jm0Var;
        jm0Var.s(hm.L(18.0f));
        this.P.r(hm.L(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
