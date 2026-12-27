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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class sz8 extends d01 {
    public static final po K1 = new po("placeholderAlpha", (byte) 10);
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
    public final lz8 k1;
    public final nz8 l1;
    public final Drawable m1;
    public final View n1;
    public final n40 o1;
    public AnimatorSet p1;
    public final vh7 q1;
    public final TLRPC.Poll r1;
    public final TLRPC.InputPeer s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final zn w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public sz8(Context context, int i, vh7 vh7Var, krd krdVar) {
        super(1, krdVar, context, true);
        TLRPC.Message message;
        i9e i9eVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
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
        this.q1 = vh7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) vh7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = kq7.w1(this.a).n1(vh7.E0(vh7Var.k));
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
                this.v1.add(new rz8(tL_messages_votesList, pollAnswerVoters.option));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = this.s1;
                tLMethod.id = this.q1.i1();
                if (pollAnswerVoters.voters <= 15) {
                    i2 = 15;
                } else {
                    i2 = 10;
                }
                tLMethod.limit = i2;
                tLMethod.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new vw0(this, numArr, i3, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i3] = valueOf;
                this.y1.add(valueOf);
            }
            i3++;
        }
        B0();
        Collections.sort(this.v1, new kz8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.c5, false), PorterDuff.Mode.MULTIPLY));
        lp3 lp3Var = new lp3(this, context);
        this.b = lp3Var;
        lp3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, 0);
        lz8 lz8Var = new lz8(this, context);
        this.k1 = lz8Var;
        lz8Var.setSections(false);
        lh3 lh3Var = new lh3();
        lh3Var.c = (short) 150;
        lh3Var.e = (short) 350;
        lh3Var.f = (short) 0;
        lh3Var.g = (short) 0;
        lh3Var.d = (short) 0;
        lh3Var.C = false;
        lh3Var.i = new OvershootInterpolator(1.1f);
        lh3Var.o = d93.h;
        lz8Var.setItemAnimator(lh3Var);
        lz8Var.setClipToPadding(false);
        getContext();
        lz8Var.setLayoutManager(new yt((byte) 12, 1, false));
        lz8Var.setHorizontalScrollBarEnabled(false);
        lz8Var.setVerticalScrollBarEnabled(false);
        lz8Var.setSectionsType(2);
        this.b.addView(lz8Var, tzg.e(-1, -1, 51));
        nz8 nz8Var = new nz8(this, context);
        this.l1 = nz8Var;
        lz8Var.setAdapter(nz8Var);
        qsd.l(lz8Var, 21, ord.u5, null);
        lz8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        lz8Var.setOnScrollListener(new bk7(this, (byte) 6));
        zn znVar = new zn(context);
        this.w1 = znVar;
        znVar.setTextSize(1, 18.0f);
        znVar.setTypeface(an.o());
        znVar.setPadding(an.M(21.0f), an.M(5.0f), an.M(14.0f), an.M(21.0f));
        int i8 = ord.d5;
        qsd.X(znVar, i8, null);
        znVar.setTag(-33024);
        znVar.setLayoutParams(new bp9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            vh7 vh7Var2 = this.q1;
            if (vh7Var2 != null && vh7Var2.M2 && (message = vh7Var2.k) != null && (i9eVar = message.translatedPoll) != null && (tL_textWithEntities = i9eVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            e38.i(znVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            q57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = p24.m(spannableStringBuilder, znVar.getPaint().getFontMetricsInt(), false, null, 0);
            vh7.O5(m, tL_textWithEntities2.entities, znVar.getPaint().getFontMetricsInt(), false);
            znVar.setText(m);
        }
        n40 n40Var = new n40((byte) 3, context, this);
        this.o1 = n40Var;
        qsd.h(ord.b5, null, n40Var);
        n40Var.setBackButtonImage(2131231249);
        qsd.l(n40Var, 1, i8, null);
        qsd.l(n40Var, 3, ord.C5, null);
        qsd.l(n40Var, 5, i8, null);
        qsd.l(n40Var, 6, ord.yj, null);
        n40Var.setOccupyStatusBar(false);
        n40Var.setAlpha(0.0f);
        n40Var.setTitle(qo6.M0(2131746725, null));
        boolean z = this.r1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            n40Var.setSubtitle(qo6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            n40Var.setSubtitle(qo6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(n40Var, tzg.c(-2.0f, -1));
        n40Var.setActionBarMenuOnItemClick(new t46(this, (byte) 24));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        qsd.h(ord.P5, null, view);
        this.b.addView(view, tzg.c(1.0f, -1));
    }

    public final int A0(byte[] bArr) {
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
            rz8 rz8Var = (rz8) arrayList.get(i);
            if (rz8Var != null) {
                i2 += rz8Var.a;
                if (Arrays.equals(rz8Var.d, bArr)) {
                    i3 += rz8Var.a;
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

    public final void B0() {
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
            rz8 rz8Var = (rz8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(rz8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(rz8Var.d, pollAnswerVoters.option)) {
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
            Collections.sort(arrayList, new sv7((byte) 9));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((oz8) arrayList.get(i6)).getClass();
            }
        }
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz8.C0():void");
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = ord.v0(null, ord.b5, false);
        int v02 = ord.v0(null, ord.c5, false);
        int y0 = an.y0(v02, v0);
        paint.setColor(v02);
        float M = an.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 13);
        arrayList.add(new ssd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = ord.b5;
        arrayList.add(new ssd(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (rsd) null, i));
        arrayList.add(new ssd(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        lz8 lz8Var = this.k1;
        arrayList.add(new ssd(lz8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, k30Var, i));
        arrayList.add(new ssd(lz8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, k30Var, ord.c5));
        arrayList.add(new ssd(lz8Var, 0, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.k6));
        arrayList.add(new ssd(lz8Var, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.H6));
        return arrayList;
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int v0 = ord.v0(null, ord.c5, false);
            int v02 = ord.v0(null, ord.b5, false);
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
            D0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(View view) {
        lz8 lz8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            lz8Var = this.k1;
            int i2 = 0;
            if (i >= lz8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = lz8Var.getPinnedHeader();
            } else {
                childAt = lz8Var.getChildAt(i);
            }
            if ((childAt instanceof qz8) && (childAt.getTag(2131296587) instanceof rz8)) {
                qz8 qz8Var = (qz8) childAt;
                rz8 rz8Var = (rz8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.r1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, rz8Var.d) && ((oz8) this.u1.get(rz8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            vh7 vh7Var = this.q1;
                            if (vh7Var != null && vh7Var.M2 && (message = vh7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= vh7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) vh7Var.k.translatedPoll.b.get(i2);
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
                            qz8Var.a(str, arrayList, A0(rz8Var.d), rz8Var.a, rz8Var.a(), true);
                            qz8Var.setTag(2131296587, rz8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = lz8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(lz8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(lz8Var.getMeasuredHeight(), 0));
            View view3 = lz8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), lz8Var.t1.getMeasuredHeight());
            lz8Var.invalidate();
        }
        lz8Var.invalidate();
    }
}
