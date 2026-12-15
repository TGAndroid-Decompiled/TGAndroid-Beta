package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class t48 implements Runnable {
    public final byte a;
    public final r58 b;
    public final g74 c;

    public t48(r58 r58Var, g74 g74Var, byte b) {
        this.a = b;
        this.b = r58Var;
        this.c = g74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final g74 g74Var = this.c;
        final r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.v0(g74Var);
                return;
            default:
                m58 m58Var = r58Var.s0;
                c58 c58Var = r58Var.p1;
                dr5 dr5Var = r58Var.h1;
                LinearLayout linearLayout = new LinearLayout(r58Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = g74Var instanceof ka7;
                if (!z) {
                    TextView textView = new TextView(r58Var.getContext());
                    ezb.X(textView, cyb.y8, dr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(hi6.M0(2131747314, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            wvb wvbVar;
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            r58 r58Var2 = r58Var;
                            switch (b2) {
                                case 0:
                                    if (g74Var2 instanceof ny9) {
                                        klb klbVar = ((ykb) r58Var2).f2.d1;
                                        if (klbVar != null) {
                                            klbVar.B();
                                        }
                                    } else {
                                        r58Var2.v0(g74Var2);
                                    }
                                    o8 o8Var = r58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    o8 o8Var2 = r58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    r58Var2.x0(g74Var2, true);
                                    r58Var2.i0();
                                    o8 o8Var3 = r58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    r58Var2.x0(null, true);
                                    r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                    o8 o8Var4 = r58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    r58Var2.x0(null, true);
                                    r58Var2.E0((id6) g74Var2);
                                    o8 o8Var5 = r58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (g74Var2 instanceof tdb) {
                                        ((tdb) g74Var2).r(true);
                                    } else if (g74Var2 instanceof uc9) {
                                        ((uc9) g74Var2).r(true);
                                    } else if (g74Var2 instanceof ny9) {
                                        ny9 ny9Var = (ny9) g74Var2;
                                        ny9Var.t0 = !ny9Var.t0;
                                        ny9Var.invalidate();
                                    } else {
                                        ((li8) g74Var2).r(true);
                                    }
                                    o8 o8Var6 = r58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    g74Var2.bringToFront();
                                    o8 o8Var7 = r58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m58 m58Var2 = r58Var2.s0;
                                    if (g74Var2 != null) {
                                        PointF K0 = r58Var2.K0(g74Var2);
                                        if (g74Var2 instanceof tdb) {
                                            g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                            tdbVar.setDelegate(r58Var2);
                                            m58Var2.addView(tdbVar);
                                            r58Var2.W();
                                            wvbVar = tdbVar;
                                        } else if (g74Var2 instanceof wvb) {
                                            wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                            wvbVar2.setDelegate(r58Var2);
                                            wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                            m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                            r58Var2.W();
                                            wvbVar = wvbVar2;
                                        }
                                        r58Var2.u0(wvbVar);
                                        r58Var2.x0(null, true);
                                        r58Var2.U(wvbVar);
                                    }
                                    o8 o8Var8 = r58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, h3f.o(-2, 44));
                }
                if (g74Var instanceof wvb) {
                    TextView textView2 = new TextView(r58Var.getContext());
                    ezb.X(textView2, cyb.y8, dr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((c58Var.c() && !c58Var.d) || r58Var.Y1 > 0) {
                        textView2.setTag(3);
                        textView2.setText(hi6.M0(2131747077, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                wvb wvbVar;
                                byte b2 = r3;
                                g74 g74Var2 = g74Var;
                                r58 r58Var2 = r58Var;
                                switch (b2) {
                                    case 0:
                                        if (g74Var2 instanceof ny9) {
                                            klb klbVar = ((ykb) r58Var2).f2.d1;
                                            if (klbVar != null) {
                                                klbVar.B();
                                            }
                                        } else {
                                            r58Var2.v0(g74Var2);
                                        }
                                        o8 o8Var = r58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            bg4.g(e, true);
                                        }
                                        o8 o8Var2 = r58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        r58Var2.x0(g74Var2, true);
                                        r58Var2.i0();
                                        o8 o8Var3 = r58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        r58Var2.x0(null, true);
                                        r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                        o8 o8Var4 = r58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        r58Var2.x0(null, true);
                                        r58Var2.E0((id6) g74Var2);
                                        o8 o8Var5 = r58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (g74Var2 instanceof tdb) {
                                            ((tdb) g74Var2).r(true);
                                        } else if (g74Var2 instanceof uc9) {
                                            ((uc9) g74Var2).r(true);
                                        } else if (g74Var2 instanceof ny9) {
                                            ny9 ny9Var = (ny9) g74Var2;
                                            ny9Var.t0 = !ny9Var.t0;
                                            ny9Var.invalidate();
                                        } else {
                                            ((li8) g74Var2).r(true);
                                        }
                                        o8 o8Var6 = r58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        g74Var2.bringToFront();
                                        o8 o8Var7 = r58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        m58 m58Var2 = r58Var2.s0;
                                        if (g74Var2 != null) {
                                            PointF K0 = r58Var2.K0(g74Var2);
                                            if (g74Var2 instanceof tdb) {
                                                g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                                tdbVar.setDelegate(r58Var2);
                                                m58Var2.addView(tdbVar);
                                                r58Var2.W();
                                                wvbVar = tdbVar;
                                            } else if (g74Var2 instanceof wvb) {
                                                wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                                wvbVar2.setDelegate(r58Var2);
                                                wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                                m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                                r58Var2.W();
                                                wvbVar = wvbVar2;
                                            }
                                            r58Var2.u0(wvbVar);
                                            r58Var2.x0(null, true);
                                            r58Var2.U(wvbVar);
                                        }
                                        o8 o8Var8 = r58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(hi6.M0(2131747312, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                wvb wvbVar;
                                byte b2 = r3;
                                g74 g74Var2 = g74Var;
                                r58 r58Var2 = r58Var;
                                switch (b2) {
                                    case 0:
                                        if (g74Var2 instanceof ny9) {
                                            klb klbVar = ((ykb) r58Var2).f2.d1;
                                            if (klbVar != null) {
                                                klbVar.B();
                                            }
                                        } else {
                                            r58Var2.v0(g74Var2);
                                        }
                                        o8 o8Var = r58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            bg4.g(e, true);
                                        }
                                        o8 o8Var2 = r58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        r58Var2.x0(g74Var2, true);
                                        r58Var2.i0();
                                        o8 o8Var3 = r58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        r58Var2.x0(null, true);
                                        r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                        o8 o8Var4 = r58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        r58Var2.x0(null, true);
                                        r58Var2.E0((id6) g74Var2);
                                        o8 o8Var5 = r58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (g74Var2 instanceof tdb) {
                                            ((tdb) g74Var2).r(true);
                                        } else if (g74Var2 instanceof uc9) {
                                            ((uc9) g74Var2).r(true);
                                        } else if (g74Var2 instanceof ny9) {
                                            ny9 ny9Var = (ny9) g74Var2;
                                            ny9Var.t0 = !ny9Var.t0;
                                            ny9Var.invalidate();
                                        } else {
                                            ((li8) g74Var2).r(true);
                                        }
                                        o8 o8Var6 = r58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        g74Var2.bringToFront();
                                        o8 o8Var7 = r58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        m58 m58Var2 = r58Var2.s0;
                                        if (g74Var2 != null) {
                                            PointF K0 = r58Var2.K0(g74Var2);
                                            if (g74Var2 instanceof tdb) {
                                                g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                                tdbVar.setDelegate(r58Var2);
                                                m58Var2.addView(tdbVar);
                                                r58Var2.W();
                                                wvbVar = tdbVar;
                                            } else if (g74Var2 instanceof wvb) {
                                                wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                                wvbVar2.setDelegate(r58Var2);
                                                wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                                m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                                r58Var2.W();
                                                wvbVar = wvbVar2;
                                            }
                                            r58Var2.u0(wvbVar);
                                            r58Var2.x0(null, true);
                                            r58Var2.U(wvbVar);
                                        }
                                        o8 o8Var8 = r58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            r58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, h3f.o(-2, 44));
                } else if (g74Var instanceof mk6) {
                    TextView X = r58Var.X(1, hi6.M0(2131747312, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            wvb wvbVar;
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            r58 r58Var2 = r58Var;
                            switch (b2) {
                                case 0:
                                    if (g74Var2 instanceof ny9) {
                                        klb klbVar = ((ykb) r58Var2).f2.d1;
                                        if (klbVar != null) {
                                            klbVar.B();
                                        }
                                    } else {
                                        r58Var2.v0(g74Var2);
                                    }
                                    o8 o8Var = r58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    o8 o8Var2 = r58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    r58Var2.x0(g74Var2, true);
                                    r58Var2.i0();
                                    o8 o8Var3 = r58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    r58Var2.x0(null, true);
                                    r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                    o8 o8Var4 = r58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    r58Var2.x0(null, true);
                                    r58Var2.E0((id6) g74Var2);
                                    o8 o8Var5 = r58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (g74Var2 instanceof tdb) {
                                        ((tdb) g74Var2).r(true);
                                    } else if (g74Var2 instanceof uc9) {
                                        ((uc9) g74Var2).r(true);
                                    } else if (g74Var2 instanceof ny9) {
                                        ny9 ny9Var = (ny9) g74Var2;
                                        ny9Var.t0 = !ny9Var.t0;
                                        ny9Var.invalidate();
                                    } else {
                                        ((li8) g74Var2).r(true);
                                    }
                                    o8 o8Var6 = r58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    g74Var2.bringToFront();
                                    o8 o8Var7 = r58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m58 m58Var2 = r58Var2.s0;
                                    if (g74Var2 != null) {
                                        PointF K0 = r58Var2.K0(g74Var2);
                                        if (g74Var2 instanceof tdb) {
                                            g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                            tdbVar.setDelegate(r58Var2);
                                            m58Var2.addView(tdbVar);
                                            r58Var2.W();
                                            wvbVar = tdbVar;
                                        } else if (g74Var2 instanceof wvb) {
                                            wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                            wvbVar2.setDelegate(r58Var2);
                                            wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                            m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                            r58Var2.W();
                                            wvbVar = wvbVar2;
                                        }
                                        r58Var2.u0(wvbVar);
                                        r58Var2.x0(null, true);
                                        r58Var2.U(wvbVar);
                                    }
                                    o8 o8Var8 = r58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, h3f.o(-2, 44));
                } else if (g74Var instanceof id6) {
                    TextView X2 = r58Var.X(1, hi6.M0(2131747312, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            wvb wvbVar;
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            r58 r58Var2 = r58Var;
                            switch (b2) {
                                case 0:
                                    if (g74Var2 instanceof ny9) {
                                        klb klbVar = ((ykb) r58Var2).f2.d1;
                                        if (klbVar != null) {
                                            klbVar.B();
                                        }
                                    } else {
                                        r58Var2.v0(g74Var2);
                                    }
                                    o8 o8Var = r58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    o8 o8Var2 = r58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    r58Var2.x0(g74Var2, true);
                                    r58Var2.i0();
                                    o8 o8Var3 = r58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    r58Var2.x0(null, true);
                                    r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                    o8 o8Var4 = r58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    r58Var2.x0(null, true);
                                    r58Var2.E0((id6) g74Var2);
                                    o8 o8Var5 = r58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (g74Var2 instanceof tdb) {
                                        ((tdb) g74Var2).r(true);
                                    } else if (g74Var2 instanceof uc9) {
                                        ((uc9) g74Var2).r(true);
                                    } else if (g74Var2 instanceof ny9) {
                                        ny9 ny9Var = (ny9) g74Var2;
                                        ny9Var.t0 = !ny9Var.t0;
                                        ny9Var.invalidate();
                                    } else {
                                        ((li8) g74Var2).r(true);
                                    }
                                    o8 o8Var6 = r58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    g74Var2.bringToFront();
                                    o8 o8Var7 = r58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m58 m58Var2 = r58Var2.s0;
                                    if (g74Var2 != null) {
                                        PointF K0 = r58Var2.K0(g74Var2);
                                        if (g74Var2 instanceof tdb) {
                                            g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                            tdbVar.setDelegate(r58Var2);
                                            m58Var2.addView(tdbVar);
                                            r58Var2.W();
                                            wvbVar = tdbVar;
                                        } else if (g74Var2 instanceof wvb) {
                                            wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                            wvbVar2.setDelegate(r58Var2);
                                            wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                            m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                            r58Var2.W();
                                            wvbVar = wvbVar2;
                                        }
                                        r58Var2.u0(wvbVar);
                                        r58Var2.x0(null, true);
                                        r58Var2.U(wvbVar);
                                    }
                                    o8 o8Var8 = r58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, h3f.o(-2, 44));
                }
                if ((g74Var instanceof tdb) || (g74Var instanceof ny9) || (g74Var instanceof li8) || (g74Var instanceof uc9)) {
                    TextView X3 = r58Var.X(4, hi6.M0(2131750644, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            wvb wvbVar;
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            r58 r58Var2 = r58Var;
                            switch (b2) {
                                case 0:
                                    if (g74Var2 instanceof ny9) {
                                        klb klbVar = ((ykb) r58Var2).f2.d1;
                                        if (klbVar != null) {
                                            klbVar.B();
                                        }
                                    } else {
                                        r58Var2.v0(g74Var2);
                                    }
                                    o8 o8Var = r58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    o8 o8Var2 = r58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    r58Var2.x0(g74Var2, true);
                                    r58Var2.i0();
                                    o8 o8Var3 = r58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    r58Var2.x0(null, true);
                                    r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                    o8 o8Var4 = r58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    r58Var2.x0(null, true);
                                    r58Var2.E0((id6) g74Var2);
                                    o8 o8Var5 = r58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (g74Var2 instanceof tdb) {
                                        ((tdb) g74Var2).r(true);
                                    } else if (g74Var2 instanceof uc9) {
                                        ((uc9) g74Var2).r(true);
                                    } else if (g74Var2 instanceof ny9) {
                                        ny9 ny9Var = (ny9) g74Var2;
                                        ny9Var.t0 = !ny9Var.t0;
                                        ny9Var.invalidate();
                                    } else {
                                        ((li8) g74Var2).r(true);
                                    }
                                    o8 o8Var6 = r58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    g74Var2.bringToFront();
                                    o8 o8Var7 = r58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m58 m58Var2 = r58Var2.s0;
                                    if (g74Var2 != null) {
                                        PointF K0 = r58Var2.K0(g74Var2);
                                        if (g74Var2 instanceof tdb) {
                                            g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                            tdbVar.setDelegate(r58Var2);
                                            m58Var2.addView(tdbVar);
                                            r58Var2.W();
                                            wvbVar = tdbVar;
                                        } else if (g74Var2 instanceof wvb) {
                                            wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                            wvbVar2.setDelegate(r58Var2);
                                            wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                            m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                            r58Var2.W();
                                            wvbVar = wvbVar2;
                                        }
                                        r58Var2.u0(wvbVar);
                                        r58Var2.x0(null, true);
                                        r58Var2.U(wvbVar);
                                    }
                                    o8 o8Var8 = r58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, h3f.o(-2, 44));
                }
                boolean z2 = g74Var instanceof li8;
                if (m58Var.indexOfChild(g74Var) != m58Var.getChildCount() - 1 && !(g74Var instanceof uc9)) {
                    TextView textView3 = new TextView(r58Var.getContext());
                    ezb.X(textView3, cyb.y8, dr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(hi6.M0(2131747317, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            wvb wvbVar;
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            r58 r58Var2 = r58Var;
                            switch (b2) {
                                case 0:
                                    if (g74Var2 instanceof ny9) {
                                        klb klbVar = ((ykb) r58Var2).f2.d1;
                                        if (klbVar != null) {
                                            klbVar.B();
                                        }
                                    } else {
                                        r58Var2.v0(g74Var2);
                                    }
                                    o8 o8Var = r58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    o8 o8Var2 = r58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    r58Var2.x0(g74Var2, true);
                                    r58Var2.i0();
                                    o8 o8Var3 = r58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    r58Var2.x0(null, true);
                                    r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                    o8 o8Var4 = r58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    r58Var2.x0(null, true);
                                    r58Var2.E0((id6) g74Var2);
                                    o8 o8Var5 = r58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (g74Var2 instanceof tdb) {
                                        ((tdb) g74Var2).r(true);
                                    } else if (g74Var2 instanceof uc9) {
                                        ((uc9) g74Var2).r(true);
                                    } else if (g74Var2 instanceof ny9) {
                                        ny9 ny9Var = (ny9) g74Var2;
                                        ny9Var.t0 = !ny9Var.t0;
                                        ny9Var.invalidate();
                                    } else {
                                        ((li8) g74Var2).r(true);
                                    }
                                    o8 o8Var6 = r58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    g74Var2.bringToFront();
                                    o8 o8Var7 = r58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m58 m58Var2 = r58Var2.s0;
                                    if (g74Var2 != null) {
                                        PointF K0 = r58Var2.K0(g74Var2);
                                        if (g74Var2 instanceof tdb) {
                                            g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                            tdbVar.setDelegate(r58Var2);
                                            m58Var2.addView(tdbVar);
                                            r58Var2.W();
                                            wvbVar = tdbVar;
                                        } else if (g74Var2 instanceof wvb) {
                                            wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                            wvbVar2.setDelegate(r58Var2);
                                            wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                            m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                            r58Var2.W();
                                            wvbVar = wvbVar2;
                                        }
                                        r58Var2.u0(wvbVar);
                                        r58Var2.x0(null, true);
                                        r58Var2.U(wvbVar);
                                    }
                                    o8 o8Var8 = r58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, h3f.o(-2, 44));
                } else if (!(g74Var instanceof yd1) && !z2 && !z && !(g74Var instanceof ny9) && !(g74Var instanceof mk6) && !(g74Var instanceof x7d) && !(g74Var instanceof id6) && !(g74Var instanceof uc9)) {
                    TextView textView4 = new TextView(r58Var.getContext());
                    ezb.X(textView4, cyb.y8, dr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(hi6.M0(2131747313, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            wvb wvbVar;
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            r58 r58Var2 = r58Var;
                            switch (b2) {
                                case 0:
                                    if (g74Var2 instanceof ny9) {
                                        klb klbVar = ((ykb) r58Var2).f2.d1;
                                        if (klbVar != null) {
                                            klbVar.B();
                                        }
                                    } else {
                                        r58Var2.v0(g74Var2);
                                    }
                                    o8 o8Var = r58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((wvb) g74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    o8 o8Var2 = r58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    r58Var2.x0(g74Var2, true);
                                    r58Var2.i0();
                                    o8 o8Var3 = r58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    r58Var2.x0(null, true);
                                    r58Var2.F0((mk6) g74Var2, new bh7(r58Var2, g74Var2, (byte) 5));
                                    o8 o8Var4 = r58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    r58Var2.x0(null, true);
                                    r58Var2.E0((id6) g74Var2);
                                    o8 o8Var5 = r58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (g74Var2 instanceof tdb) {
                                        ((tdb) g74Var2).r(true);
                                    } else if (g74Var2 instanceof uc9) {
                                        ((uc9) g74Var2).r(true);
                                    } else if (g74Var2 instanceof ny9) {
                                        ny9 ny9Var = (ny9) g74Var2;
                                        ny9Var.t0 = !ny9Var.t0;
                                        ny9Var.invalidate();
                                    } else {
                                        ((li8) g74Var2).r(true);
                                    }
                                    o8 o8Var6 = r58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    g74Var2.bringToFront();
                                    o8 o8Var7 = r58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m58 m58Var2 = r58Var2.s0;
                                    if (g74Var2 != null) {
                                        PointF K0 = r58Var2.K0(g74Var2);
                                        if (g74Var2 instanceof tdb) {
                                            g74 tdbVar = new tdb(r58Var2.getContext(), (tdb) g74Var2, K0);
                                            tdbVar.setDelegate(r58Var2);
                                            m58Var2.addView(tdbVar);
                                            r58Var2.W();
                                            wvbVar = tdbVar;
                                        } else if (g74Var2 instanceof wvb) {
                                            wvb wvbVar2 = new wvb(r58Var2.getContext(), (wvb) g74Var2, K0);
                                            wvbVar2.setDelegate(r58Var2);
                                            wvbVar2.setMaxWidth(r58Var2.s1 - bm.M(32.0f));
                                            m58Var2.addView(wvbVar2, h3f.c(-2.0f, -2));
                                            r58Var2.W();
                                            wvbVar = wvbVar2;
                                        }
                                        r58Var2.u0(wvbVar);
                                        r58Var2.x0(null, true);
                                        r58Var2.U(wvbVar);
                                    }
                                    o8 o8Var8 = r58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        r58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, h3f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = cyb.c6;
                    int u0 = cyb.u0(i5, dr5Var);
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
                    ezb.R(childAt, cyb.X(u0, i, i2, i3, i6), null, ezb.M(i5), dr5Var);
                }
                r58Var.j1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
