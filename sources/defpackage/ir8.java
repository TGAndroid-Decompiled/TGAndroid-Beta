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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ir8 extends dz0 {
    public static final bo K1 = new bo("placeholderAlpha", (byte) 10);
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
    public final br8 k1;
    public final dr8 l1;
    public final Drawable m1;
    public final View n1;
    public final y30 o1;
    public AnimatorSet p1;
    public final xa7 q1;
    public final ojc r1;
    public final p5c s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final mn w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public ir8(Context context, int i, xa7 xa7Var, wie wieVar) {
        super(1, wieVar, context, true);
        TLRPC.Message message;
        f0f f0fVar;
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
        this.q1 = xa7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) xa7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = gj7.w1(this.a).n1(xa7.E0(xa7Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            pjc pjcVar = tL_messageMediaPoll.results.results.get(i3);
            if (pjcVar.voters != 0) {
                jed jedVar = new jed();
                int i4 = pjcVar.voters;
                i4 = i4 > 15 ? 10 : i4;
                for (int i5 = 0; i5 < i4; i5++) {
                    jedVar.votes.add(new TLObject());
                }
                int i6 = pjcVar.voters;
                jedVar.next_offset = i4 < i6 ? "empty" : null;
                jedVar.count = i6;
                this.v1.add(new hr8(jedVar, pjcVar.option));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = this.s1;
                tLMethod.id = this.q1.j1();
                if (pjcVar.voters <= 15) {
                    i2 = 15;
                } else {
                    i2 = 10;
                }
                tLMethod.limit = i2;
                tLMethod.option = pjcVar.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new vv0(this, numArr, i3, arrayList, pjcVar, (byte) 10)));
                numArr[i3] = valueOf;
                this.y1.add(valueOf);
            }
            i3++;
        }
        B0();
        Collections.sort(this.v1, new ar8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.c5, false), PorterDuff.Mode.MULTIPLY));
        lm3 lm3Var = new lm3(this, context);
        this.b = lm3Var;
        lm3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, 0);
        br8 br8Var = new br8(this, context);
        this.k1 = br8Var;
        br8Var.setSections(false);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 350;
        qe3Var.f = (short) 0;
        qe3Var.g = (short) 0;
        qe3Var.d = (short) 0;
        qe3Var.C = false;
        qe3Var.i = new OvershootInterpolator(1.1f);
        qe3Var.o = h63.h;
        br8Var.setItemAnimator(qe3Var);
        br8Var.setClipToPadding(false);
        getContext();
        br8Var.setLayoutManager(new lt((byte) 12, 1, false));
        br8Var.setHorizontalScrollBarEnabled(false);
        br8Var.setVerticalScrollBarEnabled(false);
        br8Var.setSectionsType(2);
        this.b.addView(br8Var, nqh.e(-1, -1, 51));
        dr8 dr8Var = new dr8(this, context);
        this.l1 = dr8Var;
        br8Var.setAdapter(dr8Var);
        cke.l(br8Var, 21, aje.u5, null);
        br8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        br8Var.setOnScrollListener(new rc7(this, (byte) 7));
        mn mnVar = new mn(context);
        this.w1 = mnVar;
        mnVar.setTextSize(1, 18.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setPadding(nm.M(21.0f), nm.M(5.0f), nm.M(14.0f), nm.M(21.0f));
        int i8 = aje.d5;
        cke.X(mnVar, i8, null);
        mnVar.setTag(-33024);
        mnVar.setLayoutParams(new wf9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            xa7 xa7Var2 = this.q1;
            if (xa7Var2 != null && xa7Var2.M2 && (message = xa7Var2.k) != null && (f0fVar = message.translatedPoll) != null && (tL_textWithEntities = f0fVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            yv7.i(mnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            sy6.j(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = nz3.m(spannableStringBuilder, mnVar.getPaint().getFontMetricsInt(), false, null, 0);
            xa7.P5(m, tL_textWithEntities2.entities, mnVar.getPaint().getFontMetricsInt(), false);
            mnVar.setText(m);
        }
        y30 y30Var = new y30((byte) 4, context, this);
        this.o1 = y30Var;
        cke.h(aje.b5, null, y30Var);
        y30Var.setBackButtonImage(2131231249);
        cke.l(y30Var, 1, i8, null);
        cke.l(y30Var, 3, aje.C5, null);
        cke.l(y30Var, 5, i8, null);
        cke.l(y30Var, 6, aje.yj, null);
        y30Var.setOccupyStatusBar(false);
        y30Var.setAlpha(0.0f);
        y30Var.setTitle(ki6.M0(2131746725, null));
        boolean z = this.r1.quiz;
        rjc rjcVar = tL_messageMediaPoll.results;
        if (z) {
            y30Var.setSubtitle(ki6.G(rjcVar.total_voters, "Answer", new Object[0]));
        } else {
            y30Var.setSubtitle(ki6.G(rjcVar.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(y30Var, nqh.c(-2.0f, -1));
        y30Var.setActionBarMenuOnItemClick(new fz5(this, (byte) 25));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        cke.h(aje.P5, null, view);
        this.b.addView(view, nqh.c(1.0f, -1));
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
            hr8 hr8Var = (hr8) arrayList.get(i);
            if (hr8Var != null) {
                i2 += hr8Var.a;
                if (Arrays.equals(hr8Var.d, bArr)) {
                    i3 += hr8Var.a;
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
            hr8 hr8Var = (hr8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(hr8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        pjc pjcVar = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(hr8Var.d, pjcVar.option)) {
                            float f = (pjcVar.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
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
            Collections.sort(arrayList, new yk7((byte) 10));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((er8) arrayList.get(i6)).getClass();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir8.C0():void");
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = aje.v0(null, aje.b5, false);
        int v02 = aje.v0(null, aje.c5, false);
        int y0 = nm.y0(v02, v0);
        paint.setColor(v02);
        float M = nm.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 13);
        arrayList.add(new eke(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = aje.b5;
        arrayList.add(new eke(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (dke) null, i));
        arrayList.add(new eke(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        br8 br8Var = this.k1;
        arrayList.add(new eke(br8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, v20Var, i));
        arrayList.add(new eke(br8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, v20Var, aje.c5));
        arrayList.add(new eke(br8Var, 0, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.k6));
        arrayList.add(new eke(br8Var, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.H6));
        return arrayList;
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int v0 = aje.v0(null, aje.c5, false);
            int v02 = aje.v0(null, aje.b5, false);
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
            tg4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(View view) {
        br8 br8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            br8Var = this.k1;
            int i2 = 0;
            if (i >= br8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = br8Var.getPinnedHeader();
            } else {
                childAt = br8Var.getChildAt(i);
            }
            if ((childAt instanceof gr8) && (childAt.getTag(2131296587) instanceof hr8)) {
                gr8 gr8Var = (gr8) childAt;
                hr8 hr8Var = (hr8) childAt.getTag(2131296587);
                ojc ojcVar = this.r1;
                int size = ojcVar.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = ojcVar.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, hr8Var.d) && ((er8) this.u1.get(hr8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            xa7 xa7Var = this.q1;
                            if (xa7Var != null && xa7Var.M2 && (message = xa7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= xa7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) xa7Var.k.translatedPoll.b.get(i2);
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
                            gr8Var.a(str, arrayList, A0(hr8Var.d), hr8Var.a, hr8Var.a(), true);
                            gr8Var.setTag(2131296587, hr8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = br8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(br8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(br8Var.getMeasuredHeight(), 0));
            View view3 = br8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), br8Var.t1.getMeasuredHeight());
            br8Var.invalidate();
        }
        br8Var.invalidate();
    }
}
