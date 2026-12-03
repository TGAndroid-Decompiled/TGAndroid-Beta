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
    public final pc0 e;
    public final bf0 f;
    public final fn8 h;
    public final vn n;
    public u87 r;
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
        x91 x91Var = new x91((byte) 9, context, this);
        x91Var.W(tr8.d(null, i, j, wtb.I.o()));
        boa boaVar = new boa(context, i);
        this.d = boaVar;
        x91Var.addView(boaVar, sye.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        bf0Var.setRoundRadius(pl.M(21.0f));
        x91Var.addView(bf0Var, sye.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(x91Var, sye.r(-1, -2, 7));
        fn8 fn8Var = new fn8(context, 0, null, stbVar);
        this.h = fn8Var;
        EditTextBoldCursor textView = fn8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        fn8Var.setTextRight(114);
        ImageView k = en4.k(context, 2131231792);
        uub.s(k, wtb.y6, stbVar, PorterDuff.Mode.SRC_IN);
        fn8Var.addView(k, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        d5f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        vn vnVar = new vn(context, false, true, false);
        this.n = vnVar;
        vnVar.n = false;
        vnVar.setTypeface(pl.o());
        uub.U(vnVar, wtb.q7, stbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(17);
        vnVar.setAllowCancel(true);
        vnVar.setScaleProperty(0.6f);
        fn8Var.addView(vnVar, sye.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ql6(this, (byte) 17));
        addView(fn8Var, sye.r(-1, -2, 7));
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
        ah7 s1 = ah7.s1(i);
        s1.M0(Long.valueOf(-j));
        ly0 g = ep9.g(1, stbVar, context, true);
        LinearLayout i3 = ep9.i(context, 1);
        g.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = wtb.G6;
        TextView b = t6f.b(context, 20.0f, i4, true, null);
        b.setText(qf6.M0(2131748370, null));
        linearLayout.addView(b, sye.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        uub.s(imageView, i4, stbVar, PorterDuff.Mode.SRC_IN);
        int i5 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i5, stbVar), 1, pl.M(18.0f));
        qub M = uub.M(i5);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, stbVar);
        linearLayout.addView(imageView, sye.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, sye.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final b61 i6 = zzb.i(24, stbVar, context, true);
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
        i6.setText(qf6.M0(i2, null));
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
        uub.h(wtb.d6, stbVar, ppbVar);
        ppbVar.a(user, str, z, z2, new qic() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748375;
                } else if (z6) {
                    i7 = 2131748376;
                } else {
                    i7 = 2131748377;
                }
                i6.i(qf6.M0(i7, null), true, true);
            }
        });
        i3.addView(ppbVar, sye.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        grb grbVar = new grb(22, stbVar, context);
        if (mhc.D(user)) {
            a0 = qf6.M0(2131748372, null);
        } else {
            a0 = qf6.a0(null, null, 2131748371, mhc.r(user));
        }
        grbVar.setText(a0);
        i3.addView(grbVar, sye.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, sye.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(wtb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new bh1(i6, ppbVar, s1, j, user, strArr, i, g, z4, stbVar));
        imageView.setOnClickListener(new zg(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = ppbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qic qicVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = ah7.s1(i2).y1(user.id);
        ah7 s1 = ah7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        u87 u87Var = new u87(i2, tL_message, true, false);
        this.r = u87Var;
        u87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pl.q;
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.5f, pl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new e98((int) Math.min(point.x * 0.44f, pl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        boa boaVar = this.d;
        boaVar.i6 = z3;
        if (oe2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        boaVar.n6 = z4;
        this.r.n0(null);
        boaVar.z3(this.r, null, false, false, false, false);
        pc0 pc0Var = this.e;
        pc0Var.q(user);
        this.f.g(user, pc0Var);
        this.x = qicVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748374;
        } else {
            i = 2131748373;
        }
        this.h.o(str, qf6.M0(i, null), false);
        this.y = false;
    }
}
