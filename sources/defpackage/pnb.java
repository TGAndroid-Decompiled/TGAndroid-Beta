package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pnb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final trb c;
    public final gma d;
    public final rb0 e;
    public final de0 f;
    public final kl8 h;
    public final in n;
    public a77 r;
    public boolean s;
    public boolean w;
    public ngc x;
    public boolean y;

    public pnb(int i, long j, trb trbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = trbVar;
        setOrientation(1);
        y81 y81Var = new y81((byte) 9, context, this);
        y81Var.U(zp8.d(null, i, j, xrb.I.o()));
        gma gmaVar = new gma(context, i);
        this.d = gmaVar;
        y81Var.addView(gmaVar, rwe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.f = de0Var;
        de0Var.setRoundRadius(hl.M(21.0f));
        y81Var.addView(de0Var, rwe.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(y81Var, rwe.r(-1, -2, 7));
        kl8 kl8Var = new kl8(context, 0, null, trbVar);
        this.h = kl8Var;
        EditTextBoldCursor textView = kl8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        kl8Var.setTextRight(114);
        ImageView k = se4.k(context, 2131231792);
        vsb.s(k, xrb.y6, trbVar, PorterDuff.Mode.SRC_IN);
        kl8Var.addView(k, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        c3f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        in inVar = new in(context, false, true, false);
        this.n = inVar;
        inVar.n = false;
        inVar.setTypeface(hl.o());
        vsb.U(inVar, xrb.q7, trbVar);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setGravity(17);
        inVar.setAllowCancel(true);
        inVar.setScaleProperty(0.6f);
        kl8Var.addView(inVar, rwe.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new xj6(this, (byte) 17));
        addView(kl8Var, rwe.r(-1, -2, 7));
        gmaVar.setDelegate(new ao4(this, textView, false, (byte) 28));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.trb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pnb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, trb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, trb trbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        ef7 s1 = ef7.s1(i);
        s1.M0(Long.valueOf(-j));
        nx0 h = jl9.h(1, trbVar, context, true);
        LinearLayout i3 = jl9.i(context, 1);
        h.O = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = xrb.G6;
        TextView b = r4f.b(context, 20.0f, i4, true, null);
        b.setText(xd6.M0(2131748373, null));
        linearLayout.addView(b, rwe.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        vsb.s(imageView, i4, trbVar, PorterDuff.Mode.SRC_IN);
        int i5 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i5, trbVar), 1, hl.M(18.0f));
        rsb M = vsb.M(i5);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, trbVar);
        linearLayout.addView(imageView, rwe.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, rwe.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final d51 i6 = irb.i(24, trbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748378;
        } else if (z3) {
            i2 = 2131748379;
        } else {
            i2 = 2131748380;
        }
        i6.setText(xd6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        pnb pnbVar = new pnb(i, j, trbVar, context);
        pnbVar.setClipToOutline(true);
        pnbVar.setOutlineProvider(new ViewOutlineProvider());
        vsb.h(xrb.d6, trbVar, pnbVar);
        pnbVar.a(user, str, z, z2, new ngc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748378;
                } else if (z6) {
                    i7 = 2131748379;
                } else {
                    i7 = 2131748380;
                }
                i6.i(xd6.M0(i7, null), true, true);
            }
        });
        i3.addView(pnbVar, rwe.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        fpb fpbVar = new fpb(22, trbVar, context);
        if (jfc.D(user)) {
            a0 = xd6.M0(2131748375, null);
        } else {
            a0 = xd6.a0(null, null, 2131748374, jfc.r(user));
        }
        fpbVar.setText(a0);
        i3.addView(fpbVar, rwe.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, rwe.t(-1, 48, 7, 14, 19, 14, 12));
        h.Q0 = true;
        h.u0(xrb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new bg1(i6, pnbVar, s1, j, user, strArr, i, h, z4, trbVar));
        imageView.setOnClickListener(new rg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = pnbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, ngc ngcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = ef7.s1(i2).y1(user.id);
        ef7 s1 = ef7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        a77 a77Var = new a77(i2, tL_message, true, false);
        this.r = a77Var;
        a77Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = hl.q;
        spannableStringBuilder.setSpan(new k78((int) Math.min(point.x * 0.5f, hl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new k78((int) Math.min(point.x * 0.44f, hl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        gma gmaVar = this.d;
        gmaVar.f6 = z3;
        if (gd2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        gmaVar.k6 = z4;
        this.r.n0(null);
        gmaVar.z3(this.r, null, false, false, false, false);
        rb0 rb0Var = this.e;
        rb0Var.q(user);
        this.f.g(user, rb0Var);
        this.x = ngcVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748377;
        } else {
            i = 2131748376;
        }
        this.h.o(str, xd6.M0(i, null), false);
        this.y = false;
    }
}
