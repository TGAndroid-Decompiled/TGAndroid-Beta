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
public final class jy8 extends jz0 {
    public static final qn K1 = new qn("placeholderAlpha", (byte) 10);
    public LinearGradient A1;
    public Matrix B1;
    public float C1;
    public float D1;
    public boolean E1;
    public final RectF F1;
    public final TLRPC.TL_messageMediaPoll G1;
    public boolean H1;
    public int I1;
    public int J1;
    public final dy8 k1;
    public final fy8 l1;
    public final Drawable m1;
    public final View n1;
    public final o30 o1;
    public AnimatorSet p1;
    public final ug7 q1;
    public final TLRPC.Poll r1;
    public final TLRPC.InputPeer s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final bn w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public jy8(Context context, int i, ug7 ug7Var, f6c f6cVar) {
        super(1, f6cVar, context, true);
        TLRPC.Message message;
        ync yncVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3;
        int i4 = 1;
        this.t1 = new HashSet();
        this.u1 = new HashMap();
        this.v1 = new ArrayList();
        this.y1 = new ArrayList();
        this.z1 = new Paint(1);
        this.E1 = true;
        this.F1 = new RectF();
        this.a = i;
        this.w = true;
        D();
        this.q1 = ug7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ug7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = ep7.s1(this.a).j1(ug7.B0(ug7Var.k));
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
                this.v1.add(new iy8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.s1;
                tL_messages_getPollVotes.id = this.q1.f1();
                if (pollAnswerVoters.voters <= 15) {
                    i3 = 15;
                } else {
                    i3 = 10;
                }
                tL_messages_getPollVotes.limit = i3;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new bw0(this, numArr, i5, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i5] = valueOf;
                this.y1.add(valueOf);
            }
            i5++;
            i4 = i2;
        }
        A0();
        Collections.sort(this.v1, new cy8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232759).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.c5, false), PorterDuff.Mode.MULTIPLY));
        no3 no3Var = new no3(this, context);
        this.b = no3Var;
        no3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.v0;
        viewGroup.setPadding(i9, 0, i9, 0);
        dy8 dy8Var = new dy8(this, context);
        this.k1 = dy8Var;
        dy8Var.setSections(false);
        pg3 pg3Var = new pg3();
        pg3Var.c = (short) 150;
        pg3Var.e = (short) 350;
        pg3Var.f = (short) 0;
        pg3Var.g = (short) 0;
        pg3Var.d = (short) 0;
        pg3Var.C = false;
        pg3Var.i = new OvershootInterpolator(1.1f);
        pg3Var.o = i83.h;
        dy8Var.setItemAnimator(pg3Var);
        dy8Var.setClipToPadding(false);
        getContext();
        dy8Var.setLayoutManager(new zs((byte) 12, i4, false));
        dy8Var.setHorizontalScrollBarEnabled(false);
        dy8Var.setVerticalScrollBarEnabled(false);
        dy8Var.setSectionsType(2);
        this.b.addView(dy8Var, zdf.e(-1, -1, 51));
        fy8 fy8Var = new fy8(this, context);
        this.l1 = fy8Var;
        dy8Var.setAdapter(fy8Var);
        m7c.l(dy8Var, 21, j6c.u5, null);
        dy8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        dy8Var.setOnScrollListener(new xu7(this, (byte) 5));
        bn bnVar = new bn(context);
        this.w1 = bnVar;
        bnVar.setTextSize(1, 18.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setPadding(cm.M(21.0f), cm.M(5.0f), cm.M(14.0f), cm.M(21.0f));
        int i10 = j6c.d5;
        m7c.X(bnVar, i10, null);
        bnVar.setTag(-33024);
        bnVar.setLayoutParams(new on9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            ug7 ug7Var2 = this.q1;
            if (ug7Var2 != null && ug7Var2.L2 && (message = ug7Var2.k) != null && (yncVar = message.translatedPoll) != null && (tL_textWithEntities = yncVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            v18.i(bnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            l47.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = m14.m(spannableStringBuilder, bnVar.getPaint().getFontMetricsInt(), false, null, 0);
            ug7.H5(m, tL_textWithEntities2.entities, bnVar.getPaint().getFontMetricsInt(), false);
            bnVar.setText(m);
        }
        o30 o30Var = new o30((byte) 3, context, this);
        this.o1 = o30Var;
        m7c.h(j6c.b5, null, o30Var);
        o30Var.setBackButtonImage(2131231248);
        m7c.l(o30Var, 1, i10, null);
        m7c.l(o30Var, 3, j6c.C5, null);
        m7c.l(o30Var, 5, i10, null);
        m7c.l(o30Var, 6, j6c.yj, null);
        o30Var.setOccupyStatusBar(false);
        o30Var.setAlpha(0.0f);
        o30Var.setTitle(on6.M0(2131746767, null));
        boolean z = this.r1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            o30Var.setSubtitle(on6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            o30Var.setSubtitle(on6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(o30Var, zdf.c(-2.0f, -1));
        o30Var.setActionBarMenuOnItemClick(new t36(this, (byte) 24));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        m7c.h(j6c.P5, null, view);
        this.b.addView(view, zdf.c(1.0f, -1));
    }

    public final void A0() {
        HashMap hashMap = this.u1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.q1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.v1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iy8 iy8Var = (iy8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(iy8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(iy8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new ku7((byte) 9));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((gy8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy8.B0():void");
    }

    @Override
    public final void C() {
        ArrayList arrayList = this.y1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.C();
    }

    public final void C0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = j6c.v0(null, j6c.b5, false);
        int v02 = j6c.v0(null, j6c.c5, false);
        int x0 = cm.x0(v02, v0);
        paint.setColor(v02);
        float M = cm.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, x0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 13);
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = j6c.b5;
        arrayList.add(new o7c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (n7c) null, i));
        arrayList.add(new o7c(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        dy8 dy8Var = this.k1;
        arrayList.add(new o7c(dy8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, l20Var, i));
        arrayList.add(new o7c(dy8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.c5));
        arrayList.add(new o7c(dy8Var, 0, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.k6));
        arrayList.add(new o7c(dy8Var, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.H6));
        return arrayList;
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int v0 = j6c.v0(null, j6c.c5, false);
            int v02 = j6c.v0(null, j6c.b5, false);
            if (this.H1 && v0 == this.I1 && v02 == this.J1) {
                return;
            }
            this.H1 = true;
            this.I1 = v0;
            this.J1 = v02;
            Drawable drawable = this.m1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            C0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
    }

    public final void x0(View view) {
        dy8 dy8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            dy8Var = this.k1;
            int i2 = 0;
            if (i >= dy8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = dy8Var.getPinnedHeader();
            } else {
                childAt = dy8Var.getChildAt(i);
            }
            if ((childAt instanceof hy8) && (childAt.getTag(2131296587) instanceof iy8)) {
                hy8 hy8Var = (hy8) childAt;
                iy8 iy8Var = (iy8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.r1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, iy8Var.d) && ((gy8) this.u1.get(iy8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            ug7 ug7Var = this.q1;
                            if (ug7Var != null && ug7Var.L2 && (message = ug7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= ug7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ug7Var.k.translatedPoll.b.get(i2);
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
                            hy8Var.a(str, arrayList, y0(iy8Var.d), iy8Var.a, iy8Var.a(), true);
                            hy8Var.setTag(2131296587, iy8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = dy8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(dy8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(dy8Var.getMeasuredHeight(), 0));
            View view3 = dy8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), dy8Var.t1.getMeasuredHeight());
            dy8Var.invalidate();
        }
        dy8Var.invalidate();
    }

    public final int y0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.v1;
            if (i >= arrayList.size()) {
                break;
            }
            iy8 iy8Var = (iy8) arrayList.get(i);
            if (iy8Var != null) {
                i2 += iy8Var.a;
                if (Arrays.equals(iy8Var.d, bArr)) {
                    i3 += iy8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.G1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    @Override
    public final boolean z() {
        return false;
    }
}
