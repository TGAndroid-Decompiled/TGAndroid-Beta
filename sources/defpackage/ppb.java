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
public final class ppb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final stb c;
    public final boa d;
    public final oc0 e;
    public final af0 f;
    public final fn8 h;
    public final un n;
    public t87 r;
    public boolean s;
    public boolean w;
    public qic x;
    public boolean y;

    public ppb(int i, long j, stb stbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = stbVar;
        setOrientation(1);
        w91 w91Var = new w91((byte) 9, context, this);
        w91Var.W(tr8.d(null, i, j, xtb.I.o()));
        boa boaVar = new boa(context, i);
        this.d = boaVar;
        w91Var.addView(boaVar, tye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.f = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        w91Var.addView(af0Var, tye.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(w91Var, tye.r(-1, -2, 7));
        fn8 fn8Var = new fn8(context, 0, null, stbVar);
        this.h = fn8Var;
        EditTextBoldCursor textView = fn8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        fn8Var.setTextRight(114);
        ImageView k = jg4.k(context, 2131231792);
        vub.s(k, xtb.y6, stbVar, PorterDuff.Mode.SRC_IN);
        fn8Var.addView(k, tye.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        e5f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        un unVar = new un(context, false, true, false);
        this.n = unVar;
        unVar.n = false;
        unVar.setTypeface(ol.o());
        vub.U(unVar, xtb.q7, stbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(17);
        unVar.setAllowCancel(true);
        unVar.setScaleProperty(0.6f);
        fn8Var.addView(unVar, tye.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new pl6(this, (byte) 17));
        addView(fn8Var, tye.r(-1, -2, 7));
        boaVar.setDelegate(new jpb(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.stb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, stb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, stb stbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        zg7 s1 = zg7.s1(i);
        s1.M0(Long.valueOf(-j));
        ky0 h = dn9.h(1, stbVar, context, true);
        LinearLayout j2 = dn9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = xtb.G6;
        TextView b = u6f.b(context, 20.0f, i3, true, null);
        b.setText(pf6.M0(2131748370, null));
        linearLayout.addView(b, tye.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        vub.s(imageView, i3, stbVar, PorterDuff.Mode.SRC_IN);
        int i4 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i4, stbVar), 1, ol.M(18.0f));
        rub M = vub.M(i4);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M, stbVar);
        linearLayout.addView(imageView, tye.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, tye.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final a61 i5 = utb.i(24, stbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748375;
        } else if (z3) {
            i2 = 2131748376;
        } else {
            i2 = 2131748377;
        }
        i5.setText(pf6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        ppb ppbVar = new ppb(i, j, stbVar, context);
        ppbVar.setClipToOutline(true);
        ppbVar.setOutlineProvider(new ViewOutlineProvider());
        vub.h(xtb.d6, stbVar, ppbVar);
        ppbVar.a(user, str, z, z2, new qic() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748375;
                } else if (z6) {
                    i6 = 2131748376;
                } else {
                    i6 = 2131748377;
                }
                i5.i(pf6.M0(i6, null), true, true);
            }
        });
        j2.addView(ppbVar, tye.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        grb grbVar = new grb(22, stbVar, context);
        if (mhc.D(user)) {
            a0 = pf6.M0(2131748372, null);
        } else {
            a0 = pf6.a0(null, null, 2131748371, mhc.r(user));
        }
        grbVar.setText(a0);
        j2.addView(grbVar, tye.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, tye.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(xtb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new ah1(i5, ppbVar, s1, j, user, strArr, i, h, z4, stbVar));
        imageView.setOnClickListener(new yg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = ppbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qic qicVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = zg7.s1(i2).y1(user.id);
        zg7 s1 = zg7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        t87 t87Var = new t87(i2, tL_message, true, false);
        this.r = t87Var;
        t87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = ol.q;
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.5f, ol.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.44f, ol.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        boa boaVar = this.d;
        boaVar.i6 = z3;
        if (ne2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        boaVar.n6 = z4;
        this.r.n0(null);
        boaVar.z3(this.r, null, false, false, false, false);
        oc0 oc0Var = this.e;
        oc0Var.q(user);
        this.f.g(user, oc0Var);
        this.x = qicVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748374;
        } else {
            i = 2131748373;
        }
        this.h.o(str, pf6.M0(i, null), false);
        this.y = false;
    }
}
