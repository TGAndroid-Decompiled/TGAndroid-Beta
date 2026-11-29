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
public final class tmb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final wqb c;
    public final hla d;
    public final rc0 e;
    public final df0 f;
    public final lk8 h;
    public final jo n;
    public s67 r;
    public boolean s;
    public boolean w;
    public rfc x;
    public boolean y;

    public tmb(int i, long j, wqb wqbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = wqbVar;
        setOrientation(1);
        y91 y91Var = new y91((byte) 9, context, this);
        y91Var.U(ap8.d(null, i, j, brb.I.o()));
        hla hlaVar = new hla(context, i);
        this.d = hlaVar;
        y91Var.addView(hlaVar, dve.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.f = df0Var;
        df0Var.setRoundRadius(hm.L(21.0f));
        y91Var.addView(df0Var, dve.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(y91Var, dve.r(-1, -2, 7));
        lk8 lk8Var = new lk8(context, 0, null, wqbVar);
        this.h = lk8Var;
        EditTextBoldCursor textView = lk8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        lk8Var.setTextRight(114);
        ImageView k = te4.k(context, 2131231790);
        asb.s(k, brb.y6, wqbVar, PorterDuff.Mode.SRC_IN);
        lk8Var.addView(k, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s1f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        jo joVar = new jo(context, false, true, false);
        this.n = joVar;
        joVar.n = false;
        joVar.setTypeface(hm.o());
        asb.U(joVar, brb.q7, wqbVar);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        lk8Var.addView(joVar, dve.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ti6(this, (byte) 18));
        addView(lk8Var, dve.r(-1, -2, 7));
        hlaVar.setDelegate(new nmb(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.wqb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tmb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, wqb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, wqb wqbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        ye7 t1 = ye7.t1(i);
        t1.N0(Long.valueOf(-j));
        my0 h = mk9.h(1, wqbVar, context, true);
        LinearLayout j2 = mk9.j(context, 1);
        h.O = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = brb.G6;
        TextView b = k3f.b(context, 20.0f, i3, true, null);
        b.setText(nd6.M0(2131748349, null));
        linearLayout.addView(b, dve.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231273);
        asb.s(imageView, i3, wqbVar, PorterDuff.Mode.SRC_IN);
        int i4 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 1, hm.L(18.0f));
        wrb M = asb.M(i4);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar);
        linearLayout.addView(imageView, dve.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, dve.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final c61 i5 = yqb.i(24, wqbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748354;
        } else if (z3) {
            i2 = 2131748355;
        } else {
            i2 = 2131748356;
        }
        i5.setText(nd6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        tmb tmbVar = new tmb(i, j, wqbVar, context);
        tmbVar.setClipToOutline(true);
        tmbVar.setOutlineProvider(new ViewOutlineProvider());
        asb.h(brb.d6, wqbVar, tmbVar);
        tmbVar.a(user, str, z, z2, new rfc() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748354;
                } else if (z6) {
                    i6 = 2131748355;
                } else {
                    i6 = 2131748356;
                }
                i5.i(nd6.M0(i6, null), true, true);
            }
        });
        j2.addView(tmbVar, dve.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        job jobVar = new job(22, wqbVar, context);
        if (nec.D(user)) {
            a0 = nd6.M0(2131748351, null);
        } else {
            a0 = nd6.a0(null, null, 2131748350, nec.r(user));
        }
        jobVar.setText(a0);
        j2.addView(jobVar, dve.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, dve.t(-1, 48, 7, 14, 19, 14, 12));
        h.Q0 = true;
        h.u0(brb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new zg1(i5, tmbVar, t1, j, user, strArr, i, h, z4, wqbVar));
        imageView.setOnClickListener(new rh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = tmbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, rfc rfcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = ye7.t1(i2).z1(user.id);
        ye7 t1 = ye7.t1(i2);
        long j = this.b;
        tL_message.peer_id = t1.z1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        s67 s67Var = new s67(i2, tL_message, true, false);
        this.r = s67Var;
        s67Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = hm.q;
        spannableStringBuilder.setSpan(new m68((int) Math.min(point.x * 0.5f, hm.L(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new m68((int) Math.min(point.x * 0.44f, hm.L(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
        if (N0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        hla hlaVar = this.d;
        hlaVar.f6 = z3;
        if (de2.T(N0) && N0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        hlaVar.k6 = z4;
        this.r.n0(null);
        hlaVar.z3(this.r, null, false, false, false, false);
        rc0 rc0Var = this.e;
        rc0Var.q(user);
        this.f.g(user, rc0Var);
        this.x = rfcVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748353;
        } else {
            i = 2131748352;
        }
        this.h.o(str, nd6.M0(i, null), false);
        this.y = false;
    }
}
