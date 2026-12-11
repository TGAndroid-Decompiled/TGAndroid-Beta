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
public final class mq8 extends vy0 {
    public static final on H1 = new on("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final gq8 h1;
    public final iq8 i1;
    public final Drawable j1;
    public final View k1;
    public final e30 l1;
    public AnimatorSet m1;
    public final ca7 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final zm t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    public mq8(Context context, int i, ca7 ca7Var, ewb ewbVar) {
        super(1, ewbVar, context, true);
        TLRPC.Message message;
        edc edcVar;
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
        this.n1 = ca7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ca7Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = li7.s1(this.a).j1(ca7.B0(ca7Var.k));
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
                this.s1.add(new lq8(tL_messages_votesList, pollAnswerVoters.option));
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
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new nv0(this, numArr, i5, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i5] = valueOf;
                this.v1.add(valueOf);
            }
            i5++;
            i4 = i2;
        }
        A0();
        Collections.sort(this.s1, new fq8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.i5, false), PorterDuff.Mode.MULTIPLY));
        ml3 ml3Var = new ml3(this, context);
        this.b = ml3Var;
        ml3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.s0;
        viewGroup.setPadding(i9, 0, i9, 0);
        gq8 gq8Var = new gq8(this, context);
        this.h1 = gq8Var;
        gq8Var.setSections(false);
        he3 he3Var = new he3();
        he3Var.c = (short) 150;
        he3Var.e = (short) 350;
        he3Var.f = (short) 0;
        he3Var.g = (short) 0;
        he3Var.d = (short) 0;
        he3Var.C = false;
        he3Var.i = new OvershootInterpolator(1.1f);
        he3Var.o = r63.h;
        gq8Var.setItemAnimator(he3Var);
        gq8Var.setClipToPadding(false);
        getContext();
        gq8Var.setLayoutManager(new xs((byte) 12, i4, false));
        gq8Var.setHorizontalScrollBarEnabled(false);
        gq8Var.setVerticalScrollBarEnabled(false);
        gq8Var.setSectionsType(2);
        this.b.addView(gq8Var, b1f.e(-1, -1, 51));
        iq8 iq8Var = new iq8(this, context);
        this.i1 = iq8Var;
        gq8Var.setAdapter(iq8Var);
        hxb.l(gq8Var, 21, jwb.A5, null);
        gq8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        gq8Var.setOnScrollListener(new ao7(this, (byte) 5));
        zm zmVar = new zm(context);
        this.t1 = zmVar;
        zmVar.setTextSize(1, 18.0f);
        zmVar.setTypeface(am.o());
        zmVar.setPadding(am.M(21.0f), am.M(5.0f), am.M(14.0f), am.M(21.0f));
        int i10 = jwb.j5;
        hxb.X(zmVar, i10, null);
        zmVar.setTag(-33024);
        zmVar.setLayoutParams(new lf9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            ca7 ca7Var2 = this.n1;
            if (ca7Var2 != null && ca7Var2.L2 && (message = ca7Var2.k) != null && (edcVar = message.translatedPoll) != null && (tL_textWithEntities = edcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            ru7.i(zmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            rx6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = ay3.m(spannableStringBuilder, zmVar.getPaint().getFontMetricsInt(), false, null, 0);
            ca7.D5(m, tL_textWithEntities2.entities, zmVar.getPaint().getFontMetricsInt(), false);
            zmVar.setText(m);
        }
        e30 e30Var = new e30((byte) 3, context, this);
        this.l1 = e30Var;
        hxb.h(jwb.h5, null, e30Var);
        e30Var.setBackButtonImage(2131231246);
        hxb.l(e30Var, 1, i10, null);
        hxb.l(e30Var, 3, jwb.I5, null);
        hxb.l(e30Var, 5, i10, null);
        hxb.l(e30Var, 6, jwb.Ej, null);
        e30Var.setOccupyStatusBar(false);
        e30Var.setAlpha(0.0f);
        e30Var.setTitle(jh6.M0(2131746819, null));
        boolean z = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            e30Var.setSubtitle(jh6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            e30Var.setSubtitle(jh6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(e30Var, b1f.c(-2.0f, -1));
        e30Var.setActionBarMenuOnItemClick(new px5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        hxb.h(jwb.V5, null, view);
        this.b.addView(view, b1f.c(1.0f, -1));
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
            lq8 lq8Var = (lq8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(lq8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(lq8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new or7((byte) 8));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((jq8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq8.B0():void");
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int x0 = jwb.x0(null, jwb.h5, false);
        int x02 = jwb.x0(null, jwb.i5, false);
        int x03 = am.x0(x02, x0);
        paint.setColor(x02);
        float M = am.M(500.0f);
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
        b20 b20Var = new b20(this, (byte) 13);
        arrayList.add(new jxb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.xj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = jwb.h5;
        arrayList.add(new jxb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (ixb) null, i));
        arrayList.add(new jxb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        gq8 gq8Var = this.h1;
        arrayList.add(new jxb(gq8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, i));
        arrayList.add(new jxb(gq8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, jwb.i5));
        arrayList.add(new jxb(gq8Var, 0, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.q6));
        arrayList.add(new jxb(gq8Var, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.N6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int x0 = jwb.x0(null, jwb.i5, false);
            int x02 = jwb.x0(null, jwb.h5, false);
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
            lf4.g(e, true);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
    }

    public final void y0(View view) {
        gq8 gq8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            gq8Var = this.h1;
            int i2 = 0;
            if (i >= gq8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = gq8Var.getPinnedHeader();
            } else {
                childAt = gq8Var.getChildAt(i);
            }
            if ((childAt instanceof kq8) && (childAt.getTag(2131296587) instanceof lq8)) {
                kq8 kq8Var = (kq8) childAt;
                lq8 lq8Var = (lq8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, lq8Var.d) && ((jq8) this.r1.get(lq8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            ca7 ca7Var = this.n1;
                            if (ca7Var != null && ca7Var.L2 && (message = ca7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= ca7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ca7Var.k.translatedPoll.b.get(i2);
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
                            kq8Var.a(str, arrayList, z0(lq8Var.d), lq8Var.a, lq8Var.a(), true);
                            kq8Var.setTag(2131296587, lq8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = gq8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(gq8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(gq8Var.getMeasuredHeight(), 0));
            View view3 = gq8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), gq8Var.q1.getMeasuredHeight());
            gq8Var.invalidate();
        }
        gq8Var.invalidate();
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
            lq8 lq8Var = (lq8) arrayList.get(i);
            if (lq8Var != null) {
                i2 += lq8Var.a;
                if (Arrays.equals(lq8Var.d, bArr)) {
                    i3 += lq8Var.a;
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
