package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class rp8 extends qy0 {
    public static final in H1 = new in("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final lp8 h1;
    public final np8 i1;
    public final Drawable j1;
    public final View k1;
    public final a30 l1;
    public AnimatorSet m1;
    public final k97 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final tm t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    public rp8(Context context, int i, k97 k97Var, nvb nvbVar) {
        super(1, nvbVar, context, true);
        TLRPC.Message message;
        qcc qccVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3;
        int i4 = 1;
        this.q1 = new HashSet();
        this.r1 = new HashMap();
        this.s1 = new ArrayList();
        this.v1 = new ArrayList();
        this.w1 = new Paint(1);
        this.B1 = true;
        this.C1 = new RectF();
        this.a = i;
        this.w = true;
        F();
        this.n1 = k97Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) k97Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = qh7.s1(this.a).j1(k97.B0(k97Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i5);
            if (pollAnswerVoters.voters == 0) {
                i2 = i4;
            } else {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i6 = pollAnswerVoters.voters;
                i6 = i6 > 15 ? 10 : i6;
                int i7 = 0;
                while (i7 < i6) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                    i7++;
                    i4 = i4;
                }
                i2 = i4;
                int i8 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i6 < i8 ? "empty" : null;
                tL_messages_votesList.count = i8;
                this.s1.add(new qp8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.p1;
                tL_messages_getPollVotes.id = this.n1.f1();
                if (pollAnswerVoters.voters <= 15) {
                    i3 = 15;
                } else {
                    i3 = 10;
                }
                tL_messages_getPollVotes.limit = i3;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new iv0(this, numArr, i5, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i5] = valueOf;
                this.v1.add(valueOf);
            }
            i5++;
            i4 = i2;
        }
        A0();
        Collections.sort(this.s1, new kp8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232752).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.i5, false), PorterDuff.Mode.MULTIPLY));
        jl3 jl3Var = new jl3(this, context);
        this.b = jl3Var;
        jl3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.s0;
        viewGroup.setPadding(i9, 0, i9, 0);
        lp8 lp8Var = new lp8(this, context);
        this.h1 = lp8Var;
        lp8Var.setSections(false);
        ee3 ee3Var = new ee3();
        ee3Var.c = (short) 150;
        ee3Var.e = (short) 350;
        ee3Var.f = (short) 0;
        ee3Var.g = (short) 0;
        ee3Var.d = (short) 0;
        ee3Var.C = false;
        ee3Var.i = new OvershootInterpolator(1.1f);
        ee3Var.o = n63.h;
        lp8Var.setItemAnimator(ee3Var);
        lp8Var.setClipToPadding(false);
        getContext();
        lp8Var.setLayoutManager(new rs((byte) 12, i4, false));
        lp8Var.setHorizontalScrollBarEnabled(false);
        lp8Var.setVerticalScrollBarEnabled(false);
        lp8Var.setSectionsType(2);
        this.b.addView(lp8Var, n0f.e(-1, -1, 51));
        np8 np8Var = new np8(this, context);
        this.i1 = np8Var;
        lp8Var.setAdapter(np8Var);
        qwb.l(lp8Var, 21, svb.A5, null);
        lp8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        lp8Var.setOnScrollListener(new wr7(this, (byte) 4));
        tm tmVar = new tm(context);
        this.t1 = tmVar;
        tmVar.setTextSize(1, 18.0f);
        tmVar.setTypeface(ul.o());
        tmVar.setPadding(ul.M(21.0f), ul.M(5.0f), ul.M(14.0f), ul.M(21.0f));
        int i10 = svb.j5;
        qwb.X(tmVar, i10, null);
        tmVar.setTag(-33024);
        tmVar.setLayoutParams(new qe9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            k97 k97Var2 = this.n1;
            if (k97Var2 != null && k97Var2.L2 && (message = k97Var2.k) != null && (qccVar = message.translatedPoll) != null && (tL_textWithEntities = qccVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            yt7.i(tmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            yw6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = yx3.m(spannableStringBuilder, tmVar.getPaint().getFontMetricsInt(), false, null, 0);
            k97.C5(m, tL_textWithEntities2.entities, tmVar.getPaint().getFontMetricsInt(), false);
            tmVar.setText(m);
        }
        a30 a30Var = new a30((byte) 3, context, this);
        this.l1 = a30Var;
        qwb.h(svb.h5, null, a30Var);
        a30Var.setBackButtonImage(2131231246);
        qwb.l(a30Var, 1, i10, null);
        qwb.l(a30Var, 3, svb.I5, null);
        qwb.l(a30Var, 5, i10, null);
        qwb.l(a30Var, 6, svb.Ej, null);
        a30Var.setOccupyStatusBar(false);
        a30Var.setAlpha(0.0f);
        a30Var.setTitle(fg6.M0(2131746836, null));
        boolean z = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            a30Var.setSubtitle(fg6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            a30Var.setSubtitle(fg6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(a30Var, n0f.c(-2.0f, -1));
        a30Var.setActionBarMenuOnItemClick(new mw5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        qwb.h(svb.V5, null, view);
        this.b.addView(view, n0f.c(1.0f, -1));
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        HashMap hashMap = this.r1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.n1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.s1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            qp8 qp8Var = (qp8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(qp8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(qp8Var.d, pollAnswerVoters.option)) {
                            float f = (pollAnswerVoters.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            obj.a = f - i5;
                            if (i2 == 0) {
                                i2 = i5;
                            } else if (i5 != 0 && i2 != i5) {
                                z = true;
                            }
                            i -= i5;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (z && i != 0) {
            Collections.sort(arrayList, new ir7((byte) 7));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((op8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp8.B0():void");
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int x0 = svb.x0(null, svb.h5, false);
        int x02 = svb.x0(null, svb.i5, false);
        int x03 = ul.x0(x02, x0);
        paint.setColor(x02);
        float M = ul.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{x02, x03, x02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override
    public final void E() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.E();
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        x10 x10Var = new x10(this, (byte) 13);
        arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.xj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = svb.h5;
        arrayList.add(new swb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (rwb) null, i));
        arrayList.add(new swb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.j5));
        lp8 lp8Var = this.h1;
        arrayList.add(new swb(lp8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, x10Var, i));
        arrayList.add(new swb(lp8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, x10Var, svb.i5));
        arrayList.add(new swb(lp8Var, 0, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.q6));
        arrayList.add(new swb(lp8Var, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.N6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int x0 = svb.x0(null, svb.i5, false);
            int x02 = svb.x0(null, svb.h5, false);
            if (this.E1 && x0 == this.F1 && x02 == this.G1) {
                return;
            }
            this.E1 = true;
            this.F1 = x0;
            this.G1 = x02;
            Drawable drawable = this.j1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
            }
            C0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
    }

    public final void y0(View view) {
        lp8 lp8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            lp8Var = this.h1;
            int i2 = 0;
            if (i >= lp8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = lp8Var.getPinnedHeader();
            } else {
                childAt = lp8Var.getChildAt(i);
            }
            if ((childAt instanceof pp8) && (childAt.getTag(2131296587) instanceof qp8)) {
                pp8 pp8Var = (pp8) childAt;
                qp8 qp8Var = (qp8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, qp8Var.d) && ((op8) this.r1.get(qp8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            k97 k97Var = this.n1;
                            if (k97Var != null && k97Var.L2 && (message = k97Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= k97Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) k97Var.k.translatedPoll.b.get(i2);
                                    if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                                        tL_textWithEntities = pollAnswer2.text;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            if (tL_textWithEntities == null) {
                                str = "";
                                arrayList = null;
                            } else {
                                str = tL_textWithEntities.text;
                                arrayList = tL_textWithEntities.entities;
                            }
                            pp8Var.a(str, arrayList, z0(qp8Var.d), qp8Var.a, qp8Var.a(), true);
                            pp8Var.setTag(2131296587, qp8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = lp8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(lp8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(lp8Var.getMeasuredHeight(), 0));
            View view3 = lp8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), lp8Var.q1.getMeasuredHeight());
            lp8Var.invalidate();
        }
        lp8Var.invalidate();
    }

    public final int z0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.s1;
            if (i >= arrayList.size()) {
                break;
            }
            qp8 qp8Var = (qp8) arrayList.get(i);
            if (qp8Var != null) {
                i2 += qp8Var.a;
                if (Arrays.equals(qp8Var.d, bArr)) {
                    i3 += qp8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.D1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }
}
