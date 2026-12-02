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
public final class bo8 extends ky0 {
    public static final cn H1 = new cn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final vn8 h1;
    public final xn8 i1;
    public final Drawable j1;
    public final View k1;
    public final u20 l1;
    public AnimatorSet m1;
    public final t87 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final nm t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    public bo8(Context context, int i, t87 t87Var, stb stbVar) {
        super(1, stbVar, context, true);
        TLRPC.Message message;
        wac wacVar;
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
        this.n1 = t87Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) t87Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = zg7.s1(this.a).j1(t87.B0(t87Var.k));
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
                this.s1.add(new ao8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.p1;
                tL_messages_getPollVotes.id = this.n1.e1();
                if (pollAnswerVoters.voters <= 15) {
                    i3 = 15;
                } else {
                    i3 = 10;
                }
                tL_messages_getPollVotes.limit = i3;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new cv0(this, numArr, i5, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i5] = valueOf;
                this.v1.add(valueOf);
            }
            i5++;
            i4 = i2;
        }
        A0();
        Collections.sort(this.s1, new un8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232748).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.i5, false), PorterDuff.Mode.MULTIPLY));
        dl3 dl3Var = new dl3(this, context);
        this.b = dl3Var;
        dl3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.s0;
        viewGroup.setPadding(i9, 0, i9, 0);
        vn8 vn8Var = new vn8(this, context);
        this.h1 = vn8Var;
        vn8Var.setSections(false);
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 350;
        yd3Var.f = (short) 0;
        yd3Var.g = (short) 0;
        yd3Var.d = (short) 0;
        yd3Var.C = false;
        yd3Var.i = new OvershootInterpolator(1.1f);
        yd3Var.o = j63.h;
        vn8Var.setItemAnimator(yd3Var);
        vn8Var.setClipToPadding(false);
        getContext();
        vn8Var.setLayoutManager(new ls((byte) 12, i4, false));
        vn8Var.setHorizontalScrollBarEnabled(false);
        vn8Var.setVerticalScrollBarEnabled(false);
        vn8Var.setSectionsType(2);
        this.b.addView(vn8Var, tye.e(-1, -1, 51));
        xn8 xn8Var = new xn8(this, context);
        this.i1 = xn8Var;
        vn8Var.setAdapter(xn8Var);
        vub.l(vn8Var, 21, xtb.A5, null);
        vn8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        vn8Var.setOnScrollListener(new mu7(this, (byte) 3));
        nm nmVar = new nm(context);
        this.t1 = nmVar;
        nmVar.setTextSize(1, 18.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setPadding(ol.M(21.0f), ol.M(5.0f), ol.M(14.0f), ol.M(21.0f));
        int i10 = xtb.j5;
        vub.X(nmVar, i10, null);
        nmVar.setTag(-33024);
        nmVar.setLayoutParams(new bd9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            t87 t87Var2 = this.n1;
            if (t87Var2 != null && t87Var2.L2 && (message = t87Var2.k) != null && (wacVar = message.translatedPoll) != null && (tL_textWithEntities = wacVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            es7.i(nmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            hw6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = sx3.m(spannableStringBuilder, nmVar.getPaint().getFontMetricsInt(), false, null, 0);
            t87.B5(m, tL_textWithEntities2.entities, nmVar.getPaint().getFontMetricsInt(), false);
            nmVar.setText(m);
        }
        u20 u20Var = new u20((byte) 3, context, this);
        this.l1 = u20Var;
        vub.h(xtb.h5, null, u20Var);
        u20Var.setBackButtonImage(2131231246);
        vub.l(u20Var, 1, i10, null);
        vub.l(u20Var, 3, xtb.I5, null);
        vub.l(u20Var, 5, i10, null);
        vub.l(u20Var, 6, xtb.Gj, null);
        u20Var.setOccupyStatusBar(false);
        u20Var.setAlpha(0.0f);
        u20Var.setTitle(pf6.M0(2131746875, null));
        boolean z = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            u20Var.setSubtitle(pf6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            u20Var.setSubtitle(pf6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(u20Var, tye.c(-2.0f, -1));
        u20Var.setActionBarMenuOnItemClick(new yv5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        vub.h(xtb.V5, null, view);
        this.b.addView(view, tye.c(1.0f, -1));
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
            ao8 ao8Var = (ao8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(ao8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(ao8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new pq7((byte) 7));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((yn8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo8.B0():void");
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int w0 = xtb.w0(null, xtb.h5, false);
        int w02 = xtb.w0(null, xtb.i5, false);
        int x0 = ol.x0(w02, w0);
        paint.setColor(w02);
        float M = ol.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{w02, x0, w02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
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
        r10 r10Var = new r10(this, (byte) 13);
        arrayList.add(new xub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.zj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = xtb.h5;
        arrayList.add(new xub(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (wub) null, i));
        arrayList.add(new xub(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.j5));
        vn8 vn8Var = this.h1;
        arrayList.add(new xub(vn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, r10Var, i));
        arrayList.add(new xub(vn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, r10Var, xtb.i5));
        arrayList.add(new xub(vn8Var, 0, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.q6));
        arrayList.add(new xub(vn8Var, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.N6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = xtb.w0(null, xtb.i5, false);
            int w02 = xtb.w0(null, xtb.h5, false);
            if (this.E1 && w0 == this.F1 && w02 == this.G1) {
                return;
            }
            this.E1 = true;
            this.F1 = w0;
            this.G1 = w02;
            Drawable drawable = this.j1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            C0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.e7));
        hashSet.add(Integer.valueOf(xtb.f7));
    }

    public final void y0(View view) {
        vn8 vn8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            vn8Var = this.h1;
            int i2 = 0;
            if (i >= vn8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = vn8Var.getPinnedHeader();
            } else {
                childAt = vn8Var.getChildAt(i);
            }
            if ((childAt instanceof zn8) && (childAt.getTag(2131296587) instanceof ao8)) {
                zn8 zn8Var = (zn8) childAt;
                ao8 ao8Var = (ao8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, ao8Var.d) && ((yn8) this.r1.get(ao8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            t87 t87Var = this.n1;
                            if (t87Var != null && t87Var.L2 && (message = t87Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= t87Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) t87Var.k.translatedPoll.b.get(i2);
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
                            zn8Var.a(str, arrayList, z0(ao8Var.d), ao8Var.a, ao8Var.a(), true);
                            zn8Var.setTag(2131296587, ao8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = vn8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(vn8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vn8Var.getMeasuredHeight(), 0));
            View view3 = vn8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), vn8Var.q1.getMeasuredHeight());
            vn8Var.invalidate();
        }
        vn8Var.invalidate();
    }

    @Override
    public final boolean z() {
        return false;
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
            ao8 ao8Var = (ao8) arrayList.get(i);
            if (ao8Var != null) {
                i2 += ao8Var.a;
                if (Arrays.equals(ao8Var.d, bArr)) {
                    i3 += ao8Var.a;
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
