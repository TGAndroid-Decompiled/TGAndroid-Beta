package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class p82 extends k22 implements rle, twa, ax7 {
    public static final i63 H1 = rc2.V;
    public boolean A0;
    public ze A1;
    public int B0;
    public int B1;
    public int C0;
    public final mr8 C1;
    public int D0;
    public Drawable D1;
    public int E0;
    public Drawable E1;
    public int F0;
    public int F1;
    public int G0;
    public int G1;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public int L0;
    public final boolean M;
    public int M0;
    public final n82 N;
    public int N0;
    public final ome O;
    public int O0;
    public final e82 P;
    public int P0;
    public final y32 Q;
    public int Q0;
    public final g82 R;
    public int R0;
    public final bn5 S;
    public int S0;
    public u54 T;
    public int T0;
    public boolean U;
    public int U0;
    public boolean V;
    public int V0;
    public boolean W;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final boolean a0;
    public int a1;
    public final int b0;
    public final hcf b1;
    public final CharSequence[] c0;
    public final hcf c1;
    public final boolean[] d0;
    public final hcf[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final lzf i0;
    public final int[] i1;
    public boolean j0;
    public final o1 j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public int l1;
    public int m0;
    public boolean m1;
    public int n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public int q1;
    public boolean r0;
    public int r1;
    public boolean s0;
    public int s1;
    public final boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public boolean v0;
    public ds8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public o82 y0;
    public final Paint y1;
    public int z0;
    public x51 z1;

    public p82(w22 w22Var, Context context, boolean z, ule uleVar, Boolean bool) {
        super(w22Var, uleVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        hcf hcfVar = new hcf(this);
        this.b1 = hcfVar;
        hcf hcfVar2 = new hcf(this);
        this.c1 = hcfVar2;
        this.d1 = new hcf[]{hcfVar, hcfVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 20);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new mr8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = t9f.h(j5.a(this.d.Q2).a).p();
        this.a0 = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.r0 = booleanValue;
            this.t0 = booleanValue;
            boolean z2 = !booleanValue;
            this.l0 = z2;
            this.j0 = z2;
        }
        C0();
        paint.setColor(yle.u0(yle.Ql, this.c));
        this.d.B2.r.add(this);
        n82 n82Var = new n82(this, context, (byte) 0);
        this.N = n82Var;
        ome omeVar = new ome(context, null, (byte) 3);
        this.O = omeVar;
        setBlur3Capture(omeVar);
        this.r = true;
        this.n = true;
        e82 e82Var = new e82(this);
        this.P = e82Var;
        omeVar.setItemAnimator(e82Var);
        arrayList.clear();
        e82Var.m = false;
        e82Var.C = false;
        e82Var.o(i63.h);
        e82Var.n(350L);
        omeVar.setClipToPadding(false);
        omeVar.setVerticalScrollBarEnabled(false);
        omeVar.setSections(true);
        y32 y32Var = new y32(this, nm.M(65.0f) + this.d.W.c, omeVar, (byte) 3);
        this.Q = y32Var;
        omeVar.setLayoutManager(y32Var);
        y32Var.O = true;
        new n16(new t30(this, (byte) 3)).h(omeVar);
        addView(omeVar, euh.e(-1, -1, 51));
        omeVar.setPreserveFocusAfterLayout(true);
        omeVar.setAdapter(n82Var);
        omeVar.setOnItemClickListener(new v72(this, uleVar, w22Var, context));
        omeVar.setOnScrollListener(new x(this, (byte) 23));
        bn5 bn5Var = new bn5(context, 4);
        this.S = bn5Var;
        bn5Var.setAlpha(0.0f);
        bn5Var.setVisibility(4);
        addView(bn5Var, euh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = mk7.w1(this.d.Q2).r4.b0.f();
        this.i0 = new lzf(this.d.Q2);
        ex7.f(this.d.Q2).b(this, ex7.y0);
        if (p) {
            ex7.e().b(this, ex7.r4);
            ?? mpbVar = new mpb(context, this.d.Q2, null, uleVar);
            this.R = mpbVar;
            mpbVar.H = true;
            mpbVar.I = true;
            mpbVar.setHorizontalPadding(nm.M(24.0f));
            addView((View) mpbVar, euh.e(-2, 160, 51));
        }
        i0();
    }

    private int getAnswersMaxCount() {
        if (this.M) {
            return getMessagesController().r4.P3.f();
        }
        return getMessagesController().r4.Y.f();
    }

    private int getCurrentAccount() {
        w22 w22Var = this.d;
        if (w22Var != null) {
            return w22Var.Q2;
        }
        return t9f.w0;
    }

    private mk7 getMessagesController() {
        return mk7.w1(getCurrentAccount());
    }

    public static CharSequence n0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = nm.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static x51 v0(e eVar, int i, ubf ubfVar, jp1 jp1Var) {
        if (eVar == null) {
            return null;
        }
        x51 x51Var = new x51(eVar.getContext(), eVar, eVar.getResourceProvider(), jp1Var);
        x51Var.g3 = new b82(x51Var, ubfVar, eVar);
        x51Var.h3 = new c82(ubfVar, x51Var);
        x51Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        x51Var.X0(1, true);
        x51Var.a0(i);
        x51Var.y4 = new t72(ubfVar, (byte) 0);
        x51Var.b1 = new d82(x51Var, ubfVar, eVar);
        x51Var.c1 = new z11(ubfVar, x51Var, (byte) 29);
        x51Var.v0();
        x51Var.u(true, false);
        x51Var.show();
        return x51Var;
    }

    public final void A0(int i, vbf vbfVar, int i2, int i3) {
        h16 I = h16.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232346, fj6.M0(2131745800, null), new s72(this, i, (byte) 1), false);
        I.b(2131232123, fj6.M0(2131751521, null), new s72(this, i, (byte) 2), true);
        l4a l4aVar = new l4a(getContext(), this.c);
        I.p = new pn1(l4aVar, (byte) 1);
        I.j0 = nm.M(185.0f);
        I.b0();
        l4aVar.e(I);
        in0 c = l4aVar.n.c(null, null, false);
        c.q(awg.k(l4aVar.b));
        c.r(nm.M(8.0f));
        c.V.e = true;
        c.s(nm.M(16.0f));
        l4aVar.J = c;
        l4aVar.I = (Drawable) vbfVar.a(l4aVar.s);
        Point point = nm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - nm.M(8.0f), i5 - nm.M(8.0f), nm.M(8.0f) + i6, nm.M(8.0f) + i7);
        l4aVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) l4aVar.y.getLayoutParams()).gravity = 1;
        l4aVar.P = true;
        l4aVar.show();
    }

    @Override
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        ule uleVar = this.c;
        try {
            int u0 = yle.u0(yle.H6, uleVar);
            int u02 = yle.u0(yle.e7, uleVar);
            if (u0 != this.F1 || u02 != this.G1) {
                this.F1 = u0;
                this.G1 = u02;
                Drawable drawable = this.D1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.E1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
                }
                ome omeVar = this.O;
                if (omeVar != null) {
                    for (int i = 0; i < omeVar.getChildCount(); i++) {
                        View childAt = omeVar.getChildAt(i);
                        if (childAt instanceof pie) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void C0() {
        boolean z;
        int i;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.U0 = -1;
        this.Q0 = -1;
        this.W0 = -1;
        this.X0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.S0 = -1;
        this.V0 = -1;
        hcf hcfVar = this.b1;
        hcfVar.b = -1;
        hcf hcfVar2 = this.c1;
        hcfVar2.b = -1;
        this.a1 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.J0 = -1;
        this.I0 = -1;
        this.M0 = -1;
        this.C0 = -1;
        this.A0 = true;
        int i2 = 3;
        this.f1 = 3;
        this.B0 = 2;
        boolean z2 = this.M;
        if (!z2) {
            this.f1 = 4;
            this.C0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.G0 = i2;
        int i4 = i2 + 2;
        this.f1 = i4;
        this.H0 = i3;
        int i5 = this.e0;
        if (i5 != 0) {
            this.I0 = i4;
            i4 += i5;
            this.f1 = i4;
        }
        if (i5 != this.c0.length) {
            int i6 = i4 + 1;
            this.f1 = i6;
            this.J0 = i4;
            i4 = i6;
        }
        this.K0 = i4;
        int i7 = i4 + 2;
        this.f1 = i7;
        this.L0 = i4 + 1;
        if (z2) {
            i = i4 + 3;
            this.f1 = i;
            this.O0 = i7;
            if (this.v0) {
                int i8 = i4 + 4;
                this.f1 = i8;
                this.N0 = i;
                i = i8;
            }
        } else {
            bxb bxbVar = ((yv1) this.d.n1).e;
            if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i9 = this.f1;
                this.f1 = i9 + 1;
                this.Q0 = i9;
            } else {
                this.p0 = true;
            }
            int i10 = this.f1;
            int i11 = i10 + 1;
            this.f1 = i11;
            this.U0 = i10;
            if (!z) {
                int i12 = i10 + 2;
                this.f1 = i12;
                this.R0 = i11;
                i11 = i12;
            } else {
                this.l0 = false;
            }
            this.S0 = i11;
            this.T0 = i11 + 1;
            int i13 = i11 + 3;
            this.f1 = i13;
            this.V0 = i11 + 2;
            if (z) {
                hcfVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                hcfVar2.b = i11 + 4;
                if (hcfVar2.a) {
                    int i14 = i11 + 6;
                    this.f1 = i14;
                    this.a1 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.f1 = i15;
            this.W0 = i13;
            if (this.m0 != 0 || this.n0 != 0) {
                this.X0 = i15;
                int i16 = i13 + 3;
                this.Y0 = i13 + 2;
                int i17 = i13 + 4;
                this.f1 = i17;
                this.Z0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.f1 = i;
            this.M0 = i15;
            if (this.r0) {
                this.D0 = i;
                int i18 = i15 + 3;
                this.E0 = i15 + 2;
                int i19 = i15 + 4;
                this.f1 = i19;
                this.F0 = i18;
                i = i19;
            }
        }
        this.f1 = i + 1;
        this.P0 = i;
    }

    @Override
    public final void D(float f) {
        this.d.D(true);
    }

    @Override
    public final void I(boolean z) {
        g82 g82Var;
        if (!z && (g82Var = this.R) != null && !this.p1) {
            g82Var.f();
        }
    }

    @Override
    public final void J(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.M;
            int i3 = 0;
            int i4 = 1;
            w22 w22Var = this.d;
            CharSequence[] charSequenceArr = this.c0;
            if (z2) {
                CharSequence[] charSequenceArr2 = {n0(this.f0)};
                int i5 = w22Var.Q2;
                ArrayList<TLRPC.MessageEntity> Z = zz6.e0(i5).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                if (Z != null) {
                    int size = Z.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.MessageEntity messageEntity = Z.get(i6);
                        if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                            messageEntity.length = charSequence.length() - messageEntity.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                hvc hvcVar = new hvc();
                tL_messageMediaToDo.todo = hvcVar;
                boolean z3 = this.v0;
                if (z3 && this.u0) {
                    z = true;
                } else {
                    z = false;
                }
                hvcVar.others_can_append = z;
                hvcVar.others_can_complete = z3;
                hvcVar.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Z;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(n0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {n0(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Z2 = zz6.e0(i5).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        if (Z2 != null) {
                            int size2 = Z2.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.MessageEntity messageEntity2 = Z2.get(i8);
                                if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                    messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                                }
                            }
                        }
                        ?? tLObject = new TLObject();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tLObject.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        tLObject.title.entities = Z2;
                        tLObject.id = tL_messageMediaToDo.todo.list.size() + 1;
                        tL_messageMediaToDo.todo.list.add(tLObject);
                    }
                }
                qk.X(i5, w22Var.k0(), w22Var.f0() + 1, new xi7(this, (yv1) w22Var.n1, tL_messageMediaToDo, (byte) 15));
                return;
            }
            boolean z4 = this.r0;
            ome omeVar = this.O;
            boolean[] zArr = this.d0;
            if (z4 && !this.m1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(n0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                        ci9 N = omeVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof ds8) {
                                ds8 ds8Var = (ds8) view;
                                if (ds8Var.getTop() > nm.M(40.0f)) {
                                    g82 g82Var = this.R;
                                    if (g82Var != null) {
                                        g82Var.f();
                                    }
                                    String M0 = fj6.M0(2131746686, null);
                                    bn5 bn5Var = this.S;
                                    bn5Var.setText(M0);
                                    bn5Var.c(ds8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            int i11 = 0;
            while (true) {
                int length = charSequenceArr.length;
                mr8 mr8Var = this.C1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(n0(charSequenceArr[i11])) && mr8Var.b(i11) != null) {
                        this.k1 = true;
                        this.l1 = i11;
                        omeVar.E0(this.I0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {n0(this.f0)};
                    int i12 = w22Var.Q2;
                    ArrayList<TLRPC.MessageEntity> Z3 = zz6.e0(i12).Z(charSequenceArr4, true, true);
                    CharSequence charSequence3 = charSequenceArr4[0];
                    if (Z3 != null) {
                        int size3 = Z3.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            TLRPC.MessageEntity messageEntity3 = Z3.get(i13);
                            if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                                messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                            }
                        }
                    }
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                    gmc gmcVar = new gmc();
                    tL_messageMediaPoll.poll = gmcVar;
                    gmcVar.multiple_choice = this.q0;
                    gmcVar.quiz = this.r0;
                    gmcVar.public_voters = !this.p0;
                    gmcVar.open_answers = this.l0;
                    gmcVar.revoting_disabled = !this.j0;
                    gmcVar.shuffle_answers = this.k0;
                    gmcVar.subscribers_only = this.b1.a;
                    if (this.c1.a) {
                        ArrayList arrayList = this.e1;
                        if (!arrayList.isEmpty()) {
                            gmc gmcVar2 = tL_messageMediaPoll.poll;
                            gmcVar2.flags |= 4096;
                            gmcVar2.countries_iso2.addAll(arrayList);
                        }
                    }
                    gmc gmcVar3 = tL_messageMediaPoll.poll;
                    gmcVar3.creator = true;
                    int i14 = this.m0;
                    if (i14 != 0) {
                        gmcVar3.hide_results_until_close = this.o0;
                        gmcVar3.close_period = i14;
                        gmcVar3.flags |= 16;
                    } else {
                        int i15 = this.n0;
                        if (i15 != 0) {
                            gmcVar3.hide_results_until_close = this.o0;
                            gmcVar3.close_date = i15;
                            gmcVar3.flags |= 32;
                        }
                    }
                    gmcVar3.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Z3;
                    ArrayList arrayList2 = new ArrayList(this.b0);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(n0(charSequenceArr[i16]))) {
                            mr8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = n0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Z4 = zz6.e0(i12).Z(charSequenceArr5, i4, i4);
                            CharSequence charSequence4 = charSequenceArr5[i3];
                            if (Z4 != null) {
                                int size4 = Z4.size();
                                int i17 = i3;
                                while (i17 < size4) {
                                    TLRPC.MessageEntity messageEntity4 = Z4.get(i17);
                                    int i18 = i3;
                                    if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                        messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                                    }
                                    i17++;
                                    i3 = i18;
                                }
                            }
                            i2 = i3;
                            TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                            tL_pollAnswer.text = tL_textWithEntities2;
                            tL_textWithEntities2.text = charSequence4.toString();
                            tL_pollAnswer.text.entities = Z4;
                            byte[] bArr = new byte[1];
                            tL_pollAnswer.option = bArr;
                            bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                            if ((this.q0 || this.r0) && zArr[i16]) {
                                arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                            }
                            tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                        }
                        i16++;
                        i3 = i2;
                        i4 = 1;
                    }
                    int i19 = i3;
                    tL_messageMediaPoll.results = new jmc();
                    CharSequence n0 = n0(this.h0);
                    if (n0 != null) {
                        tL_messageMediaPoll.results.solution = n0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = n0;
                        ArrayList<TLRPC.MessageEntity> Z5 = zz6.e0(i12).Z(charSequenceArr6, true, true);
                        if (Z5 != null && !Z5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Z5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    qk.X(i12, w22Var.k0(), w22Var.f0() + 1, new bw0(this, (yv1) w22Var.n1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L() {
        n82 n82Var = this.N;
        if (n82Var != null) {
            n82Var.f();
        }
        if (this.a0) {
            o0(false);
            g82 g82Var = this.R;
            if (g82Var != null) {
                g82Var.f();
            }
            ds8 ds8Var = this.v1;
            if (ds8Var != null) {
                ds8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                nm.x1(this.v1.getEditField());
            }
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.w1;
        w22 w22Var = this.d;
        if (z2) {
            M = nm.M(52.0f);
            w22Var.M = false;
        } else {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - nm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.w0 && !w22Var.J && !this.p1) {
                z = true;
            } else {
                z = false;
            }
            w22Var.M = z;
        }
        int i4 = M + w22Var.W.c;
        this.x0 = true;
        int i5 = this.g1;
        ome omeVar = this.O;
        if (i5 != i4 || omeVar.getPaddingBottom() != this.f) {
            this.g1 = i4;
            omeVar.y1(0, 0, 0, this.f);
            omeVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        g0();
        if (this.a0) {
            int M2 = nm.M(50.0f);
            w22 w22Var = this.d;
            if (i > M2 && this.t1 && !nm.E && !w22Var.m()) {
                if (z) {
                    this.s1 = i;
                    mk7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    mk7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                if (z) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                if (this.w1) {
                    i2 += nm.M(120.0f);
                }
                int i3 = i2 + w22Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = w22Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    g0();
                    w22Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        if (z4) {
                            M = -nm.M(120.0f);
                        } else {
                            M = nm.M(120.0f);
                        }
                        e0(M);
                    }
                    this.x1 = this.w1;
                }
            }
            if (this.n1 != i || this.o1 != z) {
                this.n1 = i;
                this.o1 = z;
                boolean z5 = this.t1;
                ds8 ds8Var = this.v1;
                if (ds8Var != null) {
                    if (ds8Var.getEditField().isFocused() && ((w22Var.J || this.U) && i > 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.t1 = z2;
                } else {
                    this.t1 = false;
                    z2 = false;
                }
                if (z2 && this.p1) {
                    y0(0);
                }
                if (this.q1 != 0 && !(z3 = this.t1) && z3 != z5 && !this.p1) {
                    this.q1 = 0;
                    g0();
                    w22Var.B2.requestLayout();
                }
                if (this.t1 && this.V) {
                    this.V = false;
                    nm.r(this.j1);
                }
            }
        }
    }

    @Override
    public final void T(k22 k22Var) {
        w22 w22Var = this.d;
        try {
            w22Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(fj6.M0(2131743467, null));
        } else if (this.t0) {
            setHeaderTitle(fj6.M0(2131747865, null));
        } else {
            setHeaderTitle(fj6.M0(2131747866, null));
        }
        w22Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override
    public final void W() {
        this.O.E0(1);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Rl));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.Ei));
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.V6));
    }

    public final void d0() {
        g82 g82Var = this.R;
        if (g82Var != null) {
            g82Var.setDelegate(null);
            g82Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        n82 n82Var = this.N;
        if (i2 == length) {
            n82Var.s(this.J0);
        }
        n82Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        n82Var.g(this.K0);
        n82Var.g(this.P0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d5d d5dVar;
        if (i == ex7.y0) {
            sp6 sp6Var = (sp6) objArr[0];
            for (Map.Entry entry : this.i0.b.entrySet()) {
                if (entry.getValue() != null && (d5dVar = (d5d) sp6Var.f(((d5d) entry.getValue()).id)) != null) {
                    entry.setValue(d5dVar);
                }
            }
            mr8 mr8Var = this.C1;
            int size = mr8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                dr8 dr8Var = (dr8) mr8Var.a.get(i3);
                if (dr8Var instanceof ir8) {
                    k0((ir8) dr8Var, true);
                }
            }
        } else if (i == ex7.r4) {
            u54 u54Var = this.T;
            if (u54Var != null) {
                u54Var.T.n1();
            }
            ds8 ds8Var = this.v1;
            if (ds8Var != null) {
                int currentTextColor = ds8Var.getEditField().getCurrentTextColor();
                this.v1.getEditField().setTextColor(-1);
                this.v1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new bo1(this, f, (byte) 3));
        ofFloat.addListener(new x72(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    public final void f0() {
        boolean z;
        if (!this.r0 && !this.p0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.l0 = false;
        }
        int i = this.R0;
        if (i < 0) {
            return;
        }
        ci9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        bs8 bs8Var = (bs8) N.a;
        if (!z) {
            bs8Var.setChecked(false);
        }
        bs8Var.getCheckBox().a.a(!z, true);
    }

    public final void g0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return nm.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        ci9 W;
        int i;
        ome omeVar = this.O;
        if (omeVar.getChildCount() <= 1 || (childAt = omeVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = omeVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = omeVar.W(I);
        }
        mg9 mg9Var = (mg9) W;
        int y = (((int) childAt.getY()) - this.d.W.c) - nm.M(20.0f);
        if (y > 0 && mg9Var != null && mg9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || mg9Var == null || mg9Var.b() != 1) {
            y = i;
        }
        return nm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(17.0f) + getListTopPadding();
    }

    @Override
    public r22 getHeaderSpec() {
        r22 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.g1;
    }

    @Override
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override
    public int getOwnEmojiSearchPadding() {
        if (this.T != null && this.w1) {
            return nm.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -nm.M(3.0f);
    }

    @Override
    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        int i = yle.u5;
        ome omeVar = this.O;
        arrayList.add(new cne(omeVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(omeVar, 16, new Class[]{h82.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        int i2 = yle.j7;
        arrayList.add(new cne(omeVar, 262144, new Class[]{bm5.class}, new String[]{"textView2"}, (Drawable[]) null, (bne) null, i2));
        int i3 = yle.g6;
        arrayList.add(new cne(omeVar, 8388608, new Class[]{ds8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(omeVar, 8388608, new Class[]{ds8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(omeVar, 262144, new Class[]{ds8.class}, new String[]{"textView2"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(omeVar, 0, new Class[]{ds8.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i3));
        int i4 = yle.e7;
        arrayList.add(new cne(omeVar, 0, new Class[]{ds8.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i4));
        arrayList.add(new cne(omeVar, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        int i5 = yle.H6;
        arrayList.add(new cne(omeVar, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i5));
        arrayList.add(new cne(omeVar, 32, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, i5));
        arrayList.add(new cne(omeVar, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, i4));
        return arrayList;
    }

    public final boolean h0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(n0(this.f0)) && TextUtils.isEmpty(n0(this.g0)) && TextUtils.isEmpty(n0(this.h0)) && this.C1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.e0 && (z = TextUtils.isEmpty(n0(this.c0[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.n1.getParentActivity());
            boolean z2 = this.M;
            if (z2) {
                i = 2131752510;
            } else {
                i = 2131752516;
            }
            String M0 = fj6.M0(i, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (z2) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            zeVar.X = fj6.M0(i2, null);
            alertDialog$Builder.j(fj6.M0(2131747112, null), new re(this) {
                public final p82 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i4) {
                    byte b = r2;
                    p82 p82Var = this.b;
                    switch (b) {
                        case 0:
                            p82Var.d.dismiss();
                            return;
                        default:
                            p82Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131752532, null), new re(this) {
                public final p82 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i4) {
                    byte b = r2;
                    p82 p82Var = this.b;
                    switch (b) {
                        case 0:
                            p82Var.d.dismiss();
                            return;
                        default:
                            p82Var.d.D0();
                            return;
                    }
                }
            });
            zeVar.setOnCancelListener(new vt0(this, (byte) 5));
            zeVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    public final void i0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3 = this.r0;
        CharSequence[] charSequenceArr = this.c0;
        boolean z4 = false;
        if (z3) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.d0;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(n0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            i2 = getMessagesController().r4.Z2.f();
            i3 = getMessagesController().r4.a3.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(n0(this.g0)) || this.g0.length() <= this.h1) && ((TextUtils.isEmpty(n0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(n0(this.f0)) && this.f0.length() <= i2)) {
            z = true;
        } else {
            z = false;
        }
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(n0(charSequenceArr[i5]))) {
                if (charSequenceArr[i5].length() > i3) {
                    i6 = 0;
                    z5 = true;
                    break;
                }
                i6++;
                z5 = true;
            }
            i5++;
        }
        if (i6 < 1 || (this.r0 && i < 1)) {
            z = false;
        }
        if (TextUtils.isEmpty(this.h0) && TextUtils.isEmpty(this.f0) && TextUtils.isEmpty(this.g0) && !z5 && this.C1.a.size() <= 0) {
            this.w0 = true;
            z2 = true;
        } else {
            this.w0 = false;
            z2 = false;
        }
        w22 w22Var = this.d;
        if (z2 && !w22Var.J && !this.p1) {
            z4 = true;
        }
        w22Var.M = z4;
        this.m1 = z;
        w22Var.D(true);
    }

    public final void j0(pie pieVar, boolean z) {
        if (this.n0 != 0) {
            pieVar.q(fj6.M0(2131746661, null), fj6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            pieVar.q(fj6.M0(2131746663, null), fj6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            pieVar.q(fj6.M0(2131746661, null), null, z, false);
        }
    }

    public final void k0(ir8 ir8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = ir8Var.b;
        lzf lzfVar = this.i0;
        boolean containsKey = lzfVar.c.containsKey(str);
        d5d d5dVar = (d5d) lzfVar.b.get(ir8Var.b);
        fo0 fo0Var = ir8Var.s;
        ImageReceiver imageReceiver = ir8Var.a;
        if (!containsKey && !(d5dVar instanceof j5d)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ir8Var.r.a(z2, z);
        ir8Var.n = d5dVar;
        if (d5dVar != null && (photo = d5dVar.photo) != null) {
            TLRPC.PhotoSize y = pg4.y(photo.sizes, 40, false, null, false);
            imageReceiver.X(au5.f(pg4.y(d5dVar.photo.sizes, nm.M(36.0f), false, y, true), d5dVar.photo), "48_48", au5.f(y, d5dVar.photo), "48_48_b", null, 0L, null, d5dVar, 1);
            fo0Var.a(true, z);
            return;
        }
        fo0Var.a(false, z);
        imageReceiver.f();
    }

    public final void l0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= nm.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            e0(-nm.M(120.0f));
        }
    }

    @Override
    public final boolean m() {
        if (this.p1) {
            o0(true);
            return true;
        }
        return false;
    }

    public final void m0(android.view.View r11, defpackage.ds8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p82.m0(android.view.View, ds8, boolean):void");
    }

    @Override
    public final void n() {
        if (!this.V && !this.p1 && !this.u1 && !this.w1) {
            p0();
        }
    }

    public final void o0(boolean z) {
        if (this.a0) {
            if (this.p1) {
                u54 u54Var = this.T;
                u54Var.T.I0();
                u54Var.M.scrollTo(0, 0);
                u54Var.C(1);
                u54Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                u54 u54Var2 = this.T;
                if (u54Var2 != null && u54Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                    ofFloat.addUpdateListener(new u72(this, (byte) 0));
                    this.u1 = true;
                    ofFloat.addListener(new x72(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                p0();
            }
        }
    }

    @Override
    public final boolean p() {
        return this.m1;
    }

    public final void p0() {
        u54 u54Var;
        n02 emojiButton;
        if (!this.p1 && (u54Var = this.T) != null && u54Var.getVisibility() != 8) {
            ds8 ds8Var = this.v1;
            if (ds8Var != null && (emojiButton = ds8Var.getEmojiButton()) != null) {
                emojiButton.j(l02.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            g0();
        }
    }

    @Override
    public final boolean q() {
        u54 u54Var = this.T;
        if (u54Var != null && u54Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(ds8 ds8Var, boolean z) {
        ci9 W;
        if (this.a0 && z) {
            if (this.v1 == ds8Var && this.p1 && this.w1) {
                l0();
                this.p1 = false;
            }
            ds8 ds8Var2 = this.v1;
            this.v1 = ds8Var;
            ds8Var.setEmojiButtonVisibility(true);
            n02 emojiButton = ds8Var.getEmojiButton();
            l02 l02Var = l02.e;
            emojiButton.j(l02Var, false);
            ome omeVar = this.O;
            View I = omeVar.I(ds8Var);
            if (I == null) {
                W = null;
            } else {
                W = omeVar.W(I);
            }
            g82 g82Var = this.R;
            if (g82Var != null) {
                g82Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof ds8) && g82Var.getDelegate() != view) {
                        g82Var.setDelegate((ds8) view);
                    }
                }
            }
            if (ds8Var2 != null && ds8Var2 != ds8Var) {
                if (this.p1) {
                    l0();
                    o0(false);
                    u0();
                }
                ds8Var2.setEmojiButtonVisibility(false);
                ds8Var2.getEmojiButton().j(l02Var, false);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(ds8 ds8Var) {
        this.v1 = ds8Var;
        if (this.p1) {
            l0();
            u0();
            return;
        }
        y0(1);
    }

    @Override
    public final void requestLayout() {
        if (this.x0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.p1) {
            o0(true);
            return true;
        } else if (!h0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void s0(int i) {
        int i2;
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.z1 = v0(eVar, i2, new r72(this, i, (byte) 0), new jp1(this, (byte) 29));
    }

    public void setDelegate(o82 o82Var) {
        this.y0 = o82Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        w22 w22Var;
        e eVar;
        mr8 mr8Var = this.C1;
        if (mr8Var.b(i) != null) {
            dr8 b = mr8Var.b(i);
            if (b != null && (w22Var = this.d) != null && (eVar = w22Var.n1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof hr8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((hr8) b).b);
                    PhotoViewer.s0().U1(parentActivity, null, null);
                    PhotoViewer.s0().p1(arrayList, 0, 14, false, new y72(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof nr8) {
                    nr8 nr8Var = (nr8) b;
                    oy2.e().m(parentActivity);
                    oy2.e().l(new ne(this, i, (byte) 4));
                    oy2 e = oy2.e();
                    TLRPC.Document document = nr8Var.b;
                    if (dc7.T2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, nr8Var.c, this.c, 200);
                    return;
                } else if (b instanceof gr8) {
                    gr8 gr8Var = (gr8) b;
                    String str = gr8Var.d;
                    A0(i, new tp1(str, nm.j0(gr8Var.e, true, true) + " " + gr8Var.f, (byte) 1), nm.M(240.0f), nm.M(60.0f));
                    return;
                } else if (b instanceof lr8) {
                    lr8 lr8Var = (lr8) b;
                    TLRPC.Document I0 = lr8Var.b.I0();
                    String C1 = dc7.C1(I0);
                    A0(i, new q(C1, dc7.A1(I0) + " - " + fj6.R((int) dc7.K0(I0)), lr8Var, (byte) 1), nm.M(240.0f), nm.M(60.0f));
                    return;
                } else if (b instanceof kr8) {
                    A0(i, new y22((kr8) b, (byte) 1), nm.M(300.0f), (nm.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof ir8) {
                    ir8 ir8Var = (ir8) b;
                    qk.d0(getContext(), this.c, ir8Var.b, ir8Var.n, new r72(this, i, (byte) 1), new s72(this, i, (byte) 0));
                    return;
                } else {
                    s0(i);
                    return;
                }
            }
            return;
        }
        s0(i);
    }

    public final void u0() {
        int i;
        ds8 ds8Var = this.v1;
        w22 w22Var = this.d;
        if (ds8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = ds8Var.getEditField();
            editField.requestFocus();
            w22Var.v(editField);
        }
        if (nm.D) {
            i = 0;
        } else {
            i = 2;
        }
        y0(i);
        if (!nm.D && !this.t1 && !nm.E && !w22Var.m()) {
            this.V = true;
            o1 o1Var = this.j1;
            nm.r(o1Var);
            nm.i3(o1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.y1.setColor(yle.u0(yle.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.W = true;
        w22 w22Var = this.d;
        w22Var.B2.r.remove(this);
        ex7.f(w22Var.Q2).n(this, ex7.y0);
        if (this.a0) {
            ex7.e().n(this, ex7.r4);
            u54 u54Var = this.T;
            if (u54Var != null) {
                w22Var.B2.removeView(u54Var);
            }
        }
    }

    public final void w0(int i, dr8 dr8Var) {
        int i2;
        mr8 mr8Var = this.C1;
        if (dr8Var != null) {
            mr8Var.a.put(i, dr8Var);
        } else {
            mr8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.C0;
        } else if (i == -3) {
            i2 = this.E0;
        } else {
            int i3 = this.I0;
            if (i3 >= 0 && i >= 0 && i < this.e0) {
                i2 = i + i3;
            } else {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            ci9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof ds8) {
                    ((ds8) view).e.a(dr8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (dr8Var instanceof ir8) {
            ir8 ir8Var = (ir8) dr8Var;
            String str = ir8Var.b;
            kg2 kg2Var = new kg2(this, dr8Var, (byte) 11);
            lzf lzfVar = this.i0;
            HashMap hashMap = lzfVar.c;
            HashMap hashMap2 = lzfVar.b;
            if (hashMap2.containsKey(str)) {
                kg2Var.a((d5d) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(kg2Var);
                if (!containsKey) {
                    o3e o3eVar = new o3e();
                    o3eVar.message = str;
                    ConnectionsManager.getInstance(lzfVar.a).sendRequestTyped(o3eVar, new lc((byte) 0), new fh7(lzfVar, str, (byte) 24));
                }
            }
            k0(ir8Var, false);
        }
        i0();
    }

    public final void x0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p82.x0(int, android.view.View):void");
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        ds8 ds8Var;
        if (this.a0) {
            n02 n02Var = null;
            w22 w22Var = this.d;
            if (i == 1) {
                u54 u54Var = this.T;
                if (u54Var != null && u54Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                u54 u54Var2 = this.T;
                if (u54Var2 != null && u54Var2.g1 != t9f.w0) {
                    w22Var.B2.removeView(u54Var2);
                    this.T = null;
                    u54Var2 = null;
                }
                if (u54Var2 == null) {
                    u54 u54Var3 = new u54(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.T = u54Var3;
                    u54Var3.c = 3;
                    u54Var3.A0 = false;
                    u54Var3.z2 = false;
                    u54Var3.setShouldDrawBackground(false);
                    u54 u54Var4 = this.T;
                    u54Var4.Y0 = false;
                    u54Var4.setVisibility(8);
                    if (w22Var.m()) {
                        this.T.setForseMultiwindowLayout(true);
                    }
                    this.T.setDelegate(new w72(this));
                    w22Var.B2.addView(this.T);
                    this.T.setBottomInset(w22Var.W.e);
                }
                this.T.setVisibility(0);
                this.p1 = true;
                u54 u54Var5 = this.T;
                if (this.r1 <= 0) {
                    if (w22Var.m()) {
                        this.r1 = nm.M(150.0f);
                    } else {
                        this.r1 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
                    }
                }
                if (this.s1 <= 0) {
                    if (w22Var.m()) {
                        this.s1 = nm.M(150.0f);
                    } else {
                        this.s1 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    }
                }
                if (w22Var.o()) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u54Var5.getLayoutParams();
                layoutParams.height = w22Var.W.e + i2;
                u54Var5.setLayoutParams(layoutParams);
                if (!nm.E && !w22Var.m() && (ds8Var = this.v1) != null) {
                    w22Var.j(ds8Var.getEditField());
                }
                this.q1 = i2;
                g0();
                w22Var.B2.requestLayout();
                ds8 ds8Var2 = this.v1;
                if (ds8Var2 != null) {
                    n02Var = ds8Var2.getEmojiButton();
                }
                if (n02Var != null) {
                    n02Var.j(l02.d, true);
                }
                if (!z && !this.t1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
                    ofFloat.addUpdateListener(new u72(this, (byte) 1));
                    ofFloat.addListener(new x72(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            ds8 ds8Var3 = this.v1;
            if (ds8Var3 != null) {
                n02Var = ds8Var3.getEmojiButton();
            }
            if (n02Var != null) {
                n02Var.j(l02.e, true);
            }
            u54 u54Var6 = this.T;
            if (u54Var6 != null) {
                this.p1 = false;
                this.w1 = false;
                if (nm.D || nm.E) {
                    u54Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.q1 = 0;
            }
            g0();
            w22Var.B2.requestLayout();
        }
    }

    @Override
    public final boolean z() {
        if (!h0()) {
            return false;
        }
        return true;
    }

    public final void z0(int i) {
        ci9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof ds8) {
                ds8 ds8Var = (ds8) view;
                if (ds8Var.getTop() > nm.M(40.0f)) {
                    g82 g82Var = this.R;
                    if (g82Var != null) {
                        g82Var.f();
                    }
                    String M0 = fj6.M0(2131746713, null);
                    bn5 bn5Var = this.S;
                    bn5Var.setText(M0);
                    bn5Var.c(ds8Var.getCheckBox());
                    ImageView imageView = bn5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + nm.M(48.0f));
                    bn5Var.setTranslationY(bn5Var.getTranslationY() + nm.M(10.0f));
                }
            }
        }
    }
}
