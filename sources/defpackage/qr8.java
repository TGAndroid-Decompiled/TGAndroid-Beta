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
public final class qr8 extends vy0 {
    public static final pn H1 = new pn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final kr8 h1;
    public final mr8 i1;
    public final Drawable j1;
    public final View k1;
    public final e30 l1;
    public AnimatorSet m1;
    public final bb7 n1;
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

    public qr8(Context context, int i, bb7 bb7Var, ayb aybVar) {
        super(1, aybVar, context, true);
        TLRPC.Message message;
        gfc gfcVar;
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
        this.n1 = bb7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) bb7Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = mj7.s1(this.a).j1(bb7.B0(bb7Var.k));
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
                this.s1.add(new pr8(tL_messages_votesList, pollAnswerVoters.option));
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
        Collections.sort(this.s1, new jr8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.c5, false), PorterDuff.Mode.MULTIPLY));
        am3 am3Var = new am3(this, context);
        this.b = am3Var;
        am3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i9 = this.s0;
        viewGroup.setPadding(i9, 0, i9, 0);
        kr8 kr8Var = new kr8(this, context);
        this.h1 = kr8Var;
        kr8Var.setSections(false);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 350;
        ve3Var.f = (short) 0;
        ve3Var.g = (short) 0;
        ve3Var.d = (short) 0;
        ve3Var.C = false;
        ve3Var.i = new OvershootInterpolator(1.1f);
        ve3Var.o = f73.h;
        kr8Var.setItemAnimator(ve3Var);
        kr8Var.setClipToPadding(false);
        getContext();
        kr8Var.setLayoutManager(new ys((byte) 12, i4, false));
        kr8Var.setHorizontalScrollBarEnabled(false);
        kr8Var.setVerticalScrollBarEnabled(false);
        kr8Var.setSectionsType(2);
        this.b.addView(kr8Var, j3f.e(-1, -1, 51));
        mr8 mr8Var = new mr8(this, context);
        this.i1 = mr8Var;
        kr8Var.setAdapter(mr8Var);
        gzb.l(kr8Var, 21, eyb.u5, null);
        kr8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        kr8Var.setOnScrollListener(new ap7(this, (byte) 5));
        an anVar = new an(context);
        this.t1 = anVar;
        anVar.setTextSize(1, 18.0f);
        anVar.setTypeface(bm.o());
        anVar.setPadding(bm.M(21.0f), bm.M(5.0f), bm.M(14.0f), bm.M(21.0f));
        int i10 = eyb.d5;
        gzb.X(anVar, i10, null);
        anVar.setTag(-33024);
        anVar.setLayoutParams(new rg9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            bb7 bb7Var2 = this.n1;
            if (bb7Var2 != null && bb7Var2.L2 && (message = bb7Var2.k) != null && (gfcVar = message.translatedPoll) != null && (tL_textWithEntities = gfcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            sv7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            qy6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = ry3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            bb7.E5(m, tL_textWithEntities2.entities, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        }
        e30 e30Var = new e30((byte) 3, context, this);
        this.l1 = e30Var;
        gzb.h(eyb.b5, null, e30Var);
        e30Var.setBackButtonImage(2131231246);
        gzb.l(e30Var, 1, i10, null);
        gzb.l(e30Var, 3, eyb.C5, null);
        gzb.l(e30Var, 5, i10, null);
        gzb.l(e30Var, 6, eyb.yj, null);
        e30Var.setOccupyStatusBar(false);
        e30Var.setAlpha(0.0f);
        e30Var.setTitle(ii6.M0(2131746803, null));
        boolean z = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            e30Var.setSubtitle(ii6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            e30Var.setSubtitle(ii6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(e30Var, j3f.c(-2.0f, -1));
        e30Var.setActionBarMenuOnItemClick(new oy5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        gzb.h(eyb.P5, null, view);
        this.b.addView(view, j3f.c(1.0f, -1));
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
            pr8 pr8Var = (pr8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(pr8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(pr8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new os7((byte) 8));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((nr8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr8.B0():void");
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int v0 = eyb.v0(null, eyb.b5, false);
        int v02 = eyb.v0(null, eyb.c5, false);
        int x0 = bm.x0(v02, v0);
        paint.setColor(v02);
        float M = bm.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, x0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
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
        b20 b20Var = new b20(this, (byte) 13);
        arrayList.add(new izb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = eyb.b5;
        arrayList.add(new izb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (hzb) null, i));
        arrayList.add(new izb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.d5));
        kr8 kr8Var = this.h1;
        arrayList.add(new izb(kr8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, i));
        arrayList.add(new izb(kr8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, eyb.c5));
        arrayList.add(new izb(kr8Var, 0, new Class[]{yub.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.k6));
        arrayList.add(new izb(kr8Var, 0, new Class[]{yub.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.H6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = eyb.v0(null, eyb.c5, false);
            int v02 = eyb.v0(null, eyb.b5, false);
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
            C0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.Y6));
        hashSet.add(Integer.valueOf(eyb.Z6));
    }

    public final void y0(View view) {
        kr8 kr8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            kr8Var = this.h1;
            int i2 = 0;
            if (i >= kr8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = kr8Var.getPinnedHeader();
            } else {
                childAt = kr8Var.getChildAt(i);
            }
            if ((childAt instanceof or8) && (childAt.getTag(2131296587) instanceof pr8)) {
                or8 or8Var = (or8) childAt;
                pr8 pr8Var = (pr8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, pr8Var.d) && ((nr8) this.r1.get(pr8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            bb7 bb7Var = this.n1;
                            if (bb7Var != null && bb7Var.L2 && (message = bb7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= bb7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) bb7Var.k.translatedPoll.b.get(i2);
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
                            or8Var.a(str, arrayList, z0(pr8Var.d), pr8Var.a, pr8Var.a(), true);
                            or8Var.setTag(2131296587, pr8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = kr8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(kr8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(kr8Var.getMeasuredHeight(), 0));
            View view3 = kr8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), kr8Var.q1.getMeasuredHeight());
            kr8Var.invalidate();
        }
        kr8Var.invalidate();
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
            pr8 pr8Var = (pr8) arrayList.get(i);
            if (pr8Var != null) {
                i2 += pr8Var.a;
                if (Arrays.equals(pr8Var.d, bArr)) {
                    i3 += pr8Var.a;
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
