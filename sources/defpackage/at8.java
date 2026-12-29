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
public final class at8 extends dz0 {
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
    public final ts8 k1;
    public final vs8 l1;
    public final Drawable m1;
    public final View n1;
    public final y30 o1;
    public AnimatorSet p1;
    public final dc7 q1;
    public final gmc r1;
    public final g8c s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final mn w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public at8(Context context, int i, dc7 dc7Var, ule uleVar) {
        super(1, uleVar, context, true);
        TLRPC.Message message;
        u3f u3fVar;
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
        this.q1 = dc7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) dc7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = mk7.w1(this.a).n1(dc7.E0(dc7Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            hmc hmcVar = tL_messageMediaPoll.results.results.get(i3);
            if (hmcVar.voters != 0) {
                dhd dhdVar = new dhd();
                int i4 = hmcVar.voters;
                i4 = i4 > 15 ? 10 : i4;
                for (int i5 = 0; i5 < i4; i5++) {
                    dhdVar.votes.add(new TLObject());
                }
                int i6 = hmcVar.voters;
                dhdVar.next_offset = i4 < i6 ? "empty" : null;
                dhdVar.count = i6;
                this.v1.add(new zs8(dhdVar, hmcVar.option));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = this.s1;
                tLMethod.id = this.q1.j1();
                if (hmcVar.voters <= 15) {
                    i2 = 15;
                } else {
                    i2 = 10;
                }
                tLMethod.limit = i2;
                tLMethod.option = hmcVar.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new vv0(this, numArr, i3, arrayList, hmcVar, (byte) 10)));
                numArr[i3] = valueOf;
                this.y1.add(valueOf);
            }
            i3++;
        }
        B0();
        Collections.sort(this.v1, new ss8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.c5, false), PorterDuff.Mode.MULTIPLY));
        mm3 mm3Var = new mm3(this, context);
        this.b = mm3Var;
        mm3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, 0);
        ts8 ts8Var = new ts8(this, context);
        this.k1 = ts8Var;
        ts8Var.setSections(false);
        re3 re3Var = new re3();
        re3Var.c = (short) 150;
        re3Var.e = (short) 350;
        re3Var.f = (short) 0;
        re3Var.g = (short) 0;
        re3Var.d = (short) 0;
        re3Var.C = false;
        re3Var.i = new OvershootInterpolator(1.1f);
        re3Var.o = i63.h;
        ts8Var.setItemAnimator(re3Var);
        ts8Var.setClipToPadding(false);
        getContext();
        ts8Var.setLayoutManager(new lt((byte) 12, 1, false));
        ts8Var.setHorizontalScrollBarEnabled(false);
        ts8Var.setVerticalScrollBarEnabled(false);
        ts8Var.setSectionsType(2);
        this.b.addView(ts8Var, euh.e(-1, -1, 51));
        vs8 vs8Var = new vs8(this, context);
        this.l1 = vs8Var;
        ts8Var.setAdapter(vs8Var);
        ane.l(ts8Var, 21, yle.u5, null);
        ts8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        ts8Var.setOnScrollListener(new xd7(this, (byte) 7));
        mn mnVar = new mn(context);
        this.w1 = mnVar;
        mnVar.setTextSize(1, 18.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setPadding(nm.M(21.0f), nm.M(5.0f), nm.M(14.0f), nm.M(21.0f));
        int i8 = yle.d5;
        ane.X(mnVar, i8, null);
        mnVar.setTag(-33024);
        mnVar.setLayoutParams(new oh9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            dc7 dc7Var2 = this.q1;
            if (dc7Var2 != null && dc7Var2.M2 && (message = dc7Var2.k) != null && (u3fVar = message.translatedPoll) != null && (tL_textWithEntities = u3fVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            ex7.i(mnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            zz6.j(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = oz3.m(spannableStringBuilder, mnVar.getPaint().getFontMetricsInt(), false, null, 0);
            dc7.Q5(m, tL_textWithEntities2.entities, mnVar.getPaint().getFontMetricsInt(), false);
            mnVar.setText(m);
        }
        y30 y30Var = new y30((byte) 4, context, this);
        this.o1 = y30Var;
        ane.h(yle.b5, null, y30Var);
        y30Var.setBackButtonImage(2131231249);
        ane.l(y30Var, 1, i8, null);
        ane.l(y30Var, 3, yle.C5, null);
        ane.l(y30Var, 5, i8, null);
        ane.l(y30Var, 6, yle.yj, null);
        y30Var.setOccupyStatusBar(false);
        y30Var.setAlpha(0.0f);
        y30Var.setTitle(fj6.M0(2131746692, null));
        boolean z = this.r1.quiz;
        jmc jmcVar = tL_messageMediaPoll.results;
        if (z) {
            y30Var.setSubtitle(fj6.G(jmcVar.total_voters, "Answer", new Object[0]));
        } else {
            y30Var.setSubtitle(fj6.G(jmcVar.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(y30Var, euh.c(-2.0f, -1));
        y30Var.setActionBarMenuOnItemClick(new gz5(this, (byte) 26));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        ane.h(yle.P5, null, view);
        this.b.addView(view, euh.c(1.0f, -1));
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
            zs8 zs8Var = (zs8) arrayList.get(i);
            if (zs8Var != null) {
                i2 += zs8Var.a;
                if (Arrays.equals(zs8Var.d, bArr)) {
                    i3 += zs8Var.a;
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
            zs8 zs8Var = (zs8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(zs8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        hmc hmcVar = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(zs8Var.d, hmcVar.option)) {
                            float f = (hmcVar.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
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
            Collections.sort(arrayList, new il7((byte) 13));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((ws8) arrayList.get(i6)).getClass();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at8.C0():void");
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = yle.v0(null, yle.b5, false);
        int v02 = yle.v0(null, yle.c5, false);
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
        arrayList.add(new cne(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = yle.b5;
        arrayList.add(new cne(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (bne) null, i));
        arrayList.add(new cne(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        ts8 ts8Var = this.k1;
        arrayList.add(new cne(ts8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, v20Var, i));
        arrayList.add(new cne(ts8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, v20Var, yle.c5));
        arrayList.add(new cne(ts8Var, 0, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.k6));
        arrayList.add(new cne(ts8Var, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.H6));
        return arrayList;
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int v0 = yle.v0(null, yle.c5, false);
            int v02 = yle.v0(null, yle.b5, false);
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
            ug4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(View view) {
        ts8 ts8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            ts8Var = this.k1;
            int i2 = 0;
            if (i >= ts8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = ts8Var.getPinnedHeader();
            } else {
                childAt = ts8Var.getChildAt(i);
            }
            if ((childAt instanceof ys8) && (childAt.getTag(2131296587) instanceof zs8)) {
                ys8 ys8Var = (ys8) childAt;
                zs8 zs8Var = (zs8) childAt.getTag(2131296587);
                gmc gmcVar = this.r1;
                int size = gmcVar.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = gmcVar.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, zs8Var.d) && ((ws8) this.u1.get(zs8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            dc7 dc7Var = this.q1;
                            if (dc7Var != null && dc7Var.M2 && (message = dc7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= dc7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) dc7Var.k.translatedPoll.b.get(i2);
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
                            ys8Var.a(str, arrayList, A0(zs8Var.d), zs8Var.a, zs8Var.a(), true);
                            ys8Var.setTag(2131296587, zs8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = ts8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(ts8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ts8Var.getMeasuredHeight(), 0));
            View view3 = ts8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), ts8Var.t1.getMeasuredHeight());
            ts8Var.invalidate();
        }
        ts8Var.invalidate();
    }
}
