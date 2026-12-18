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
public final class ekc extends FrameLayout implements r18, df4, c6c {
    public final dkc H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final ujc N;
    public long O;
    public long P;
    public final fo0 Q;
    public hn0 R;
    public hn0 S;
    public float T;
    public float U;
    public er1 V;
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
    public final f6c h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public rvc k0;
    public Runnable l0;
    public rvc m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final zw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final sjc y;

    public ekc(Activity activity, zw1 zw1Var, int i, long j, boolean z, f6c f6cVar) {
        super(activity);
        FrameLayout frameLayout;
        float f;
        int i2;
        int i3;
        boolean z2;
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 380L, true);
        this.b = new fo0(1, this, i83Var, 380L, false);
        this.Q = new fo0(0, new ljc(this), i83Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = zw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = f6cVar;
        long j2 = -j;
        this.n = dg2.p0(ep7.s1(i).M0(Long.valueOf(j2)));
        boolean x = muc.x(ep7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        this.w = !ny6.w("topics_end_reached_", j2, ztc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        ?? frameLayout2 = new FrameLayout(activity);
        this.x = frameLayout2;
        addView(frameLayout2, zdf.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.M = frameLayout3;
        addView(frameLayout3, zdf.d(64, -1.0f, 115, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z3 = true;
        sjc sjcVar = new sjc(this, activity, i, new rvc(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                khc khcVar;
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
                ekc ekcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z11 = ekcVar.r;
                        int i5 = ekcVar.e;
                        ep7 s1 = ep7.s1(i5);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i5).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z12 = ekcVar.n;
                        int i6 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ekcVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((zqc) y40.g(1, arrayList)).z |= 8;
                                            }
                                            kscVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kscVar.M();
                                        z5 = true;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z12) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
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
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        khc khcVar3 = khcVar2;
                        if (z5) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ny6.e(((zqc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z14 = ekcVar.n;
                        int i11 = ekcVar.e;
                        ep7 s12 = ep7.s1(i11);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i11).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i11).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z15 = ekcVar.r;
                        if (!z15) {
                            int i12 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ekcVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            kscVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kscVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i15 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i16 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        }, new ljc(this), new ljc(this), f6cVar);
        this.y = sjcVar;
        sjcVar.L1(new rvc(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                khc khcVar;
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
                ekc ekcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z11 = ekcVar.r;
                        int i5 = ekcVar.e;
                        ep7 s1 = ep7.s1(i5);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i5).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z12 = ekcVar.n;
                        int i6 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ekcVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((zqc) y40.g(1, arrayList)).z |= 8;
                                            }
                                            kscVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kscVar.M();
                                        z5 = true;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z12) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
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
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        khc khcVar3 = khcVar2;
                        if (z5) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ny6.e(((zqc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z14 = ekcVar.n;
                        int i11 = ekcVar.e;
                        ep7 s12 = ep7.s1(i11);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i11).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i11).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z15 = ekcVar.r;
                        if (!z15) {
                            int i12 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ekcVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            kscVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kscVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i15 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i16 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        sjcVar.setWillNotDraw(false);
        sjcVar.k3.r = false;
        sjcVar.getContext();
        zi2 zi2Var = new zi2((ViewGroup) sjcVar, (byte) 8);
        sjcVar.j3 = zi2Var;
        sjcVar.setLayoutManager(zi2Var);
        frameLayout2.addView(sjcVar, zdf.d(-1, -1.0f, 119, 41.0f, 0.0f, 0.0f, 0.0f));
        sjcVar.l(new tjc(this, (byte) 0));
        if (x) {
            dkc dkcVar = new dkc(i, f6cVar, activity);
            this.H = dkcVar;
            if (this.i0 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dkcVar.c(true, false, z2);
            dkcVar.setOnClickListener(new View.OnClickListener(this) {
                public final ekc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(android.view.View r4) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.pjc.onClick(android.view.View):void");
                }
            });
            frameLayout = frameLayout3;
            frameLayout.addView(dkcVar, zdf.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            frameLayout = frameLayout3;
            this.H = null;
        }
        ViewGroup viewGroup = frameLayout;
        ujc ujcVar = new ujc(activity, i, new rvc(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                khc khcVar;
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
                ekc ekcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z11 = ekcVar.r;
                        int i5 = ekcVar.e;
                        ep7 s1 = ep7.s1(i5);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i5).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z12 = ekcVar.n;
                        int i6 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ekcVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((zqc) y40.g(1, arrayList)).z |= 8;
                                            }
                                            kscVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kscVar.M();
                                        z5 = true;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z12) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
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
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        khc khcVar3 = khcVar2;
                        if (z5) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ny6.e(((zqc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z14 = ekcVar.n;
                        int i11 = ekcVar.e;
                        ep7 s12 = ep7.s1(i11);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i11).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i11).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z15 = ekcVar.r;
                        if (!z15) {
                            int i12 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ekcVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            kscVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kscVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i15 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i16 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        }, new ljc(this), new ljc(this), f6cVar);
        this.N = ujcVar;
        ujcVar.L1(new rvc(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                boolean z4;
                boolean z5;
                boolean z6;
                long j3;
                khc khcVar;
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
                ekc ekcVar = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z11 = ekcVar.r;
                        int i5 = ekcVar.e;
                        ep7 s1 = ep7.s1(i5);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i5).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z12 = ekcVar.n;
                        int i6 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z12;
                        if (ekcVar.i0 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        M.N(z4);
                        arrayList.add(M);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i9;
                                    i7 = i8;
                                    z11 = z6;
                                } else {
                                    if (!tL_forumTopic.pinned) {
                                        if (z5) {
                                            if (!arrayList.isEmpty()) {
                                                ((zqc) y40.g(1, arrayList)).z |= 8;
                                            }
                                            kscVar.L();
                                            z5 = false;
                                        }
                                    } else if (!z5) {
                                        kscVar.M();
                                        z5 = true;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z12) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z12) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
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
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        boolean z13 = z11;
                        khc khcVar3 = khcVar2;
                        if (z5) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z13 && !z12) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i10 = 0; i10 < arrayList2.size(); i10 = ny6.e(((zqc) arrayList2.get(i10)).d, i10, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        return;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z14 = ekcVar.n;
                        int i11 = ekcVar.e;
                        ep7 s12 = ep7.s1(i11);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i11).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i11).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z15 = ekcVar.r;
                        if (!z15) {
                            int i12 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z14;
                            M7.z = z15 ? 1 : 0;
                            if (ekcVar.i0 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            M7.N(z10);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z8 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = l2.get(i13);
                                i13++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z15) {
                                    i4 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i4;
                                    }
                                } else {
                                    i4 = size2;
                                }
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i4;
                                } else {
                                    if (!tL_forumTopic2.pinned) {
                                        if (z8) {
                                            kscVar2.L();
                                            z8 = false;
                                        }
                                    } else if (!z8) {
                                        kscVar2.M();
                                        z8 = true;
                                    }
                                    int i14 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z14) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z14) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                                    X12 = user;
                                    size2 = i4;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z8 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z8) {
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i15 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z15 && !z14) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i16 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        ujcVar.k3.r = false;
        ujcVar.setClipToPadding(false);
        ujcVar.setClipChildren(false);
        if (x) {
            f = 90.0f;
        } else {
            f = 48.0f;
        }
        viewGroup.addView(ujcVar, zdf.d(-1, -1.0f, 119, 0.0f, f, 0.0f, 0.0f));
        ujcVar.l(new tjc(this, (byte) 1));
        ImageView g = g(activity, 2131231896, new View.OnClickListener(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pjc.onClick(android.view.View):void");
            }
        });
        this.K = g;
        ImageView g2 = g(activity, 2131231896, new View.OnClickListener(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pjc.onClick(android.view.View):void");
            }
        });
        this.L = g2;
        frameLayout2.addView(g, zdf.e(44, 36, 51));
        viewGroup.addView(g2, zdf.e(64, 48, 51));
        ImageView g3 = g(activity, 2131232371, new View.OnClickListener(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pjc.onClick(android.view.View):void");
            }
        });
        this.I = g3;
        ImageView g4 = g(activity, 2131232371, new View.OnClickListener(this) {
            public final ekc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(android.view.View r4) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.pjc.onClick(android.view.View):void");
            }
        });
        this.J = g4;
        frameLayout2.addView(g3, zdf.e(44, 36, 51));
        viewGroup.addView(g4, zdf.e(64, 48, 51));
        ep7.s1(i).m4.n(3, j2, false);
        SharedPreferences sharedPreferences = ep7.s1(i).d4;
        if (z && ny6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z3 = (z && ny6.w("topicssidetabsb", j, sharedPreferences, false)) ? false : false;
        this.W = z3;
        if (z3) {
            i2 = 2131231898;
        } else {
            i2 = 2131231895;
        }
        g2.setImageResource(i2);
        o(false);
        if (!this.W) {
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
        nkf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = 0;
        int i2 = v18.v5;
        long j = this.f;
        int i3 = this.e;
        if (z) {
            v18.f(i3).b(this, i2);
            v18.f(i3).b(this, 2);
            khc khcVar = ep7.s1(i3).m4;
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = khcVar.r;
            longSparseIntArray.put(j2, longSparseIntArray.get(j2, 0) + 1);
            khcVar.y(j2, true);
            return;
        }
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = ep7.s1(i3).m4.r;
        int i4 = longSparseIntArray2.get(j3, 0) - 1;
        if (i4 >= 0) {
            i = i4;
        }
        longSparseIntArray2.put(j3, i);
        v18.f(i3).n(this, i2);
        v18.f(i3).n(this, 2);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        ofFloat.addUpdateListener(new grb(this, (byte) 14));
        this.h0.addListener(new tsa((byte) 8, this, z));
        this.h0.setInterpolator(fe2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    public final void b() {
        int i = j6c.t6;
        f6c f6cVar = this.h;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.xi, f6cVar);
        int f = lq2.f(1.0f - this.b0, u0, u02);
        int f2 = lq2.f(this.b0, u0, u02);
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
        ArrayList l = ep7.s1(this.e).m4.l(-this.f);
        if (l != null && !l.isEmpty() && !this.n0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a.a(z2, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ep7.z5;
            if ((intValue & 512) > 0) {
                ep7.s1(this.e).m4.y(-j, false);
                n();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + cm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + cm.M(50.0f)));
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
        imageView.setScaleX(cm.U1(0.4f, 1.0f, f));
        imageView.setScaleY(cm.U1(0.4f, 1.0f, f));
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
        imageView2.setScaleX(cm.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(cm.U1(0.4f, 1.0f, f));
        if (i4 > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        float f2 = 1.0f - fo0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(cm.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(cm.U1(0.4f, 1.0f, f2));
        int i6 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(cm.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(cm.U1(0.4f, 1.0f, f2));
        if (i6 > 0) {
            i5 = 0;
        }
        imageView4.setVisibility(i5);
    }

    public final void f() {
        int i;
        float U1 = cm.U1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        if ((1.0f - this.b.e) * (1.0f - this.b0) * this.a.e > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - cm.M(50.0f)) - this.T) + cm.X1(h(akc.c), cm.M(43.0f), 0));
            return;
        }
        frameLayout.setTranslationY(this.U + cm.X1(h(akc.a), -cm.M(43.0f), 0));
    }

    public akc getCurrentTabsPosition() {
        if (this.a0) {
            return akc.b;
        }
        if (this.W) {
            return akc.c;
        }
        return akc.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(akc akcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (akcVar == akc.b) {
            return this.b0 * f;
        }
        if ((akcVar == akc.a && !this.W) || (akcVar == akc.c && this.W)) {
            return (1.0f - this.b0) * f;
        }
        return 0.0f;
    }

    public final boolean i() {
        if (this.b0 > 0.5f) {
            int i = 0;
            while (true) {
                ujc ujcVar = this.N;
                if (i >= ujcVar.getChildCount()) {
                    break;
                }
                zqc G = ujcVar.k3.G(RecyclerView.U(ujcVar.getChildAt(i)));
                if (G == null || !G.s) {
                    i++;
                } else {
                    return true;
                }
            }
        } else {
            int i2 = 0;
            while (true) {
                sjc sjcVar = this.y;
                if (i2 >= sjcVar.getChildCount()) {
                    break;
                }
                zqc G2 = sjcVar.k3.G(RecyclerView.U(sjcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        khc khcVar = ep7.s1(this.e).m4;
        long j = this.f;
        if (!khcVar.e(-j)) {
            khcVar.o(-j);
        }
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            rvc rvcVar = this.m0;
            if (rvcVar != null) {
                rvcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        rvc rvcVar2 = this.k0;
        if (rvcVar2 != null) {
            rvcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        TLRPC.Chat chat;
        TLRPC.User user;
        int i;
        int i2;
        zw1 zw1Var;
        TLRPC.Chat chat2;
        final ekc ekcVar;
        ekc ekcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final ekc ekcVar3;
        String M02;
        int i4;
        y56 y56Var;
        int i5 = this.e;
        final ep7 s1 = ep7.s1(i5);
        long j = this.f;
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 < 0) {
            chat = s1.M0(Long.valueOf(-j));
        } else {
            chat = null;
        }
        if (i6 > 0) {
            user = s1.X1(Long.valueOf(j));
        } else {
            user = null;
        }
        zw1 zw1Var2 = this.s;
        final y56 L = y56.L(zw1Var2, view);
        if (dg2.p0(chat)) {
            long n = gl3.n(tL_forumTopic.from_id);
            if (n == 0 || !dg2.A(i5, chat, 24)) {
                return false;
            }
            TLRPC.Chat chat3 = chat;
            y56 y56Var2 = L;
            y56Var2.b(2131232106, on6.M0(2131752048, null), new zg9(this, y56Var2, n, chat3, (byte) 17), false);
            long j2 = chat3.id;
            if (dg2.p0(chat3) && dg2.A(i5, chat3, 24)) {
                long j3 = chat3.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M03 = ep7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(n));
            y56 y56Var3 = y56Var2;
            if (X1 != null) {
                y56Var3 = y56Var2;
                if (dg2.w(2, M03)) {
                    y56Var2.b(2131232342, on6.M0(2131753712, null), null, false);
                    c8 B = y56Var2.B();
                    B.setVisibility(8);
                    ep7 s12 = ep7.s1(i5);
                    b46 b46Var = new b46(this, B, y56Var2, j2, X1, M03, (byte) 3);
                    y56Var3 = y56Var2;
                    s12.K0(M03, X1, b46Var);
                }
            }
            ekcVar3 = this;
            r15 = 1;
            y56Var = y56Var3;
        } else {
            TLRPC.Chat chat4 = chat;
            if (!dg2.y(15, chat4) && !muc.x(user)) {
                ekcVar = this;
                zw1Var = zw1Var2;
                chat2 = chat4;
            } else {
                if (tL_forumTopic.pinned) {
                    i = 2131232427;
                    i2 = 2131751411;
                } else {
                    i = 2131232307;
                    i2 = 2131751412;
                }
                int i7 = i;
                zw1Var = zw1Var2;
                chat2 = chat4;
                ekcVar = this;
                L.b(i7, on6.M0(i2, null), new Runnable(ekcVar) {
                    public final ekc b;

                    {
                        this.b = ekcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var4 = L;
                        ekc ekcVar4 = this.b;
                        switch (b) {
                            case 0:
                                y56Var4.v();
                                s1.m4.t(-ekcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ekcVar4.s);
                                return;
                            default:
                                y56Var4.v();
                                long j4 = ekcVar4.f;
                                ep7 ep7Var = s1;
                                ep7Var.w3(j4, tL_forumTopic3.id);
                                long j5 = ekcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                ep7Var.r3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                sr7.a0(ekcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(2131232812, on6.M0(2131750664, null), new mjc(ekcVar, (byte) 1), false);
                }
            }
            if (dg2.y(15, chat2) || muc.x(user)) {
                L.b(2131232522, on6.M0(2131751175, null), new Runnable(ekcVar) {
                    public final ekc b;

                    {
                        this.b = ekcVar;
                    }

                    @Override
                    public final void run() {
                        ?? r4;
                        byte b = r4;
                        ekc ekcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var4 = L;
                        switch (b) {
                            case 0:
                                y56Var4.v();
                                ekcVar4.s.presentFragment(qgc.m0(-ekcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                y56Var4.v();
                                ep7.s1(ekcVar4.e).m4.z(tL_forumTopic3.id, -ekcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                y56Var4.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                ekc ekcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ekcVar5.getContext());
                                String J0 = on6.J0(hashSet.size(), "DeleteTopics");
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = ekcVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    eeVar.X = on6.a0(null, null, 2131751457, ep7.s1(ekcVar5.e).m4.f(-ekcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    eeVar.X = on6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131751557, r4), new tq1(ekcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(on6.M0(2131752564, r4), new nhc((byte) 1));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, r4);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = on6.M0(2131748363, null);
                Runnable runnable = new Runnable(ekcVar) {
                    public final ekc b;

                    {
                        this.b = ekcVar;
                    }

                    @Override
                    public final void run() {
                        int i8;
                        byte b = r5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var4 = L;
                        ekc ekcVar4 = this.b;
                        switch (b) {
                            case 0:
                                y56Var4.v();
                                s1.m4.t(-ekcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ekcVar4.s);
                                return;
                            default:
                                y56Var4.v();
                                long j4 = ekcVar4.f;
                                ep7 ep7Var = s1;
                                ep7Var.w3(j4, tL_forumTopic3.id);
                                long j5 = ekcVar4.f;
                                int i9 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                if (message != null) {
                                    i8 = message.date;
                                } else {
                                    i8 = 0;
                                }
                                ep7Var.r3(j5, i9, 0, i8, false, tL_forumTopic3.id, 0, true, 0);
                                sr7.a0(ekcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                return;
                        }
                    }
                };
                ekcVar2 = ekcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(2131232229, M04, runnable, false);
            } else {
                ekcVar2 = ekcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = zw1Var.getCurrentAccount();
            f6c resourceProvider = zw1Var.getResourceProvider();
            long j5 = ekcVar2.f;
            nf2 nf2Var = new nf2(L, currentAccount, j5, j4, zw1Var, resourceProvider);
            y56 M = L.M();
            M.b(2131232071, on6.M0(2131753742, null), new aq1(L, (byte) 0), false);
            zw1 zw1Var3 = zw1Var;
            M.b(2131232417, on6.M0(2131744873, null), new mm7(L, currentAccount, j5, j4, M, zw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(2131232272, on6.M0(2131747983, null), new i17(L, resourceProvider, currentAccount, nf2Var, (byte) 16), false);
            M.b(2131232120, on6.M0(2131747523, null), new b45(L, j5, j4, zw1Var3, resourceProvider, (byte) 3), false);
            M.b(0, "", new of2(L, currentAccount, j5, j4, zw1Var3, resourceProvider), false);
            new pf2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(ekcVar2.f, tL_forumTopic2.id, null)) {
                M0 = on6.M0(2131743371, null);
                i3 = 2131232426;
            } else {
                M0 = on6.M0(2131747989, null);
                i3 = 2131232270;
            }
            TLRPC.Chat chat5 = chat2;
            int i8 = i3;
            ekcVar3 = this;
            final y56 y56Var4 = L;
            y56Var4.b(i8, M0, new keb((Object) ekcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (dg2.i(i5, chat5, tL_forumTopic) && !muc.w(user)) {
                if (tL_forumTopic.closed) {
                    M02 = on6.M0(2131745687, null);
                    i4 = 2131232420;
                } else {
                    M02 = on6.M0(2131751998, null);
                    i4 = 2131232418;
                }
                y56Var4.b(i4, M02, new Runnable(ekcVar3) {
                    public final ekc b;

                    {
                        this.b = ekcVar3;
                    }

                    @Override
                    public final void run() {
                        ?? r4;
                        byte b = r4;
                        ekc ekcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var42 = y56Var4;
                        switch (b) {
                            case 0:
                                y56Var42.v();
                                ekcVar4.s.presentFragment(qgc.m0(-ekcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                y56Var42.v();
                                ep7.s1(ekcVar4.e).m4.z(tL_forumTopic3.id, -ekcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                y56Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                ekc ekcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ekcVar5.getContext());
                                String J0 = on6.J0(hashSet.size(), "DeleteTopics");
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ekcVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    eeVar.X = on6.a0(null, null, 2131751457, ep7.s1(ekcVar5.e).m4.f(-ekcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    eeVar.X = on6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131751557, r4), new tq1(ekcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(on6.M0(2131752564, r4), new nhc((byte) 1));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, r4);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
            }
            y56Var = y56Var4;
            if (dg2.e(i5, chat5, tL_forumTopic)) {
                y56Var4.b(2131232122, on6.J0(1, "DeleteTopics"), new Runnable(ekcVar3) {
                    public final ekc b;

                    {
                        this.b = ekcVar3;
                    }

                    @Override
                    public final void run() {
                        ?? r4;
                        byte b = r4;
                        ekc ekcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var42 = y56Var4;
                        switch (b) {
                            case 0:
                                y56Var42.v();
                                ekcVar4.s.presentFragment(qgc.m0(-ekcVar4.f, tL_forumTopic3.id));
                                return;
                            case 1:
                                y56Var42.v();
                                ep7.s1(ekcVar4.e).m4.z(tL_forumTopic3.id, -ekcVar4.f, !tL_forumTopic3.closed);
                                return;
                            default:
                                y56Var42.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                ekc ekcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ekcVar5.getContext());
                                String J0 = on6.J0(hashSet.size(), "DeleteTopics");
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ekcVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    eeVar.X = on6.a0(null, null, 2131751457, ep7.s1(ekcVar5.e).m4.f(-ekcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    eeVar.X = on6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131751557, r4), new tq1(ekcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(on6.M0(2131752564, r4), new nhc((byte) 1));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, r4);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                y56Var = y56Var4;
            }
        }
        boolean z2 = view instanceof zjc;
        f6c f6cVar = ekcVar3.h;
        if (z2) {
            ?? drawable = new Drawable();
            Paint paint = new Paint((int) r15);
            drawable.a = paint;
            drawable.b = new RectF();
            paint.setColor(j6c.u0(j6c.A8, f6cVar));
            y56Var.Z(drawable);
            y56Var.d0(cm.M(16.0f), 0.0f);
        } else if (z) {
            y56Var.Z(j6c.Y(cm.M(16.0f), j6c.u0(j6c.X5, f6cVar)));
            y56Var.Y(5);
        } else {
            int M2 = cm.M(5.0f);
            int M3 = cm.M(5.0f);
            int u0 = j6c.u0(j6c.X5, f6cVar);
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
            y56Var.Z(shapeDrawable);
        }
        y56Var.c0();
        return r15;
    }

    public final void m() {
        er1 er1Var = this.V;
        if (er1Var != null) {
            er1Var.run();
        }
        f();
        float h = h(akc.b);
        int i = 0;
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(cm.X1(h, -cm.M(78.0f), 0));
        if (h <= 0.0f) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        b();
        int i2 = j6c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        f6c f6cVar = this.h;
        m7c.s(imageView, i2, f6cVar, mode);
        m7c.s(this.J, i2, f6cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        sjc sjcVar = this.y;
        boolean canScrollHorizontally = sjcVar.canScrollHorizontally(-1);
        sjcVar.k3.O(true);
        if (!canScrollHorizontally) {
            sjcVar.B0(0);
        }
        ujc ujcVar = this.N;
        boolean canScrollVertically = ujcVar.canScrollVertically(-1);
        ujcVar.k3.O(true);
        if (!canScrollVertically) {
            ujcVar.B0(0);
        }
        cm.f3(new mjc(this, (byte) 0));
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
        sjc sjcVar = this.y;
        sjcVar.k3.O(true);
        sjcVar.invalidate();
        this.N.k3.O(true);
        dkc dkcVar = this.H;
        if (dkcVar != null) {
            if (j == 0) {
                z = true;
            } else {
                z = false;
            }
            dkcVar.c(true, false, z);
        }
    }

    public void setOnDialogSelected(rvc rvcVar) {
        this.m0 = rvcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(rvc rvcVar) {
        this.k0 = rvcVar;
    }

    public void setSideMenuBackgroundDrawable(hn0 hn0Var) {
        this.R = hn0Var;
        hn0Var.s(cm.M(16.0f));
        this.R.r(cm.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(hn0 hn0Var) {
        this.S = hn0Var;
        hn0Var.s(cm.M(18.0f));
        this.S.r(cm.M(7.0f));
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void z0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(2131231896);
            this.L.setImageResource(2131231895);
            SharedPreferences.Editor edit = ep7.s1(this.e).d4.edit();
            edit.putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }
}
