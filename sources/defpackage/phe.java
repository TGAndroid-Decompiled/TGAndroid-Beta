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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class phe extends LinearLayout {
    public final int a;
    public final long b;
    public final zt0 c;
    public final sd0 d;
    public final cg0 e;
    public final ds8 f;
    public final vo h;
    public dc7 n;
    public boolean r;
    public boolean s;
    public ubf w;
    public boolean x;
    public float y;

    public phe(int i, long j, ule uleVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        qa1 qa1Var = new qa1((byte) 9, context, this);
        qa1Var.O(tw8.d(null, i, j, yle.I.o()));
        zt0 zt0Var = new zt0(context, i, (byte) 2);
        this.c = zt0Var;
        qa1Var.addView(zt0Var, euh.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        qa1Var.addView(cg0Var, euh.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(qa1Var, euh.r(-1, -2, 7));
        ds8 ds8Var = new ds8(context, 0, null, uleVar);
        this.f = ds8Var;
        EditTextBoldCursor textView = ds8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        ds8Var.setTextRight(114);
        ImageView l = sh4.l(context, 2131231798);
        ane.s(l, yle.s6, uleVar, PorterDuff.Mode.SRC_IN);
        ds8Var.addView(l, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        u0i.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        vo voVar = new vo(context, false, true, false);
        this.h = voVar;
        voVar.n = false;
        voVar.setTypeface(nm.o());
        ane.U(voVar, yle.k7, uleVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(17);
        voVar.setAllowCancel(true);
        voVar.setScaleProperty(0.6f);
        ds8Var.addView(voVar, euh.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new i25(this, (byte) 26));
        addView(ds8Var, euh.r(-1, -2, 7));
        zt0Var.setDelegate(new uk9(this, textView, (byte) 10));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final defpackage.k2d r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.ule r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phe.b(android.content.Context, int, long, k2d, java.lang.String, boolean, boolean, boolean, ule):void");
    }

    public static void c(Context context, int i, long j, k2d k2dVar, String str, final boolean z, boolean z2, ule uleVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        mk7 w1 = mk7.w1(i);
        w1.O0(Long.valueOf(-j));
        dz0 h = y69.h(1, uleVar, context, true);
        LinearLayout j2 = y69.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = yle.A6;
        TextView b = s3i.b(context, 20.0f, i3, true, null);
        b.setText(fj6.M0(2131748233, null));
        linearLayout.addView(b, euh.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        ane.s(imageView, i3, uleVar, PorterDuff.Mode.SRC_IN);
        int i4 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i4, uleVar), 1, nm.M(18.0f));
        wme M = ane.M(i4);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, uleVar);
        linearLayout.addView(imageView, euh.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, euh.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final w61 h2 = mob.h(24, uleVar, context, true);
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
        h2.setText(fj6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        phe pheVar = new phe(i, j, uleVar, context);
        pheVar.setClipToOutline(true);
        pheVar.setOutlineProvider(new hk((byte) 21));
        ane.h(yle.X5, uleVar, pheVar);
        pheVar.a(k2dVar, str, z, z2, new ubf() {
            @Override
            public final void a(Object obj) {
                int i5;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i5 = 2131748238;
                } else if (z6) {
                    i5 = 2131748239;
                } else {
                    i5 = 2131748240;
                }
                h2.i(fj6.M0(i5, null), true, true);
            }
        });
        j2.addView(pheVar, euh.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        fje fjeVar = new fje(22, uleVar, context);
        if (faf.D(k2dVar)) {
            a0 = fj6.M0(2131748235, null);
        } else {
            a0 = fj6.a0(null, null, 2131748234, faf.r(k2dVar));
        }
        fjeVar.setText(a0);
        j2.addView(fjeVar, euh.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(h2, euh.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(yle.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2.setOnClickListener(new th1(h2, pheVar, w1, j, k2dVar, strArr, i, h, z4, uleVar));
        imageView.setOnClickListener(new ki(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = pheVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(k2d k2dVar, String str, boolean z, boolean z2, ubf ubfVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = mk7.w1(i2).C1(k2dVar.id);
        mk7 w1 = mk7.w1(i2);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        dc7 dc7Var = new dc7(i2, tL_message, true, false);
        this.n = dc7Var;
        dc7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = nm.q;
        spannableStringBuilder.setSpan(new je8((int) Math.min(point.x * 0.5f, nm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new je8((int) Math.min(point.x * 0.44f, nm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
        if (O0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        zt0 zt0Var = this.c;
        zt0Var.l6 = z3;
        if (qe2.T(O0) && O0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        zt0Var.q6 = z4;
        apa.y();
        this.n.o0(null);
        apa.x();
        zt0Var.O3(this.n, null, false, false, false);
        sd0 sd0Var = this.d;
        sd0Var.p(k2dVar);
        this.e.g(k2dVar, sd0Var);
        this.w = ubfVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748237;
        } else {
            i = 2131748236;
        }
        this.f.o(str, fj6.M0(i, null), false);
        this.x = false;
    }
}
