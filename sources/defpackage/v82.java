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
public final class v82 extends p22 implements bwb, ava, nu7 {
    public static final r63 E1 = xc2.V;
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
    public final zwb L;
    public int L0;
    public final k82 M;
    public int M0;
    public final d42 N;
    public int N0;
    public final m82 O;
    public int O0;
    public final yl5 P;
    public int P0;
    public y44 Q;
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
    public final klc Y0;
    public final klc Z0;
    public final boolean[] a0;
    public final klc[] a1;
    public int b0;
    public final ArrayList b1;
    public Editable c0;
    public int c1;
    public Editable d0;
    public int d1;
    public Editable e0;
    public final int e1;
    public final w6d f0;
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
    public qp8 s1;
    public boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public u82 v0;
    public final Paint v1;
    public int w0;
    public o51 w1;
    public boolean x0;
    public ce x1;
    public int y0;
    public int y1;
    public int z0;
    public final zo8 z1;

    public v82(b32 b32Var, Context context, boolean z, ewb ewbVar, Boolean bool) {
        super(b32Var, ewbVar, context);
        this.b0 = 1;
        this.g0 = true;
        this.h0 = true;
        this.i0 = true;
        this.n0 = true;
        this.r0 = true;
        this.s0 = true;
        this.w0 = -1;
        klc klcVar = new klc(this);
        this.Y0 = klcVar;
        klc klcVar2 = new klc(this);
        this.Z0 = klcVar2;
        this.a1 = new klc[]{klcVar, klcVar2};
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
        this.z1 = new zo8();
        this.J = z;
        int answersMaxCount = getAnswersMaxCount();
        this.V = answersMaxCount;
        this.W = new CharSequence[answersMaxCount];
        this.a0 = new boolean[answersMaxCount];
        boolean p = djc.h(k5.a(this.d.N2).a).p();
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
        paint.setColor(jwb.w0(jwb.Wl, this.c));
        this.d.y2.r.add(this);
        t82 t82Var = new t82(this, context, (byte) 0);
        this.K = t82Var;
        zwb zwbVar = new zwb(context, null, (byte) 3);
        this.L = zwbVar;
        setBlur3Capture(zwbVar);
        this.r = true;
        this.n = true;
        k82 k82Var = new k82(this);
        this.M = k82Var;
        zwbVar.setItemAnimator(k82Var);
        arrayList.clear();
        k82Var.m = false;
        k82Var.C = false;
        k82Var.o(r63.h);
        k82Var.n(350L);
        zwbVar.setClipToPadding(false);
        zwbVar.setVerticalScrollBarEnabled(false);
        zwbVar.setSections(true);
        d42 d42Var = new d42(this, am.M(65.0f) + this.d.T.c, zwbVar, (byte) 3);
        this.N = d42Var;
        zwbVar.setLayoutManager(d42Var);
        d42Var.O = true;
        new a06(new z20(this, (byte) 3)).h(zwbVar);
        addView(zwbVar, b1f.e(-1, -1, 51));
        zwbVar.setPreserveFocusAfterLayout(true);
        zwbVar.setAdapter(t82Var);
        zwbVar.setOnItemClickListener(new b82(this, ewbVar, b32Var, context));
        zwbVar.setOnScrollListener(new y(this, (byte) 22));
        yl5 yl5Var = new yl5(context, 4);
        this.P = yl5Var;
        yl5Var.setAlpha(0.0f);
        yl5Var.setVisibility(4);
        addView(yl5Var, b1f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.e1 = li7.s1(this.d.N2).n4.W.f();
        this.f0 = new w6d(this.d.N2);
        ru7.f(this.d.N2).b(this, ru7.y0);
        if (p) {
            ru7.e().b(this, ru7.n4);
            ?? jnbVar = new jnb(context, this.d.N2, null, ewbVar);
            this.O = jnbVar;
            jnbVar.E = true;
            jnbVar.F = true;
            jnbVar.setHorizontalPadding(am.M(24.0f));
            addView((View) jnbVar, b1f.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.J) {
            return getMessagesController().n4.H3.f();
        }
        return getMessagesController().n4.T.f();
    }

    private int getCurrentAccount() {
        b32 b32Var = this.d;
        if (b32Var != null) {
            return b32Var.N2;
        }
        return djc.t0;
    }

    private li7 getMessagesController() {
        return li7.s1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence p1 = am.p1(charSequence);
        while (TextUtils.indexOf(p1, "\n\n\n") >= 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(p1, "\n\n\n") == 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return p1;
    }

    public static o51 u0(e eVar, int i, xkc xkcVar, jp1 jp1Var) {
        if (eVar == null) {
            return null;
        }
        o51 o51Var = new o51(eVar.getContext(), eVar, eVar.getResourceProvider(), jp1Var);
        o51Var.d3 = new h82(o51Var, xkcVar, eVar);
        o51Var.e3 = new i82(xkcVar, o51Var);
        o51Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        o51Var.X0(1, true);
        o51Var.a0(i);
        o51Var.v4 = new z72(xkcVar, (byte) 0);
        o51Var.Y0 = new j82(o51Var, xkcVar, eVar);
        o51Var.Z0 = new q11(xkcVar, o51Var, (byte) 29);
        o51Var.v0();
        o51Var.v(true, false);
        o51Var.show();
        return o51Var;
    }

    public final void A0() {
        ewb ewbVar = this.c;
        try {
            int w0 = jwb.w0(jwb.N6, ewbVar);
            int w02 = jwb.w0(jwb.k7, ewbVar);
            if (w0 != this.C1 || w02 != this.D1) {
                this.C1 = w0;
                this.D1 = w02;
                Drawable drawable = this.A1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.B1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                }
                zwb zwbVar = this.L;
                if (zwbVar != null) {
                    for (int i = 0; i < zwbVar.getChildCount(); i++) {
                        View childAt = zwbVar.getChildAt(i);
                        if (childAt instanceof btb) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void B() {
        this.d.E(true);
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
        klc klcVar = this.Y0;
        klcVar.b = -1;
        klc klcVar2 = this.Z0;
        klcVar2.b = -1;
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
            TLRPC.Chat chat = ((hw1) this.d.k1).e;
            if (ve2.T(chat) && !chat.megagroup) {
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
                klcVar.b = i13;
                i13 = i11 + 5;
                this.c1 = i13;
                klcVar2.b = i11 + 4;
                if (klcVar2.a) {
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
    public final void D(float f) {
        this.d.E(true);
    }

    @Override
    public final void H(boolean z) {
        m82 m82Var;
        if (!z && (m82Var = this.O) != null && !this.m1) {
            m82Var.f();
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
            b32 b32Var = this.d;
            CharSequence[] charSequenceArr = this.W;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.c0)};
                int i5 = b32Var.N2;
                ArrayList<TLRPC.MessageEntity> Y = rx6.d0(i5).Y(charSequenceArr2, true, true);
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
                        ArrayList<TLRPC.MessageEntity> Y2 = rx6.d0(i5).Y(charSequenceArr3, true, true);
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
                ck.X(i5, b32Var.k0(), b32Var.f0() + 1, new qd(this, (hw1) b32Var.k1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.o0;
            zwb zwbVar = this.L;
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
                        zf9 L = zwbVar.L(i10);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof qp8) {
                                qp8 qp8Var = (qp8) view;
                                if (qp8Var.getTop() > am.M(40.0f)) {
                                    m82 m82Var = this.O;
                                    if (m82Var != null) {
                                        m82Var.f();
                                    }
                                    String M0 = jh6.M0(2131746813, null);
                                    yl5 yl5Var = this.P;
                                    yl5Var.setText(M0);
                                    yl5Var.c(qp8Var.getCheckBox());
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
                zo8 zo8Var = this.z1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && zo8Var.b(i11) != null) {
                        this.h1 = true;
                        this.i1 = i11;
                        zwbVar.C0(this.F0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.c0)};
                    int i12 = b32Var.N2;
                    ArrayList<TLRPC.MessageEntity> Y3 = rx6.d0(i12).Y(charSequenceArr4, true, true);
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
                            zo8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Y4 = rx6.d0(i12).Y(charSequenceArr5, i4, i4);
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
                        ArrayList<TLRPC.MessageEntity> Y5 = rx6.d0(i12).Y(charSequenceArr6, true, true);
                        if (Y5 != null && !Y5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Y5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    ck.X(i12, b32Var.k0(), b32Var.f0() + 1, new tv0(this, (hw1) b32Var.k1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L() {
        t82 t82Var = this.K;
        if (t82Var != null) {
            t82Var.f();
        }
        if (this.U) {
            n0(false);
            m82 m82Var = this.O;
            if (m82Var != null) {
                m82Var.f();
            }
            qp8 qp8Var = this.s1;
            if (qp8Var != null) {
                qp8Var.setEmojiButtonVisibility(false);
                this.s1.getTextView().clearFocus();
                am.w1(this.s1.getEditField());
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
            int M2 = am.M(50.0f);
            b32 b32Var = this.d;
            if (i > M2 && this.q1 && !am.E && !b32Var.m()) {
                if (z) {
                    this.p1 = i;
                    li7.d1().edit().putInt("kbd_height_land3", this.p1).commit();
                } else {
                    this.o1 = i;
                    li7.d1().edit().putInt("kbd_height", this.o1).commit();
                }
            }
            if (this.m1) {
                if (z) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                if (this.t1) {
                    i2 += am.M(120.0f);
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
                    f0();
                    b32Var.y2.requestLayout();
                    boolean z4 = this.u1;
                    if (z4 != this.t1) {
                        if (z4) {
                            M = -am.M(120.0f);
                        } else {
                            M = am.M(120.0f);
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
                qp8 qp8Var = this.s1;
                if (qp8Var != null) {
                    if (qp8Var.getEditField().isFocused() && ((b32Var.G || this.R) && i > 0)) {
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
                    b32Var.y2.requestLayout();
                }
                if (this.q1 && this.S) {
                    this.S = false;
                    am.r(this.g1);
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
        b32 b32Var = this.d;
        if (z2) {
            M = am.M(52.0f);
            b32Var.J = false;
        } else {
            if (b32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - am.M(13.0f);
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
        zwb zwbVar = this.L;
        if (i5 != i4 || zwbVar.getPaddingBottom() != this.f) {
            this.d1 = i4;
            zwbVar.x1(0, 0, 0, this.f);
            zwbVar.setItemAnimator(null);
            this.K.g(0);
        }
        this.u0 = false;
    }

    @Override
    public final void T(p22 p22Var) {
        b32 b32Var = this.d;
        try {
            b32Var.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.J) {
            setHeaderTitle(jh6.M0(2131743626, null));
        } else if (this.q0) {
            setHeaderTitle(jh6.M0(2131747991, null));
        } else {
            setHeaderTitle(jh6.M0(2131747992, null));
        }
        b32Var.E(true);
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
        hashSet.add(Integer.valueOf(jwb.Xl));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Ki));
        hashSet.add(Integer.valueOf(jwb.H6));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.b7));
    }

    public final void c0() {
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
            t82Var.r(this.G0);
        }
        t82Var.i(this.G0);
        B0();
        this.w0 = (this.F0 + this.b0) - 1;
        t82Var.g(this.H0);
        t82Var.g(this.M0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new zn1(this, f, (byte) 3));
        ofFloat.addListener(new d82(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(E1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == ru7.y0) {
            vn6 vn6Var = (vn6) objArr[0];
            for (Map.Entry entry : this.f0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) vn6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            zo8 zo8Var = this.z1;
            int size = zo8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                qo8 qo8Var = (qo8) zo8Var.a.get(i3);
                if (qo8Var instanceof vo8) {
                    j0((vo8) qo8Var, true);
                }
            }
        } else if (i == ru7.n4) {
            y44 y44Var = this.Q;
            if (y44Var != null) {
                y44Var.Q.m1();
            }
            qp8 qp8Var = this.s1;
            if (qp8Var != null) {
                int currentTextColor = qp8Var.getEditField().getCurrentTextColor();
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
        zf9 L = this.L.L(i);
        if (L == null) {
            this.K.g(this.O0);
            return;
        }
        op8 op8Var = (op8) L.a;
        if (!z) {
            op8Var.setChecked(false);
        }
        op8Var.getCheckBox().a.a(!z, true);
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
            String M0 = jh6.M0(i, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            if (z2) {
                i2 = 2131752543;
            } else {
                i2 = 2131752549;
            }
            ceVar.U = jh6.M0(i2, null);
            alertDialog$Builder.j(jh6.M0(2131747238, null), new ud(this) {
                public final v82 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i4) {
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
            alertDialog$Builder.g(jh6.M0(2131752564, null), new ud(this) {
                public final v82 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i4) {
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
            ceVar.setOnCancelListener(new lt0(this, (byte) 5));
            ceVar.O = new o1(this, (byte) 16);
            this.x1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return am.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        zf9 U;
        int i;
        zwb zwbVar = this.L;
        if (zwbVar.getChildCount() <= 1 || (childAt = zwbVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View G = zwbVar.G(childAt);
        if (G == null) {
            U = null;
        } else {
            U = zwbVar.U(G);
        }
        ie9 ie9Var = (ie9) U;
        int y = (((int) childAt.getY()) - this.d.T.c) - am.M(20.0f);
        if (y > 0 && ie9Var != null && ie9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || ie9Var == null || ie9Var.b() != 1) {
            y = i;
        }
        return am.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.n1;
    }

    @Override
    public int getFirstOffset() {
        return am.M(17.0f) + getListTopPadding();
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
            return am.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -am.M(3.0f);
    }

    @Override
    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        int i = jwb.A5;
        zwb zwbVar = this.L;
        arrayList.add(new jxb(zwbVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(zwbVar, 16, new Class[]{n82.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        int i2 = jwb.p7;
        arrayList.add(new jxb(zwbVar, 262144, new Class[]{yk5.class}, new String[]{"textView2"}, (Drawable[]) null, (ixb) null, i2));
        int i3 = jwb.m6;
        arrayList.add(new jxb(zwbVar, 8388608, new Class[]{qp8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(zwbVar, 8388608, new Class[]{qp8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(zwbVar, 262144, new Class[]{qp8.class}, new String[]{"textView2"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(zwbVar, 0, new Class[]{qp8.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i3));
        int i4 = jwb.k7;
        arrayList.add(new jxb(zwbVar, 0, new Class[]{qp8.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i4));
        arrayList.add(new jxb(zwbVar, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        int i5 = jwb.N6;
        arrayList.add(new jxb(zwbVar, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
        arrayList.add(new jxb(zwbVar, 32, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, i5));
        arrayList.add(new jxb(zwbVar, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, i4));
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
            i2 = getMessagesController().n4.R2.f();
            i3 = getMessagesController().n4.S2.f();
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
        b32 b32Var = this.d;
        if (z2 && !b32Var.G && !this.m1) {
            z4 = true;
        }
        b32Var.J = z4;
        this.j1 = z;
        b32Var.E(true);
    }

    public final void i0(btb btbVar, boolean z) {
        if (this.k0 != 0) {
            btbVar.q(jh6.M0(2131746788, null), jh6.Q(this.k0), z, false);
        } else if (this.j0 != 0) {
            btbVar.q(jh6.M0(2131746790, null), jh6.G(this.j0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            btbVar.q(jh6.M0(2131746788, null), null, z, false);
        }
    }

    public final void j0(vo8 vo8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = vo8Var.b;
        w6d w6dVar = this.f0;
        boolean containsKey = w6dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) w6dVar.b.get(vo8Var.b);
        on0 on0Var = vo8Var.s;
        ImageReceiver imageReceiver = vo8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        vo8Var.r.a(z2, z);
        vo8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x = gf4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Z(vs5.f(gf4.x(webPage.photo.sizes, am.M(36.0f), false, x, true), webPage.photo), "48_48", vs5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            on0Var.a(true, z);
            return;
        }
        on0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.t1) {
            this.Q.s(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            layoutParams.height -= am.M(120.0f);
            this.Q.setLayoutParams(layoutParams);
            this.n1 = layoutParams.height;
            this.u1 = this.t1;
            this.t1 = false;
            d0(-am.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.qp8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v82.l0(android.view.View, qp8, boolean):void");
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
                y44 y44Var = this.Q;
                y44Var.Q.G0();
                y44Var.J.scrollTo(0, 0);
                y44Var.D(1);
                y44Var.R.g1(0, 0);
                this.Q.s(false);
                if (z) {
                    this.Q.z();
                }
                this.t1 = false;
                x0(0);
            }
            if (z) {
                y44 y44Var2 = this.Q;
                if (y44Var2 != null && y44Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Q.getMeasuredHeight());
                    ofFloat.addUpdateListener(new a82(this, (byte) 0));
                    this.r1 = true;
                    ofFloat.addListener(new d82(this, (byte) 2));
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
        y44 y44Var;
        p02 emojiButton;
        if (!this.m1 && (y44Var = this.Q) != null && y44Var.getVisibility() != 8) {
            qp8 qp8Var = this.s1;
            if (qp8Var != null && (emojiButton = qp8Var.getEmojiButton()) != null) {
                emojiButton.j(n02.e, false);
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
        y44 y44Var = this.Q;
        if (y44Var != null && y44Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void p0(qp8 qp8Var, boolean z) {
        zf9 U;
        if (this.U && z) {
            if (this.s1 == qp8Var && this.m1 && this.t1) {
                k0();
                this.m1 = false;
            }
            qp8 qp8Var2 = this.s1;
            this.s1 = qp8Var;
            qp8Var.setEmojiButtonVisibility(true);
            p02 emojiButton = qp8Var.getEmojiButton();
            n02 n02Var = n02.e;
            emojiButton.j(n02Var, false);
            zwb zwbVar = this.L;
            View G = zwbVar.G(qp8Var);
            if (G == null) {
                U = null;
            } else {
                U = zwbVar.U(G);
            }
            m82 m82Var = this.O;
            if (m82Var != null) {
                m82Var.f();
                if (U != null) {
                    View view = U.a;
                    if ((view instanceof qp8) && m82Var.getDelegate() != view) {
                        m82Var.setDelegate((qp8) view);
                    }
                }
            }
            if (qp8Var2 != null && qp8Var2 != qp8Var) {
                if (this.m1) {
                    k0();
                    n0(false);
                    t0();
                }
                qp8Var2.setEmojiButtonVisibility(false);
                qp8Var2.getEmojiButton().j(n02Var, false);
            }
        }
    }

    public final void q0(qp8 qp8Var) {
        this.s1 = qp8Var;
        if (this.m1) {
            k0();
            t0();
            return;
        }
        x0(1);
    }

    @Override
    public final int r() {
        return 1;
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
        this.w1 = u0(eVar, i2, new x72(this, i, (byte) 0), new jp1(this, (byte) 27));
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
        b32 b32Var;
        e eVar;
        zo8 zo8Var = this.z1;
        if (zo8Var.b(i) != null) {
            qo8 b = zo8Var.b(i);
            if (b != null && (b32Var = this.d) != null && (eVar = b32Var.k1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof uo8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((uo8) b).b);
                    PhotoViewer.r0().T1(parentActivity, null, null);
                    PhotoViewer.r0().o1(arrayList, 0, 14, false, new e82(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof ap8) {
                    ap8 ap8Var = (ap8) b;
                    vy2.e().m(parentActivity);
                    vy2.e().l(new pd(this, i, (byte) 4));
                    vy2 e = vy2.e();
                    TLRPC.Document document = ap8Var.b;
                    if (ca7.I2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, ap8Var.c, this.c, 200);
                    return;
                } else if (b instanceof to8) {
                    to8 to8Var = (to8) b;
                    String str = to8Var.d;
                    z0(i, new pp1(str, am.j0(to8Var.e, true, true) + " " + to8Var.f, (byte) 1), am.M(240.0f), am.M(60.0f));
                    return;
                } else if (b instanceof yo8) {
                    yo8 yo8Var = (yo8) b;
                    TLRPC.Document F0 = yo8Var.b.F0();
                    String y1 = ca7.y1(F0);
                    z0(i, new r(y1, ca7.w1(F0) + " - " + jh6.R((int) ca7.H0(F0)), yo8Var, (byte) 1), am.M(240.0f), am.M(60.0f));
                    return;
                } else if (b instanceof xo8) {
                    z0(i, new d32((xo8) b, (byte) 1), am.M(300.0f), (am.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof vo8) {
                    vo8 vo8Var = (vo8) b;
                    ck.d0(getContext(), this.c, vo8Var.b, vo8Var.n, new x72(this, i, (byte) 1), new y72(this, i, (byte) 0));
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

    public void setDelegate(u82 u82Var) {
        this.v0 = u82Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        qp8 qp8Var = this.s1;
        b32 b32Var = this.d;
        if (qp8Var != null) {
            this.R = true;
            EditTextBoldCursor editField = qp8Var.getEditField();
            editField.requestFocus();
            b32Var.w(editField);
        }
        if (am.D) {
            i = 0;
        } else {
            i = 2;
        }
        x0(i);
        if (!am.D && !this.q1 && !am.E && !b32Var.m()) {
            this.S = true;
            p1 p1Var = this.g1;
            am.r(p1Var);
            am.g3(p1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.v1.setColor(jwb.w0(jwb.Wl, this.c));
            A0();
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v0(int i, qo8 qo8Var) {
        int i2;
        zo8 zo8Var = this.z1;
        if (qo8Var != null) {
            zo8Var.a.put(i, qo8Var);
        } else {
            zo8Var.a.remove(i);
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
            zf9 L = this.L.L(i2);
            if (L != null) {
                View view = L.a;
                if (view instanceof qp8) {
                    ((qp8) view).e.a(qo8Var, true);
                }
            }
            this.K.g(i2);
        }
        if (qo8Var instanceof vo8) {
            vo8 vo8Var = (vo8) qo8Var;
            String str = vo8Var.b;
            og2 og2Var = new og2(this, qo8Var, (byte) 10);
            w6d w6dVar = this.f0;
            HashMap hashMap = w6dVar.c;
            HashMap hashMap2 = w6dVar.b;
            if (hashMap2.containsKey(str)) {
                og2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(og2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(w6dVar.a).sendRequestTyped(getwebpagepreview, new sc((byte) 0), new yf7(w6dVar, str, (byte) 21));
                }
            }
            j0(vo8Var, false);
        }
        h0();
    }

    @Override
    public final void w() {
        this.T = true;
        b32 b32Var = this.d;
        b32Var.y2.r.remove(this);
        ru7.f(b32Var.N2).n(this, ru7.y0);
        if (this.U) {
            ru7.e().n(this, ru7.n4);
            y44 y44Var = this.Q;
            if (y44Var != null) {
                b32Var.y2.removeView(y44Var);
            }
        }
    }

    public final void w0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v82.w0(int, android.view.View):void");
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        qp8 qp8Var;
        if (this.U) {
            p02 p02Var = null;
            b32 b32Var = this.d;
            if (i == 1) {
                y44 y44Var = this.Q;
                if (y44Var != null && y44Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                y44 y44Var2 = this.Q;
                if (y44Var2 != null && y44Var2.d1 != djc.t0) {
                    b32Var.y2.removeView(y44Var2);
                    this.Q = null;
                    y44Var2 = null;
                }
                if (y44Var2 == null) {
                    y44 y44Var3 = new y44(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.Q = y44Var3;
                    y44Var3.c = 3;
                    y44Var3.x0 = false;
                    y44Var3.x2 = false;
                    y44Var3.setShouldDrawBackground(false);
                    y44 y44Var4 = this.Q;
                    y44Var4.V0 = false;
                    y44Var4.setVisibility(8);
                    if (b32Var.m()) {
                        this.Q.setForseMultiwindowLayout(true);
                    }
                    this.Q.setDelegate(new c82(this));
                    b32Var.y2.addView(this.Q);
                    this.Q.setBottomInset(b32Var.T.e);
                }
                this.Q.setVisibility(0);
                this.m1 = true;
                y44 y44Var5 = this.Q;
                if (this.o1 <= 0) {
                    if (b32Var.m()) {
                        this.o1 = am.M(150.0f);
                    } else {
                        this.o1 = li7.d1().getInt("kbd_height", am.M(200.0f));
                    }
                }
                if (this.p1 <= 0) {
                    if (b32Var.m()) {
                        this.p1 = am.M(150.0f);
                    } else {
                        this.p1 = li7.d1().getInt("kbd_height_land3", am.M(200.0f));
                    }
                }
                if (b32Var.o()) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y44Var5.getLayoutParams();
                layoutParams.height = b32Var.T.e + i2;
                y44Var5.setLayoutParams(layoutParams);
                if (!am.E && !b32Var.m() && (qp8Var = this.s1) != null) {
                    b32Var.j(qp8Var.getEditField());
                }
                this.n1 = i2;
                f0();
                b32Var.y2.requestLayout();
                qp8 qp8Var2 = this.s1;
                if (qp8Var2 != null) {
                    p02Var = qp8Var2.getEmojiButton();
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
            qp8 qp8Var3 = this.s1;
            if (qp8Var3 != null) {
                p02Var = qp8Var3.getEmojiButton();
            }
            if (p02Var != null) {
                p02Var.j(n02.e, true);
            }
            y44 y44Var6 = this.Q;
            if (y44Var6 != null) {
                this.m1 = false;
                this.t1 = false;
                if (am.D || am.E) {
                    y44Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n1 = 0;
            }
            f0();
            b32Var.y2.requestLayout();
        }
    }

    public final void y0(int i) {
        zf9 L = this.L.L(this.F0 + i);
        if (L != null) {
            View view = L.a;
            if (view instanceof qp8) {
                qp8 qp8Var = (qp8) view;
                if (qp8Var.getTop() > am.M(40.0f)) {
                    m82 m82Var = this.O;
                    if (m82Var != null) {
                        m82Var.f();
                    }
                    String M0 = jh6.M0(2131746840, null);
                    yl5 yl5Var = this.P;
                    yl5Var.setText(M0);
                    yl5Var.c(qp8Var.getCheckBox());
                    ImageView imageView = yl5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + am.M(48.0f));
                    yl5Var.setTranslationY(yl5Var.getTranslationY() + am.M(10.0f));
                }
            }
        }
    }

    @Override
    public final boolean z() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    public final void z0(int i, ykc ykcVar, int i2, int i3) {
        uz5 I = uz5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232341, jh6.M0(2131745927, null), new y72(this, i, (byte) 1), false);
        I.b(2131232118, jh6.M0(2131751557, null), new y72(this, i, (byte) 2), true);
        a2a a2aVar = new a2a(getContext(), this.c);
        I.p = new mn1(a2aVar, (byte) 1);
        I.j0 = am.M(185.0f);
        I.b0();
        a2aVar.e(I);
        rm0 c = a2aVar.n.c(null, null, false);
        c.q(o2e.k(a2aVar.b));
        c.r(am.M(8.0f));
        c.T.e = true;
        c.s(am.M(16.0f));
        a2aVar.G = c;
        a2aVar.F = (Drawable) ykcVar.a(a2aVar.s);
        Point point = am.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - am.M(8.0f), i5 - am.M(8.0f), am.M(8.0f) + i6, am.M(8.0f) + i7);
        a2aVar.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) a2aVar.y.getLayoutParams()).gravity = 1;
        a2aVar.M = true;
        a2aVar.show();
    }
}
