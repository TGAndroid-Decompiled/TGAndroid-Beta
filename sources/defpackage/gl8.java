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
public final class gl8 extends my0 {
    public static final qn L1 = new qn("placeholderAlpha", (byte) 9);
    public final Paint A1;
    public LinearGradient B1;
    public Matrix C1;
    public float D1;
    public float E1;
    public boolean F1;
    public final RectF G1;
    public final TLRPC.TL_messageMediaPoll H1;
    public boolean I1;
    public int J1;
    public int K1;
    public final al8 l1;
    public final cl8 m1;
    public final Drawable n1;
    public final View o1;
    public final x20 p1;
    public AnimatorSet q1;
    public final s67 r1;
    public final TLRPC.Poll s1;
    public final TLRPC.InputPeer t1;
    public final HashSet u1;
    public final HashMap v1;
    public final ArrayList w1;
    public final gn x1;
    public int y1;
    public final ArrayList z1;

    public gl8(Context context, int i, s67 s67Var, wqb wqbVar) {
        super(1, wqbVar, context, true);
        TLRPC.Message message;
        y7c y7cVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3;
        int i4 = 1;
        this.u1 = new HashSet();
        this.v1 = new HashMap();
        this.w1 = new ArrayList();
        this.z1 = new ArrayList();
        this.A1 = new Paint(1);
        this.F1 = true;
        this.G1 = new RectF();
        this.a = i;
        this.x = true;
        J();
        this.r1 = s67Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s67Var.k.media;
        this.H1 = tL_messageMediaPoll;
        this.s1 = tL_messageMediaPoll.poll;
        this.t1 = ye7.t1(this.a).k1(s67.B0(s67Var.k));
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
                this.w1.add(new fl8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.t1;
                tL_messages_getPollVotes.id = this.r1.e1();
                if (pollAnswerVoters.voters <= 15) {
                    i3 = 15;
                } else {
                    i3 = 10;
                }
                tL_messages_getPollVotes.limit = i3;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new ev0(this, numArr, i5, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i5] = valueOf;
                this.z1.add(valueOf);
            }
            i5++;
            i4 = i2;
        }
        G0();
        Collections.sort(this.w1, new zk8(this));
        I0();
        Drawable mutate = context.getResources().getDrawable(2131232745).mutate();
        this.n1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.i5, false), PorterDuff.Mode.MULTIPLY));
        mk3 mk3Var = new mk3(this, context);
        this.b = mk3Var;
        mk3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.u0;
        viewGroup.setPadding(i9, 0, i9, 0);
        al8 al8Var = new al8(this, context);
        this.l1 = al8Var;
        al8Var.setSections(false);
        hd3 hd3Var = new hd3();
        hd3Var.c = (short) 150;
        hd3Var.e = (short) 350;
        hd3Var.f = (short) 0;
        hd3Var.g = (short) 0;
        hd3Var.d = (short) 0;
        hd3Var.C = false;
        hd3Var.i = new OvershootInterpolator(1.1f);
        hd3Var.o = r53.h;
        al8Var.setItemAnimator(hd3Var);
        al8Var.setClipToPadding(false);
        getContext();
        al8Var.setLayoutManager(new zs((byte) 12, i4, false));
        al8Var.setHorizontalScrollBarEnabled(false);
        al8Var.setVerticalScrollBarEnabled(false);
        al8Var.setSectionsType(2);
        this.b.addView(al8Var, dve.e(-1, -1, 51));
        cl8 cl8Var = new cl8(this, context);
        this.m1 = cl8Var;
        al8Var.setAdapter(cl8Var);
        asb.l(al8Var, 21, brb.A5, null);
        al8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        al8Var.setOnScrollListener(new ur7(this, (byte) 3));
        gn gnVar = new gn(context);
        this.x1 = gnVar;
        gnVar.setTextSize(1, 18.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setPadding(hm.L(21.0f), hm.L(5.0f), hm.L(14.0f), hm.L(21.0f));
        int i10 = brb.j5;
        asb.X(gnVar, i10, null);
        gnVar.setTag(-33024);
        gnVar.setLayoutParams(new ja9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.s1.question;
        if (tL_textWithEntities2 != null) {
            s67 s67Var2 = this.r1;
            if (s67Var2 != null && s67Var2.L2 && (message = s67Var2.k) != null && (y7cVar = message.translatedPoll) != null && (tL_textWithEntities = y7cVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            op7.i(gnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            iu6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = uw3.m(spannableStringBuilder, gnVar.getPaint().getFontMetricsInt(), false, null, 0);
            s67.A5(m, tL_textWithEntities2.entities, gnVar.getPaint().getFontMetricsInt(), false);
            gnVar.setText(m);
        }
        x20 x20Var = new x20((byte) 4, context, this);
        this.p1 = x20Var;
        asb.h(brb.h5, null, x20Var);
        x20Var.setBackButtonImage(2131231244);
        asb.l(x20Var, 1, i10, null);
        asb.l(x20Var, 3, brb.I5, null);
        asb.l(x20Var, 5, i10, null);
        asb.l(x20Var, 6, brb.Gj, null);
        x20Var.setOccupyStatusBar(false);
        x20Var.setAlpha(0.0f);
        x20Var.setTitle(nd6.M0(2131746856, null));
        boolean z = this.s1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            x20Var.setSubtitle(nd6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            x20Var.setSubtitle(nd6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(x20Var, dve.c(-2.0f, -1));
        x20Var.setActionBarMenuOnItemClick(new tn5(this, (byte) 24));
        View view = new View(context);
        this.o1 = view;
        view.setAlpha(0.0f);
        asb.h(brb.V5, null, view);
        this.b.addView(view, dve.c(1.0f, -1));
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0(View view) {
        al8 al8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            al8Var = this.l1;
            int i2 = 0;
            if (i >= al8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = al8Var.getPinnedHeader();
            } else {
                childAt = al8Var.getChildAt(i);
            }
            if ((childAt instanceof el8) && (childAt.getTag(2131296587) instanceof fl8)) {
                el8 el8Var = (el8) childAt;
                fl8 fl8Var = (fl8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.s1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, fl8Var.d) && ((dl8) this.v1.get(fl8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            s67 s67Var = this.r1;
                            if (s67Var != null && s67Var.L2 && (message = s67Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= s67Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) s67Var.k.translatedPoll.b.get(i2);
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
                            el8Var.a(str, arrayList, F0(fl8Var.d), fl8Var.a, fl8Var.a(), true);
                            el8Var.setTag(2131296587, fl8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = al8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(al8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(al8Var.getMeasuredHeight(), 0));
            View view3 = al8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), al8Var.q1.getMeasuredHeight());
            al8Var.invalidate();
        }
        al8Var.invalidate();
    }

    public final int F0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.w1;
            if (i >= arrayList.size()) {
                break;
            }
            fl8 fl8Var = (fl8) arrayList.get(i);
            if (fl8Var != null) {
                i2 += fl8Var.a;
                if (Arrays.equals(fl8Var.d, bArr)) {
                    i3 += fl8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.H1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    public final void G0() {
        HashMap hashMap = this.v1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.r1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            fl8 fl8Var = (fl8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(fl8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(fl8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new jo7((byte) 7));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((dl8) arrayList.get(i6)).getClass();
            }
        }
    }

    @Override
    public final void H() {
        ArrayList arrayList = this.z1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.H();
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl8.H0():void");
    }

    public final void I0() {
        Paint paint = this.A1;
        if (paint == null) {
            return;
        }
        int w0 = brb.w0(null, brb.h5, false);
        int w02 = brb.w0(null, brb.i5, false);
        int w03 = hm.w0(w02, w0);
        paint.setColor(w02);
        float L = hm.L(500.0f);
        this.E1 = L;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, L, 0.0f, new int[]{w02, w03, w02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.B1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.C1 = matrix;
        this.B1.setLocalMatrix(matrix);
    }

    @Override
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 13);
        arrayList.add(new csb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.zj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.n1};
        int i = brb.h5;
        arrayList.add(new csb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (bsb) null, i));
        arrayList.add(new csb(this.p1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        al8 al8Var = this.l1;
        arrayList.add(new csb(al8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, t10Var, i));
        arrayList.add(new csb(al8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, t10Var, brb.i5));
        arrayList.add(new csb(al8Var, 0, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.q6));
        arrayList.add(new csb(al8Var, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.N6));
        return arrayList;
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            int w0 = brb.w0(null, brb.i5, false);
            int w02 = brb.w0(null, brb.h5, false);
            if (this.I1 && w0 == this.J1 && w02 == this.K1) {
                return;
            }
            this.I1 = true;
            this.J1 = w0;
            this.K1 = w02;
            Drawable drawable = this.n1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            I0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
    }
}
