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
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class q82 extends i22 implements h0c, nya, tw7 {
    public static final a73 E1 = bd2.V;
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
    public final o82 K;
    public int K0;
    public final f1c L;
    public int L0;
    public final f82 M;
    public int M0;
    public final x32 N;
    public int N0;
    public final h82 O;
    public int O0;
    public final jn5 P;
    public int P0;
    public n54 Q;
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
    public final pqc Y0;
    public final pqc Z0;
    public final boolean[] a0;
    public final pqc[] a1;
    public int b0;
    public final ArrayList b1;
    public Editable c0;
    public int c1;
    public Editable d0;
    public int d1;
    public Editable e0;
    public final int e1;
    public final jcd f0;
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
    public ms8 s1;
    public boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public p82 v0;
    public final Paint v1;
    public int w0;
    public l51 w1;
    public boolean x0;
    public de x1;
    public int y0;
    public int y1;
    public int z0;
    public final vr8 z1;

    public q82(u22 u22Var, Context context, boolean z, k0c k0cVar, Boolean bool) {
        super(u22Var, k0cVar, context);
        this.b0 = 1;
        this.g0 = true;
        this.h0 = true;
        this.i0 = true;
        this.n0 = true;
        this.r0 = true;
        this.s0 = true;
        this.w0 = -1;
        pqc pqcVar = new pqc(this);
        this.Y0 = pqcVar;
        pqc pqcVar2 = new pqc(this);
        this.Z0 = pqcVar2;
        this.a1 = new pqc[]{pqcVar, pqcVar2};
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
        this.z1 = new vr8();
        this.J = z;
        int answersMaxCount = getAnswersMaxCount();
        this.V = answersMaxCount;
        this.W = new CharSequence[answersMaxCount];
        this.a0 = new boolean[answersMaxCount];
        boolean p = znc.h(k5.a(this.d.N2).a).p();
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
        paint.setColor(p0c.u0(p0c.Ql, this.c));
        this.d.y2.r.add(this);
        o82 o82Var = new o82(this, context, (byte) 0);
        this.K = o82Var;
        f1c f1cVar = new f1c(context, null, (byte) 3);
        this.L = f1cVar;
        setBlur3Capture(f1cVar);
        this.r = true;
        this.n = true;
        f82 f82Var = new f82(this);
        this.M = f82Var;
        f1cVar.setItemAnimator(f82Var);
        arrayList.clear();
        f82Var.m = false;
        f82Var.C = false;
        f82Var.o(a73.h);
        f82Var.n(350L);
        f1cVar.setClipToPadding(false);
        f1cVar.setVerticalScrollBarEnabled(false);
        f1cVar.setSections(true);
        x32 x32Var = new x32(this, bm.M(65.0f) + this.d.T.c, f1cVar, (byte) 3);
        this.N = x32Var;
        f1cVar.setLayoutManager(x32Var);
        x32Var.O = true;
        new m16(new z20(this, (byte) 3)).h(f1cVar);
        addView(f1cVar, o6f.e(-1, -1, 51));
        f1cVar.setPreserveFocusAfterLayout(true);
        f1cVar.setAdapter(o82Var);
        f1cVar.setOnItemClickListener(new w72(this, k0cVar, u22Var, context));
        f1cVar.setOnScrollListener(new y(this, (byte) 22));
        jn5 jn5Var = new jn5(context, 4);
        this.P = jn5Var;
        jn5Var.setAlpha(0.0f);
        jn5Var.setVisibility(4);
        addView(jn5Var, o6f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.e1 = pk7.u1(this.d.N2).n4.b0.f();
        this.f0 = new jcd(this.d.N2);
        xw7.f(this.d.N2).b(this, xw7.y0);
        if (p) {
            xw7.e().b(this, xw7.q4);
            ?? nrbVar = new nrb(context, this.d.N2, null, k0cVar);
            this.O = nrbVar;
            nrbVar.E = true;
            nrbVar.F = true;
            nrbVar.setHorizontalPadding(bm.M(24.0f));
            addView((View) nrbVar, o6f.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.J) {
            return getMessagesController().n4.M3.f();
        }
        return getMessagesController().n4.Y.f();
    }

    private int getCurrentAccount() {
        u22 u22Var = this.d;
        if (u22Var != null) {
            return u22Var.N2;
        }
        return znc.t0;
    }

    private pk7 getMessagesController() {
        return pk7.u1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = bm.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static l51 v0(e eVar, int i, cqc cqcVar, ep1 ep1Var) {
        if (eVar == null) {
            return null;
        }
        l51 l51Var = new l51(eVar.getContext(), eVar, eVar.getResourceProvider(), ep1Var);
        l51Var.d3 = new c82(l51Var, cqcVar, eVar);
        l51Var.e3 = new d82(cqcVar, l51Var);
        l51Var.p1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        l51Var.X0(1, true);
        l51Var.Z(i);
        l51Var.v4 = new u72(cqcVar, (byte) 0);
        l51Var.Y0 = new e82(l51Var, cqcVar, eVar);
        l51Var.Z0 = new n11(cqcVar, l51Var, (byte) 29);
        l51Var.v0();
        l51Var.u(true, false);
        l51Var.show();
        return l51Var;
    }

    @Override
    public final boolean A() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    public final void A0(int i, dqc dqcVar, int i2, int i3) {
        g16 I = g16.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232345, wi6.M0(2131745861, null), new t72(this, i, (byte) 1), false);
        I.b(2131232122, wi6.M0(2131751554, null), new t72(this, i, (byte) 2), true);
        g5a g5aVar = new g5a(getContext(), this.c);
        I.p = new in1(g5aVar, (byte) 1);
        I.j0 = bm.M(185.0f);
        I.b0();
        g5aVar.e(I);
        qm0 c = g5aVar.n.c(null, null, false);
        c.q(v7e.k(g5aVar.b));
        c.r(bm.M(8.0f));
        c.S.e = true;
        c.s(bm.M(16.0f));
        g5aVar.G = c;
        g5aVar.F = (Drawable) dqcVar.a(g5aVar.s);
        Point point = bm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - bm.M(8.0f), i5 - bm.M(8.0f), bm.M(8.0f) + i6, bm.M(8.0f) + i7);
        g5aVar.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) g5aVar.y.getLayoutParams()).gravity = 1;
        g5aVar.M = true;
        g5aVar.show();
    }

    public final void B0() {
        k0c k0cVar = this.c;
        try {
            int u0 = p0c.u0(p0c.H6, k0cVar);
            int u02 = p0c.u0(p0c.e7, k0cVar);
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
                f1c f1cVar = this.L;
                if (f1cVar != null) {
                    for (int i = 0; i < f1cVar.getChildCount(); i++) {
                        View childAt = f1cVar.getChildAt(i);
                        if (childAt instanceof gxb) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void C() {
        this.d.E(true);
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
        pqc pqcVar = this.Y0;
        pqcVar.b = -1;
        pqc pqcVar2 = this.Z0;
        pqcVar2.b = -1;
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
            TLRPC.Chat chat = ((zv1) this.d.k1).e;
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
                pqcVar.b = i13;
                i13 = i11 + 5;
                this.c1 = i13;
                pqcVar2.b = i11 + 4;
                if (pqcVar2.a) {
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
    public final void E(float f) {
        this.d.E(true);
    }

    @Override
    public final void I(boolean z) {
        h82 h82Var;
        if (!z && (h82Var = this.O) != null && !this.m1) {
            h82Var.f();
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
            u22 u22Var = this.d;
            CharSequence[] charSequenceArr = this.W;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.c0)};
                int i5 = u22Var.N2;
                ArrayList<TLRPC.MessageEntity> Z = uz6.e0(i5).Z(charSequenceArr2, true, true);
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
                tL_messageMediaToDo.todo.title.entities = Z;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {m0(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Z2 = uz6.e0(i5).Z(charSequenceArr3, true, true);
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
                        TLRPC.TodoItem todoItem = new TLRPC.TodoItem();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        todoItem.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        todoItem.title.entities = Z2;
                        todoItem.id = tL_messageMediaToDo.todo.list.size() + 1;
                        tL_messageMediaToDo.todo.list.add(todoItem);
                    }
                }
                dk.X(i5, u22Var.j0(), u22Var.e0() + 1, new rd(this, (zv1) u22Var.k1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.o0;
            f1c f1cVar = this.L;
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
                        cj9 N = f1cVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof ms8) {
                                ms8 ms8Var = (ms8) view;
                                if (ms8Var.getTop() > bm.M(40.0f)) {
                                    h82 h82Var = this.O;
                                    if (h82Var != null) {
                                        h82Var.f();
                                    }
                                    String M0 = wi6.M0(2131746747, null);
                                    jn5 jn5Var = this.P;
                                    jn5Var.setText(M0);
                                    jn5Var.c(ms8Var.getCheckBox());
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
                vr8 vr8Var = this.z1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && vr8Var.b(i11) != null) {
                        this.h1 = true;
                        this.i1 = i11;
                        f1cVar.E0(this.F0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.c0)};
                    int i12 = u22Var.N2;
                    ArrayList<TLRPC.MessageEntity> Z3 = uz6.e0(i12).Z(charSequenceArr4, true, true);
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
                    tL_messageMediaPoll.poll.question.entities = Z3;
                    ArrayList arrayList2 = new ArrayList(this.V);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                            vr8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Z4 = uz6.e0(i12).Z(charSequenceArr5, i4, i4);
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
                        ArrayList<TLRPC.MessageEntity> Z5 = uz6.e0(i12).Z(charSequenceArr6, true, true);
                        if (Z5 != null && !Z5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Z5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    dk.X(i12, u22Var.j0(), u22Var.e0() + 1, new pv0(this, (zv1) u22Var.k1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        f0();
        if (this.U) {
            int M2 = bm.M(50.0f);
            u22 u22Var = this.d;
            if (i > M2 && this.q1 && !bm.E && !u22Var.m()) {
                if (z) {
                    this.p1 = i;
                    pk7.d1().edit().putInt("kbd_height_land3", this.p1).commit();
                } else {
                    this.o1 = i;
                    pk7.d1().edit().putInt("kbd_height", this.o1).commit();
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
                int i3 = i2 + u22Var.T.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = u22Var.g0;
                if (i4 != i5 || layoutParams.height != i3 || this.u1 != this.t1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.Q.setLayoutParams(layoutParams);
                    this.n1 = layoutParams.height;
                    f0();
                    u22Var.y2.requestLayout();
                    boolean z4 = this.u1;
                    if (z4 != this.t1) {
                        if (z4) {
                            M = -bm.M(120.0f);
                        } else {
                            M = bm.M(120.0f);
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
                ms8 ms8Var = this.s1;
                if (ms8Var != null) {
                    if (ms8Var.getEditField().isFocused() && ((u22Var.G || this.R) && i > 0)) {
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
                    f0();
                    u22Var.y2.requestLayout();
                }
                if (this.q1 && this.S) {
                    this.S = false;
                    bm.r(this.g1);
                }
            }
        }
    }

    @Override
    public final void M() {
        o82 o82Var = this.K;
        if (o82Var != null) {
            o82Var.f();
        }
        if (this.U) {
            n0(false);
            h82 h82Var = this.O;
            if (h82Var != null) {
                h82Var.f();
            }
            ms8 ms8Var = this.s1;
            if (ms8Var != null) {
                ms8Var.setEmojiButtonVisibility(false);
                this.s1.getTextView().clearFocus();
                bm.x1(this.s1.getEditField());
            }
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.t1;
        u22 u22Var = this.d;
        if (z2) {
            M = bm.M(52.0f);
            u22Var.J = false;
        } else {
            if (u22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - bm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.t0 && !u22Var.G && !this.m1) {
                z = true;
            } else {
                z = false;
            }
            u22Var.J = z;
        }
        int i4 = M + u22Var.T.c;
        this.u0 = true;
        int i5 = this.d1;
        f1c f1cVar = this.L;
        if (i5 != i4 || f1cVar.getPaddingBottom() != this.f) {
            this.d1 = i4;
            f1cVar.y1(0, 0, 0, this.f);
            f1cVar.setItemAnimator(null);
            this.K.g(0);
        }
        this.u0 = false;
    }

    @Override
    public final void T(i22 i22Var) {
        u22 u22Var = this.d;
        try {
            u22Var.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.J) {
            setHeaderTitle(wi6.M0(2131743529, null));
        } else if (this.q0) {
            setHeaderTitle(wi6.M0(2131747926, null));
        } else {
            setHeaderTitle(wi6.M0(2131747927, null));
        }
        u22Var.E(true);
        this.N.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.E0(1);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Rl));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.Ei));
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.V6));
    }

    public final void c0() {
        h82 h82Var = this.O;
        if (h82Var != null) {
            h82Var.setDelegate(null);
            h82Var.f();
        }
        this.L.setItemAnimator(this.M);
        int i = this.b0;
        this.a0[i] = false;
        int i2 = i + 1;
        this.b0 = i2;
        int length = this.W.length;
        o82 o82Var = this.K;
        if (i2 == length) {
            o82Var.s(this.G0);
        }
        o82Var.i(this.G0);
        C0();
        this.w0 = (this.F0 + this.b0) - 1;
        o82Var.g(this.H0);
        o82Var.g(this.M0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new un1(this, f, (byte) 3));
        ofFloat.addListener(new y72(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(E1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == xw7.y0) {
            kp6 kp6Var = (kp6) objArr[0];
            for (Map.Entry entry : this.f0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) kp6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            vr8 vr8Var = this.z1;
            int size = vr8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                mr8 mr8Var = (mr8) vr8Var.a.get(i3);
                if (mr8Var instanceof rr8) {
                    j0((rr8) mr8Var, true);
                }
            }
        } else if (i == xw7.q4) {
            n54 n54Var = this.Q;
            if (n54Var != null) {
                n54Var.Q.n1();
            }
            ms8 ms8Var = this.s1;
            if (ms8Var != null) {
                int currentTextColor = ms8Var.getEditField().getCurrentTextColor();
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
        cj9 N = this.L.N(i);
        if (N == null) {
            this.K.g(this.O0);
            return;
        }
        ks8 ks8Var = (ks8) N.a;
        if (!z) {
            ks8Var.setChecked(false);
        }
        ks8Var.getCheckBox().a.a(!z, true);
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
                i = 2131752542;
            } else {
                i = 2131752548;
            }
            String M0 = wi6.M0(i, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (z2) {
                i2 = 2131752543;
            } else {
                i2 = 2131752549;
            }
            deVar.U = wi6.M0(i2, null);
            alertDialog$Builder.j(wi6.M0(2131747173, null), new vd(this) {
                public final q82 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i4) {
                    byte b = r2;
                    q82 q82Var = this.b;
                    switch (b) {
                        case 0:
                            q82Var.d.dismiss();
                            return;
                        default:
                            q82Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(wi6.M0(2131752564, null), new vd(this) {
                public final q82 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i4) {
                    byte b = r2;
                    q82 q82Var = this.b;
                    switch (b) {
                        case 0:
                            q82Var.d.dismiss();
                            return;
                        default:
                            q82Var.d.D0();
                            return;
                    }
                }
            });
            deVar.setOnCancelListener(new ht0(this, (byte) 5));
            deVar.O = new o1(this, (byte) 16);
            this.x1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        cj9 W;
        int i;
        f1c f1cVar = this.L;
        if (f1cVar.getChildCount() <= 1 || (childAt = f1cVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = f1cVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = f1cVar.W(I);
        }
        lh9 lh9Var = (lh9) W;
        int y = (((int) childAt.getY()) - this.d.T.c) - bm.M(20.0f);
        if (y > 0 && lh9Var != null && lh9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || lh9Var == null || lh9Var.b() != 1) {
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
    public p22 getHeaderSpec() {
        p22 headerSpec = super.getHeaderSpec();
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
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        int i = p0c.u5;
        f1c f1cVar = this.L;
        arrayList.add(new t1c(f1cVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(f1cVar, 16, new Class[]{i82.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        int i2 = p0c.j7;
        arrayList.add(new t1c(f1cVar, 262144, new Class[]{jm5.class}, new String[]{"textView2"}, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.g6;
        arrayList.add(new t1c(f1cVar, 8388608, new Class[]{ms8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(f1cVar, 8388608, new Class[]{ms8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(f1cVar, 262144, new Class[]{ms8.class}, new String[]{"textView2"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(f1cVar, 0, new Class[]{ms8.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        int i4 = p0c.e7;
        arrayList.add(new t1c(f1cVar, 0, new Class[]{ms8.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i4));
        arrayList.add(new t1c(f1cVar, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        int i5 = p0c.H6;
        arrayList.add(new t1c(f1cVar, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i5));
        arrayList.add(new t1c(f1cVar, 32, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, i5));
        arrayList.add(new t1c(f1cVar, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, i4));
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
            i2 = getMessagesController().n4.W2.f();
            i3 = getMessagesController().n4.X2.f();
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
        u22 u22Var = this.d;
        if (z2 && !u22Var.G && !this.m1) {
            z4 = true;
        }
        u22Var.J = z4;
        this.j1 = z;
        u22Var.E(true);
    }

    public final void i0(gxb gxbVar, boolean z) {
        if (this.k0 != 0) {
            gxbVar.q(wi6.M0(2131746722, null), wi6.Q(this.k0), z, false);
        } else if (this.j0 != 0) {
            gxbVar.q(wi6.M0(2131746724, null), wi6.G(this.j0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            gxbVar.q(wi6.M0(2131746722, null), null, z, false);
        }
    }

    public final void j0(rr8 rr8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = rr8Var.b;
        jcd jcdVar = this.f0;
        boolean containsKey = jcdVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) jcdVar.b.get(rr8Var.b);
        mn0 mn0Var = rr8Var.s;
        ImageReceiver imageReceiver = rr8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        rr8Var.r.a(z2, z);
        rr8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y = uf4.y(photo.sizes, 40, false, null, false);
            imageReceiver.X(gu5.f(uf4.y(webPage.photo.sizes, bm.M(36.0f), false, y, true), webPage.photo), "48_48", gu5.f(y, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            mn0Var.a(true, z);
            return;
        }
        mn0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.t1) {
            this.Q.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            layoutParams.height -= bm.M(120.0f);
            this.Q.setLayoutParams(layoutParams);
            this.n1 = layoutParams.height;
            this.u1 = this.t1;
            this.t1 = false;
            d0(-bm.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.ms8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q82.l0(android.view.View, ms8, boolean):void");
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
            p0();
        }
    }

    public final void n0(boolean z) {
        if (this.U) {
            if (this.m1) {
                n54 n54Var = this.Q;
                n54Var.Q.I0();
                n54Var.J.scrollTo(0, 0);
                n54Var.D(1);
                n54Var.R.g1(0, 0);
                this.Q.r(false);
                if (z) {
                    this.Q.z();
                }
                this.t1 = false;
                y0(0);
            }
            if (z) {
                n54 n54Var2 = this.Q;
                if (n54Var2 != null && n54Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Q.getMeasuredHeight());
                    ofFloat.addUpdateListener(new v72(this, (byte) 0));
                    this.r1 = true;
                    ofFloat.addListener(new y72(this, (byte) 2));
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
        n54 n54Var;
        i02 emojiButton;
        if (!this.m1 && (n54Var = this.Q) != null && n54Var.getVisibility() != 8) {
            ms8 ms8Var = this.s1;
            if (ms8Var != null && (emojiButton = ms8Var.getEmojiButton()) != null) {
                emojiButton.j(g02.e, false);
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
    public final boolean q() {
        n54 n54Var = this.Q;
        if (n54Var != null && n54Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(ms8 ms8Var, boolean z) {
        cj9 W;
        if (this.U && z) {
            if (this.s1 == ms8Var && this.m1 && this.t1) {
                k0();
                this.m1 = false;
            }
            ms8 ms8Var2 = this.s1;
            this.s1 = ms8Var;
            ms8Var.setEmojiButtonVisibility(true);
            i02 emojiButton = ms8Var.getEmojiButton();
            g02 g02Var = g02.e;
            emojiButton.j(g02Var, false);
            f1c f1cVar = this.L;
            View I = f1cVar.I(ms8Var);
            if (I == null) {
                W = null;
            } else {
                W = f1cVar.W(I);
            }
            h82 h82Var = this.O;
            if (h82Var != null) {
                h82Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof ms8) && h82Var.getDelegate() != view) {
                        h82Var.setDelegate((ms8) view);
                    }
                }
            }
            if (ms8Var2 != null && ms8Var2 != ms8Var) {
                if (this.m1) {
                    k0();
                    n0(false);
                    u0();
                }
                ms8Var2.setEmojiButtonVisibility(false);
                ms8Var2.getEmojiButton().j(g02Var, false);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(ms8 ms8Var) {
        this.s1 = ms8Var;
        if (this.m1) {
            k0();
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
            n0(true);
            return true;
        } else if (!g0()) {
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
        this.w1 = v0(eVar, i2, new s72(this, i, (byte) 0), new ep1(this, (byte) 27));
    }

    public void setDelegate(p82 p82Var) {
        this.v0 = p82Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        u22 u22Var;
        e eVar;
        vr8 vr8Var = this.z1;
        if (vr8Var.b(i) != null) {
            mr8 b = vr8Var.b(i);
            if (b != null && (u22Var = this.d) != null && (eVar = u22Var.k1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof qr8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((qr8) b).b);
                    PhotoViewer.s0().U1(parentActivity, null, null);
                    PhotoViewer.s0().p1(arrayList, 0, 14, false, new z72(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof wr8) {
                    wr8 wr8Var = (wr8) b;
                    fz2.e().m(parentActivity);
                    fz2.e().l(new qd(this, i, (byte) 4));
                    fz2 e = fz2.e();
                    TLRPC.Document document = wr8Var.b;
                    if (fc7.N2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, wr8Var.c, this.c, 200);
                    return;
                } else if (b instanceof pr8) {
                    pr8 pr8Var = (pr8) b;
                    String str = pr8Var.d;
                    A0(i, new lp1(str, bm.j0(pr8Var.e, true, true) + " " + pr8Var.f, (byte) 1), bm.M(240.0f), bm.M(60.0f));
                    return;
                } else if (b instanceof ur8) {
                    ur8 ur8Var = (ur8) b;
                    TLRPC.Document I0 = ur8Var.b.I0();
                    String B1 = fc7.B1(I0);
                    A0(i, new r(B1, fc7.z1(I0) + " - " + wi6.R((int) fc7.K0(I0)), ur8Var, (byte) 1), bm.M(240.0f), bm.M(60.0f));
                    return;
                } else if (b instanceof tr8) {
                    A0(i, new w22((tr8) b, (byte) 1), bm.M(300.0f), (bm.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof rr8) {
                    rr8 rr8Var = (rr8) b;
                    dk.d0(getContext(), this.c, rr8Var.b, rr8Var.n, new s72(this, i, (byte) 1), new t72(this, i, (byte) 0));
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
        ms8 ms8Var = this.s1;
        u22 u22Var = this.d;
        if (ms8Var != null) {
            this.R = true;
            EditTextBoldCursor editField = ms8Var.getEditField();
            editField.requestFocus();
            u22Var.v(editField);
        }
        if (bm.D) {
            i = 0;
        } else {
            i = 2;
        }
        y0(i);
        if (!bm.D && !this.q1 && !bm.E && !u22Var.m()) {
            this.S = true;
            p1 p1Var = this.g1;
            bm.r(p1Var);
            bm.h3(p1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.v1.setColor(p0c.u0(p0c.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.T = true;
        u22 u22Var = this.d;
        u22Var.y2.r.remove(this);
        xw7.f(u22Var.N2).n(this, xw7.y0);
        if (this.U) {
            xw7.e().n(this, xw7.q4);
            n54 n54Var = this.Q;
            if (n54Var != null) {
                u22Var.y2.removeView(n54Var);
            }
        }
    }

    public final void w0(int i, mr8 mr8Var) {
        int i2;
        vr8 vr8Var = this.z1;
        if (mr8Var != null) {
            vr8Var.a.put(i, mr8Var);
        } else {
            vr8Var.a.remove(i);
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
            cj9 N = this.L.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof ms8) {
                    ((ms8) view).e.a(mr8Var, true);
                }
            }
            this.K.g(i2);
        }
        if (mr8Var instanceof rr8) {
            rr8 rr8Var = (rr8) mr8Var;
            String str = rr8Var.b;
            xg2 xg2Var = new xg2(this, mr8Var, (byte) 9);
            jcd jcdVar = this.f0;
            HashMap hashMap = jcdVar.c;
            HashMap hashMap2 = jcdVar.b;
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
                    TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                    tLMethod_messages_getWebPagePreview.message = str;
                    ConnectionsManager.getInstance(jcdVar.a).sendRequestTyped(tLMethod_messages_getWebPagePreview, new tc((byte) 0), new ji7(jcdVar, str, (byte) 21));
                }
            }
            j0(rr8Var, false);
        }
        h0();
    }

    public final void x0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q82.x0(int, android.view.View):void");
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        ms8 ms8Var;
        if (this.U) {
            i02 i02Var = null;
            u22 u22Var = this.d;
            if (i == 1) {
                n54 n54Var = this.Q;
                if (n54Var != null && n54Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                n54 n54Var2 = this.Q;
                if (n54Var2 != null && n54Var2.d1 != znc.t0) {
                    u22Var.y2.removeView(n54Var2);
                    this.Q = null;
                    n54Var2 = null;
                }
                if (n54Var2 == null) {
                    n54 n54Var3 = new n54(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.Q = n54Var3;
                    n54Var3.c = 3;
                    n54Var3.x0 = false;
                    n54Var3.w2 = false;
                    n54Var3.setShouldDrawBackground(false);
                    n54 n54Var4 = this.Q;
                    n54Var4.V0 = false;
                    n54Var4.setVisibility(8);
                    if (u22Var.m()) {
                        this.Q.setForseMultiwindowLayout(true);
                    }
                    this.Q.setDelegate(new x72(this));
                    u22Var.y2.addView(this.Q);
                    this.Q.setBottomInset(u22Var.T.e);
                }
                this.Q.setVisibility(0);
                this.m1 = true;
                n54 n54Var5 = this.Q;
                if (this.o1 <= 0) {
                    if (u22Var.m()) {
                        this.o1 = bm.M(150.0f);
                    } else {
                        this.o1 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                if (this.p1 <= 0) {
                    if (u22Var.m()) {
                        this.p1 = bm.M(150.0f);
                    } else {
                        this.p1 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    }
                }
                if (u22Var.o()) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n54Var5.getLayoutParams();
                layoutParams.height = u22Var.T.e + i2;
                n54Var5.setLayoutParams(layoutParams);
                if (!bm.E && !u22Var.m() && (ms8Var = this.s1) != null) {
                    u22Var.j(ms8Var.getEditField());
                }
                this.n1 = i2;
                f0();
                u22Var.y2.requestLayout();
                ms8 ms8Var2 = this.s1;
                if (ms8Var2 != null) {
                    i02Var = ms8Var2.getEmojiButton();
                }
                if (i02Var != null) {
                    i02Var.j(g02.d, true);
                }
                if (!z && !this.q1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n1, 0.0f);
                    ofFloat.addUpdateListener(new v72(this, (byte) 1));
                    ofFloat.addListener(new y72(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            ms8 ms8Var3 = this.s1;
            if (ms8Var3 != null) {
                i02Var = ms8Var3.getEmojiButton();
            }
            if (i02Var != null) {
                i02Var.j(g02.e, true);
            }
            n54 n54Var6 = this.Q;
            if (n54Var6 != null) {
                this.m1 = false;
                this.t1 = false;
                if (bm.D || bm.E) {
                    n54Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n1 = 0;
            }
            f0();
            u22Var.y2.requestLayout();
        }
    }

    public final void z0(int i) {
        cj9 N = this.L.N(this.F0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof ms8) {
                ms8 ms8Var = (ms8) view;
                if (ms8Var.getTop() > bm.M(40.0f)) {
                    h82 h82Var = this.O;
                    if (h82Var != null) {
                        h82Var.f();
                    }
                    String M0 = wi6.M0(2131746774, null);
                    jn5 jn5Var = this.P;
                    jn5Var.setText(M0);
                    jn5Var.c(ms8Var.getCheckBox());
                    ImageView imageView = jn5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + bm.M(48.0f));
                    jn5Var.setTranslationY(jn5Var.getTranslationY() + bm.M(10.0f));
                }
            }
        }
    }
}
