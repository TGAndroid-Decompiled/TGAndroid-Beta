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
import org.telegram.tlgen.TLMethod_messages_getPollVotes;
public final class it8 extends ry0 {
    public static final pn H1 = new pn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final ct8 h1;
    public final et8 i1;
    public final Drawable j1;
    public final View k1;
    public final e30 l1;
    public AnimatorSet m1;
    public final fc7 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final an t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    public it8(Context context, int i, fc7 fc7Var, k0c k0cVar) {
        super(1, k0cVar, context, true);
        TLRPC.Message message;
        yhc yhcVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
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
        this.n1 = fc7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fc7Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = pk7.u1(this.a).l1(fc7.E0(fc7Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i3);
            if (pollAnswerVoters.voters != 0) {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i4 = pollAnswerVoters.voters;
                i4 = i4 > 15 ? 10 : i4;
                for (int i5 = 0; i5 < i4; i5++) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                }
                int i6 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i4 < i6 ? "empty" : null;
                tL_messages_votesList.count = i6;
                this.s1.add(new ht8(tL_messages_votesList, pollAnswerVoters.option));
                TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                tLMethod_messages_getPollVotes.peer = this.p1;
                tLMethod_messages_getPollVotes.id = this.n1.i1();
                if (pollAnswerVoters.voters <= 15) {
                    i2 = 15;
                } else {
                    i2 = 10;
                }
                tLMethod_messages_getPollVotes.limit = i2;
                tLMethod_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getPollVotes, new jv0(this, numArr, i3, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i3] = valueOf;
                this.v1.add(valueOf);
            }
            i3++;
        }
        B0();
        Collections.sort(this.s1, new bt8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(2131232759).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.c5, false), PorterDuff.Mode.MULTIPLY));
        zl3 zl3Var = new zl3(this, context);
        this.b = zl3Var;
        zl3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, 0);
        ct8 ct8Var = new ct8(this, context);
        this.h1 = ct8Var;
        ct8Var.setSections(false);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 350;
        qe3Var.f = (short) 0;
        qe3Var.g = (short) 0;
        qe3Var.d = (short) 0;
        qe3Var.C = false;
        qe3Var.i = new OvershootInterpolator(1.1f);
        qe3Var.o = a73.h;
        ct8Var.setItemAnimator(qe3Var);
        ct8Var.setClipToPadding(false);
        getContext();
        ct8Var.setLayoutManager(new ys((byte) 12, 1, false));
        ct8Var.setHorizontalScrollBarEnabled(false);
        ct8Var.setVerticalScrollBarEnabled(false);
        ct8Var.setSectionsType(2);
        this.b.addView(ct8Var, o6f.e(-1, -1, 51));
        et8 et8Var = new et8(this, context);
        this.i1 = et8Var;
        ct8Var.setAdapter(et8Var);
        r1c.l(ct8Var, 21, p0c.u5, null);
        ct8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        ct8Var.setOnScrollListener(new eq7(this, (byte) 5));
        an anVar = new an(context);
        this.t1 = anVar;
        anVar.setTextSize(1, 18.0f);
        anVar.setTypeface(bm.o());
        anVar.setPadding(bm.M(21.0f), bm.M(5.0f), bm.M(14.0f), bm.M(21.0f));
        int i8 = p0c.d5;
        r1c.X(anVar, i8, null);
        anVar.setTag(-33024);
        anVar.setLayoutParams(new oi9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            fc7 fc7Var2 = this.n1;
            if (fc7Var2 != null && fc7Var2.M2 && (message = fc7Var2.k) != null && (yhcVar = message.translatedPoll) != null && (tL_textWithEntities = yhcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            xw7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            uz6.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = sy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            fc7.M5(m, tL_textWithEntities2.entities, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        }
        e30 e30Var = new e30((byte) 3, context, this);
        this.l1 = e30Var;
        r1c.h(p0c.b5, null, e30Var);
        e30Var.setBackButtonImage(2131231248);
        r1c.l(e30Var, 1, i8, null);
        r1c.l(e30Var, 3, p0c.C5, null);
        r1c.l(e30Var, 5, i8, null);
        r1c.l(e30Var, 6, p0c.yj, null);
        e30Var.setOccupyStatusBar(false);
        e30Var.setAlpha(0.0f);
        e30Var.setTitle(wi6.M0(2131746753, null));
        boolean z = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            e30Var.setSubtitle(wi6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            e30Var.setSubtitle(wi6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(e30Var, o6f.c(-2.0f, -1));
        e30Var.setActionBarMenuOnItemClick(new bz5(this, (byte) 24));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        r1c.h(p0c.P5, null, view);
        this.b.addView(view, o6f.c(1.0f, -1));
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final int A0(byte[] bArr) {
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
            ht8 ht8Var = (ht8) arrayList.get(i);
            if (ht8Var != null) {
                i2 += ht8Var.a;
                if (Arrays.equals(ht8Var.d, bArr)) {
                    i3 += ht8Var.a;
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

    public final void B0() {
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
            ht8 ht8Var = (ht8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(ht8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(ht8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new wt7((byte) 8));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((ft8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it8.C0():void");
    }

    public final void D0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int v0 = p0c.v0(null, p0c.b5, false);
        int v02 = p0c.v0(null, p0c.c5, false);
        int y0 = bm.y0(v02, v0);
        paint.setColor(v02);
        float M = bm.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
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
        b20 b20Var = new b20(this, (byte) 13);
        arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = p0c.b5;
        arrayList.add(new t1c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (s1c) null, i));
        arrayList.add(new t1c(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        ct8 ct8Var = this.h1;
        arrayList.add(new t1c(ct8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, i));
        arrayList.add(new t1c(ct8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.c5));
        arrayList.add(new t1c(ct8Var, 0, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.k6));
        arrayList.add(new t1c(ct8Var, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = p0c.v0(null, p0c.c5, false);
            int v02 = p0c.v0(null, p0c.b5, false);
            if (this.E1 && v0 == this.F1 && v02 == this.G1) {
                return;
            }
            this.E1 = true;
            this.F1 = v0;
            this.G1 = v02;
            Drawable drawable = this.j1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            D0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
    }

    public final void z0(View view) {
        ct8 ct8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            ct8Var = this.h1;
            int i2 = 0;
            if (i >= ct8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = ct8Var.getPinnedHeader();
            } else {
                childAt = ct8Var.getChildAt(i);
            }
            if ((childAt instanceof gt8) && (childAt.getTag(2131296587) instanceof ht8)) {
                gt8 gt8Var = (gt8) childAt;
                ht8 ht8Var = (ht8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, ht8Var.d) && ((ft8) this.r1.get(ht8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            fc7 fc7Var = this.n1;
                            if (fc7Var != null && fc7Var.M2 && (message = fc7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= fc7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fc7Var.k.translatedPoll.b.get(i2);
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
                            gt8Var.a(str, arrayList, A0(ht8Var.d), ht8Var.a, ht8Var.a(), true);
                            gt8Var.setTag(2131296587, ht8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = ct8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(ct8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ct8Var.getMeasuredHeight(), 0));
            View view3 = ct8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), ct8Var.q1.getMeasuredHeight());
            ct8Var.invalidate();
        }
        ct8Var.invalidate();
    }
}
