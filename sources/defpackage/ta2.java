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
public final class ta2 extends m42 implements w6c, i5b, r28 {
    public static final k93 H1 = ff2.V;
    public boolean A0;
    public ef A1;
    public int B0;
    public int B1;
    public int C0;
    public final jx8 C1;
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
    public final ra2 N;
    public int N0;
    public final t7c O;
    public int O0;
    public final ia2 P;
    public int P0;
    public final a62 Q;
    public int Q0;
    public final ka2 R;
    public int R0;
    public final ts5 S;
    public int S0;
    public n94 T;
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
    public final pxc b1;
    public final CharSequence[] c0;
    public final pxc c1;
    public final boolean[] d0;
    public final pxc[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final rkd i0;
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
    public ay8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public sa2 y0;
    public final Paint y1;
    public int z0;
    public d71 z1;

    public ta2(y42 y42Var, Context context, boolean z, z6c z6cVar, Boolean bool) {
        super(y42Var, z6cVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        pxc pxcVar = new pxc(this);
        this.b1 = pxcVar;
        pxc pxcVar2 = new pxc(this);
        this.c1 = pxcVar2;
        this.d1 = new pxc[]{pxcVar, pxcVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 19);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new jx8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = yuc.h(k5.a(this.d.Q2).a).p();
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
        paint.setColor(d7c.u0(d7c.Ql, this.c));
        this.d.B2.r.add(this);
        ra2 ra2Var = new ra2(this, context, (byte) 0);
        this.N = ra2Var;
        t7c t7cVar = new t7c(context, null, (byte) 3);
        this.O = t7cVar;
        setBlur3Capture(t7cVar);
        this.r = true;
        this.n = true;
        ia2 ia2Var = new ia2(this);
        this.P = ia2Var;
        t7cVar.setItemAnimator(ia2Var);
        arrayList.clear();
        ia2Var.m = false;
        ia2Var.C = false;
        ia2Var.o(k93.h);
        ia2Var.n(350L);
        t7cVar.setClipToPadding(false);
        t7cVar.setVerticalScrollBarEnabled(false);
        t7cVar.setSections(true);
        a62 a62Var = new a62(this, cn.M(65.0f) + this.d.W.c, t7cVar, (byte) 3);
        this.Q = a62Var;
        t7cVar.setLayoutManager(a62Var);
        a62Var.O = true;
        new j76(new k40(this, (byte) 3)).h(t7cVar);
        addView(t7cVar, eff.e(-1, -1, 51));
        t7cVar.setPreserveFocusAfterLayout(true);
        t7cVar.setAdapter(ra2Var);
        t7cVar.setOnItemClickListener(new z92(this, z6cVar, y42Var, context));
        t7cVar.setOnScrollListener(new x(this, (byte) 23));
        ts5 ts5Var = new ts5(context, 4);
        this.S = ts5Var;
        ts5Var.setAlpha(0.0f);
        ts5Var.setVisibility(4);
        addView(ts5Var, eff.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = cq7.w1(this.d.Q2).r4.b0.f();
        this.i0 = new rkd(this.d.Q2);
        v28.f(this.d.Q2).b(this, v28.y0);
        if (p) {
            v28.e().b(this, v28.r4);
            ?? cybVar = new cyb(context, this.d.Q2, null, z6cVar);
            this.R = cybVar;
            cybVar.H = true;
            cybVar.I = true;
            cybVar.setHorizontalPadding(cn.M(24.0f));
            addView((View) cybVar, eff.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.M) {
            return getMessagesController().r4.M3.f();
        }
        return getMessagesController().r4.Y.f();
    }

    private int getCurrentAccount() {
        y42 y42Var = this.d;
        if (y42Var != null) {
            return y42Var.Q2;
        }
        return yuc.w0;
    }

    private cq7 getMessagesController() {
        return cq7.w1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = cn.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static d71 v0(e eVar, int i, cxc cxcVar, xq1 xq1Var) {
        if (eVar == null) {
            return null;
        }
        d71 d71Var = new d71(eVar.getContext(), eVar, eVar.getResourceProvider(), xq1Var);
        d71Var.g3 = new fa2(d71Var, cxcVar, eVar);
        d71Var.h3 = new ga2(cxcVar, d71Var);
        d71Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        d71Var.X0(1, true);
        d71Var.Z(i);
        d71Var.y4 = new x92(cxcVar, (byte) 0);
        d71Var.b1 = new ha2(d71Var, cxcVar, eVar);
        d71Var.c1 = new e31(cxcVar, d71Var, (byte) 29);
        d71Var.v0();
        d71Var.u(true, false);
        d71Var.show();
        return d71Var;
    }

    @Override
    public final boolean A() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    public final void A0(int i, dxc dxcVar, int i2, int i3) {
        d76 I = d76.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232346, uo6.M0(2131745833, null), new w92(this, i, (byte) 1), false);
        I.b(2131232123, uo6.M0(2131751521, null), new w92(this, i, (byte) 2), true);
        qba qbaVar = new qba(getContext(), this.c);
        I.p = new dp1(qbaVar, (byte) 1);
        I.j0 = cn.M(185.0f);
        I.b0();
        qbaVar.e(I);
        ho0 c = qbaVar.n.c(null, null, false);
        c.q(che.k(qbaVar.b));
        c.r(cn.M(8.0f));
        c.V.e = true;
        c.s(cn.M(16.0f));
        qbaVar.J = c;
        qbaVar.I = (Drawable) dxcVar.a(qbaVar.s);
        Point point = cn.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - cn.M(8.0f), i5 - cn.M(8.0f), cn.M(8.0f) + i6, cn.M(8.0f) + i7);
        qbaVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) qbaVar.y.getLayoutParams()).gravity = 1;
        qbaVar.P = true;
        qbaVar.show();
    }

    public final void B0() {
        z6c z6cVar = this.c;
        try {
            int u0 = d7c.u0(d7c.H6, z6cVar);
            int u02 = d7c.u0(d7c.e7, z6cVar);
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
                t7c t7cVar = this.O;
                if (t7cVar != null) {
                    for (int i = 0; i < t7cVar.getChildCount(); i++) {
                        View childAt = t7cVar.getChildAt(i);
                        if (childAt instanceof w3c) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void C() {
        this.d.E(true);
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
        pxc pxcVar = this.b1;
        pxcVar.b = -1;
        pxc pxcVar2 = this.c1;
        pxcVar2.b = -1;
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
            TLRPC.Chat chat = ((wx1) this.d.n1).e;
            if (fh2.T(chat) && !chat.megagroup) {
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
                pxcVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                pxcVar2.b = i11 + 4;
                if (pxcVar2.a) {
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
    public final void E(float f) {
        this.d.E(true);
    }

    @Override
    public final void I(boolean z) {
        ka2 ka2Var;
        if (!z && (ka2Var = this.R) != null && !this.p1) {
            ka2Var.f();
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
            y42 y42Var = this.d;
            CharSequence[] charSequenceArr = this.c0;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.f0)};
                int i5 = y42Var.Q2;
                ArrayList<TLRPC.MessageEntity> Z = i57.e0(i5).Z(charSequenceArr2, true, true);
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
                boolean z3 = this.v0;
                if (z3 && this.u0) {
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
                        ArrayList<TLRPC.MessageEntity> Z2 = i57.e0(i5).Z(charSequenceArr3, true, true);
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
                el.X(i5, y42Var.j0(), y42Var.e0() + 1, new se(this, (wx1) y42Var.n1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.r0;
            t7c t7cVar = this.O;
            boolean[] zArr = this.d0;
            if (z4 && !this.m1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                        vo9 N = t7cVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof ay8) {
                                ay8 ay8Var = (ay8) view;
                                if (ay8Var.getTop() > cn.M(40.0f)) {
                                    ka2 ka2Var = this.R;
                                    if (ka2Var != null) {
                                        ka2Var.f();
                                    }
                                    String M0 = uo6.M0(2131746719, null);
                                    ts5 ts5Var = this.S;
                                    ts5Var.setText(M0);
                                    ts5Var.c(ay8Var.getCheckBox());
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
                jx8 jx8Var = this.C1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && jx8Var.b(i11) != null) {
                        this.k1 = true;
                        this.l1 = i11;
                        t7cVar.E0(this.I0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.f0)};
                    int i12 = y42Var.Q2;
                    ArrayList<TLRPC.MessageEntity> Z3 = i57.e0(i12).Z(charSequenceArr4, true, true);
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
                    tL_poll.multiple_choice = this.q0;
                    tL_poll.quiz = this.r0;
                    tL_poll.public_voters = !this.p0;
                    tL_poll.open_answers = this.l0;
                    tL_poll.revoting_disabled = !this.j0;
                    tL_poll.shuffle_answers = this.k0;
                    tL_poll.subscribers_only = this.b1.a;
                    if (this.c1.a) {
                        ArrayList arrayList = this.e1;
                        if (!arrayList.isEmpty()) {
                            TLRPC.Poll poll = tL_messageMediaPoll.poll;
                            poll.flags |= 4096;
                            poll.countries_iso2.addAll(arrayList);
                        }
                    }
                    TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                    poll2.creator = true;
                    int i14 = this.m0;
                    if (i14 != 0) {
                        poll2.hide_results_until_close = this.o0;
                        poll2.close_period = i14;
                        poll2.flags |= 16;
                    } else {
                        int i15 = this.n0;
                        if (i15 != 0) {
                            poll2.hide_results_until_close = this.o0;
                            poll2.close_date = i15;
                            poll2.flags |= 32;
                        }
                    }
                    poll2.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Z3;
                    ArrayList arrayList2 = new ArrayList(this.b0);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                            jx8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Z4 = i57.e0(i12).Z(charSequenceArr5, i4, i4);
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
                    tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                    CharSequence m0 = m0(this.h0);
                    if (m0 != null) {
                        tL_messageMediaPoll.results.solution = m0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = m0;
                        ArrayList<TLRPC.MessageEntity> Z5 = i57.e0(i12).Z(charSequenceArr6, true, true);
                        if (Z5 != null && !Z5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Z5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    el.X(i12, y42Var.j0(), y42Var.e0() + 1, new fx0(this, (wx1) y42Var.n1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L() {
        ra2 ra2Var = this.N;
        if (ra2Var != null) {
            ra2Var.f();
        }
        if (this.a0) {
            n0(false);
            ka2 ka2Var = this.R;
            if (ka2Var != null) {
                ka2Var.f();
            }
            ay8 ay8Var = this.v1;
            if (ay8Var != null) {
                ay8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                cn.x1(this.v1.getEditField());
            }
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.w1;
        y42 y42Var = this.d;
        if (z2) {
            M = cn.M(52.0f);
            y42Var.M = false;
        } else {
            if (y42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - cn.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.w0 && !y42Var.J && !this.p1) {
                z = true;
            } else {
                z = false;
            }
            y42Var.M = z;
        }
        int i4 = M + y42Var.W.c;
        this.x0 = true;
        int i5 = this.g1;
        t7c t7cVar = this.O;
        if (i5 != i4 || t7cVar.getPaddingBottom() != this.f) {
            this.g1 = i4;
            t7cVar.y1(0, 0, 0, this.f);
            t7cVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        f0();
        if (this.a0) {
            int M2 = cn.M(50.0f);
            y42 y42Var = this.d;
            if (i > M2 && this.t1 && !cn.E && !y42Var.m()) {
                if (z) {
                    this.s1 = i;
                    cq7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    cq7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                if (z) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                if (this.w1) {
                    i2 += cn.M(120.0f);
                }
                int i3 = i2 + y42Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = y42Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    f0();
                    y42Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        if (z4) {
                            M = -cn.M(120.0f);
                        } else {
                            M = cn.M(120.0f);
                        }
                        d0(M);
                    }
                    this.x1 = this.w1;
                }
            }
            if (this.n1 != i || this.o1 != z) {
                this.n1 = i;
                this.o1 = z;
                boolean z5 = this.t1;
                ay8 ay8Var = this.v1;
                if (ay8Var != null) {
                    if (ay8Var.getEditField().isFocused() && ((y42Var.J || this.U) && i > 0)) {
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
                    f0();
                    y42Var.B2.requestLayout();
                }
                if (this.t1 && this.V) {
                    this.V = false;
                    cn.r(this.j1);
                }
            }
        }
    }

    @Override
    public final void T(m42 m42Var) {
        y42 y42Var = this.d;
        try {
            y42Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(uo6.M0(2131743501, null));
        } else if (this.t0) {
            setHeaderTitle(uo6.M0(2131747898, null));
        } else {
            setHeaderTitle(uo6.M0(2131747899, null));
        }
        y42Var.E(true);
        this.Q.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(1);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Rl));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.Ei));
        hashSet.add(Integer.valueOf(d7c.B6));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.V6));
    }

    public final void c0() {
        ka2 ka2Var = this.R;
        if (ka2Var != null) {
            ka2Var.setDelegate(null);
            ka2Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        ra2 ra2Var = this.N;
        if (i2 == length) {
            ra2Var.s(this.J0);
        }
        ra2Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        ra2Var.g(this.K0);
        ra2Var.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new pp1(this, f, (byte) 3));
        ofFloat.addListener(new ba2(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == v28.y0) {
            jv6 jv6Var = (jv6) objArr[0];
            for (Map.Entry entry : this.i0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) jv6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            jx8 jx8Var = this.C1;
            int size = jx8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                ax8 ax8Var = (ax8) jx8Var.a.get(i3);
                if (ax8Var instanceof fx8) {
                    j0((fx8) ax8Var, true);
                }
            }
        } else if (i == v28.r4) {
            n94 n94Var = this.T;
            if (n94Var != null) {
                n94Var.T.n1();
            }
            ay8 ay8Var = this.v1;
            if (ay8Var != null) {
                int currentTextColor = ay8Var.getEditField().getCurrentTextColor();
                this.v1.getEditField().setTextColor(-1);
                this.v1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0() {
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
        vo9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        yx8 yx8Var = (yx8) N.a;
        if (!z) {
            yx8Var.setChecked(false);
        }
        yx8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    public final boolean g0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(m0(this.f0)) && TextUtils.isEmpty(m0(this.g0)) && TextUtils.isEmpty(m0(this.h0)) && this.C1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.e0 && (z = TextUtils.isEmpty(m0(this.c0[i3]))); i3++) {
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
            String M0 = uo6.M0(i, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (z2) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            efVar.X = uo6.M0(i2, null);
            alertDialog$Builder.j(uo6.M0(2131747145, null), new we(this) {
                public final ta2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i4) {
                    byte b = r2;
                    ta2 ta2Var = this.b;
                    switch (b) {
                        case 0:
                            ta2Var.d.dismiss();
                            return;
                        default:
                            ta2Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(uo6.M0(2131752532, null), new we(this) {
                public final ta2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i4) {
                    byte b = r2;
                    ta2 ta2Var = this.b;
                    switch (b) {
                        case 0:
                            ta2Var.d.dismiss();
                            return;
                        default:
                            ta2Var.d.D0();
                            return;
                    }
                }
            });
            efVar.setOnCancelListener(new yu0(this, (byte) 5));
            efVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return cn.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        vo9 W;
        int i;
        t7c t7cVar = this.O;
        if (t7cVar.getChildCount() <= 1 || (childAt = t7cVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = t7cVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = t7cVar.W(I);
        }
        en9 en9Var = (en9) W;
        int y = (((int) childAt.getY()) - this.d.W.c) - cn.M(20.0f);
        if (y > 0 && en9Var != null && en9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || en9Var == null || en9Var.b() != 1) {
            y = i;
        }
        return cn.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(17.0f) + getListTopPadding();
    }

    @Override
    public t42 getHeaderSpec() {
        t42 headerSpec = super.getHeaderSpec();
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
            return cn.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -cn.M(3.0f);
    }

    @Override
    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        int i = d7c.u5;
        t7c t7cVar = this.O;
        arrayList.add(new h8c(t7cVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(t7cVar, 16, new Class[]{la2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        int i2 = d7c.j7;
        arrayList.add(new h8c(t7cVar, 262144, new Class[]{tr5.class}, new String[]{"textView2"}, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.g6;
        arrayList.add(new h8c(t7cVar, 8388608, new Class[]{ay8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(t7cVar, 8388608, new Class[]{ay8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(t7cVar, 262144, new Class[]{ay8.class}, new String[]{"textView2"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(t7cVar, 0, new Class[]{ay8.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        int i4 = d7c.e7;
        arrayList.add(new h8c(t7cVar, 0, new Class[]{ay8.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i4));
        arrayList.add(new h8c(t7cVar, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        int i5 = d7c.H6;
        arrayList.add(new h8c(t7cVar, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i5));
        arrayList.add(new h8c(t7cVar, 32, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i5));
        arrayList.add(new h8c(t7cVar, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i4));
        return arrayList;
    }

    public final void h0() {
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
                if (!TextUtils.isEmpty(m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            i2 = getMessagesController().r4.W2.f();
            i3 = getMessagesController().r4.X2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(m0(this.g0)) || this.g0.length() <= this.h1) && ((TextUtils.isEmpty(m0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(m0(this.f0)) && this.f0.length() <= i2)) {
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
        y42 y42Var = this.d;
        if (z2 && !y42Var.J && !this.p1) {
            z4 = true;
        }
        y42Var.M = z4;
        this.m1 = z;
        y42Var.E(true);
    }

    public final void i0(w3c w3cVar, boolean z) {
        if (this.n0 != 0) {
            w3cVar.q(uo6.M0(2131746694, null), uo6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            w3cVar.q(uo6.M0(2131746696, null), uo6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            w3cVar.q(uo6.M0(2131746694, null), null, z, false);
        }
    }

    public final void j0(fx8 fx8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = fx8Var.b;
        rkd rkdVar = this.i0;
        boolean containsKey = rkdVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) rkdVar.b.get(fx8Var.b);
        ep0 ep0Var = fx8Var.s;
        ImageReceiver imageReceiver = fx8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        fx8Var.r.a(z2, z);
        fx8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y = mk4.y(photo.sizes, 40, false, null, false);
            imageReceiver.Y(tz5.f(mk4.y(webPage.photo.sizes, cn.M(36.0f), false, y, true), webPage.photo), "48_48", tz5.f(y, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            ep0Var.a(true, z);
            return;
        }
        ep0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= cn.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            d0(-cn.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.ay8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.l0(android.view.View, ay8, boolean):void");
    }

    @Override
    public final boolean m() {
        if (this.p1) {
            n0(true);
            return true;
        }
        return false;
    }

    @Override
    public final void n() {
        if (!this.V && !this.p1 && !this.u1 && !this.w1) {
            o0();
        }
    }

    public final void n0(boolean z) {
        if (this.a0) {
            if (this.p1) {
                n94 n94Var = this.T;
                n94Var.T.I0();
                n94Var.M.scrollTo(0, 0);
                n94Var.D(1);
                n94Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.z();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                n94 n94Var2 = this.T;
                if (n94Var2 != null && n94Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                    ofFloat.addUpdateListener(new y92(this, (byte) 0));
                    this.u1 = true;
                    ofFloat.addListener(new ba2(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                o0();
            }
        }
    }

    public final void o0() {
        n94 n94Var;
        m22 emojiButton;
        if (!this.p1 && (n94Var = this.T) != null && n94Var.getVisibility() != 8) {
            ay8 ay8Var = this.v1;
            if (ay8Var != null && (emojiButton = ay8Var.getEmojiButton()) != null) {
                emojiButton.j(k22.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override
    public final boolean p() {
        return this.m1;
    }

    public final void p0(ay8 ay8Var, boolean z) {
        vo9 W;
        if (this.a0 && z) {
            if (this.v1 == ay8Var && this.p1 && this.w1) {
                k0();
                this.p1 = false;
            }
            ay8 ay8Var2 = this.v1;
            this.v1 = ay8Var;
            ay8Var.setEmojiButtonVisibility(true);
            m22 emojiButton = ay8Var.getEmojiButton();
            k22 k22Var = k22.e;
            emojiButton.j(k22Var, false);
            t7c t7cVar = this.O;
            View I = t7cVar.I(ay8Var);
            if (I == null) {
                W = null;
            } else {
                W = t7cVar.W(I);
            }
            ka2 ka2Var = this.R;
            if (ka2Var != null) {
                ka2Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof ay8) && ka2Var.getDelegate() != view) {
                        ka2Var.setDelegate((ay8) view);
                    }
                }
            }
            if (ay8Var2 != null && ay8Var2 != ay8Var) {
                if (this.p1) {
                    k0();
                    n0(false);
                    t0();
                }
                ay8Var2.setEmojiButtonVisibility(false);
                ay8Var2.getEmojiButton().j(k22Var, false);
            }
        }
    }

    @Override
    public final boolean q() {
        n94 n94Var = this.T;
        if (n94Var != null && n94Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(ay8 ay8Var) {
        this.v1 = ay8Var;
        if (this.p1) {
            k0();
            t0();
            return;
        }
        y0(1);
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(int i) {
        int i2;
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.z1 = v0(eVar, i2, new v92(this, i, (byte) 0), new xq1(this, (byte) 29));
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
            n0(true);
            return true;
        } else if (!g0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void s0(int i) {
        y42 y42Var;
        e eVar;
        jx8 jx8Var = this.C1;
        if (jx8Var.b(i) != null) {
            ax8 b = jx8Var.b(i);
            if (b != null && (y42Var = this.d) != null && (eVar = y42Var.n1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof ex8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((ex8) b).b);
                    PhotoViewer.r0().U1(parentActivity, null, null);
                    PhotoViewer.r0().p1(arrayList, 0, 14, false, new ca2(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof kx8) {
                    kx8 kx8Var = (kx8) b;
                    n13.e().m(parentActivity);
                    n13.e().l(new re(this, i, (byte) 4));
                    n13 e = n13.e();
                    TLRPC.Document document = kx8Var.b;
                    if (qh7.R2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, kx8Var.c, this.c, 200);
                    return;
                } else if (b instanceof dx8) {
                    dx8 dx8Var = (dx8) b;
                    String str = dx8Var.d;
                    A0(i, new er1(str, cn.j0(dx8Var.e, true, true) + " " + dx8Var.f, (byte) 1), cn.M(240.0f), cn.M(60.0f));
                    return;
                } else if (b instanceof ix8) {
                    ix8 ix8Var = (ix8) b;
                    TLRPC.Document I0 = ix8Var.b.I0();
                    String B1 = qh7.B1(I0);
                    A0(i, new q(B1, qh7.z1(I0) + " - " + uo6.R((int) qh7.K0(I0)), ix8Var, (byte) 1), cn.M(240.0f), cn.M(60.0f));
                    return;
                } else if (b instanceof hx8) {
                    A0(i, new a52((hx8) b, (byte) 1), cn.M(300.0f), (cn.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof fx8) {
                    fx8 fx8Var = (fx8) b;
                    el.d0(getContext(), this.c, fx8Var.b, fx8Var.n, new v92(this, i, (byte) 1), new w92(this, i, (byte) 0));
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

    public void setDelegate(sa2 sa2Var) {
        this.y0 = sa2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        ay8 ay8Var = this.v1;
        y42 y42Var = this.d;
        if (ay8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = ay8Var.getEditField();
            editField.requestFocus();
            y42Var.v(editField);
        }
        if (cn.D) {
            i = 0;
        } else {
            i = 2;
        }
        y0(i);
        if (!cn.D && !this.t1 && !cn.E && !y42Var.m()) {
            this.V = true;
            o1 o1Var = this.j1;
            cn.r(o1Var);
            cn.h3(o1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.y1.setColor(d7c.u0(d7c.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void w0(int i, ax8 ax8Var) {
        int i2;
        jx8 jx8Var = this.C1;
        if (ax8Var != null) {
            jx8Var.a.put(i, ax8Var);
        } else {
            jx8Var.a.remove(i);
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
            vo9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof ay8) {
                    ((ay8) view).e.a(ax8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (ax8Var instanceof fx8) {
            fx8 fx8Var = (fx8) ax8Var;
            String str = fx8Var.b;
            cj2 cj2Var = new cj2(this, ax8Var, (byte) 11);
            rkd rkdVar = this.i0;
            HashMap hashMap = rkdVar.c;
            HashMap hashMap2 = rkdVar.b;
            if (hashMap2.containsKey(str)) {
                cj2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(cj2Var);
                if (!containsKey) {
                    TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                    tLMethod_messages_getWebPagePreview.message = str;
                    ConnectionsManager.getInstance(rkdVar.a).sendRequestTyped(tLMethod_messages_getWebPagePreview, new oc((byte) 0), new ym7(rkdVar, str, (byte) 23));
                }
            }
            j0(fx8Var, false);
        }
        h0();
    }

    @Override
    public final void x() {
        this.W = true;
        y42 y42Var = this.d;
        y42Var.B2.r.remove(this);
        v28.f(y42Var.Q2).n(this, v28.y0);
        if (this.a0) {
            v28.e().n(this, v28.r4);
            n94 n94Var = this.T;
            if (n94Var != null) {
                y42Var.B2.removeView(n94Var);
            }
        }
    }

    public final void x0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.x0(int, android.view.View):void");
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        ay8 ay8Var;
        if (this.a0) {
            m22 m22Var = null;
            y42 y42Var = this.d;
            if (i == 1) {
                n94 n94Var = this.T;
                if (n94Var != null && n94Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                n94 n94Var2 = this.T;
                if (n94Var2 != null && n94Var2.g1 != yuc.w0) {
                    y42Var.B2.removeView(n94Var2);
                    this.T = null;
                    n94Var2 = null;
                }
                if (n94Var2 == null) {
                    n94 n94Var3 = new n94(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.T = n94Var3;
                    n94Var3.c = 3;
                    n94Var3.A0 = false;
                    n94Var3.z2 = false;
                    n94Var3.setShouldDrawBackground(false);
                    n94 n94Var4 = this.T;
                    n94Var4.Y0 = false;
                    n94Var4.setVisibility(8);
                    if (y42Var.m()) {
                        this.T.setForseMultiwindowLayout(true);
                    }
                    this.T.setDelegate(new aa2(this));
                    y42Var.B2.addView(this.T);
                    this.T.setBottomInset(y42Var.W.e);
                }
                this.T.setVisibility(0);
                this.p1 = true;
                n94 n94Var5 = this.T;
                if (this.r1 <= 0) {
                    if (y42Var.m()) {
                        this.r1 = cn.M(150.0f);
                    } else {
                        this.r1 = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                    }
                }
                if (this.s1 <= 0) {
                    if (y42Var.m()) {
                        this.s1 = cn.M(150.0f);
                    } else {
                        this.s1 = cq7.f1().getInt("kbd_height_land3", cn.M(200.0f));
                    }
                }
                if (y42Var.o()) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n94Var5.getLayoutParams();
                layoutParams.height = y42Var.W.e + i2;
                n94Var5.setLayoutParams(layoutParams);
                if (!cn.E && !y42Var.m() && (ay8Var = this.v1) != null) {
                    y42Var.j(ay8Var.getEditField());
                }
                this.q1 = i2;
                f0();
                y42Var.B2.requestLayout();
                ay8 ay8Var2 = this.v1;
                if (ay8Var2 != null) {
                    m22Var = ay8Var2.getEmojiButton();
                }
                if (m22Var != null) {
                    m22Var.j(k22.d, true);
                }
                if (!z && !this.t1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
                    ofFloat.addUpdateListener(new y92(this, (byte) 1));
                    ofFloat.addListener(new ba2(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            ay8 ay8Var3 = this.v1;
            if (ay8Var3 != null) {
                m22Var = ay8Var3.getEmojiButton();
            }
            if (m22Var != null) {
                m22Var.j(k22.e, true);
            }
            n94 n94Var6 = this.T;
            if (n94Var6 != null) {
                this.p1 = false;
                this.w1 = false;
                if (cn.D || cn.E) {
                    n94Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.q1 = 0;
            }
            f0();
            y42Var.B2.requestLayout();
        }
    }

    public final void z0(int i) {
        vo9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof ay8) {
                ay8 ay8Var = (ay8) view;
                if (ay8Var.getTop() > cn.M(40.0f)) {
                    ka2 ka2Var = this.R;
                    if (ka2Var != null) {
                        ka2Var.f();
                    }
                    String M0 = uo6.M0(2131746746, null);
                    ts5 ts5Var = this.S;
                    ts5Var.setText(M0);
                    ts5Var.c(ay8Var.getCheckBox());
                    ImageView imageView = ts5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + cn.M(48.0f));
                    ts5Var.setTranslationY(ts5Var.getTranslationY() + cn.M(10.0f));
                }
            }
        }
    }
}
