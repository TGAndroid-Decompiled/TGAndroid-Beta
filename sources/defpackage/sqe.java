package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sqe extends LinearLayout {
    public final int a;
    public final long b;
    public final ot0 c;
    public final nd0 d;
    public final wf0 e;
    public final in8 f;
    public final xo h;
    public z77 n;
    public boolean r;
    public boolean s;
    public yjf w;
    public boolean x;
    public float y;

    public sqe(int i, long j, wue wueVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ca1 ca1Var = new ca1((byte) 9, context, this);
        ca1Var.O(ur8.d(null, i, j, ave.I.o()));
        ot0 ot0Var = new ot0(context, i, (byte) 2);
        this.c = ot0Var;
        ca1Var.addView(ot0Var, g2i.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.setRoundRadius(pm.M(21.0f));
        ca1Var.addView(wf0Var, g2i.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ca1Var, g2i.r(-1, -2, 7));
        in8 in8Var = new in8(context, 0, null, wueVar);
        this.f = in8Var;
        EditTextBoldCursor textView = in8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        in8Var.setTextRight(114);
        ImageView m = of4.m(context, 2131231798);
        bwe.s(m, ave.s6, wueVar, PorterDuff.Mode.SRC_IN);
        in8Var.addView(m, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        u8i.a(m);
        m.setOnClickListener(new j(textView, (byte) 3));
        xo xoVar = new xo(context, false, true, false);
        this.h = xoVar;
        xoVar.n = false;
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, ave.k7, wueVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(17);
        xoVar.setAllowCancel(true);
        xoVar.setScaleProperty(0.6f);
        in8Var.addView(xoVar, g2i.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new yhb(this, (byte) 1));
        addView(in8Var, g2i.r(-1, -2, 7));
        ot0Var.setDelegate(new k49(this, textView, false, (byte) 14));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final defpackage.s8d r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.wue r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqe.b(android.content.Context, int, long, s8d, java.lang.String, boolean, boolean, boolean, wue):void");
    }

    public static void c(Context context, int i, long j, s8d s8dVar, String str, final boolean z, boolean z2, wue wueVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        gg7 w1 = gg7.w1(i);
        w1.O0(Long.valueOf(-j));
        sy0 g = dd8.g(1, wueVar, context, true);
        LinearLayout j2 = dd8.j(context, 1);
        g.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = ave.A6;
        TextView b = nci.b(context, 20.0f, i3, true, null);
        b.setText(rf6.M0(2131748233, null));
        linearLayout.addView(b, g2i.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        bwe.s(imageView, i3, wueVar, PorterDuff.Mode.SRC_IN);
        int i4 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 1, pm.M(18.0f));
        xve M = bwe.M(i4);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar);
        linearLayout.addView(imageView, g2i.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, g2i.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final k61 i5 = loa.i(24, wueVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748238;
        } else if (z3) {
            i2 = 2131748239;
        } else {
            i2 = 2131748240;
        }
        i5.setText(rf6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        sqe sqeVar = new sqe(i, j, wueVar, context);
        sqeVar.setClipToOutline(true);
        sqeVar.setOutlineProvider(new jk((byte) 21));
        bwe.h(ave.X5, wueVar, sqeVar);
        sqeVar.a(s8dVar, str, z, z2, new yjf() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748238;
                } else if (z6) {
                    i6 = 2131748239;
                } else {
                    i6 = 2131748240;
                }
                i5.i(rf6.M0(i6, null), true, true);
            }
        });
        j2.addView(sqeVar, g2i.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        hse hseVar = new hse(22, wueVar, context);
        if (iif.D(s8dVar)) {
            a0 = rf6.M0(2131748235, null);
        } else {
            a0 = rf6.a0(null, null, 2131748234, iif.r(s8dVar));
        }
        hseVar.setText(a0);
        j2.addView(hseVar, g2i.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, g2i.t(-1, 48, 7, 14, 19, 14, 12));
        g.R0 = true;
        g.p0(ave.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new eh1(i5, sqeVar, w1, j, s8dVar, strArr, i, g, z4, wueVar));
        imageView.setOnClickListener(new mi(g, (byte) 5));
        g.show();
        EditTextBoldCursor textView = sqeVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(s8d s8dVar, String str, boolean z, boolean z2, yjf yjfVar) {
        boolean z3;
        boolean z4;
        int i;
        fac facVar = new fac();
        int i2 = this.a;
        facVar.from_id = gg7.w1(i2).C1(s8dVar.id);
        gg7 w1 = gg7.w1(i2);
        long j = this.b;
        facVar.peer_id = w1.C1(j);
        facVar.message = "";
        facVar.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        facVar.out = false;
        this.r = z;
        this.s = z2;
        z77 z77Var = new z77(i2, facVar, true, false);
        this.n = z77Var;
        z77Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pm.q;
        spannableStringBuilder.setSpan(new s98((int) Math.min(point.x * 0.5f, pm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new s98((int) Math.min(point.x * 0.44f, pm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
        if (O0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        ot0 ot0Var = this.c;
        ot0Var.l6 = z3;
        if (gd2.T(O0) && O0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        ot0Var.q6 = z4;
        oia.y();
        this.n.o0(null);
        oia.x();
        ot0Var.O3(this.n, null, false, false, false);
        nd0 nd0Var = this.d;
        nd0Var.p(s8dVar);
        this.e.g(s8dVar, nd0Var);
        this.w = yjfVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748237;
        } else {
            i = 2131748236;
        }
        this.f.o(str, rf6.M0(i, null), false);
        this.x = false;
    }
}
