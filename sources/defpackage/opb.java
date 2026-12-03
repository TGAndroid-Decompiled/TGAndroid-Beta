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
public final class opb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final rtb c;
    public final aoa d;
    public final oc0 e;
    public final af0 f;
    public final en8 h;
    public final un n;
    public s87 r;
    public boolean s;
    public boolean w;
    public pic x;
    public boolean y;

    public opb(int i, long j, rtb rtbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = rtbVar;
        setOrientation(1);
        w91 w91Var = new w91((byte) 9, context, this);
        w91Var.W(sr8.d(null, i, j, wtb.I.o()));
        aoa aoaVar = new aoa(context, i);
        this.d = aoaVar;
        w91Var.addView(aoaVar, sye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.f = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        w91Var.addView(af0Var, sye.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(w91Var, sye.r(-1, -2, 7));
        en8 en8Var = new en8(context, 0, null, rtbVar);
        this.h = en8Var;
        EditTextBoldCursor textView = en8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        en8Var.setTextRight(114);
        ImageView k = ig4.k(context, 2131231792);
        uub.s(k, wtb.y6, rtbVar, PorterDuff.Mode.SRC_IN);
        en8Var.addView(k, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        d5f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        un unVar = new un(context, false, true, false);
        this.n = unVar;
        unVar.n = false;
        unVar.setTypeface(ol.o());
        uub.U(unVar, wtb.q7, rtbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(17);
        unVar.setAllowCancel(true);
        unVar.setScaleProperty(0.6f);
        en8Var.addView(unVar, sye.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ol6(this, (byte) 17));
        addView(en8Var, sye.r(-1, -2, 7));
        aoaVar.setDelegate(new ipb(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.rtb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.opb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, rtb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, rtb rtbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        yg7 s1 = yg7.s1(i);
        s1.M0(Long.valueOf(-j));
        ky0 h = cn9.h(1, rtbVar, context, true);
        LinearLayout j2 = cn9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = wtb.G6;
        TextView b = t6f.b(context, 20.0f, i3, true, null);
        b.setText(of6.M0(2131748370, null));
        linearLayout.addView(b, sye.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        uub.s(imageView, i3, rtbVar, PorterDuff.Mode.SRC_IN);
        int i4 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i4, rtbVar), 1, ol.M(18.0f));
        qub M = uub.M(i4);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, rtbVar);
        linearLayout.addView(imageView, sye.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, sye.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final a61 i5 = ttb.i(24, rtbVar, context, true);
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
        i5.setText(of6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        opb opbVar = new opb(i, j, rtbVar, context);
        opbVar.setClipToOutline(true);
        opbVar.setOutlineProvider(new ViewOutlineProvider());
        uub.h(wtb.d6, rtbVar, opbVar);
        opbVar.a(user, str, z, z2, new pic() {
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
                i5.i(of6.M0(i6, null), true, true);
            }
        });
        j2.addView(opbVar, sye.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        frb frbVar = new frb(22, rtbVar, context);
        if (lhc.D(user)) {
            a0 = of6.M0(2131748372, null);
        } else {
            a0 = of6.a0(null, null, 2131748371, lhc.r(user));
        }
        frbVar.setText(a0);
        j2.addView(frbVar, sye.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, sye.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(wtb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new ah1(i5, opbVar, s1, j, user, strArr, i, h, z4, rtbVar));
        imageView.setOnClickListener(new yg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = opbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, pic picVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = yg7.s1(i2).y1(user.id);
        yg7 s1 = yg7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        s87 s87Var = new s87(i2, tL_message, true, false);
        this.r = s87Var;
        s87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = ol.q;
        spannableStringBuilder.setSpan(new d98((int) Math.min(point.x * 0.5f, ol.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new d98((int) Math.min(point.x * 0.44f, ol.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        aoa aoaVar = this.d;
        aoaVar.i6 = z3;
        if (ne2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        aoaVar.n6 = z4;
        this.r.n0(null);
        aoaVar.z3(this.r, null, false, false, false, false);
        oc0 oc0Var = this.e;
        oc0Var.q(user);
        this.f.g(user, oc0Var);
        this.x = picVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748374;
        } else {
            i = 2131748373;
        }
        this.h.o(str, of6.M0(i, null), false);
        this.y = false;
    }
}
