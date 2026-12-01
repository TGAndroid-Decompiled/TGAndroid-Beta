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
public final class in8 extends yx0 {
    public static final pm H1 = new pm("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final cn8 h1;
    public final en8 i1;
    public final Drawable j1;
    public final View k1;
    public final h20 l1;
    public AnimatorSet m1;
    public final z77 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final fm t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    public in8(Context context, int i, z77 z77Var, vsb vsbVar) {
        super(1, vsbVar, context, true);
        TLRPC.Message message;
        x9c x9cVar;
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
        G();
        this.n1 = z77Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) z77Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = fg7.s1(this.a).j1(z77.B0(z77Var.k));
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
                this.s1.add(new hn8(tL_messages_votesList, pollAnswerVoters.option));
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
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new qu0(this, numArr, i5, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i5] = valueOf;
                this.v1.add(valueOf);
            }
            i5++;
            i4 = i2;
        }
        A0();
        Collections.sort(this.s1, new bn8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(zsb.w0(null, zsb.i5, false), PorterDuff.Mode.MULTIPLY));
        kk3 kk3Var = new kk3(this, context);
        this.b = kk3Var;
        kk3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.s0;
        viewGroup.setPadding(i9, 0, i9, 0);
        cn8 cn8Var = new cn8(this, context);
        this.h1 = cn8Var;
        cn8Var.setSections(false);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 350;
        fd3Var.f = (short) 0;
        fd3Var.g = (short) 0;
        fd3Var.d = (short) 0;
        fd3Var.C = false;
        fd3Var.i = new OvershootInterpolator(1.1f);
        fd3Var.o = q53.h;
        cn8Var.setItemAnimator(fd3Var);
        cn8Var.setClipToPadding(false);
        getContext();
        cn8Var.setLayoutManager(new yr((byte) 12, i4, false));
        cn8Var.setHorizontalScrollBarEnabled(false);
        cn8Var.setVerticalScrollBarEnabled(false);
        cn8Var.setSectionsType(2);
        this.b.addView(cn8Var, rxe.e(-1, -1, 51));
        en8 en8Var = new en8(this, context);
        this.i1 = en8Var;
        cn8Var.setAdapter(en8Var);
        xtb.l(cn8Var, 21, zsb.A5, null);
        cn8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        cn8Var.setOnScrollListener(new st7(this, (byte) 3));
        fm fmVar = new fm(context);
        this.t1 = fmVar;
        fmVar.setTextSize(1, 18.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setPadding(gl.M(21.0f), gl.M(5.0f), gl.M(14.0f), gl.M(21.0f));
        int i10 = zsb.j5;
        xtb.X(fmVar, i10, null);
        fmVar.setTag(-33024);
        fmVar.setLayoutParams(new hc9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            z77 z77Var2 = this.n1;
            if (z77Var2 != null && z77Var2.L2 && (message = z77Var2.k) != null && (x9cVar = message.translatedPoll) != null && (tL_textWithEntities = x9cVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            kr7.i(fmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            nv6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0);
            z77.A5(m, tL_textWithEntities2.entities, fmVar.getPaint().getFontMetricsInt(), false);
            fmVar.setText(m);
        }
        h20 h20Var = new h20((byte) 3, context, this);
        this.l1 = h20Var;
        xtb.h(zsb.h5, null, h20Var);
        h20Var.setBackButtonImage(2131231246);
        xtb.l(h20Var, 1, i10, null);
        xtb.l(h20Var, 3, zsb.I5, null);
        xtb.l(h20Var, 5, i10, null);
        xtb.l(h20Var, 6, zsb.Gj, null);
        h20Var.setOccupyStatusBar(false);
        h20Var.setAlpha(0.0f);
        h20Var.setTitle(ue6.M0(2131746880, null));
        boolean z = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            h20Var.setSubtitle(ue6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            h20Var.setSubtitle(ue6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(h20Var, rxe.c(-2.0f, -1));
        h20Var.setActionBarMenuOnItemClick(new dv5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        xtb.h(zsb.V5, null, view);
        this.b.addView(view, rxe.c(1.0f, -1));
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
            hn8 hn8Var = (hn8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(hn8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(hn8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new wp7((byte) 7));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((fn8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in8.B0():void");
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int w0 = zsb.w0(null, zsb.h5, false);
        int w02 = zsb.w0(null, zsb.i5, false);
        int x0 = gl.x0(w02, w0);
        paint.setColor(w02);
        float M = gl.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{w02, x0, w02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.F();
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 13);
        arrayList.add(new ztb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.zj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = zsb.h5;
        arrayList.add(new ztb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (ytb) null, i));
        arrayList.add(new ztb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.j5));
        cn8 cn8Var = this.h1;
        arrayList.add(new ztb(cn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, e10Var, i));
        arrayList.add(new ztb(cn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, e10Var, zsb.i5));
        arrayList.add(new ztb(cn8Var, 0, new Class[]{spb.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, zsb.q6));
        arrayList.add(new ztb(cn8Var, 0, new Class[]{spb.class}, new String[]{"imageView"}, (Drawable[]) null, (ytb) null, zsb.N6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = zsb.w0(null, zsb.i5, false);
            int w02 = zsb.w0(null, zsb.h5, false);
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
            zd4.g(e, true);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.e7));
        hashSet.add(Integer.valueOf(zsb.f7));
    }

    public final void y0(View view) {
        cn8 cn8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            cn8Var = this.h1;
            int i2 = 0;
            if (i >= cn8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = cn8Var.getPinnedHeader();
            } else {
                childAt = cn8Var.getChildAt(i);
            }
            if ((childAt instanceof gn8) && (childAt.getTag(2131296587) instanceof hn8)) {
                gn8 gn8Var = (gn8) childAt;
                hn8 hn8Var = (hn8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, hn8Var.d) && ((fn8) this.r1.get(hn8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            z77 z77Var = this.n1;
                            if (z77Var != null && z77Var.L2 && (message = z77Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= z77Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) z77Var.k.translatedPoll.b.get(i2);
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
                            gn8Var.a(str, arrayList, z0(hn8Var.d), hn8Var.a, hn8Var.a(), true);
                            gn8Var.setTag(2131296587, hn8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = cn8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(cn8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(cn8Var.getMeasuredHeight(), 0));
            View view3 = cn8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), cn8Var.q1.getMeasuredHeight());
            cn8Var.invalidate();
        }
        cn8Var.invalidate();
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
            hn8 hn8Var = (hn8) arrayList.get(i);
            if (hn8Var != null) {
                i2 += hn8Var.a;
                if (Arrays.equals(hn8Var.d, bArr)) {
                    i3 += hn8Var.a;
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
