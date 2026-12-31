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
public final class do8 extends sy0 {
    public static final eo K1 = new eo("placeholderAlpha", (byte) 10);
    public LinearGradient A1;
    public Matrix B1;
    public float C1;
    public float D1;
    public boolean E1;
    public final RectF F1;
    public final hgc G1;
    public boolean H1;
    public int I1;
    public int J1;
    public final xn8 k1;
    public final zn8 l1;
    public final Drawable m1;
    public final View n1;
    public final t30 o1;
    public AnimatorSet p1;
    public final z77 q1;
    public final soc r1;
    public final h4c s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final on w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public do8(Context context, int i, z77 z77Var, wue wueVar) {
        super(1, wueVar, context, true);
        fac facVar;
        ccf ccfVar;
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
        this.q1 = z77Var;
        hgc hgcVar = (hgc) z77Var.k.media;
        this.G1 = hgcVar;
        this.r1 = hgcVar.poll;
        this.s1 = gg7.w1(this.a).n1(z77.E0(z77Var.k));
        ArrayList arrayList = new ArrayList();
        int size = hgcVar.results.results.size();
        Integer[] numArr = new Integer[size];
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            uoc uocVar = hgcVar.results.results.get(i3);
            if (uocVar.voters != 0) {
                rpd rpdVar = new rpd();
                int i4 = uocVar.voters;
                i4 = i4 > 15 ? 10 : i4;
                for (int i5 = 0; i5 < i4; i5++) {
                    rpdVar.votes.add(new TLObject());
                }
                int i6 = uocVar.voters;
                rpdVar.next_offset = i4 < i6 ? "empty" : null;
                rpdVar.count = i6;
                this.v1.add(new co8(rpdVar, uocVar.option));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = this.s1;
                tLMethod.id = this.q1.j1();
                if (uocVar.voters <= 15) {
                    i2 = 15;
                } else {
                    i2 = 10;
                }
                tLMethod.limit = i2;
                tLMethod.option = uocVar.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new kv0(this, numArr, i3, arrayList, uocVar, (byte) 10)));
                numArr[i3] = valueOf;
                this.y1.add(valueOf);
            }
            i3++;
        }
        A0();
        Collections.sort(this.v1, new wn8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.c5, false), PorterDuff.Mode.MULTIPLY));
        wk3 wk3Var = new wk3(this, context);
        this.b = wk3Var;
        wk3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, 0);
        xn8 xn8Var = new xn8(this, context);
        this.k1 = xn8Var;
        xn8Var.setSections(false);
        ad3 ad3Var = new ad3();
        ad3Var.c = (short) 150;
        ad3Var.e = (short) 350;
        ad3Var.f = (short) 0;
        ad3Var.g = (short) 0;
        ad3Var.d = (short) 0;
        ad3Var.C = false;
        ad3Var.i = new OvershootInterpolator(1.1f);
        ad3Var.o = t43.h;
        xn8Var.setItemAnimator(ad3Var);
        xn8Var.setClipToPadding(false);
        getContext();
        xn8Var.setLayoutManager(new nt((byte) 12, 1, false));
        xn8Var.setHorizontalScrollBarEnabled(false);
        xn8Var.setVerticalScrollBarEnabled(false);
        xn8Var.setSectionsType(2);
        this.b.addView(xn8Var, g2i.e(-1, -1, 51));
        zn8 zn8Var = new zn8(this, context);
        this.l1 = zn8Var;
        xn8Var.setAdapter(zn8Var);
        bwe.l(xn8Var, 21, ave.u5, null);
        xn8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        xn8Var.setOnScrollListener(new q87(this, (byte) 8));
        on onVar = new on(context);
        this.w1 = onVar;
        onVar.setTextSize(1, 18.0f);
        onVar.setTypeface(pm.o());
        onVar.setPadding(pm.M(21.0f), pm.M(5.0f), pm.M(14.0f), pm.M(21.0f));
        int i8 = ave.d5;
        bwe.X(onVar, i8, null);
        onVar.setTag(-33024);
        onVar.setLayoutParams(new dc9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            z77 z77Var2 = this.q1;
            if (z77Var2 != null && z77Var2.M2 && (facVar = z77Var2.k) != null && (ccfVar = facVar.translatedPoll) != null && (tL_textWithEntities = ccfVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            ws7.i(onVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            cw6.j(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = wx3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0);
            z77.Q5(m, tL_textWithEntities2.entities, onVar.getPaint().getFontMetricsInt(), false);
            onVar.setText(m);
        }
        t30 t30Var = new t30((byte) 4, context, this);
        this.o1 = t30Var;
        bwe.h(ave.b5, null, t30Var);
        t30Var.setBackButtonImage(2131231249);
        bwe.l(t30Var, 1, i8, null);
        bwe.l(t30Var, 3, ave.C5, null);
        bwe.l(t30Var, 5, i8, null);
        bwe.l(t30Var, 6, ave.yj, null);
        t30Var.setOccupyStatusBar(false);
        t30Var.setAlpha(0.0f);
        t30Var.setTitle(rf6.M0(2131746692, null));
        boolean z = this.r1.quiz;
        apc apcVar = hgcVar.results;
        if (z) {
            t30Var.setSubtitle(rf6.G(apcVar.total_voters, "Answer", new Object[0]));
        } else {
            t30Var.setSubtitle(rf6.G(apcVar.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(t30Var, g2i.c(-2.0f, -1));
        t30Var.setActionBarMenuOnItemClick(new uv5(this, (byte) 28));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        bwe.h(ave.P5, null, view);
        this.b.addView(view, g2i.c(1.0f, -1));
    }

    public final void A0() {
        HashMap hashMap = this.u1;
        hashMap.clear();
        hgc hgcVar = (hgc) this.q1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.v1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            co8 co8Var = (co8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(co8Var, obj);
            if (!hgcVar.results.results.isEmpty()) {
                int size2 = hgcVar.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        uoc uocVar = hgcVar.results.results.get(i4);
                        if (Arrays.equals(co8Var.d, uocVar.option)) {
                            float f = (uocVar.voters / hgcVar.results.total_voters) * 100.0f;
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
            Collections.sort(arrayList, new eh7((byte) 13));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((ao8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do8.B0():void");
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
        int v0 = ave.v0(null, ave.b5, false);
        int v02 = ave.v0(null, ave.c5, false);
        int y0 = pm.y0(v02, v0);
        paint.setColor(v02);
        float M = pm.M(500.0f);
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
        q20 q20Var = new q20(this, (byte) 13);
        arrayList.add(new dwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = ave.b5;
        arrayList.add(new dwe(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (cwe) null, i));
        arrayList.add(new dwe(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        xn8 xn8Var = this.k1;
        arrayList.add(new dwe(xn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, q20Var, i));
        arrayList.add(new dwe(xn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, q20Var, ave.c5));
        arrayList.add(new dwe(xn8Var, 0, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.k6));
        arrayList.add(new dwe(xn8Var, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.H6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = ave.v0(null, ave.c5, false);
            int v02 = ave.v0(null, ave.b5, false);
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
            qe4.g(e, true);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
    }

    public final void y0(View view) {
        xn8 xn8Var;
        View childAt;
        String str;
        ArrayList<fec> arrayList;
        fac facVar;
        int i = -2;
        while (true) {
            xn8Var = this.k1;
            int i2 = 0;
            if (i >= xn8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = xn8Var.getPinnedHeader();
            } else {
                childAt = xn8Var.getChildAt(i);
            }
            if ((childAt instanceof yn8) && (childAt.getTag(2131296587) instanceof co8)) {
                yn8 yn8Var = (yn8) childAt;
                co8 co8Var = (co8) childAt.getTag(2131296587);
                soc socVar = this.r1;
                int size = socVar.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        toc tocVar = socVar.answers.get(i3);
                        if (Arrays.equals(tocVar.option, co8Var.d) && ((ao8) this.u1.get(co8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = tocVar.text;
                            z77 z77Var = this.q1;
                            if (z77Var != null && z77Var.M2 && (facVar = z77Var.k) != null && facVar.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= z77Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    toc tocVar2 = (toc) z77Var.k.translatedPoll.b.get(i2);
                                    if (Arrays.equals(tocVar2.option, tocVar.option)) {
                                        tL_textWithEntities = tocVar2.text;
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
                            yn8Var.a(str, arrayList, z0(co8Var.d), co8Var.a, co8Var.a(), true);
                            yn8Var.setTag(2131296587, co8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = xn8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(xn8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(xn8Var.getMeasuredHeight(), 0));
            View view3 = xn8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), xn8Var.t1.getMeasuredHeight());
            xn8Var.invalidate();
        }
        xn8Var.invalidate();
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
            ArrayList arrayList = this.v1;
            if (i >= arrayList.size()) {
                break;
            }
            co8 co8Var = (co8) arrayList.get(i);
            if (co8Var != null) {
                i2 += co8Var.a;
                if (Arrays.equals(co8Var.d, bArr)) {
                    i3 += co8Var.a;
                }
            }
            i++;
        }
        hgc hgcVar = this.G1;
        if (hgcVar.poll.multiple_choice) {
            i2 = hgcVar.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }
}
