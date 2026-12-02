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
public final class o82 extends k22 implements ptb, osa, as7 {
    public static final j63 E1 = pc2.V;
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
    public final p30 K;
    public int K0;
    public final nub L;
    public int L0;
    public final e82 M;
    public int M0;
    public final y32 N;
    public int N0;
    public final g82 O;
    public int O0;
    public final gk5 P;
    public int P0;
    public r44 Q;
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
    public final djc Y0;
    public final djc Z0;
    public final boolean[] a0;
    public final djc[] a1;
    public int b0;
    public final ArrayList b1;
    public Editable c0;
    public int c1;
    public Editable d0;
    public int d1;
    public Editable e0;
    public final int e1;
    public final p4d f0;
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
    public fn8 s1;
    public boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public n82 v0;
    public final Paint v1;
    public int w0;
    public d51 w1;
    public boolean x0;
    public pd x1;
    public int y0;
    public int y1;
    public int z0;
    public final om8 z1;

    public o82(w22 w22Var, Context context, boolean z, stb stbVar, Boolean bool) {
        super(w22Var, stbVar, context);
        this.b0 = 1;
        this.g0 = true;
        this.h0 = true;
        this.i0 = true;
        this.n0 = true;
        this.r0 = true;
        this.s0 = true;
        this.w0 = -1;
        djc djcVar = new djc(this);
        this.Y0 = djcVar;
        djc djcVar2 = new djc(this);
        this.Z0 = djcVar2;
        this.a1 = new djc[]{djcVar, djcVar2};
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
        this.z1 = new om8();
        this.J = z;
        int answersMaxCount = getAnswersMaxCount();
        this.V = answersMaxCount;
        this.W = new CharSequence[answersMaxCount];
        this.a0 = new boolean[answersMaxCount];
        boolean p = ygc.h(k5.a(this.d.N2).a).p();
        this.U = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.o0 = booleanValue;
            this.q0 = booleanValue;
            boolean z2 = !booleanValue;
            this.i0 = z2;
            this.g0 = z2;
        }
        B0();
        paint.setColor(xtb.v0(xtb.Yl, this.c));
        this.d.y2.r.add(this);
        p30 p30Var = new p30(this, context, (byte) 1);
        this.K = p30Var;
        nub nubVar = new nub(context, null, (byte) 3);
        this.L = nubVar;
        setBlur3Capture(nubVar);
        this.r = true;
        this.n = true;
        e82 e82Var = new e82(this);
        this.M = e82Var;
        nubVar.setItemAnimator(e82Var);
        arrayList.clear();
        e82Var.m = false;
        e82Var.C = false;
        e82Var.o(j63.h);
        e82Var.n(350L);
        nubVar.setClipToPadding(false);
        nubVar.setVerticalScrollBarEnabled(false);
        nubVar.setSections(true);
        y32 y32Var = new y32(this, ol.M(65.0f) + this.d.T.c, nubVar, (byte) 3);
        this.N = y32Var;
        nubVar.setLayoutManager(y32Var);
        y32Var.O = true;
        new iy5(new p20(this, (byte) 3)).h(nubVar);
        addView(nubVar, tye.e(-1, -1, 51));
        nubVar.setPreserveFocusAfterLayout(true);
        nubVar.setAdapter(p30Var);
        nubVar.setOnItemClickListener(new v72(this, stbVar, w22Var, context));
        nubVar.setOnScrollListener(new y(this, (byte) 22));
        gk5 gk5Var = new gk5(context, 4);
        this.P = gk5Var;
        gk5Var.setAlpha(0.0f);
        gk5Var.setVisibility(4);
        addView(gk5Var, tye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.e1 = zg7.s1(this.d.N2).l4.U.f();
        this.f0 = new p4d(this.d.N2);
        es7.f(this.d.N2).b(this, es7.w0);
        if (p) {
            es7.e().b(this, es7.l4);
            ?? wkbVar = new wkb(context, this.d.N2, null, stbVar);
            this.O = wkbVar;
            wkbVar.E = true;
            wkbVar.F = true;
            wkbVar.setHorizontalPadding(ol.M(24.0f));
            addView((View) wkbVar, tye.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.J) {
            return getMessagesController().l4.G3.f();
        }
        return getMessagesController().l4.R.f();
    }

    private int getCurrentAccount() {
        w22 w22Var = this.d;
        if (w22Var != null) {
            return w22Var.N2;
        }
        return ygc.t0;
    }

    private zg7 getMessagesController() {
        return zg7.s1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence n1 = ol.n1(charSequence);
        while (TextUtils.indexOf(n1, "\n\n\n") >= 0) {
            n1 = TextUtils.replace(n1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(n1, "\n\n\n") == 0) {
            n1 = TextUtils.replace(n1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return n1;
    }

    public static d51 u0(e eVar, int i, qic qicVar, ap1 ap1Var) {
        if (eVar == null) {
            return null;
        }
        d51 d51Var = new d51(eVar.getContext(), eVar, eVar.getResourceProvider(), ap1Var);
        d51Var.d3 = new b82(d51Var, qicVar, eVar);
        d51Var.e3 = new c82(qicVar, d51Var);
        d51Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        d51Var.X0(1, true);
        d51Var.a0(i);
        d51Var.v4 = new t72(qicVar, (byte) 0);
        d51Var.Y0 = new d82(d51Var, qicVar, eVar);
        d51Var.Z0 = new f11(qicVar, d51Var, (byte) 29);
        d51Var.v0();
        d51Var.u(true, false);
        d51Var.show();
        return d51Var;
    }

    @Override
    public final void A() {
        this.d.E(true);
    }

    public final void A0() {
        stb stbVar = this.c;
        try {
            int v0 = xtb.v0(xtb.N6, stbVar);
            int v02 = xtb.v0(xtb.k7, stbVar);
            if (v0 != this.C1 || v02 != this.D1) {
                this.C1 = v0;
                this.D1 = v02;
                Drawable drawable = this.A1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.B1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                }
                nub nubVar = this.L;
                if (nubVar != null) {
                    for (int i = 0; i < nubVar.getChildCount(); i++) {
                        View childAt = nubVar.getChildAt(i);
                        if (childAt instanceof qqb) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void B0() {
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
        djc djcVar = this.Y0;
        djcVar.b = -1;
        djc djcVar2 = this.Z0;
        djcVar2.b = -1;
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
            TLRPC.Chat chat = ((bw1) this.d.k1).e;
            if (ne2.T(chat) && !chat.megagroup) {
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
                djcVar.b = i13;
                i13 = i11 + 5;
                this.c1 = i13;
                djcVar2.b = i11 + 4;
                if (djcVar2.a) {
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
    public final void C(float f) {
        this.d.E(true);
    }

    @Override
    public final void I(boolean z) {
        g82 g82Var;
        if (!z && (g82Var = this.O) != null && !this.m1) {
            g82Var.f();
        }
    }

    @Override
    public final void J(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.J;
            int i3 = 0;
            int i4 = 1;
            w22 w22Var = this.d;
            CharSequence[] charSequenceArr = this.W;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.c0)};
                int i5 = w22Var.N2;
                ArrayList<TLRPC.MessageEntity> Y = hw6.d0(i5).Y(charSequenceArr2, true, true);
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
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {m0(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Y2 = hw6.d0(i5).Y(charSequenceArr3, true, true);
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
                qj.X(i5, w22Var.k0(), w22Var.f0() + 1, new st(this, (bw1) w22Var.k1, tL_messageMediaToDo, (byte) 12));
                return;
            }
            boolean z4 = this.o0;
            nub nubVar = this.L;
            boolean[] zArr = this.a0;
            if (z4 && !this.j1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.F0; i10 < this.F0 + this.b0; i10++) {
                        pd9 L = nubVar.L(i10);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof fn8) {
                                fn8 fn8Var = (fn8) view;
                                if (fn8Var.getTop() > ol.M(40.0f)) {
                                    g82 g82Var = this.O;
                                    if (g82Var != null) {
                                        g82Var.f();
                                    }
                                    String M0 = pf6.M0(2131746869, null);
                                    gk5 gk5Var = this.P;
                                    gk5Var.setText(M0);
                                    gk5Var.c(fn8Var.getCheckBox());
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
                om8 om8Var = this.z1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && om8Var.b(i11) != null) {
                        this.h1 = true;
                        this.i1 = i11;
                        nubVar.C0(this.F0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.c0)};
                    int i12 = w22Var.N2;
                    ArrayList<TLRPC.MessageEntity> Y3 = hw6.d0(i12).Y(charSequenceArr4, true, true);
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
                        if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                            om8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Y4 = hw6.d0(i12).Y(charSequenceArr5, i4, i4);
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
                    CharSequence m0 = m0(this.e0);
                    if (m0 != null) {
                        tL_messageMediaPoll.results.solution = m0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = m0;
                        ArrayList<TLRPC.MessageEntity> Y5 = hw6.d0(i12).Y(charSequenceArr6, true, true);
                        if (Y5 != null && !Y5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Y5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    qj.X(i12, w22Var.k0(), w22Var.f0() + 1, new iv0(this, (bw1) w22Var.k1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L() {
        p30 p30Var = this.K;
        if (p30Var != null) {
            p30Var.f();
        }
        if (this.U) {
            n0(false);
            g82 g82Var = this.O;
            if (g82Var != null) {
                g82Var.f();
            }
            fn8 fn8Var = this.s1;
            if (fn8Var != null) {
                fn8Var.setEmojiButtonVisibility(false);
                this.s1.getTextView().clearFocus();
                ol.u1(this.s1.getEditField());
            }
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        f0();
        if (this.U) {
            int M2 = ol.M(50.0f);
            w22 w22Var = this.d;
            if (i > M2 && this.q1 && !ol.E && !w22Var.m()) {
                if (z) {
                    this.p1 = i;
                    zg7.d1().edit().putInt("kbd_height_land3", this.p1).commit();
                } else {
                    this.o1 = i;
                    zg7.d1().edit().putInt("kbd_height", this.o1).commit();
                }
            }
            if (this.m1) {
                if (z) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                if (this.t1) {
                    i2 += ol.M(120.0f);
                }
                int i3 = i2 + w22Var.T.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = w22Var.g0;
                if (i4 != i5 || layoutParams.height != i3 || this.u1 != this.t1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.Q.setLayoutParams(layoutParams);
                    this.n1 = layoutParams.height;
                    f0();
                    w22Var.y2.requestLayout();
                    boolean z4 = this.u1;
                    if (z4 != this.t1) {
                        if (z4) {
                            M = -ol.M(120.0f);
                        } else {
                            M = ol.M(120.0f);
                        }
                        d0(M);
                    }
                    this.u1 = this.t1;
                }
            }
            if (this.k1 != i || this.l1 != z) {
                this.k1 = i;
                this.l1 = z;
                boolean z5 = this.q1;
                fn8 fn8Var = this.s1;
                if (fn8Var != null) {
                    if (fn8Var.getEditField().isFocused() && ((w22Var.G || this.R) && i > 0)) {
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
                    x0(0);
                }
                if (this.n1 != 0 && !(z3 = this.q1) && z3 != z5 && !this.m1) {
                    this.n1 = 0;
                    f0();
                    w22Var.y2.requestLayout();
                }
                if (this.q1 && this.S) {
                    this.S = false;
                    ol.r(this.g1);
                }
            }
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.t1;
        w22 w22Var = this.d;
        if (z2) {
            M = ol.M(52.0f);
            w22Var.J = false;
        } else {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - ol.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.t0 && !w22Var.G && !this.m1) {
                z = true;
            } else {
                z = false;
            }
            w22Var.J = z;
        }
        int i4 = M + w22Var.T.c;
        this.u0 = true;
        int i5 = this.d1;
        nub nubVar = this.L;
        if (i5 != i4 || nubVar.getPaddingBottom() != this.f) {
            this.d1 = i4;
            nubVar.x1(0, 0, 0, this.f);
            nubVar.setItemAnimator(null);
            this.K.g(0);
        }
        this.u0 = false;
    }

    @Override
    public final void T(k22 k22Var) {
        w22 w22Var = this.d;
        try {
            w22Var.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.J) {
            setHeaderTitle(pf6.M0(2131743693, null));
        } else if (this.q0) {
            setHeaderTitle(pf6.M0(2131748007, null));
        } else {
            setHeaderTitle(pf6.M0(2131748008, null));
        }
        w22Var.E(true);
        this.N.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(1);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Zl));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.Mi));
        hashSet.add(Integer.valueOf(xtb.H6));
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.b7));
    }

    public final void c0() {
        g82 g82Var = this.O;
        if (g82Var != null) {
            g82Var.setDelegate(null);
            g82Var.f();
        }
        this.L.setItemAnimator(this.M);
        int i = this.b0;
        this.a0[i] = false;
        int i2 = i + 1;
        this.b0 = i2;
        int length = this.W.length;
        p30 p30Var = this.K;
        if (i2 == length) {
            p30Var.s(this.G0);
        }
        p30Var.i(this.G0);
        B0();
        this.w0 = (this.F0 + this.b0) - 1;
        p30Var.g(this.H0);
        p30Var.g(this.M0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rn1(this, f, (byte) 3));
        ofFloat.addListener(new x72(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(E1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == es7.w0) {
            am6 am6Var = (am6) objArr[0];
            for (Map.Entry entry : this.f0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) am6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            om8 om8Var = this.z1;
            int size = om8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                fm8 fm8Var = (fm8) om8Var.a.get(i3);
                if (fm8Var instanceof km8) {
                    j0((km8) fm8Var, true);
                }
            }
        } else if (i == es7.l4) {
            r44 r44Var = this.Q;
            if (r44Var != null) {
                r44Var.Q.m1();
            }
            fn8 fn8Var = this.s1;
            if (fn8Var != null) {
                int currentTextColor = fn8Var.getEditField().getCurrentTextColor();
                this.s1.getEditField().setTextColor(-1);
                this.s1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0() {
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
        pd9 L = this.L.L(i);
        if (L == null) {
            this.K.g(this.O0);
            return;
        }
        dn8 dn8Var = (dn8) L.a;
        if (!z) {
            dn8Var.setChecked(false);
        }
        dn8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.R && this.d.G) {
            this.R = false;
        }
    }

    public final boolean g0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(m0(this.c0)) && TextUtils.isEmpty(m0(this.d0)) && TextUtils.isEmpty(m0(this.e0)) && this.z1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.b0 && (z = TextUtils.isEmpty(m0(this.W[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.k1.getParentActivity());
            boolean z2 = this.J;
            if (z2) {
                i = 2131752540;
            } else {
                i = 2131752546;
            }
            String M0 = pf6.M0(i, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (z2) {
                i2 = 2131752541;
            } else {
                i2 = 2131752547;
            }
            pdVar.U = pf6.M0(i2, null);
            alertDialog$Builder.j(pf6.M0(2131747294, null), new md(this) {
                public final o82 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(pd pdVar2, int i4) {
                    byte b = r2;
                    o82 o82Var = this.b;
                    switch (b) {
                        case 0:
                            o82Var.d.dismiss();
                            return;
                        default:
                            o82Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(pf6.M0(2131752562, null), new md(this) {
                public final o82 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(pd pdVar2, int i4) {
                    byte b = r2;
                    o82 o82Var = this.b;
                    switch (b) {
                        case 0:
                            o82Var.d.dismiss();
                            return;
                        default:
                            o82Var.d.D0();
                            return;
                    }
                }
            });
            pdVar.setOnCancelListener(new at0(this, (byte) 5));
            pdVar.O = new o1(this, (byte) 16);
            this.x1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return ol.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        pd9 U;
        int i;
        nub nubVar = this.L;
        if (nubVar.getChildCount() <= 1 || (childAt = nubVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View G = nubVar.G(childAt);
        if (G == null) {
            U = null;
        } else {
            U = nubVar.U(G);
        }
        wb9 wb9Var = (wb9) U;
        int y = (((int) childAt.getY()) - this.d.T.c) - ol.M(20.0f);
        if (y > 0 && wb9Var != null && wb9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || wb9Var == null || wb9Var.b() != 1) {
            y = i;
        }
        return ol.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.n1;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(17.0f) + getListTopPadding();
    }

    @Override
    public r22 getHeaderSpec() {
        r22 headerSpec = super.getHeaderSpec();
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
            return ol.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -ol.M(3.0f);
    }

    @Override
    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        int i = xtb.A5;
        nub nubVar = this.L;
        arrayList.add(new xub(nubVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(nubVar, 16, new Class[]{h82.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.a7));
        int i2 = xtb.p7;
        arrayList.add(new xub(nubVar, 262144, new Class[]{gj5.class}, new String[]{"textView2"}, (Drawable[]) null, (wub) null, i2));
        int i3 = xtb.m6;
        arrayList.add(new xub(nubVar, 8388608, new Class[]{fn8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(nubVar, 8388608, new Class[]{fn8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(nubVar, 262144, new Class[]{fn8.class}, new String[]{"textView2"}, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(nubVar, 0, new Class[]{fn8.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        int i4 = xtb.k7;
        arrayList.add(new xub(nubVar, 0, new Class[]{fn8.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i4));
        arrayList.add(new xub(nubVar, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.M6));
        int i5 = xtb.N6;
        arrayList.add(new xub(nubVar, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i5));
        arrayList.add(new xub(nubVar, 32, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, i5));
        arrayList.add(new xub(nubVar, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, i4));
        return arrayList;
    }

    public final void h0() {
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
                if (!TextUtils.isEmpty(m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.J) {
            i2 = getMessagesController().l4.Q2.f();
            i3 = getMessagesController().l4.R2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(m0(this.d0)) || this.d0.length() <= this.e1) && ((TextUtils.isEmpty(m0(this.e0)) || this.e0.length() <= 200) && !TextUtils.isEmpty(m0(this.c0)) && this.c0.length() <= i2)) {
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
            if (!TextUtils.isEmpty(m0(charSequenceArr[i5]))) {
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
        w22 w22Var = this.d;
        if (z2 && !w22Var.G && !this.m1) {
            z4 = true;
        }
        w22Var.J = z4;
        this.j1 = z;
        w22Var.E(true);
    }

    public final void i0(qqb qqbVar, boolean z) {
        if (this.k0 != 0) {
            qqbVar.q(pf6.M0(2131746844, null), pf6.Q(this.k0), z, false);
        } else if (this.j0 != 0) {
            qqbVar.q(pf6.M0(2131746846, null), pf6.G(this.j0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            qqbVar.q(pf6.M0(2131746844, null), null, z, false);
        }
    }

    public final void j0(km8 km8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = km8Var.b;
        p4d p4dVar = this.f0;
        boolean containsKey = p4dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) p4dVar.b.get(km8Var.b);
        cn0 cn0Var = km8Var.s;
        ImageReceiver imageReceiver = km8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        km8Var.r.a(z2, z);
        km8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x = qe4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Z(dr5.f(qe4.x(webPage.photo.sizes, ol.M(36.0f), false, x, true), webPage.photo), "48_48", dr5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            cn0Var.a(true, z);
            return;
        }
        cn0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.t1) {
            this.Q.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            layoutParams.height -= ol.M(120.0f);
            this.Q.setLayoutParams(layoutParams);
            this.n1 = layoutParams.height;
            this.u1 = this.t1;
            this.t1 = false;
            d0(-ol.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.fn8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.l0(android.view.View, fn8, boolean):void");
    }

    @Override
    public final boolean m() {
        if (this.m1) {
            n0(true);
            return true;
        }
        return false;
    }

    @Override
    public final void n() {
        if (!this.S && !this.m1 && !this.r1 && !this.t1) {
            o0();
        }
    }

    public final void n0(boolean z) {
        if (this.U) {
            if (this.m1) {
                r44 r44Var = this.Q;
                r44Var.Q.G0();
                r44Var.J.scrollTo(0, 0);
                r44Var.C(1);
                r44Var.R.g1(0, 0);
                this.Q.r(false);
                if (z) {
                    this.Q.y();
                }
                this.t1 = false;
                x0(0);
            }
            if (z) {
                r44 r44Var2 = this.Q;
                if (r44Var2 != null && r44Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Q.getMeasuredHeight());
                    ofFloat.addUpdateListener(new u72(this, (byte) 0));
                    this.r1 = true;
                    ofFloat.addListener(new x72(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                o0();
            }
        }
    }

    @Override
    public final boolean o() {
        return this.j1;
    }

    public final void o0() {
        r44 r44Var;
        j02 emojiButton;
        if (!this.m1 && (r44Var = this.Q) != null && r44Var.getVisibility() != 8) {
            fn8 fn8Var = this.s1;
            if (fn8Var != null && (emojiButton = fn8Var.getEmojiButton()) != null) {
                emojiButton.j(h02.e, false);
            }
            this.Q.setVisibility(8);
        }
        int i = this.n1;
        this.n1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override
    public final boolean p() {
        r44 r44Var = this.Q;
        if (r44Var != null && r44Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void p0(fn8 fn8Var, boolean z) {
        pd9 U;
        if (this.U && z) {
            if (this.s1 == fn8Var && this.m1 && this.t1) {
                k0();
                this.m1 = false;
            }
            fn8 fn8Var2 = this.s1;
            this.s1 = fn8Var;
            fn8Var.setEmojiButtonVisibility(true);
            j02 emojiButton = fn8Var.getEmojiButton();
            h02 h02Var = h02.e;
            emojiButton.j(h02Var, false);
            nub nubVar = this.L;
            View G = nubVar.G(fn8Var);
            if (G == null) {
                U = null;
            } else {
                U = nubVar.U(G);
            }
            g82 g82Var = this.O;
            if (g82Var != null) {
                g82Var.f();
                if (U != null) {
                    View view = U.a;
                    if ((view instanceof fn8) && g82Var.getDelegate() != view) {
                        g82Var.setDelegate((fn8) view);
                    }
                }
            }
            if (fn8Var2 != null && fn8Var2 != fn8Var) {
                if (this.m1) {
                    k0();
                    n0(false);
                    t0();
                }
                fn8Var2.setEmojiButtonVisibility(false);
                fn8Var2.getEmojiButton().j(h02Var, false);
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final void q0(fn8 fn8Var) {
        this.s1 = fn8Var;
        if (this.m1) {
            k0();
            t0();
            return;
        }
        x0(1);
    }

    @Override
    public final boolean r() {
        if (this.m1) {
            n0(true);
            return true;
        } else if (!g0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void r0(int i) {
        int i2;
        this.y1 = i;
        e eVar = this.d.k1;
        this.z1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.w1 = u0(eVar, i2, new r72(this, i, (byte) 0), new ap1(this, (byte) 27));
    }

    @Override
    public final void requestLayout() {
        if (this.u0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(int i) {
        w22 w22Var;
        e eVar;
        om8 om8Var = this.z1;
        if (om8Var.b(i) != null) {
            fm8 b = om8Var.b(i);
            if (b != null && (w22Var = this.d) != null && (eVar = w22Var.k1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof jm8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((jm8) b).b);
                    PhotoViewer.r0().T1(parentActivity, null, null);
                    PhotoViewer.r0().o1(arrayList, 0, 14, false, new y72(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof pm8) {
                    pm8 pm8Var = (pm8) b;
                    oy2.e().m(parentActivity);
                    oy2.e().l(new ld(this, i, (byte) 4));
                    oy2 e = oy2.e();
                    TLRPC.Document document = pm8Var.b;
                    if (t87.H2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, pm8Var.c, this.c, 200);
                    return;
                } else if (b instanceof im8) {
                    im8 im8Var = (im8) b;
                    String str = im8Var.d;
                    z0(i, new fp1(str, ol.j0(im8Var.e, true, true) + " " + im8Var.f, (byte) 1), ol.M(240.0f), ol.M(60.0f));
                    return;
                } else if (b instanceof nm8) {
                    nm8 nm8Var = (nm8) b;
                    TLRPC.Document F0 = nm8Var.b.F0();
                    String x1 = t87.x1(F0);
                    z0(i, new r(x1, t87.v1(F0) + " - " + pf6.R((int) t87.H0(F0)), nm8Var, (byte) 1), ol.M(240.0f), ol.M(60.0f));
                    return;
                } else if (b instanceof mm8) {
                    z0(i, new y22((mm8) b, (byte) 1), ol.M(300.0f), (ol.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof km8) {
                    km8 km8Var = (km8) b;
                    qj.d0(getContext(), this.c, km8Var.b, km8Var.n, new r72(this, i, (byte) 1), new s72(this, i, (byte) 0));
                    return;
                } else {
                    r0(i);
                    return;
                }
            }
            return;
        }
        r0(i);
    }

    public void setDelegate(n82 n82Var) {
        this.v0 = n82Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        fn8 fn8Var = this.s1;
        w22 w22Var = this.d;
        if (fn8Var != null) {
            this.R = true;
            EditTextBoldCursor editField = fn8Var.getEditField();
            editField.requestFocus();
            w22Var.v(editField);
        }
        if (ol.D) {
            i = 0;
        } else {
            i = 2;
        }
        x0(i);
        if (!ol.D && !this.q1 && !ol.E && !w22Var.m()) {
            this.S = true;
            p1 p1Var = this.g1;
            ol.r(p1Var);
            ol.e3(p1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.v1.setColor(xtb.v0(xtb.Yl, this.c));
            A0();
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void v() {
        this.T = true;
        w22 w22Var = this.d;
        w22Var.y2.r.remove(this);
        es7.f(w22Var.N2).n(this, es7.w0);
        if (this.U) {
            es7.e().n(this, es7.l4);
            r44 r44Var = this.Q;
            if (r44Var != null) {
                w22Var.y2.removeView(r44Var);
            }
        }
    }

    public final void v0(int i, fm8 fm8Var) {
        int i2;
        om8 om8Var = this.z1;
        if (fm8Var != null) {
            om8Var.a.put(i, fm8Var);
        } else {
            om8Var.a.remove(i);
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
            pd9 L = this.L.L(i2);
            if (L != null) {
                View view = L.a;
                if (view instanceof fn8) {
                    ((fn8) view).e.a(fm8Var, true);
                }
            }
            this.K.g(i2);
        }
        if (fm8Var instanceof km8) {
            km8 km8Var = (km8) fm8Var;
            String str = km8Var.b;
            gg2 gg2Var = new gg2(this, fm8Var, (byte) 10);
            p4d p4dVar = this.f0;
            HashMap hashMap = p4dVar.c;
            HashMap hashMap2 = p4dVar.b;
            if (hashMap2.containsKey(str)) {
                gg2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(gg2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(p4dVar.a).sendRequestTyped(getwebpagepreview, new pc((byte) 0), new me7(p4dVar, str, (byte) 21));
                }
            }
            j0(km8Var, false);
        }
        h0();
    }

    public final void w0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.w0(int, android.view.View):void");
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        fn8 fn8Var;
        if (this.U) {
            j02 j02Var = null;
            w22 w22Var = this.d;
            if (i == 1) {
                r44 r44Var = this.Q;
                if (r44Var != null && r44Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                r44 r44Var2 = this.Q;
                if (r44Var2 != null && r44Var2.d1 != ygc.t0) {
                    w22Var.y2.removeView(r44Var2);
                    this.Q = null;
                    r44Var2 = null;
                }
                if (r44Var2 == null) {
                    r44 r44Var3 = new r44(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.Q = r44Var3;
                    r44Var3.c = 3;
                    r44Var3.x0 = false;
                    r44Var3.x2 = false;
                    r44Var3.setShouldDrawBackground(false);
                    r44 r44Var4 = this.Q;
                    r44Var4.V0 = false;
                    r44Var4.setVisibility(8);
                    if (w22Var.m()) {
                        this.Q.setForseMultiwindowLayout(true);
                    }
                    this.Q.setDelegate(new w72(this));
                    w22Var.y2.addView(this.Q);
                    this.Q.setBottomInset(w22Var.T.e);
                }
                this.Q.setVisibility(0);
                this.m1 = true;
                r44 r44Var5 = this.Q;
                if (this.o1 <= 0) {
                    if (w22Var.m()) {
                        this.o1 = ol.M(150.0f);
                    } else {
                        this.o1 = zg7.d1().getInt("kbd_height", ol.M(200.0f));
                    }
                }
                if (this.p1 <= 0) {
                    if (w22Var.m()) {
                        this.p1 = ol.M(150.0f);
                    } else {
                        this.p1 = zg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
                    }
                }
                if (w22Var.o()) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r44Var5.getLayoutParams();
                layoutParams.height = w22Var.T.e + i2;
                r44Var5.setLayoutParams(layoutParams);
                if (!ol.E && !w22Var.m() && (fn8Var = this.s1) != null) {
                    w22Var.j(fn8Var.getEditField());
                }
                this.n1 = i2;
                f0();
                w22Var.y2.requestLayout();
                fn8 fn8Var2 = this.s1;
                if (fn8Var2 != null) {
                    j02Var = fn8Var2.getEmojiButton();
                }
                if (j02Var != null) {
                    j02Var.j(h02.d, true);
                }
                if (!z && !this.q1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n1, 0.0f);
                    ofFloat.addUpdateListener(new u72(this, (byte) 1));
                    ofFloat.addListener(new x72(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            fn8 fn8Var3 = this.s1;
            if (fn8Var3 != null) {
                j02Var = fn8Var3.getEmojiButton();
            }
            if (j02Var != null) {
                j02Var.j(h02.e, true);
            }
            r44 r44Var6 = this.Q;
            if (r44Var6 != null) {
                this.m1 = false;
                this.t1 = false;
                if (ol.D || ol.E) {
                    r44Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n1 = 0;
            }
            f0();
            w22Var.y2.requestLayout();
        }
    }

    @Override
    public final boolean y() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    public final void y0(int i) {
        pd9 L = this.L.L(this.F0 + i);
        if (L != null) {
            View view = L.a;
            if (view instanceof fn8) {
                fn8 fn8Var = (fn8) view;
                if (fn8Var.getTop() > ol.M(40.0f)) {
                    g82 g82Var = this.O;
                    if (g82Var != null) {
                        g82Var.f();
                    }
                    String M0 = pf6.M0(2131746896, null);
                    gk5 gk5Var = this.P;
                    gk5Var.setText(M0);
                    gk5Var.c(fn8Var.getCheckBox());
                    ImageView imageView = gk5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + ol.M(48.0f));
                    gk5Var.setTranslationY(gk5Var.getTranslationY() + ol.M(10.0f));
                }
            }
        }
    }

    public final void z0(int i, ric ricVar, int i2, int i3) {
        cy5 I = cy5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232339, pf6.M0(2131745985, null), new s72(this, i, (byte) 1), false);
        I.b(2131232116, pf6.M0(2131751555, null), new s72(this, i, (byte) 2), true);
        wz9 wz9Var = new wz9(getContext(), this.c);
        I.p = new en1(wz9Var, (byte) 1);
        I.d0 = ol.M(185.0f);
        I.b0();
        wz9Var.e(I);
        gm0 c = wz9Var.n.c(null, null, false);
        c.q(i0e.k(wz9Var.b));
        c.r(ol.M(8.0f));
        c.S.e = true;
        c.s(ol.M(16.0f));
        wz9Var.G = c;
        wz9Var.F = (Drawable) ricVar.a(wz9Var.s);
        Point point = ol.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - ol.M(8.0f), i5 - ol.M(8.0f), ol.M(8.0f) + i6, ol.M(8.0f) + i7);
        wz9Var.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) wz9Var.y.getLayoutParams()).gravity = 1;
        wz9Var.M = true;
        wz9Var.show();
    }
}
