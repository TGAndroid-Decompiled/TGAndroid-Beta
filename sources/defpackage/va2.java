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
public final class va2 extends o42 implements e8c, h6b, f38 {
    public static final m93 H1 = gf2.V;
    public boolean A0;
    public ef A1;
    public int B0;
    public int B1;
    public int C0;
    public final jy8 C1;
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
    public final ta2 N;
    public int N0;
    public final b9c O;
    public int O0;
    public final ka2 P;
    public int P0;
    public final c62 Q;
    public int Q0;
    public final ma2 R;
    public int R0;
    public final xs5 S;
    public int S0;
    public p94 T;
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
    public final xyc b1;
    public final CharSequence[] c0;
    public final xyc c1;
    public final boolean[] d0;
    public final xyc[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final amd i0;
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
    public az8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public ua2 y0;
    public final Paint y1;
    public int z0;
    public f71 z1;

    public va2(a52 a52Var, Context context, boolean z, h8c h8cVar, Boolean bool) {
        super(a52Var, h8cVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        xyc xycVar = new xyc(this);
        this.b1 = xycVar;
        xyc xycVar2 = new xyc(this);
        this.c1 = xycVar2;
        this.d1 = new xyc[]{xycVar, xycVar2};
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
        this.C1 = new jy8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = hwc.h(k5.a(this.d.Q2).a).p();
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
        paint.setColor(l8c.u0(l8c.Ql, this.c));
        this.d.B2.r.add(this);
        ta2 ta2Var = new ta2(this, context, (byte) 0);
        this.N = ta2Var;
        b9c b9cVar = new b9c(context, null, (byte) 3);
        this.O = b9cVar;
        setBlur3Capture(b9cVar);
        this.r = true;
        this.n = true;
        ka2 ka2Var = new ka2(this);
        this.P = ka2Var;
        b9cVar.setItemAnimator(ka2Var);
        arrayList.clear();
        ka2Var.m = false;
        ka2Var.C = false;
        ka2Var.o(m93.h);
        ka2Var.n(350L);
        b9cVar.setClipToPadding(false);
        b9cVar.setVerticalScrollBarEnabled(false);
        b9cVar.setSections(true);
        c62 c62Var = new c62(this, cn.M(65.0f) + this.d.W.c, b9cVar, (byte) 3);
        this.Q = c62Var;
        b9cVar.setLayoutManager(c62Var);
        c62Var.O = true;
        new m76(new k40(this, (byte) 3)).h(b9cVar);
        addView(b9cVar, mgf.e(-1, -1, 51));
        b9cVar.setPreserveFocusAfterLayout(true);
        b9cVar.setAdapter(ta2Var);
        b9cVar.setOnItemClickListener(new ba2(this, h8cVar, a52Var, context));
        b9cVar.setOnScrollListener(new x(this, (byte) 23));
        xs5 xs5Var = new xs5(context, 4);
        this.S = xs5Var;
        xs5Var.setAlpha(0.0f);
        xs5Var.setVisibility(4);
        addView(xs5Var, mgf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = pq7.v1(this.d.Q2).r4.b0.f();
        this.i0 = new amd(this.d.Q2);
        j38.f(this.d.Q2).b(this, j38.y0);
        if (p) {
            j38.e().b(this, j38.r4);
            ?? izbVar = new izb(context, this.d.Q2, null, h8cVar);
            this.R = izbVar;
            izbVar.H = true;
            izbVar.I = true;
            izbVar.setHorizontalPadding(cn.M(24.0f));
            addView((View) izbVar, mgf.e(-2, 160, 51));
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
        a52 a52Var = this.d;
        if (a52Var != null) {
            return a52Var.Q2;
        }
        return hwc.w0;
    }

    private pq7 getMessagesController() {
        return pq7.v1(getCurrentAccount());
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

    public static f71 u0(e eVar, int i, kyc kycVar, zq1 zq1Var) {
        if (eVar == null) {
            return null;
        }
        f71 f71Var = new f71(eVar.getContext(), eVar, eVar.getResourceProvider(), zq1Var);
        f71Var.g3 = new ha2(f71Var, kycVar, eVar);
        f71Var.h3 = new ia2(kycVar, f71Var);
        f71Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        f71Var.X0(1, true);
        f71Var.Z(i);
        f71Var.y4 = new z92(kycVar, (byte) 0);
        f71Var.b1 = new ja2(f71Var, kycVar, eVar);
        f71Var.c1 = new g31(kycVar, f71Var, (byte) 29);
        f71Var.u0();
        f71Var.u(true, false);
        f71Var.show();
        return f71Var;
    }

    @Override
    public final boolean A() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    public final void A0(int i, lyc lycVar, int i2, int i3) {
        g76 I = g76.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232346, xo6.M0(2131745830, null), new y92(this, i, (byte) 1), false);
        I.b(2131232123, xo6.M0(2131751521, null), new y92(this, i, (byte) 2), true);
        qca qcaVar = new qca(getContext(), this.c);
        I.p = new fp1(qcaVar, (byte) 1);
        I.j0 = cn.M(185.0f);
        I.b0();
        qcaVar.e(I);
        io0 c = qcaVar.n.c(null, null, false);
        c.q(fie.k(qcaVar.b));
        c.r(cn.M(8.0f));
        c.V.e = true;
        c.s(cn.M(16.0f));
        qcaVar.J = c;
        qcaVar.I = (Drawable) lycVar.a(qcaVar.s);
        Point point = cn.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - cn.M(8.0f), i5 - cn.M(8.0f), cn.M(8.0f) + i6, cn.M(8.0f) + i7);
        qcaVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) qcaVar.y.getLayoutParams()).gravity = 1;
        qcaVar.P = true;
        qcaVar.show();
    }

    public final void B0() {
        h8c h8cVar = this.c;
        try {
            int u0 = l8c.u0(l8c.H6, h8cVar);
            int u02 = l8c.u0(l8c.e7, h8cVar);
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
                b9c b9cVar = this.O;
                if (b9cVar != null) {
                    for (int i = 0; i < b9cVar.getChildCount(); i++) {
                        View childAt = b9cVar.getChildAt(i);
                        if (childAt instanceof c5c) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        xyc xycVar = this.b1;
        xycVar.b = -1;
        xyc xycVar2 = this.c1;
        xycVar2.b = -1;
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
            TLRPC.Chat chat = ((yx1) this.d.n1).e;
            if (hh2.T(chat) && !chat.megagroup) {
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
                xycVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                xycVar2.b = i11 + 4;
                if (xycVar2.a) {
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
        ma2 ma2Var;
        if (!z && (ma2Var = this.R) != null && !this.p1) {
            ma2Var.f();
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
            a52 a52Var = this.d;
            CharSequence[] charSequenceArr = this.c0;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.f0)};
                int i5 = a52Var.Q2;
                ArrayList<TLRPC.MessageEntity> Z = x57.e0(i5).Z(charSequenceArr2, true, true);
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
                        ArrayList<TLRPC.MessageEntity> Z2 = x57.e0(i5).Z(charSequenceArr3, true, true);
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
                el.X(i5, a52Var.j0(), a52Var.e0() + 1, new se(this, (yx1) a52Var.n1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.r0;
            b9c b9cVar = this.O;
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
                        vp9 N = b9cVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof az8) {
                                az8 az8Var = (az8) view;
                                if (az8Var.getTop() > cn.M(40.0f)) {
                                    ma2 ma2Var = this.R;
                                    if (ma2Var != null) {
                                        ma2Var.f();
                                    }
                                    String M0 = xo6.M0(2131746716, null);
                                    xs5 xs5Var = this.S;
                                    xs5Var.setText(M0);
                                    xs5Var.c(az8Var.getCheckBox());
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
                jy8 jy8Var = this.C1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && jy8Var.b(i11) != null) {
                        this.k1 = true;
                        this.l1 = i11;
                        b9cVar.E0(this.I0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.f0)};
                    int i12 = a52Var.Q2;
                    ArrayList<TLRPC.MessageEntity> Z3 = x57.e0(i12).Z(charSequenceArr4, true, true);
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
                            jy8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Z4 = x57.e0(i12).Z(charSequenceArr5, i4, i4);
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
                        ArrayList<TLRPC.MessageEntity> Z5 = x57.e0(i12).Z(charSequenceArr6, true, true);
                        if (Z5 != null && !Z5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Z5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    el.X(i12, a52Var.j0(), a52Var.e0() + 1, new gx0(this, (yx1) a52Var.n1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L() {
        ta2 ta2Var = this.N;
        if (ta2Var != null) {
            ta2Var.f();
        }
        if (this.a0) {
            n0(false);
            ma2 ma2Var = this.R;
            if (ma2Var != null) {
                ma2Var.f();
            }
            az8 az8Var = this.v1;
            if (az8Var != null) {
                az8Var.setEmojiButtonVisibility(false);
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
        a52 a52Var = this.d;
        if (z2) {
            M = cn.M(52.0f);
            a52Var.M = false;
        } else {
            if (a52Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - cn.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.w0 && !a52Var.J && !this.p1) {
                z = true;
            } else {
                z = false;
            }
            a52Var.M = z;
        }
        int i4 = M + a52Var.W.c;
        this.x0 = true;
        int i5 = this.g1;
        b9c b9cVar = this.O;
        if (i5 != i4 || b9cVar.getPaddingBottom() != this.f) {
            this.g1 = i4;
            b9cVar.y1(0, 0, 0, this.f);
            b9cVar.setItemAnimator(null);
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
            a52 a52Var = this.d;
            if (i > M2 && this.t1 && !cn.E && !a52Var.m()) {
                if (z) {
                    this.s1 = i;
                    pq7.e1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    pq7.e1().edit().putInt("kbd_height", this.r1).commit();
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
                int i3 = i2 + a52Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = a52Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    f0();
                    a52Var.B2.requestLayout();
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
                az8 az8Var = this.v1;
                if (az8Var != null) {
                    if (az8Var.getEditField().isFocused() && ((a52Var.J || this.U) && i > 0)) {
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
                    a52Var.B2.requestLayout();
                }
                if (this.t1 && this.V) {
                    this.V = false;
                    cn.r(this.j1);
                }
            }
        }
    }

    @Override
    public final void T(o42 o42Var) {
        a52 a52Var = this.d;
        try {
            a52Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(xo6.M0(2131743498, null));
        } else if (this.t0) {
            setHeaderTitle(xo6.M0(2131747895, null));
        } else {
            setHeaderTitle(xo6.M0(2131747896, null));
        }
        a52Var.E(true);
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
        hashSet.add(Integer.valueOf(l8c.Rl));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.Ei));
        hashSet.add(Integer.valueOf(l8c.B6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.V6));
    }

    public final void c0() {
        ma2 ma2Var = this.R;
        if (ma2Var != null) {
            ma2Var.setDelegate(null);
            ma2Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        ta2 ta2Var = this.N;
        if (i2 == length) {
            ta2Var.s(this.J0);
        }
        ta2Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        ta2Var.g(this.K0);
        ta2Var.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rp1(this, f, (byte) 3));
        ofFloat.addListener(new da2(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == j38.y0) {
            mv6 mv6Var = (mv6) objArr[0];
            for (Map.Entry entry : this.i0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) mv6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            jy8 jy8Var = this.C1;
            int size = jy8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                ay8 ay8Var = (ay8) jy8Var.a.get(i3);
                if (ay8Var instanceof fy8) {
                    j0((fy8) ay8Var, true);
                }
            }
        } else if (i == j38.r4) {
            p94 p94Var = this.T;
            if (p94Var != null) {
                p94Var.T.n1();
            }
            az8 az8Var = this.v1;
            if (az8Var != null) {
                int currentTextColor = az8Var.getEditField().getCurrentTextColor();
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
        vp9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        yy8 yy8Var = (yy8) N.a;
        if (!z) {
            yy8Var.setChecked(false);
        }
        yy8Var.getCheckBox().a.a(!z, true);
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
            String M0 = xo6.M0(i, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (z2) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            efVar.X = xo6.M0(i2, null);
            alertDialog$Builder.j(xo6.M0(2131747142, null), new we(this) {
                public final va2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i4) {
                    byte b = r2;
                    va2 va2Var = this.b;
                    switch (b) {
                        case 0:
                            va2Var.d.dismiss();
                            return;
                        default:
                            va2Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(xo6.M0(2131752532, null), new we(this) {
                public final va2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i4) {
                    byte b = r2;
                    va2 va2Var = this.b;
                    switch (b) {
                        case 0:
                            va2Var.d.dismiss();
                            return;
                        default:
                            va2Var.d.D0();
                            return;
                    }
                }
            });
            efVar.setOnCancelListener(new zu0(this, (byte) 5));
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
        vp9 W;
        int i;
        b9c b9cVar = this.O;
        if (b9cVar.getChildCount() <= 1 || (childAt = b9cVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = b9cVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = b9cVar.W(I);
        }
        eo9 eo9Var = (eo9) W;
        int y = (((int) childAt.getY()) - this.d.W.c) - cn.M(20.0f);
        if (y > 0 && eo9Var != null && eo9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || eo9Var == null || eo9Var.b() != 1) {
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
    public v42 getHeaderSpec() {
        v42 headerSpec = super.getHeaderSpec();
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
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        int i = l8c.u5;
        b9c b9cVar = this.O;
        arrayList.add(new p9c(b9cVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(b9cVar, 16, new Class[]{na2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        int i2 = l8c.j7;
        arrayList.add(new p9c(b9cVar, 262144, new Class[]{xr5.class}, new String[]{"textView2"}, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.g6;
        arrayList.add(new p9c(b9cVar, 8388608, new Class[]{az8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(b9cVar, 8388608, new Class[]{az8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(b9cVar, 262144, new Class[]{az8.class}, new String[]{"textView2"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(b9cVar, 0, new Class[]{az8.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i3));
        int i4 = l8c.e7;
        arrayList.add(new p9c(b9cVar, 0, new Class[]{az8.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i4));
        arrayList.add(new p9c(b9cVar, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        int i5 = l8c.H6;
        arrayList.add(new p9c(b9cVar, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i5));
        arrayList.add(new p9c(b9cVar, 32, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, i5));
        arrayList.add(new p9c(b9cVar, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, i4));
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
        a52 a52Var = this.d;
        if (z2 && !a52Var.J && !this.p1) {
            z4 = true;
        }
        a52Var.M = z4;
        this.m1 = z;
        a52Var.E(true);
    }

    public final void i0(c5c c5cVar, boolean z) {
        if (this.n0 != 0) {
            c5cVar.q(xo6.M0(2131746691, null), xo6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            c5cVar.q(xo6.M0(2131746693, null), xo6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            c5cVar.q(xo6.M0(2131746691, null), null, z, false);
        }
    }

    public final void j0(fy8 fy8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = fy8Var.b;
        amd amdVar = this.i0;
        boolean containsKey = amdVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) amdVar.b.get(fy8Var.b);
        fp0 fp0Var = fy8Var.s;
        ImageReceiver imageReceiver = fy8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        fy8Var.r.a(z2, z);
        fy8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y = ok4.y(photo.sizes, 40, false, null, false);
            imageReceiver.Y(xz5.f(ok4.y(webPage.photo.sizes, cn.M(36.0f), false, y, true), webPage.photo), "48_48", xz5.f(y, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            fp0Var.a(true, z);
            return;
        }
        fp0Var.a(false, z);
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

    public final void l0(android.view.View r11, defpackage.az8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va2.l0(android.view.View, az8, boolean):void");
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
                p94 p94Var = this.T;
                p94Var.T.I0();
                p94Var.M.scrollTo(0, 0);
                p94Var.D(1);
                p94Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.z();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                p94 p94Var2 = this.T;
                if (p94Var2 != null && p94Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                    ofFloat.addUpdateListener(new aa2(this, (byte) 0));
                    this.u1 = true;
                    ofFloat.addListener(new da2(this, (byte) 2));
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
        p94 p94Var;
        o22 emojiButton;
        if (!this.p1 && (p94Var = this.T) != null && p94Var.getVisibility() != 8) {
            az8 az8Var = this.v1;
            if (az8Var != null && (emojiButton = az8Var.getEmojiButton()) != null) {
                emojiButton.j(m22.e, false);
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

    public final void p0(az8 az8Var, boolean z) {
        vp9 W;
        if (this.a0 && z) {
            if (this.v1 == az8Var && this.p1 && this.w1) {
                k0();
                this.p1 = false;
            }
            az8 az8Var2 = this.v1;
            this.v1 = az8Var;
            az8Var.setEmojiButtonVisibility(true);
            o22 emojiButton = az8Var.getEmojiButton();
            m22 m22Var = m22.e;
            emojiButton.j(m22Var, false);
            b9c b9cVar = this.O;
            View I = b9cVar.I(az8Var);
            if (I == null) {
                W = null;
            } else {
                W = b9cVar.W(I);
            }
            ma2 ma2Var = this.R;
            if (ma2Var != null) {
                ma2Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof az8) && ma2Var.getDelegate() != view) {
                        ma2Var.setDelegate((az8) view);
                    }
                }
            }
            if (az8Var2 != null && az8Var2 != az8Var) {
                if (this.p1) {
                    k0();
                    n0(false);
                    t0();
                }
                az8Var2.setEmojiButtonVisibility(false);
                az8Var2.getEmojiButton().j(m22Var, false);
            }
        }
    }

    @Override
    public final boolean q() {
        p94 p94Var = this.T;
        if (p94Var != null && p94Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(az8 az8Var) {
        this.v1 = az8Var;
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
        this.z1 = u0(eVar, i2, new x92(this, i, (byte) 0), new zq1(this, (byte) 28));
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
        a52 a52Var;
        e eVar;
        jy8 jy8Var = this.C1;
        if (jy8Var.b(i) != null) {
            ay8 b = jy8Var.b(i);
            if (b != null && (a52Var = this.d) != null && (eVar = a52Var.n1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof ey8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((ey8) b).b);
                    PhotoViewer.r0().U1(parentActivity, null, null);
                    PhotoViewer.r0().p1(arrayList, 0, 14, false, new ea2(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof ky8) {
                    ky8 ky8Var = (ky8) b;
                    p13.e().m(parentActivity);
                    p13.e().l(new re(this, i, (byte) 4));
                    p13 e = p13.e();
                    TLRPC.Document document = ky8Var.b;
                    if (fi7.R2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, ky8Var.c, this.c, 200);
                    return;
                } else if (b instanceof dy8) {
                    dy8 dy8Var = (dy8) b;
                    String str = dy8Var.d;
                    A0(i, new gr1(str, cn.j0(dy8Var.e, true, true) + " " + dy8Var.f, (byte) 1), cn.M(240.0f), cn.M(60.0f));
                    return;
                } else if (b instanceof iy8) {
                    iy8 iy8Var = (iy8) b;
                    TLRPC.Document I0 = iy8Var.b.I0();
                    String B1 = fi7.B1(I0);
                    A0(i, new q(B1, fi7.z1(I0) + " - " + xo6.R((int) fi7.K0(I0)), iy8Var, (byte) 1), cn.M(240.0f), cn.M(60.0f));
                    return;
                } else if (b instanceof hy8) {
                    A0(i, new c52((hy8) b, (byte) 1), cn.M(300.0f), (cn.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof fy8) {
                    fy8 fy8Var = (fy8) b;
                    el.d0(getContext(), this.c, fy8Var.b, fy8Var.n, new x92(this, i, (byte) 1), new y92(this, i, (byte) 0));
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

    public void setDelegate(ua2 ua2Var) {
        this.y0 = ua2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        az8 az8Var = this.v1;
        a52 a52Var = this.d;
        if (az8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = az8Var.getEditField();
            editField.requestFocus();
            a52Var.v(editField);
        }
        if (cn.D) {
            i = 0;
        } else {
            i = 2;
        }
        y0(i);
        if (!cn.D && !this.t1 && !cn.E && !a52Var.m()) {
            this.V = true;
            o1 o1Var = this.j1;
            cn.r(o1Var);
            cn.h3(o1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.y1.setColor(l8c.u0(l8c.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void w0(int i, ay8 ay8Var) {
        int i2;
        jy8 jy8Var = this.C1;
        if (ay8Var != null) {
            jy8Var.a.put(i, ay8Var);
        } else {
            jy8Var.a.remove(i);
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
            vp9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof az8) {
                    ((az8) view).e.a(ay8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (ay8Var instanceof fy8) {
            fy8 fy8Var = (fy8) ay8Var;
            String str = fy8Var.b;
            ej2 ej2Var = new ej2(this, ay8Var, (byte) 11);
            amd amdVar = this.i0;
            HashMap hashMap = amdVar.c;
            HashMap hashMap2 = amdVar.b;
            if (hashMap2.containsKey(str)) {
                ej2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(ej2Var);
                if (!containsKey) {
                    TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                    tLMethod_messages_getWebPagePreview.message = str;
                    ConnectionsManager.getInstance(amdVar.a).sendRequestTyped(tLMethod_messages_getWebPagePreview, new oc((byte) 0), new nn7(amdVar, str, (byte) 23));
                }
            }
            j0(fy8Var, false);
        }
        h0();
    }

    @Override
    public final void x() {
        this.W = true;
        a52 a52Var = this.d;
        a52Var.B2.r.remove(this);
        j38.f(a52Var.Q2).n(this, j38.y0);
        if (this.a0) {
            j38.e().n(this, j38.r4);
            p94 p94Var = this.T;
            if (p94Var != null) {
                a52Var.B2.removeView(p94Var);
            }
        }
    }

    public final void x0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va2.x0(int, android.view.View):void");
    }

    public final void y0(int i) {
        boolean z;
        int i2;
        az8 az8Var;
        if (this.a0) {
            o22 o22Var = null;
            a52 a52Var = this.d;
            if (i == 1) {
                p94 p94Var = this.T;
                if (p94Var != null && p94Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                p94 p94Var2 = this.T;
                if (p94Var2 != null && p94Var2.g1 != hwc.w0) {
                    a52Var.B2.removeView(p94Var2);
                    this.T = null;
                    p94Var2 = null;
                }
                if (p94Var2 == null) {
                    p94 p94Var3 = new p94(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.T = p94Var3;
                    p94Var3.c = 3;
                    p94Var3.A0 = false;
                    p94Var3.z2 = false;
                    p94Var3.setShouldDrawBackground(false);
                    p94 p94Var4 = this.T;
                    p94Var4.Y0 = false;
                    p94Var4.setVisibility(8);
                    if (a52Var.m()) {
                        this.T.setForseMultiwindowLayout(true);
                    }
                    this.T.setDelegate(new ca2(this));
                    a52Var.B2.addView(this.T);
                    this.T.setBottomInset(a52Var.W.e);
                }
                this.T.setVisibility(0);
                this.p1 = true;
                p94 p94Var5 = this.T;
                if (this.r1 <= 0) {
                    if (a52Var.m()) {
                        this.r1 = cn.M(150.0f);
                    } else {
                        this.r1 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                    }
                }
                if (this.s1 <= 0) {
                    if (a52Var.m()) {
                        this.s1 = cn.M(150.0f);
                    } else {
                        this.s1 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
                    }
                }
                if (a52Var.o()) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p94Var5.getLayoutParams();
                layoutParams.height = a52Var.W.e + i2;
                p94Var5.setLayoutParams(layoutParams);
                if (!cn.E && !a52Var.m() && (az8Var = this.v1) != null) {
                    a52Var.j(az8Var.getEditField());
                }
                this.q1 = i2;
                f0();
                a52Var.B2.requestLayout();
                az8 az8Var2 = this.v1;
                if (az8Var2 != null) {
                    o22Var = az8Var2.getEmojiButton();
                }
                if (o22Var != null) {
                    o22Var.j(m22.d, true);
                }
                if (!z && !this.t1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
                    ofFloat.addUpdateListener(new aa2(this, (byte) 1));
                    ofFloat.addListener(new da2(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            az8 az8Var3 = this.v1;
            if (az8Var3 != null) {
                o22Var = az8Var3.getEmojiButton();
            }
            if (o22Var != null) {
                o22Var.j(m22.e, true);
            }
            p94 p94Var6 = this.T;
            if (p94Var6 != null) {
                this.p1 = false;
                this.w1 = false;
                if (cn.D || cn.E) {
                    p94Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.q1 = 0;
            }
            f0();
            a52Var.B2.requestLayout();
        }
    }

    public final void z0(int i) {
        vp9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof az8) {
                az8 az8Var = (az8) view;
                if (az8Var.getTop() > cn.M(40.0f)) {
                    ma2 ma2Var = this.R;
                    if (ma2Var != null) {
                        ma2Var.f();
                    }
                    String M0 = xo6.M0(2131746743, null);
                    xs5 xs5Var = this.S;
                    xs5Var.setText(M0);
                    xs5Var.c(az8Var.getCheckBox());
                    ImageView imageView = xs5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + cn.M(48.0f));
                    xs5Var.setTranslationY(xs5Var.getTranslationY() + cn.M(10.0f));
                }
            }
        }
    }
}
