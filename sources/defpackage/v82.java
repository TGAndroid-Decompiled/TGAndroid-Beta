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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class v82 extends p22 implements vxb, lwa, nv7 {
    public static final f73 E1 = cd2.V;
    public int A0;
    public Drawable A1;
    public int B0;
    public Drawable B1;
    public int C0;
    public int C1;
    public int D0;
    public int D1;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public final boolean J;
    public int J0;
    public final t82 K;
    public int K0;
    public final syb L;
    public int L0;
    public final k82 M;
    public int M0;
    public final d42 N;
    public int N0;
    public final m82 O;
    public int O0;
    public final vm5 P;
    public int P0;
    public o54 Q;
    public int Q0;
    public boolean R;
    public int R0;
    public boolean S;
    public int S0;
    public boolean T;
    public int T0;
    public final boolean U;
    public int U0;
    public final int V;
    public int V0;
    public final CharSequence[] W;
    public int W0;
    public int X0;
    public final knc Y0;
    public final knc Z0;
    public final boolean[] a0;
    public final knc[] a1;
    public int b0;
    public final ArrayList b1;
    public Editable c0;
    public int c1;
    public Editable d0;
    public int d1;
    public Editable e0;
    public final int e1;
    public final a9d f0;
    public final int[] f1;
    public boolean g0;
    public final p1 g1;
    public boolean h0;
    public boolean h1;
    public boolean i0;
    public int i1;
    public int j0;
    public boolean j1;
    public int k0;
    public int k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public boolean n0;
    public int n1;
    public boolean o0;
    public int o1;
    public boolean p0;
    public int p1;
    public final boolean q0;
    public boolean q1;
    public boolean r0;
    public boolean r1;
    public boolean s0;
    public tq8 s1;
    public boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public u82 v0;
    public final Paint v1;
    public int w0;
    public o51 w1;
    public boolean x0;
    public de x1;
    public int y0;
    public int y1;
    public int z0;
    public final cq8 z1;

    public v82(b32 b32Var, Context context, boolean z, yxb yxbVar, Boolean bool) {
        super(b32Var, yxbVar, context);
        this.b0 = 1;
        this.g0 = true;
        this.h0 = true;
        this.i0 = true;
        this.n0 = true;
        this.r0 = true;
        this.s0 = true;
        this.w0 = -1;
        knc kncVar = new knc(this);
        this.Y0 = kncVar;
        knc kncVar2 = new knc(this);
        this.Z0 = kncVar2;
        this.a1 = new knc[]{kncVar, kncVar2};
        ArrayList arrayList = new ArrayList();
        this.b1 = arrayList;
        this.f1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.g1 = new p1(this, (byte) 19);
        this.h1 = false;
        this.i1 = -1;
        this.t1 = false;
        this.u1 = false;
        Paint paint = new Paint(1);
        this.v1 = paint;
        this.z1 = new cq8();
        this.J = z;
        int answersMaxCount = getAnswersMaxCount();
        this.V = answersMaxCount;
        this.W = new CharSequence[answersMaxCount];
        this.a0 = new boolean[answersMaxCount];
        boolean p = dlc.h(k5.a(this.d.N2).a).p();
        this.U = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.o0 = booleanValue;
            this.q0 = booleanValue;
            boolean z2 = !booleanValue;
            this.i0 = z2;
            this.g0 = z2;
        }
        C0();
        paint.setColor(cyb.u0(cyb.Ql, this.c));
        this.d.y2.r.add(this);
        t82 t82Var = new t82(this, context, (byte) 0);
        this.K = t82Var;
        syb sybVar = new syb(context, null, (byte) 3);
        this.L = sybVar;
        setBlur3Capture(sybVar);
        this.r = true;
        this.n = true;
        k82 k82Var = new k82(this);
        this.M = k82Var;
        sybVar.setItemAnimator(k82Var);
        arrayList.clear();
        k82Var.m = false;
        k82Var.C = false;
        k82Var.o(f73.h);
        k82Var.n(350L);
        sybVar.setClipToPadding(false);
        sybVar.setVerticalScrollBarEnabled(false);
        sybVar.setSections(true);
        d42 d42Var = new d42(this, bm.M(65.0f) + this.d.T.c, sybVar, (byte) 3);
        this.N = d42Var;
        sybVar.setLayoutManager(d42Var);
        d42Var.O = true;
        new y06(new z20(this, (byte) 3)).h(sybVar);
        addView(sybVar, h3f.e(-1, -1, 51));
        sybVar.setPreserveFocusAfterLayout(true);
        sybVar.setAdapter(t82Var);
        sybVar.setOnItemClickListener(new b82(this, yxbVar, b32Var, context));
        sybVar.setOnScrollListener(new y(this, (byte) 22));
        vm5 vm5Var = new vm5(context, 4);
        this.P = vm5Var;
        vm5Var.setAlpha(0.0f);
        vm5Var.setVisibility(4);
        addView(vm5Var, h3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.e1 = lj7.s1(this.d.N2).n4.W.f();
        this.f0 = new a9d(this.d.N2);
        rv7.f(this.d.N2).b(this, rv7.y0);
        if (p) {
            rv7.e().b(this, rv7.n4);
            ?? bpbVar = new bpb(context, this.d.N2, null, yxbVar);
            this.O = bpbVar;
            bpbVar.E = true;
            bpbVar.F = true;
            bpbVar.setHorizontalPadding(bm.M(24.0f));
            addView((View) bpbVar, h3f.e(-2, 160, 51));
        }
        i0();
    }

    private int getAnswersMaxCount() {
        if (this.J) {
            return getMessagesController().n4.G3.f();
        }
        return getMessagesController().n4.T.f();
    }

    private int getCurrentAccount() {
        b32 b32Var = this.d;
        if (b32Var != null) {
            return b32Var.N2;
        }
        return dlc.t0;
    }

    private lj7 getMessagesController() {
        return lj7.s1(getCurrentAccount());
    }

    public static CharSequence n0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence p1 = bm.p1(charSequence);
        while (TextUtils.indexOf(p1, "\n\n\n") >= 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(p1, "\n\n\n") == 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return p1;
    }

    public static o51 v0(e eVar, int i, xmc xmcVar, hp1 hp1Var) {
        if (eVar == null) {
            return null;
        }
        o51 o51Var = new o51(eVar.getContext(), eVar, eVar.getResourceProvider(), hp1Var);
        o51Var.d3 = new h82(o51Var, xmcVar, eVar);
        o51Var.e3 = new i82(xmcVar, o51Var);
        o51Var.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        o51Var.X0(1, true);
        o51Var.a0(i);
        o51Var.v4 = new z72(xmcVar, (byte) 0);
        o51Var.Y0 = new j82(o51Var, xmcVar, eVar);
        o51Var.Z0 = new q11(xmcVar, o51Var, (byte) 29);
        o51Var.v0();
        o51Var.v(true, false);
        o51Var.show();
        return o51Var;
    }

    @Override
    public final boolean A() {
        if (!h0()) {
            return false;
        }
        return true;
    }

    public final void A0(int i, ymc ymcVar, int i2, int i3) {
        s06 I = s06.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232341, hi6.M0(2131745911, null), new y72(this, i, (byte) 1), false);
        I.b(2131232118, hi6.M0(2131751557, null), new y72(this, i, (byte) 2), true);
        j3a j3aVar = new j3a(getContext(), this.c);
        I.p = new ln1(j3aVar, (byte) 1);
        I.j0 = bm.M(185.0f);
        I.b0();
        j3aVar.e(I);
        rm0 c = j3aVar.n.c(null, null, false);
        c.q(q4e.k(j3aVar.b));
        c.r(bm.M(8.0f));
        c.T.e = true;
        c.s(bm.M(16.0f));
        j3aVar.G = c;
        j3aVar.F = (Drawable) ymcVar.a(j3aVar.s);
        Point point = bm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - bm.M(8.0f), i5 - bm.M(8.0f), bm.M(8.0f) + i6, bm.M(8.0f) + i7);
        j3aVar.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) j3aVar.y.getLayoutParams()).gravity = 1;
        j3aVar.M = true;
        j3aVar.show();
    }

    public final void B0() {
        yxb yxbVar = this.c;
        try {
            int u0 = cyb.u0(cyb.H6, yxbVar);
            int u02 = cyb.u0(cyb.e7, yxbVar);
            if (u0 != this.C1 || u02 != this.D1) {
                this.C1 = u0;
                this.D1 = u02;
                Drawable drawable = this.A1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.B1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
                }
                syb sybVar = this.L;
                if (sybVar != null) {
                    for (int i = 0; i < sybVar.getChildCount(); i++) {
                        View childAt = sybVar.getChildAt(i);
                        if (childAt instanceof wub) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void C() {
        this.d.F(true);
    }

    public final void C0() {
        boolean z;
        int i;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.R0 = -1;
        this.N0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.O0 = -1;
        this.Q0 = -1;
        this.P0 = -1;
        this.S0 = -1;
        knc kncVar = this.Y0;
        kncVar.b = -1;
        knc kncVar2 = this.Z0;
        kncVar2.b = -1;
        this.X0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.G0 = -1;
        this.F0 = -1;
        this.J0 = -1;
        this.z0 = -1;
        this.x0 = true;
        int i2 = 3;
        this.c1 = 3;
        this.y0 = 2;
        boolean z2 = this.J;
        if (!z2) {
            this.c1 = 4;
            this.z0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.D0 = i2;
        int i4 = i2 + 2;
        this.c1 = i4;
        this.E0 = i3;
        int i5 = this.b0;
        if (i5 != 0) {
            this.F0 = i4;
            i4 += i5;
            this.c1 = i4;
        }
        if (i5 != this.W.length) {
            int i6 = i4 + 1;
            this.c1 = i6;
            this.G0 = i4;
            i4 = i6;
        }
        this.H0 = i4;
        int i7 = i4 + 2;
        this.c1 = i7;
        this.I0 = i4 + 1;
        if (z2) {
            i = i4 + 3;
            this.c1 = i;
            this.L0 = i7;
            if (this.s0) {
                int i8 = i4 + 4;
                this.c1 = i8;
                this.K0 = i;
                i = i8;
            }
        } else {
            TLRPC.Chat chat = ((gw1) this.d.k1).e;
            if (bf2.T(chat) && !chat.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i9 = this.c1;
                this.c1 = i9 + 1;
                this.N0 = i9;
            } else {
                this.m0 = true;
            }
            int i10 = this.c1;
            int i11 = i10 + 1;
            this.c1 = i11;
            this.R0 = i10;
            if (!z) {
                int i12 = i10 + 2;
                this.c1 = i12;
                this.O0 = i11;
                i11 = i12;
            } else {
                this.i0 = false;
            }
            this.P0 = i11;
            this.Q0 = i11 + 1;
            int i13 = i11 + 3;
            this.c1 = i13;
            this.S0 = i11 + 2;
            if (z) {
                kncVar.b = i13;
                i13 = i11 + 5;
                this.c1 = i13;
                kncVar2.b = i11 + 4;
                if (kncVar2.a) {
                    int i14 = i11 + 6;
                    this.c1 = i14;
                    this.X0 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.c1 = i15;
            this.T0 = i13;
            if (this.j0 != 0 || this.k0 != 0) {
                this.U0 = i15;
                int i16 = i13 + 3;
                this.V0 = i13 + 2;
                int i17 = i13 + 4;
                this.c1 = i17;
                this.W0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.c1 = i;
            this.J0 = i15;
            if (this.o0) {
                this.A0 = i;
                int i18 = i15 + 3;
                this.B0 = i15 + 2;
                int i19 = i15 + 4;
                this.c1 = i19;
                this.C0 = i18;
                i = i19;
            }
        }
        this.c1 = i + 1;
        this.M0 = i;
    }

    @Override
    public final void F(float f) {
        this.d.F(true);
    }

    @Override
    public final void J(boolean z) {
        m82 m82Var;
        if (!z && (m82Var = this.O) != null && !this.m1) {
            m82Var.f();
        }
    }

    @Override
    public final void K(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.J;
            int i3 = 0;
            int i4 = 1;
            b32 b32Var = this.d;
            CharSequence[] charSequenceArr = this.W;
            if (z2) {
                CharSequence[] charSequenceArr2 = {n0(this.c0)};
                int i5 = b32Var.N2;
                ArrayList<TLRPC.MessageEntity> Y = py6.d0(i5).Y(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                if (Y != null) {
                    int size = Y.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.MessageEntity messageEntity = Y.get(i6);
                        if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                            messageEntity.length = charSequence.length() - messageEntity.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                TLRPC.TodoList todoList = new TLRPC.TodoList();
                tL_messageMediaToDo.todo = todoList;
                boolean z3 = this.s0;
                if (z3 && this.r0) {
                    z = true;
                } else {
                    z = false;
                }
                todoList.others_can_append = z;
                todoList.others_can_complete = z3;
                todoList.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Y;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(n0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {n0(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Y2 = py6.d0(i5).Y(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        if (Y2 != null) {
                            int size2 = Y2.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.MessageEntity messageEntity2 = Y2.get(i8);
                                if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                    messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                                }
                            }
                        }
                        TLRPC.TodoItem todoItem = new TLRPC.TodoItem();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        todoItem.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        todoItem.title.entities = Y2;
                        todoItem.id = tL_messageMediaToDo.todo.list.size() + 1;
                        tL_messageMediaToDo.todo.list.add(todoItem);
                    }
                }
                dk.X(i5, b32Var.k0(), b32Var.f0() + 1, new rd(this, (gw1) b32Var.k1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.o0;
            syb sybVar = this.L;
            boolean[] zArr = this.a0;
            if (z4 && !this.j1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(n0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.F0; i10 < this.F0 + this.b0; i10++) {
                        eh9 M = sybVar.M(i10);
                        if (M != null) {
                            View view = M.a;
                            if (view instanceof tq8) {
                                tq8 tq8Var = (tq8) view;
                                if (tq8Var.getTop() > bm.M(40.0f)) {
                                    m82 m82Var = this.O;
                                    if (m82Var != null) {
                                        m82Var.f();
                                    }
                                    String M0 = hi6.M0(2131746797, null);
                                    vm5 vm5Var = this.P;
                                    vm5Var.setText(M0);
                                    vm5Var.c(tq8Var.getCheckBox());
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
                cq8 cq8Var = this.z1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(n0(charSequenceArr[i11])) && cq8Var.b(i11) != null) {
                        this.h1 = true;
                        this.i1 = i11;
                        sybVar.D0(this.F0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {n0(this.c0)};
                    int i12 = b32Var.N2;
                    ArrayList<TLRPC.MessageEntity> Y3 = py6.d0(i12).Y(charSequenceArr4, true, true);
                    CharSequence charSequence3 = charSequenceArr4[0];
                    if (Y3 != null) {
                        int size3 = Y3.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            TLRPC.MessageEntity messageEntity3 = Y3.get(i13);
                            if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                                messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                            }
                        }
                    }
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                    TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                    tL_messageMediaPoll.poll = tL_poll;
                    tL_poll.multiple_choice = this.n0;
                    tL_poll.quiz = this.o0;
                    tL_poll.public_voters = !this.m0;
                    tL_poll.open_answers = this.i0;
                    tL_poll.revoting_disabled = !this.g0;
                    tL_poll.shuffle_answers = this.h0;
                    tL_poll.subscribers_only = this.Y0.a;
                    if (this.Z0.a) {
                        ArrayList arrayList = this.b1;
                        if (!arrayList.isEmpty()) {
                            TLRPC.Poll poll = tL_messageMediaPoll.poll;
                            poll.flags |= 4096;
                            poll.countries_iso2.addAll(arrayList);
                        }
                    }
                    TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                    poll2.creator = true;
                    int i14 = this.j0;
                    if (i14 != 0) {
                        poll2.hide_results_until_close = this.l0;
                        poll2.close_period = i14;
                        poll2.flags |= 16;
                    } else {
                        int i15 = this.k0;
                        if (i15 != 0) {
                            poll2.hide_results_until_close = this.l0;
                            poll2.close_date = i15;
                            poll2.flags |= 32;
                        }
                    }
                    poll2.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Y3;
                    ArrayList arrayList2 = new ArrayList(this.V);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(n0(charSequenceArr[i16]))) {
                            cq8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = n0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Y4 = py6.d0(i12).Y(charSequenceArr5, i4, i4);
                            CharSequence charSequence4 = charSequenceArr5[i3];
                            if (Y4 != null) {
                                int size4 = Y4.size();
                                int i17 = i3;
                                while (i17 < size4) {
                                    TLRPC.MessageEntity messageEntity4 = Y4.get(i17);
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
                            tL_pollAnswer.text.entities = Y4;
                            byte[] bArr = new byte[1];
                            tL_pollAnswer.option = bArr;
                            bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                            if ((this.n0 || this.o0) && zArr[i16]) {
                                arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                            }
                            tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                        }
                        i16++;
                        i3 = i2;
                        i4 = 1;
                    }
                    int i19 = i3;
                    tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                    CharSequence n0 = n0(this.e0);
                    if (n0 != null) {
                        tL_messageMediaPoll.results.solution = n0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = n0;
                        ArrayList<TLRPC.MessageEntity> Y5 = py6.d0(i12).Y(charSequenceArr6, true, true);
                        if (Y5 != null && !Y5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Y5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    dk.X(i12, b32Var.k0(), b32Var.f0() + 1, new tv0(this, (gw1) b32Var.k1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        g0();
        if (this.U) {
            int M2 = bm.M(50.0f);
            b32 b32Var = this.d;
            if (i > M2 && this.q1 && !bm.E && !b32Var.m()) {
                if (z) {
                    this.p1 = i;
                    lj7.d1().edit().putInt("kbd_height_land3", this.p1).commit();
                } else {
                    this.o1 = i;
                    lj7.d1().edit().putInt("kbd_height", this.o1).commit();
                }
            }
            if (this.m1) {
                if (z) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                if (this.t1) {
                    i2 += bm.M(120.0f);
                }
                int i3 = i2 + b32Var.T.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = b32Var.g0;
                if (i4 != i5 || layoutParams.height != i3 || this.u1 != this.t1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.Q.setLayoutParams(layoutParams);
                    this.n1 = layoutParams.height;
                    g0();
                    b32Var.y2.requestLayout();
                    boolean z4 = this.u1;
                    if (z4 != this.t1) {
                        if (z4) {
                            M = -bm.M(120.0f);
                        } else {
                            M = bm.M(120.0f);
                        }
                        e0(M);
                    }
                    this.u1 = this.t1;
                }
            }
            if (this.k1 != i || this.l1 != z) {
                this.k1 = i;
                this.l1 = z;
                boolean z5 = this.q1;
                tq8 tq8Var = this.s1;
                if (tq8Var != null) {
                    if (tq8Var.getEditField().isFocused() && ((b32Var.G || this.R) && i > 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.q1 = z2;
                } else {
                    this.q1 = false;
                    z2 = false;
                }
                if (z2 && this.m1) {
                    y0(0);
                }
                if (this.n1 != 0 && !(z3 = this.q1) && z3 != z5 && !this.m1) {
                    this.n1 = 0;
                    g0();
                    b32Var.y2.requestLayout();
                }
                if (this.q1 && this.S) {
                    this.S = false;
                    bm.r(this.g1);
                }
            }
        }
    }

    @Override
    public final void N() {
        t82 t82Var = this.K;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.U) {
            o0(false);
            m82 m82Var = this.O;
            if (m82Var != null) {
                m82Var.f();
            }
            tq8 tq8Var = this.s1;
            if (tq8Var != null) {
                tq8Var.setEmojiButtonVisibility(false);
                this.s1.getTextView().clearFocus();
                bm.w1(this.s1.getEditField());
            }
        }
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.t1;
        b32 b32Var = this.d;
        if (z2) {
            M = bm.M(52.0f);
            b32Var.J = false;
        } else {
            if (b32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - bm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.t0 && !b32Var.G && !this.m1) {
                z = true;
            } else {
                z = false;
            }
            b32Var.J = z;
        }
        int i4 = M + b32Var.T.c;
        this.u0 = true;
        int i5 = this.d1;
        syb sybVar = this.L;
        if (i5 != i4 || sybVar.getPaddingBottom() != this.f) {
            this.d1 = i4;
            sybVar.x1(0, 0, 0, this.f);
            sybVar.setItemAnimator(null);
            this.K.g(0);
        }
        this.u0 = false;
    }

    @Override
    public final void U(p22 p22Var) {
        b32 b32Var = this.d;
        try {
            b32Var.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.J) {
            setHeaderTitle(hi6.M0(2131743610, null));
        } else if (this.q0) {
            setHeaderTitle(hi6.M0(2131747975, null));
        } else {
            setHeaderTitle(hi6.M0(2131747976, null));
        }
        b32Var.F(true);
        this.N.g1(0, 0);
    }

    @Override
    public final void W() {
        this.L.D0(1);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.Rl));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.Ei));
        hashSet.add(Integer.valueOf(cyb.B6));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.U6));
        hashSet.add(Integer.valueOf(cyb.V6));
    }

    public final void d0() {
        m82 m82Var = this.O;
        if (m82Var != null) {
            m82Var.setDelegate(null);
            m82Var.f();
        }
        this.L.setItemAnimator(this.M);
        int i = this.b0;
        this.a0[i] = false;
        int i2 = i + 1;
        this.b0 = i2;
        int length = this.W.length;
        t82 t82Var = this.K;
        if (i2 == length) {
            t82Var.s(this.G0);
        }
        t82Var.i(this.G0);
        C0();
        this.w0 = (this.F0 + this.b0) - 1;
        t82Var.g(this.H0);
        t82Var.g(this.M0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == rv7.y0) {
            to6 to6Var = (to6) objArr[0];
            for (Map.Entry entry : this.f0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) to6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            cq8 cq8Var = this.z1;
            int size = cq8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                tp8 tp8Var = (tp8) cq8Var.a.get(i3);
                if (tp8Var instanceof yp8) {
                    k0((yp8) tp8Var, true);
                }
            }
        } else if (i == rv7.n4) {
            o54 o54Var = this.Q;
            if (o54Var != null) {
                o54Var.Q.m1();
            }
            tq8 tq8Var = this.s1;
            if (tq8Var != null) {
                int currentTextColor = tq8Var.getEditField().getCurrentTextColor();
                this.s1.getEditField().setTextColor(-1);
                this.s1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new yn1(this, f, (byte) 3));
        ofFloat.addListener(new d82(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(E1);
        ofFloat.start();
    }

    public final void f0() {
        boolean z;
        if (!this.o0 && !this.m0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.i0 = false;
        }
        int i = this.O0;
        if (i < 0) {
            return;
        }
        eh9 M = this.L.M(i);
        if (M == null) {
            this.K.g(this.O0);
            return;
        }
        rq8 rq8Var = (rq8) M.a;
        if (!z) {
            rq8Var.setChecked(false);
        }
        rq8Var.getCheckBox().a.a(!z, true);
    }

    public final void g0() {
        if (this.R && this.d.G) {
            this.R = false;
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        eh9 V;
        int i;
        syb sybVar = this.L;
        if (sybVar.getChildCount() <= 1 || (childAt = sybVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View H = sybVar.H(childAt);
        if (H == null) {
            V = null;
        } else {
            V = sybVar.V(H);
        }
        nf9 nf9Var = (nf9) V;
        int y = (((int) childAt.getY()) - this.d.T.c) - bm.M(20.0f);
        if (y > 0 && nf9Var != null && nf9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || nf9Var == null || nf9Var.b() != 1) {
            y = i;
        }
        return bm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.n1;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(17.0f) + getListTopPadding();
    }

    @Override
    public w22 getHeaderSpec() {
        w22 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.d1;
    }

    @Override
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override
    public View getOwnEmojiPanelView() {
        return this.Q;
    }

    @Override
    public int getOwnEmojiSearchPadding() {
        if (this.Q != null && this.t1) {
            return bm.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -bm.M(3.0f);
    }

    @Override
    public ArrayList<gzb> getThemeDescriptions() {
        ArrayList<gzb> arrayList = new ArrayList<>();
        int i = cyb.u5;
        syb sybVar = this.L;
        arrayList.add(new gzb(sybVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(sybVar, 16, new Class[]{n82.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.U6));
        int i2 = cyb.j7;
        arrayList.add(new gzb(sybVar, 262144, new Class[]{vl5.class}, new String[]{"textView2"}, (Drawable[]) null, (fzb) null, i2));
        int i3 = cyb.g6;
        arrayList.add(new gzb(sybVar, 8388608, new Class[]{tq8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(sybVar, 8388608, new Class[]{tq8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(sybVar, 262144, new Class[]{tq8.class}, new String[]{"textView2"}, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(sybVar, 0, new Class[]{tq8.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        int i4 = cyb.e7;
        arrayList.add(new gzb(sybVar, 0, new Class[]{tq8.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i4));
        arrayList.add(new gzb(sybVar, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.G6));
        int i5 = cyb.H6;
        arrayList.add(new gzb(sybVar, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
        arrayList.add(new gzb(sybVar, 32, new Class[]{wub.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, i5));
        arrayList.add(new gzb(sybVar, 0, new Class[]{wub.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, i4));
        return arrayList;
    }

    public final boolean h0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(n0(this.c0)) && TextUtils.isEmpty(n0(this.d0)) && TextUtils.isEmpty(n0(this.e0)) && this.z1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.b0 && (z = TextUtils.isEmpty(n0(this.W[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.k1.getParentActivity());
            boolean z2 = this.J;
            if (z2) {
                i = 2131752542;
            } else {
                i = 2131752548;
            }
            String M0 = hi6.M0(i, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (z2) {
                i2 = 2131752543;
            } else {
                i2 = 2131752549;
            }
            deVar.U = hi6.M0(i2, null);
            alertDialog$Builder.j(hi6.M0(2131747222, null), new vd(this) {
                public final v82 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i4) {
                    byte b = r2;
                    v82 v82Var = this.b;
                    switch (b) {
                        case 0:
                            v82Var.d.dismiss();
                            return;
                        default:
                            v82Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(hi6.M0(2131752564, null), new vd(this) {
                public final v82 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i4) {
                    byte b = r2;
                    v82 v82Var = this.b;
                    switch (b) {
                        case 0:
                            v82Var.d.dismiss();
                            return;
                        default:
                            v82Var.d.D0();
                            return;
                    }
                }
            });
            deVar.setOnCancelListener(new lt0(this, (byte) 5));
            deVar.O = new o1(this, (byte) 16);
            this.x1 = alertDialog$Builder.o();
        }
        return z;
    }

    public final void i0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3 = this.o0;
        CharSequence[] charSequenceArr = this.W;
        boolean z4 = false;
        if (z3) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.a0;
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
        if (this.J) {
            i2 = getMessagesController().n4.Q2.f();
            i3 = getMessagesController().n4.R2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(n0(this.d0)) || this.d0.length() <= this.e1) && ((TextUtils.isEmpty(n0(this.e0)) || this.e0.length() <= 200) && !TextUtils.isEmpty(n0(this.c0)) && this.c0.length() <= i2)) {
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
        if (i6 < 1 || (this.o0 && i < 1)) {
            z = false;
        }
        if (TextUtils.isEmpty(this.e0) && TextUtils.isEmpty(this.c0) && TextUtils.isEmpty(this.d0) && !z5 && this.z1.a.size() <= 0) {
            this.t0 = true;
            z2 = true;
        } else {
            this.t0 = false;
            z2 = false;
        }
        b32 b32Var = this.d;
        if (z2 && !b32Var.G && !this.m1) {
            z4 = true;
        }
        b32Var.J = z4;
        this.j1 = z;
        b32Var.F(true);
    }

    public final void j0(wub wubVar, boolean z) {
        if (this.k0 != 0) {
            wubVar.q(hi6.M0(2131746772, null), hi6.Q(this.k0), z, false);
        } else if (this.j0 != 0) {
            wubVar.q(hi6.M0(2131746774, null), hi6.G(this.j0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            wubVar.q(hi6.M0(2131746772, null), null, z, false);
        }
    }

    public final void k0(yp8 yp8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = yp8Var.b;
        a9d a9dVar = this.f0;
        boolean containsKey = a9dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) a9dVar.b.get(yp8Var.b);
        on0 on0Var = yp8Var.s;
        ImageReceiver imageReceiver = yp8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        yp8Var.r.a(z2, z);
        yp8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x = wf4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Z(st5.f(wf4.x(webPage.photo.sizes, bm.M(36.0f), false, x, true), webPage.photo), "48_48", st5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            on0Var.a(true, z);
            return;
        }
        on0Var.a(false, z);
        imageReceiver.f();
    }

    public final void l0() {
        if (this.t1) {
            this.Q.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            layoutParams.height -= bm.M(120.0f);
            this.Q.setLayoutParams(layoutParams);
            this.n1 = layoutParams.height;
            this.u1 = this.t1;
            this.t1 = false;
            e0(-bm.M(120.0f));
        }
    }

    @Override
    public final boolean m() {
        if (this.m1) {
            o0(true);
            return true;
        }
        return false;
    }

    public final void m0(android.view.View r11, defpackage.tq8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v82.m0(android.view.View, tq8, boolean):void");
    }

    @Override
    public final void n() {
        if (!this.S && !this.m1 && !this.r1 && !this.t1) {
            p0();
        }
    }

    public final void o0(boolean z) {
        if (this.U) {
            if (this.m1) {
                o54 o54Var = this.Q;
                o54Var.Q.H0();
                o54Var.J.scrollTo(0, 0);
                o54Var.D(1);
                o54Var.R.g1(0, 0);
                this.Q.r(false);
                if (z) {
                    this.Q.z();
                }
                this.t1 = false;
                y0(0);
            }
            if (z) {
                o54 o54Var2 = this.Q;
                if (o54Var2 != null && o54Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Q.getMeasuredHeight());
                    ofFloat.addUpdateListener(new a82(this, (byte) 0));
                    this.r1 = true;
                    ofFloat.addListener(new d82(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                p0();
            }
        }
    }

    @Override
    public final boolean p() {
        return this.j1;
    }

    public final void p0() {
        o54 o54Var;
        p02 emojiButton;
        if (!this.m1 && (o54Var = this.Q) != null && o54Var.getVisibility() != 8) {
            tq8 tq8Var = this.s1;
            if (tq8Var != null && (emojiButton = tq8Var.getEmojiButton()) != null) {
                emojiButton.j(n02.e, false);
            }
            this.Q.setVisibility(8);
        }
        int i = this.n1;
        this.n1 = 0;
        if (i != 0) {
            g0();
        }
    }

    @Override
    public final boolean q() {
        o54 o54Var = this.Q;
        if (o54Var != null && o54Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(tq8 tq8Var, boolean z) {
        eh9 V;
        if (this.U && z) {
            if (this.s1 == tq8Var && this.m1 && this.t1) {
                l0();
                this.m1 = false;
            }
            tq8 tq8Var2 = this.s1;
            this.s1 = tq8Var;
            tq8Var.setEmojiButtonVisibility(true);
            p02 emojiButton = tq8Var.getEmojiButton();
            n02 n02Var = n02.e;
            emojiButton.j(n02Var, false);
            syb sybVar = this.L;
            View H = sybVar.H(tq8Var);
            if (H == null) {
                V = null;
            } else {
                V = sybVar.V(H);
            }
            m82 m82Var = this.O;
            if (m82Var != null) {
                m82Var.f();
                if (V != null) {
                    View view = V.a;
                    if ((view instanceof tq8) && m82Var.getDelegate() != view) {
                        m82Var.setDelegate((tq8) view);
                    }
                }
            }
            if (tq8Var2 != null && tq8Var2 != tq8Var) {
                if (this.m1) {
                    l0();
                    o0(false);
                    u0();
                }
                tq8Var2.setEmojiButtonVisibility(false);
                tq8Var2.getEmojiButton().j(n02Var, false);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(tq8 tq8Var) {
        this.s1 = tq8Var;
        if (this.m1) {
            l0();
            u0();
            return;
        }
        y0(1);
    }

    @Override
    public final void requestLayout() {
        if (this.u0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.m1) {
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
        this.y1 = i;
        e eVar = this.d.k1;
        this.z1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.w1 = v0(eVar, i2, new x72(this, i, (byte) 0), new hp1(this, (byte) 27));
    }

    public void setDelegate(u82 u82Var) {
        this.v0 = u82Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        b32 b32Var;
        e eVar;
        cq8 cq8Var = this.z1;
        if (cq8Var.b(i) != null) {
            tp8 b = cq8Var.b(i);
            if (b != null && (b32Var = this.d) != null && (eVar = b32Var.k1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof xp8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((xp8) b).b);
                    PhotoViewer.r0().T1(parentActivity, null, null);
                    PhotoViewer.r0().o1(arrayList, 0, 14, false, new e82(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof dq8) {
                    dq8 dq8Var = (dq8) b;
                    iz2.e().m(parentActivity);
                    iz2.e().l(new qd(this, i, (byte) 4));
                    iz2 e = iz2.e();
                    TLRPC.Document document = dq8Var.b;
                    if (ab7.J2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, dq8Var.c, this.c, 200);
                    return;
                } else if (b instanceof wp8) {
                    wp8 wp8Var = (wp8) b;
                    String str = wp8Var.d;
                    A0(i, new op1(str, bm.j0(wp8Var.e, true, true) + " " + wp8Var.f, (byte) 1), bm.M(240.0f), bm.M(60.0f));
                    return;
                } else if (b instanceof bq8) {
                    bq8 bq8Var = (bq8) b;
                    TLRPC.Document F0 = bq8Var.b.F0();
                    String y1 = ab7.y1(F0);
                    A0(i, new r(y1, ab7.w1(F0) + " - " + hi6.R((int) ab7.H0(F0)), bq8Var, (byte) 1), bm.M(240.0f), bm.M(60.0f));
                    return;
                } else if (b instanceof aq8) {
                    A0(i, new d32((aq8) b, (byte) 1), bm.M(300.0f), (bm.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof yp8) {
                    yp8 yp8Var = (yp8) b;
                    dk.d0(getContext(), this.c, yp8Var.b, yp8Var.n, new x72(this, i, (byte) 1), new y72(this, i, (byte) 0));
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
        tq8 tq8Var = this.s1;
        b32 b32Var = this.d;
        if (tq8Var != null) {
            this.R = true;
            EditTextBoldCursor editField = tq8Var.getEditField();
            editField.requestFocus();
            b32Var.w(editField);
        }
        if (bm.D) {
            i = 0;
        } else {
            i = 2;
        }
        y0(i);
        if (!bm.D && !this.q1 && !bm.E && !b32Var.m()) {
            this.S = true;
            p1 p1Var = this.g1;
            bm.r(p1Var);
            bm.g3(p1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.v1.setColor(cyb.u0(cyb.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void w0(int i, tp8 tp8Var) {
        int i2;
        cq8 cq8Var = this.z1;
        if (tp8Var != null) {
            cq8Var.a.put(i, tp8Var);
        } else {
            cq8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.z0;
        } else if (i == -3) {
            i2 = this.B0;
        } else {
            int i3 = this.F0;
            if (i3 >= 0 && i >= 0 && i < this.b0) {
                i2 = i + i3;
            } else {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            eh9 M = this.L.M(i2);
            if (M != null) {
                View view = M.a;
                if (view instanceof tq8) {
                    ((tq8) view).e.a(tp8Var, true);
                }
            }
            this.K.g(i2);
        }
        if (tp8Var instanceof yp8) {
            yp8 yp8Var = (yp8) tp8Var;
            String str = yp8Var.b;
            xg2 xg2Var = new xg2(this, tp8Var, (byte) 9);
            a9d a9dVar = this.f0;
            HashMap hashMap = a9dVar.c;
            HashMap hashMap2 = a9dVar.b;
            if (hashMap2.containsKey(str)) {
                xg2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(xg2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(a9dVar.a).sendRequestTyped(getwebpagepreview, new tc((byte) 0), new bh7(a9dVar, str, (byte) 21));
                }
            }
            k0(yp8Var, false);
        }
        i0();
    }

    @Override
    public final void x() {
        this.T = true;
        b32 b32Var = this.d;
        b32Var.y2.r.remove(this);
        rv7.f(b32Var.N2).n(this, rv7.y0);
        if (this.U) {
            rv7.e().n(this, rv7.n4);
            o54 o54Var = this.Q;
            if (o54Var != null) {
                b32Var.y2.removeView(o54Var);
            }
        }
    }

    public final void x0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v82.x0(int, android.view.View):void");
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        tq8 tq8Var;
        if (this.U) {
            p02 p02Var = null;
            b32 b32Var = this.d;
            if (i == 1) {
                o54 o54Var = this.Q;
                if (o54Var != null && o54Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                o54 o54Var2 = this.Q;
                if (o54Var2 != null && o54Var2.d1 != dlc.t0) {
                    b32Var.y2.removeView(o54Var2);
                    this.Q = null;
                    o54Var2 = null;
                }
                if (o54Var2 == null) {
                    o54 o54Var3 = new o54(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.Q = o54Var3;
                    o54Var3.c = 3;
                    o54Var3.x0 = false;
                    o54Var3.x2 = false;
                    o54Var3.setShouldDrawBackground(false);
                    o54 o54Var4 = this.Q;
                    o54Var4.V0 = false;
                    o54Var4.setVisibility(8);
                    if (b32Var.m()) {
                        this.Q.setForseMultiwindowLayout(true);
                    }
                    this.Q.setDelegate(new c82(this));
                    b32Var.y2.addView(this.Q);
                    this.Q.setBottomInset(b32Var.T.e);
                }
                this.Q.setVisibility(0);
                this.m1 = true;
                o54 o54Var5 = this.Q;
                if (this.o1 <= 0) {
                    if (b32Var.m()) {
                        this.o1 = bm.M(150.0f);
                    } else {
                        this.o1 = lj7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                if (this.p1 <= 0) {
                    if (b32Var.m()) {
                        this.p1 = bm.M(150.0f);
                    } else {
                        this.p1 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    }
                }
                if (b32Var.o()) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o54Var5.getLayoutParams();
                layoutParams.height = b32Var.T.e + i2;
                o54Var5.setLayoutParams(layoutParams);
                if (!bm.E && !b32Var.m() && (tq8Var = this.s1) != null) {
                    b32Var.j(tq8Var.getEditField());
                }
                this.n1 = i2;
                g0();
                b32Var.y2.requestLayout();
                tq8 tq8Var2 = this.s1;
                if (tq8Var2 != null) {
                    p02Var = tq8Var2.getEmojiButton();
                }
                if (p02Var != null) {
                    p02Var.j(n02.d, true);
                }
                if (!z && !this.q1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n1, 0.0f);
                    ofFloat.addUpdateListener(new a82(this, (byte) 1));
                    ofFloat.addListener(new d82(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            tq8 tq8Var3 = this.s1;
            if (tq8Var3 != null) {
                p02Var = tq8Var3.getEmojiButton();
            }
            if (p02Var != null) {
                p02Var.j(n02.e, true);
            }
            o54 o54Var6 = this.Q;
            if (o54Var6 != null) {
                this.m1 = false;
                this.t1 = false;
                if (bm.D || bm.E) {
                    o54Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n1 = 0;
            }
            g0();
            b32Var.y2.requestLayout();
        }
    }

    public final void z0(int i) {
        eh9 M = this.L.M(this.F0 + i);
        if (M != null) {
            View view = M.a;
            if (view instanceof tq8) {
                tq8 tq8Var = (tq8) view;
                if (tq8Var.getTop() > bm.M(40.0f)) {
                    m82 m82Var = this.O;
                    if (m82Var != null) {
                        m82Var.f();
                    }
                    String M0 = hi6.M0(2131746824, null);
                    vm5 vm5Var = this.P;
                    vm5Var.setText(M0);
                    vm5Var.c(tq8Var.getCheckBox());
                    ImageView imageView = vm5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + bm.M(48.0f));
                    vm5Var.setTranslationY(vm5Var.getTranslationY() + bm.M(10.0f));
                }
            }
        }
    }
}
