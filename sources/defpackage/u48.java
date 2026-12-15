package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class u48 implements Runnable {
    public final byte a;
    public final s58 b;
    public final h74 c;

    public u48(s58 s58Var, h74 h74Var, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = h74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final h74 h74Var = this.c;
        final s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.v0(h74Var);
                return;
            default:
                n58 n58Var = s58Var.s0;
                d58 d58Var = s58Var.p1;
                er5 er5Var = s58Var.h1;
                LinearLayout linearLayout = new LinearLayout(s58Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = h74Var instanceof la7;
                if (!z) {
                    TextView textView = new TextView(s58Var.getContext());
                    gzb.X(textView, eyb.y8, er5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ii6.M0(2131747314, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            yvb yvbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            s58 s58Var2 = s58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof oy9) {
                                        nlb nlbVar = ((blb) s58Var2).f2.d1;
                                        if (nlbVar != null) {
                                            nlbVar.B();
                                        }
                                    } else {
                                        s58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = s58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = s58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    s58Var2.x0(h74Var2, true);
                                    s58Var2.i0();
                                    o8 o8Var3 = s58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    s58Var2.x0(null, true);
                                    s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = s58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    s58Var2.x0(null, true);
                                    s58Var2.E0((jd6) h74Var2);
                                    o8 o8Var5 = s58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof udb) {
                                        ((udb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof vc9) {
                                        ((vc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof oy9) {
                                        oy9 oy9Var = (oy9) h74Var2;
                                        oy9Var.t0 = !oy9Var.t0;
                                        oy9Var.invalidate();
                                    } else {
                                        ((mi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = s58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = s58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    n58 n58Var2 = s58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = s58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof udb) {
                                            h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                            udbVar.setDelegate(s58Var2);
                                            n58Var2.addView(udbVar);
                                            s58Var2.W();
                                            yvbVar = udbVar;
                                        } else if (h74Var2 instanceof yvb) {
                                            yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                            yvbVar2.setDelegate(s58Var2);
                                            yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                            n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                            s58Var2.W();
                                            yvbVar = yvbVar2;
                                        }
                                        s58Var2.u0(yvbVar);
                                        s58Var2.x0(null, true);
                                        s58Var2.U(yvbVar);
                                    }
                                    o8 o8Var8 = s58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, j3f.o(-2, 44));
                }
                if (h74Var instanceof yvb) {
                    TextView textView2 = new TextView(s58Var.getContext());
                    gzb.X(textView2, eyb.y8, er5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((d58Var.c() && !d58Var.d) || s58Var.Y1 > 0) {
                        textView2.setTag(3);
                        textView2.setText(ii6.M0(2131747077, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                yvb yvbVar;
                                byte b2 = r3;
                                h74 h74Var2 = h74Var;
                                s58 s58Var2 = s58Var;
                                switch (b2) {
                                    case 0:
                                        if (h74Var2 instanceof oy9) {
                                            nlb nlbVar = ((blb) s58Var2).f2.d1;
                                            if (nlbVar != null) {
                                                nlbVar.B();
                                            }
                                        } else {
                                            s58Var2.v0(h74Var2);
                                        }
                                        o8 o8Var = s58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        o8 o8Var2 = s58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        s58Var2.x0(h74Var2, true);
                                        s58Var2.i0();
                                        o8 o8Var3 = s58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        s58Var2.x0(null, true);
                                        s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                        o8 o8Var4 = s58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        s58Var2.x0(null, true);
                                        s58Var2.E0((jd6) h74Var2);
                                        o8 o8Var5 = s58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (h74Var2 instanceof udb) {
                                            ((udb) h74Var2).r(true);
                                        } else if (h74Var2 instanceof vc9) {
                                            ((vc9) h74Var2).r(true);
                                        } else if (h74Var2 instanceof oy9) {
                                            oy9 oy9Var = (oy9) h74Var2;
                                            oy9Var.t0 = !oy9Var.t0;
                                            oy9Var.invalidate();
                                        } else {
                                            ((mi8) h74Var2).r(true);
                                        }
                                        o8 o8Var6 = s58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        h74Var2.bringToFront();
                                        o8 o8Var7 = s58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        n58 n58Var2 = s58Var2.s0;
                                        if (h74Var2 != null) {
                                            PointF K0 = s58Var2.K0(h74Var2);
                                            if (h74Var2 instanceof udb) {
                                                h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                                udbVar.setDelegate(s58Var2);
                                                n58Var2.addView(udbVar);
                                                s58Var2.W();
                                                yvbVar = udbVar;
                                            } else if (h74Var2 instanceof yvb) {
                                                yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                                yvbVar2.setDelegate(s58Var2);
                                                yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                                n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                                s58Var2.W();
                                                yvbVar = yvbVar2;
                                            }
                                            s58Var2.u0(yvbVar);
                                            s58Var2.x0(null, true);
                                            s58Var2.U(yvbVar);
                                        }
                                        o8 o8Var8 = s58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(ii6.M0(2131747312, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                yvb yvbVar;
                                byte b2 = r3;
                                h74 h74Var2 = h74Var;
                                s58 s58Var2 = s58Var;
                                switch (b2) {
                                    case 0:
                                        if (h74Var2 instanceof oy9) {
                                            nlb nlbVar = ((blb) s58Var2).f2.d1;
                                            if (nlbVar != null) {
                                                nlbVar.B();
                                            }
                                        } else {
                                            s58Var2.v0(h74Var2);
                                        }
                                        o8 o8Var = s58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        o8 o8Var2 = s58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        s58Var2.x0(h74Var2, true);
                                        s58Var2.i0();
                                        o8 o8Var3 = s58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        s58Var2.x0(null, true);
                                        s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                        o8 o8Var4 = s58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        s58Var2.x0(null, true);
                                        s58Var2.E0((jd6) h74Var2);
                                        o8 o8Var5 = s58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (h74Var2 instanceof udb) {
                                            ((udb) h74Var2).r(true);
                                        } else if (h74Var2 instanceof vc9) {
                                            ((vc9) h74Var2).r(true);
                                        } else if (h74Var2 instanceof oy9) {
                                            oy9 oy9Var = (oy9) h74Var2;
                                            oy9Var.t0 = !oy9Var.t0;
                                            oy9Var.invalidate();
                                        } else {
                                            ((mi8) h74Var2).r(true);
                                        }
                                        o8 o8Var6 = s58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        h74Var2.bringToFront();
                                        o8 o8Var7 = s58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        n58 n58Var2 = s58Var2.s0;
                                        if (h74Var2 != null) {
                                            PointF K0 = s58Var2.K0(h74Var2);
                                            if (h74Var2 instanceof udb) {
                                                h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                                udbVar.setDelegate(s58Var2);
                                                n58Var2.addView(udbVar);
                                                s58Var2.W();
                                                yvbVar = udbVar;
                                            } else if (h74Var2 instanceof yvb) {
                                                yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                                yvbVar2.setDelegate(s58Var2);
                                                yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                                n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                                s58Var2.W();
                                                yvbVar = yvbVar2;
                                            }
                                            s58Var2.u0(yvbVar);
                                            s58Var2.x0(null, true);
                                            s58Var2.U(yvbVar);
                                        }
                                        o8 o8Var8 = s58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            s58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, j3f.o(-2, 44));
                } else if (h74Var instanceof nk6) {
                    TextView X = s58Var.X(1, ii6.M0(2131747312, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            yvb yvbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            s58 s58Var2 = s58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof oy9) {
                                        nlb nlbVar = ((blb) s58Var2).f2.d1;
                                        if (nlbVar != null) {
                                            nlbVar.B();
                                        }
                                    } else {
                                        s58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = s58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = s58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    s58Var2.x0(h74Var2, true);
                                    s58Var2.i0();
                                    o8 o8Var3 = s58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    s58Var2.x0(null, true);
                                    s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = s58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    s58Var2.x0(null, true);
                                    s58Var2.E0((jd6) h74Var2);
                                    o8 o8Var5 = s58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof udb) {
                                        ((udb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof vc9) {
                                        ((vc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof oy9) {
                                        oy9 oy9Var = (oy9) h74Var2;
                                        oy9Var.t0 = !oy9Var.t0;
                                        oy9Var.invalidate();
                                    } else {
                                        ((mi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = s58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = s58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    n58 n58Var2 = s58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = s58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof udb) {
                                            h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                            udbVar.setDelegate(s58Var2);
                                            n58Var2.addView(udbVar);
                                            s58Var2.W();
                                            yvbVar = udbVar;
                                        } else if (h74Var2 instanceof yvb) {
                                            yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                            yvbVar2.setDelegate(s58Var2);
                                            yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                            n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                            s58Var2.W();
                                            yvbVar = yvbVar2;
                                        }
                                        s58Var2.u0(yvbVar);
                                        s58Var2.x0(null, true);
                                        s58Var2.U(yvbVar);
                                    }
                                    o8 o8Var8 = s58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, j3f.o(-2, 44));
                } else if (h74Var instanceof jd6) {
                    TextView X2 = s58Var.X(1, ii6.M0(2131747312, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            yvb yvbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            s58 s58Var2 = s58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof oy9) {
                                        nlb nlbVar = ((blb) s58Var2).f2.d1;
                                        if (nlbVar != null) {
                                            nlbVar.B();
                                        }
                                    } else {
                                        s58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = s58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = s58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    s58Var2.x0(h74Var2, true);
                                    s58Var2.i0();
                                    o8 o8Var3 = s58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    s58Var2.x0(null, true);
                                    s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = s58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    s58Var2.x0(null, true);
                                    s58Var2.E0((jd6) h74Var2);
                                    o8 o8Var5 = s58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof udb) {
                                        ((udb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof vc9) {
                                        ((vc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof oy9) {
                                        oy9 oy9Var = (oy9) h74Var2;
                                        oy9Var.t0 = !oy9Var.t0;
                                        oy9Var.invalidate();
                                    } else {
                                        ((mi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = s58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = s58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    n58 n58Var2 = s58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = s58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof udb) {
                                            h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                            udbVar.setDelegate(s58Var2);
                                            n58Var2.addView(udbVar);
                                            s58Var2.W();
                                            yvbVar = udbVar;
                                        } else if (h74Var2 instanceof yvb) {
                                            yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                            yvbVar2.setDelegate(s58Var2);
                                            yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                            n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                            s58Var2.W();
                                            yvbVar = yvbVar2;
                                        }
                                        s58Var2.u0(yvbVar);
                                        s58Var2.x0(null, true);
                                        s58Var2.U(yvbVar);
                                    }
                                    o8 o8Var8 = s58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, j3f.o(-2, 44));
                }
                if ((h74Var instanceof udb) || (h74Var instanceof oy9) || (h74Var instanceof mi8) || (h74Var instanceof vc9)) {
                    TextView X3 = s58Var.X(4, ii6.M0(2131750644, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            yvb yvbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            s58 s58Var2 = s58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof oy9) {
                                        nlb nlbVar = ((blb) s58Var2).f2.d1;
                                        if (nlbVar != null) {
                                            nlbVar.B();
                                        }
                                    } else {
                                        s58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = s58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = s58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    s58Var2.x0(h74Var2, true);
                                    s58Var2.i0();
                                    o8 o8Var3 = s58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    s58Var2.x0(null, true);
                                    s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = s58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    s58Var2.x0(null, true);
                                    s58Var2.E0((jd6) h74Var2);
                                    o8 o8Var5 = s58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof udb) {
                                        ((udb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof vc9) {
                                        ((vc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof oy9) {
                                        oy9 oy9Var = (oy9) h74Var2;
                                        oy9Var.t0 = !oy9Var.t0;
                                        oy9Var.invalidate();
                                    } else {
                                        ((mi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = s58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = s58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    n58 n58Var2 = s58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = s58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof udb) {
                                            h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                            udbVar.setDelegate(s58Var2);
                                            n58Var2.addView(udbVar);
                                            s58Var2.W();
                                            yvbVar = udbVar;
                                        } else if (h74Var2 instanceof yvb) {
                                            yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                            yvbVar2.setDelegate(s58Var2);
                                            yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                            n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                            s58Var2.W();
                                            yvbVar = yvbVar2;
                                        }
                                        s58Var2.u0(yvbVar);
                                        s58Var2.x0(null, true);
                                        s58Var2.U(yvbVar);
                                    }
                                    o8 o8Var8 = s58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, j3f.o(-2, 44));
                }
                boolean z2 = h74Var instanceof mi8;
                if (n58Var.indexOfChild(h74Var) != n58Var.getChildCount() - 1 && !(h74Var instanceof vc9)) {
                    TextView textView3 = new TextView(s58Var.getContext());
                    gzb.X(textView3, eyb.y8, er5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ii6.M0(2131747317, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            yvb yvbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            s58 s58Var2 = s58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof oy9) {
                                        nlb nlbVar = ((blb) s58Var2).f2.d1;
                                        if (nlbVar != null) {
                                            nlbVar.B();
                                        }
                                    } else {
                                        s58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = s58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = s58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    s58Var2.x0(h74Var2, true);
                                    s58Var2.i0();
                                    o8 o8Var3 = s58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    s58Var2.x0(null, true);
                                    s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = s58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    s58Var2.x0(null, true);
                                    s58Var2.E0((jd6) h74Var2);
                                    o8 o8Var5 = s58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof udb) {
                                        ((udb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof vc9) {
                                        ((vc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof oy9) {
                                        oy9 oy9Var = (oy9) h74Var2;
                                        oy9Var.t0 = !oy9Var.t0;
                                        oy9Var.invalidate();
                                    } else {
                                        ((mi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = s58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = s58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    n58 n58Var2 = s58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = s58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof udb) {
                                            h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                            udbVar.setDelegate(s58Var2);
                                            n58Var2.addView(udbVar);
                                            s58Var2.W();
                                            yvbVar = udbVar;
                                        } else if (h74Var2 instanceof yvb) {
                                            yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                            yvbVar2.setDelegate(s58Var2);
                                            yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                            n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                            s58Var2.W();
                                            yvbVar = yvbVar2;
                                        }
                                        s58Var2.u0(yvbVar);
                                        s58Var2.x0(null, true);
                                        s58Var2.U(yvbVar);
                                    }
                                    o8 o8Var8 = s58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, j3f.o(-2, 44));
                } else if (!(h74Var instanceof yd1) && !z2 && !z && !(h74Var instanceof oy9) && !(h74Var instanceof nk6) && !(h74Var instanceof z7d) && !(h74Var instanceof jd6) && !(h74Var instanceof vc9)) {
                    TextView textView4 = new TextView(s58Var.getContext());
                    gzb.X(textView4, eyb.y8, er5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ii6.M0(2131747313, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            yvb yvbVar;
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            s58 s58Var2 = s58Var;
                            switch (b2) {
                                case 0:
                                    if (h74Var2 instanceof oy9) {
                                        nlb nlbVar = ((blb) s58Var2).f2.d1;
                                        if (nlbVar != null) {
                                            nlbVar.B();
                                        }
                                    } else {
                                        s58Var2.v0(h74Var2);
                                    }
                                    o8 o8Var = s58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((yvb) h74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    o8 o8Var2 = s58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    s58Var2.x0(h74Var2, true);
                                    s58Var2.i0();
                                    o8 o8Var3 = s58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    s58Var2.x0(null, true);
                                    s58Var2.F0((nk6) h74Var2, new ch7(s58Var2, h74Var2, (byte) 5));
                                    o8 o8Var4 = s58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    s58Var2.x0(null, true);
                                    s58Var2.E0((jd6) h74Var2);
                                    o8 o8Var5 = s58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (h74Var2 instanceof udb) {
                                        ((udb) h74Var2).r(true);
                                    } else if (h74Var2 instanceof vc9) {
                                        ((vc9) h74Var2).r(true);
                                    } else if (h74Var2 instanceof oy9) {
                                        oy9 oy9Var = (oy9) h74Var2;
                                        oy9Var.t0 = !oy9Var.t0;
                                        oy9Var.invalidate();
                                    } else {
                                        ((mi8) h74Var2).r(true);
                                    }
                                    o8 o8Var6 = s58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    h74Var2.bringToFront();
                                    o8 o8Var7 = s58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    n58 n58Var2 = s58Var2.s0;
                                    if (h74Var2 != null) {
                                        PointF K0 = s58Var2.K0(h74Var2);
                                        if (h74Var2 instanceof udb) {
                                            h74 udbVar = new udb(s58Var2.getContext(), (udb) h74Var2, K0);
                                            udbVar.setDelegate(s58Var2);
                                            n58Var2.addView(udbVar);
                                            s58Var2.W();
                                            yvbVar = udbVar;
                                        } else if (h74Var2 instanceof yvb) {
                                            yvb yvbVar2 = new yvb(s58Var2.getContext(), (yvb) h74Var2, K0);
                                            yvbVar2.setDelegate(s58Var2);
                                            yvbVar2.setMaxWidth(s58Var2.s1 - bm.M(32.0f));
                                            n58Var2.addView(yvbVar2, j3f.c(-2.0f, -2));
                                            s58Var2.W();
                                            yvbVar = yvbVar2;
                                        }
                                        s58Var2.u0(yvbVar);
                                        s58Var2.x0(null, true);
                                        s58Var2.U(yvbVar);
                                    }
                                    o8 o8Var8 = s58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        s58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, j3f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = eyb.c6;
                    int u0 = eyb.u0(i5, er5Var);
                    int i6 = 8;
                    if (i4 == 0) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    if (i4 == linearLayout.getChildCount() - 1) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    if (i4 == linearLayout.getChildCount() - 1) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (i4 != 0) {
                        i6 = 0;
                    }
                    gzb.R(childAt, eyb.X(u0, i, i2, i3, i6), null, gzb.M(i5), er5Var);
                }
                s58Var.j1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
