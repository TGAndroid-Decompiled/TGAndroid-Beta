package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class i28 implements Runnable {
    public final byte a;
    public final g38 b;
    public final p54 c;

    public i28(g38 g38Var, p54 p54Var, byte b) {
        this.a = b;
        this.b = g38Var;
        this.c = p54Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final p54 p54Var = this.c;
        final g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.v0(p54Var);
                return;
            default:
                c38 c38Var = g38Var.v0;
                s28 s28Var = g38Var.u1;
                do5 do5Var = g38Var.m1;
                LinearLayout linearLayout = new LinearLayout(g38Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = p54Var instanceof l77;
                if (!z) {
                    TextView textView = new TextView(g38Var.getContext());
                    bwe.X(textView, ave.y8, do5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(pm.o());
                    textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(rf6.M0(2131747204, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            rse rseVar;
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b2) {
                                case 0:
                                    if (p54Var2 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var2);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    g38Var2.x0(p54Var2, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var2);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (p54Var2 instanceof p6b) {
                                        ((p6b) p54Var2).r(true);
                                    } else if (p54Var2 instanceof o89) {
                                        ((o89) p54Var2).r(true);
                                    } else if (p54Var2 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var2;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var2).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    p54Var2.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var2 != null) {
                                        PointF K0 = g38Var2.K0(p54Var2);
                                        if (p54Var2 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            rseVar = p6bVar;
                                        } else if (p54Var2 instanceof rse) {
                                            rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                            rseVar2.setDelegate(g38Var2);
                                            rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            rseVar = rseVar2;
                                        }
                                        g38Var2.u0(rseVar);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(rseVar);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, g2i.o(-2, 44));
                }
                if (p54Var instanceof rse) {
                    TextView textView2 = new TextView(g38Var.getContext());
                    bwe.X(textView2, ave.y8, do5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(pm.o());
                    textView2.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((s28Var.c() && !s28Var.d) || g38Var.d2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(rf6.M0(2131746967, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                rse rseVar;
                                byte b2 = r3;
                                p54 p54Var2 = p54Var;
                                g38 g38Var2 = g38Var;
                                switch (b2) {
                                    case 0:
                                        if (p54Var2 instanceof wt9) {
                                            eeb eebVar = ((sdb) g38Var2).k2.g1;
                                            if (eebVar != null) {
                                                eebVar.B();
                                            }
                                        } else {
                                            g38Var2.v0(p54Var2);
                                        }
                                        o8 o8Var = g38Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        o8 o8Var2 = g38Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        g38Var2.x0(p54Var2, true);
                                        g38Var2.i0();
                                        o8 o8Var3 = g38Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        g38Var2.x0(null, true);
                                        g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                        o8 o8Var4 = g38Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        g38Var2.x0(null, true);
                                        g38Var2.E0((da6) p54Var2);
                                        o8 o8Var5 = g38Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (p54Var2 instanceof p6b) {
                                            ((p6b) p54Var2).r(true);
                                        } else if (p54Var2 instanceof o89) {
                                            ((o89) p54Var2).r(true);
                                        } else if (p54Var2 instanceof wt9) {
                                            wt9 wt9Var = (wt9) p54Var2;
                                            wt9Var.w0 = !wt9Var.w0;
                                            wt9Var.invalidate();
                                        } else {
                                            ((bf8) p54Var2).r(true);
                                        }
                                        o8 o8Var6 = g38Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        p54Var2.bringToFront();
                                        o8 o8Var7 = g38Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        c38 c38Var2 = g38Var2.v0;
                                        if (p54Var2 != null) {
                                            PointF K0 = g38Var2.K0(p54Var2);
                                            if (p54Var2 instanceof p6b) {
                                                p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                                p6bVar.setDelegate(g38Var2);
                                                c38Var2.addView(p6bVar);
                                                g38Var2.W();
                                                rseVar = p6bVar;
                                            } else if (p54Var2 instanceof rse) {
                                                rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                                rseVar2.setDelegate(g38Var2);
                                                rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                                c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                                g38Var2.W();
                                                rseVar = rseVar2;
                                            }
                                            g38Var2.u0(rseVar);
                                            g38Var2.x0(null, true);
                                            g38Var2.U(rseVar);
                                        }
                                        o8 o8Var8 = g38Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(rf6.M0(2131747202, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                rse rseVar;
                                byte b2 = r3;
                                p54 p54Var2 = p54Var;
                                g38 g38Var2 = g38Var;
                                switch (b2) {
                                    case 0:
                                        if (p54Var2 instanceof wt9) {
                                            eeb eebVar = ((sdb) g38Var2).k2.g1;
                                            if (eebVar != null) {
                                                eebVar.B();
                                            }
                                        } else {
                                            g38Var2.v0(p54Var2);
                                        }
                                        o8 o8Var = g38Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        o8 o8Var2 = g38Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        g38Var2.x0(p54Var2, true);
                                        g38Var2.i0();
                                        o8 o8Var3 = g38Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        g38Var2.x0(null, true);
                                        g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                        o8 o8Var4 = g38Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        g38Var2.x0(null, true);
                                        g38Var2.E0((da6) p54Var2);
                                        o8 o8Var5 = g38Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (p54Var2 instanceof p6b) {
                                            ((p6b) p54Var2).r(true);
                                        } else if (p54Var2 instanceof o89) {
                                            ((o89) p54Var2).r(true);
                                        } else if (p54Var2 instanceof wt9) {
                                            wt9 wt9Var = (wt9) p54Var2;
                                            wt9Var.w0 = !wt9Var.w0;
                                            wt9Var.invalidate();
                                        } else {
                                            ((bf8) p54Var2).r(true);
                                        }
                                        o8 o8Var6 = g38Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        p54Var2.bringToFront();
                                        o8 o8Var7 = g38Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        c38 c38Var2 = g38Var2.v0;
                                        if (p54Var2 != null) {
                                            PointF K0 = g38Var2.K0(p54Var2);
                                            if (p54Var2 instanceof p6b) {
                                                p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                                p6bVar.setDelegate(g38Var2);
                                                c38Var2.addView(p6bVar);
                                                g38Var2.W();
                                                rseVar = p6bVar;
                                            } else if (p54Var2 instanceof rse) {
                                                rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                                rseVar2.setDelegate(g38Var2);
                                                rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                                c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                                g38Var2.W();
                                                rseVar = rseVar2;
                                            }
                                            g38Var2.u0(rseVar);
                                            g38Var2.x0(null, true);
                                            g38Var2.U(rseVar);
                                        }
                                        o8 o8Var8 = g38Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            g38Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, g2i.o(-2, 44));
                } else if (p54Var instanceof th6) {
                    TextView X = g38Var.X(1, rf6.M0(2131747202, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            rse rseVar;
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b2) {
                                case 0:
                                    if (p54Var2 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var2);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    g38Var2.x0(p54Var2, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var2);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (p54Var2 instanceof p6b) {
                                        ((p6b) p54Var2).r(true);
                                    } else if (p54Var2 instanceof o89) {
                                        ((o89) p54Var2).r(true);
                                    } else if (p54Var2 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var2;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var2).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    p54Var2.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var2 != null) {
                                        PointF K0 = g38Var2.K0(p54Var2);
                                        if (p54Var2 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            rseVar = p6bVar;
                                        } else if (p54Var2 instanceof rse) {
                                            rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                            rseVar2.setDelegate(g38Var2);
                                            rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            rseVar = rseVar2;
                                        }
                                        g38Var2.u0(rseVar);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(rseVar);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, g2i.o(-2, 44));
                } else if (p54Var instanceof da6) {
                    TextView X2 = g38Var.X(1, rf6.M0(2131747202, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            rse rseVar;
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b2) {
                                case 0:
                                    if (p54Var2 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var2);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    g38Var2.x0(p54Var2, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var2);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (p54Var2 instanceof p6b) {
                                        ((p6b) p54Var2).r(true);
                                    } else if (p54Var2 instanceof o89) {
                                        ((o89) p54Var2).r(true);
                                    } else if (p54Var2 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var2;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var2).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    p54Var2.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var2 != null) {
                                        PointF K0 = g38Var2.K0(p54Var2);
                                        if (p54Var2 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            rseVar = p6bVar;
                                        } else if (p54Var2 instanceof rse) {
                                            rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                            rseVar2.setDelegate(g38Var2);
                                            rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            rseVar = rseVar2;
                                        }
                                        g38Var2.u0(rseVar);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(rseVar);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, g2i.o(-2, 44));
                }
                if ((p54Var instanceof p6b) || (p54Var instanceof wt9) || (p54Var instanceof bf8) || (p54Var instanceof o89)) {
                    TextView X3 = g38Var.X(4, rf6.M0(2131750608, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            rse rseVar;
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b2) {
                                case 0:
                                    if (p54Var2 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var2);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    g38Var2.x0(p54Var2, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var2);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (p54Var2 instanceof p6b) {
                                        ((p6b) p54Var2).r(true);
                                    } else if (p54Var2 instanceof o89) {
                                        ((o89) p54Var2).r(true);
                                    } else if (p54Var2 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var2;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var2).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    p54Var2.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var2 != null) {
                                        PointF K0 = g38Var2.K0(p54Var2);
                                        if (p54Var2 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            rseVar = p6bVar;
                                        } else if (p54Var2 instanceof rse) {
                                            rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                            rseVar2.setDelegate(g38Var2);
                                            rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            rseVar = rseVar2;
                                        }
                                        g38Var2.u0(rseVar);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(rseVar);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, g2i.o(-2, 44));
                }
                boolean z2 = p54Var instanceof bf8;
                if (c38Var.indexOfChild(p54Var) != c38Var.getChildCount() - 1 && !(p54Var instanceof o89)) {
                    TextView textView3 = new TextView(g38Var.getContext());
                    bwe.X(textView3, ave.y8, do5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(pm.o());
                    textView3.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(rf6.M0(2131747207, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            rse rseVar;
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b2) {
                                case 0:
                                    if (p54Var2 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var2);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    g38Var2.x0(p54Var2, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var2);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (p54Var2 instanceof p6b) {
                                        ((p6b) p54Var2).r(true);
                                    } else if (p54Var2 instanceof o89) {
                                        ((o89) p54Var2).r(true);
                                    } else if (p54Var2 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var2;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var2).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    p54Var2.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var2 != null) {
                                        PointF K0 = g38Var2.K0(p54Var2);
                                        if (p54Var2 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            rseVar = p6bVar;
                                        } else if (p54Var2 instanceof rse) {
                                            rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                            rseVar2.setDelegate(g38Var2);
                                            rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            rseVar = rseVar2;
                                        }
                                        g38Var2.u0(rseVar);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(rseVar);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, g2i.o(-2, 44));
                } else if (!(p54Var instanceof md1) && !z2 && !z && !(p54Var instanceof wt9) && !(p54Var instanceof th6) && !(p54Var instanceof c6g) && !(p54Var instanceof da6) && !(p54Var instanceof o89)) {
                    TextView textView4 = new TextView(g38Var.getContext());
                    bwe.X(textView4, ave.y8, do5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(pm.o());
                    textView4.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(rf6.M0(2131747203, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            rse rseVar;
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            g38 g38Var2 = g38Var;
                            switch (b2) {
                                case 0:
                                    if (p54Var2 instanceof wt9) {
                                        eeb eebVar = ((sdb) g38Var2).k2.g1;
                                        if (eebVar != null) {
                                            eebVar.B();
                                        }
                                    } else {
                                        g38Var2.v0(p54Var2);
                                    }
                                    o8 o8Var = g38Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((rse) p54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    o8 o8Var2 = g38Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    g38Var2.x0(p54Var2, true);
                                    g38Var2.i0();
                                    o8 o8Var3 = g38Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    g38Var2.x0(null, true);
                                    g38Var2.F0((th6) p54Var2, new cd7(g38Var2, p54Var2, (byte) 7));
                                    o8 o8Var4 = g38Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    g38Var2.x0(null, true);
                                    g38Var2.E0((da6) p54Var2);
                                    o8 o8Var5 = g38Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (p54Var2 instanceof p6b) {
                                        ((p6b) p54Var2).r(true);
                                    } else if (p54Var2 instanceof o89) {
                                        ((o89) p54Var2).r(true);
                                    } else if (p54Var2 instanceof wt9) {
                                        wt9 wt9Var = (wt9) p54Var2;
                                        wt9Var.w0 = !wt9Var.w0;
                                        wt9Var.invalidate();
                                    } else {
                                        ((bf8) p54Var2).r(true);
                                    }
                                    o8 o8Var6 = g38Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    p54Var2.bringToFront();
                                    o8 o8Var7 = g38Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c38 c38Var2 = g38Var2.v0;
                                    if (p54Var2 != null) {
                                        PointF K0 = g38Var2.K0(p54Var2);
                                        if (p54Var2 instanceof p6b) {
                                            p54 p6bVar = new p6b(g38Var2.getContext(), (p6b) p54Var2, K0);
                                            p6bVar.setDelegate(g38Var2);
                                            c38Var2.addView(p6bVar);
                                            g38Var2.W();
                                            rseVar = p6bVar;
                                        } else if (p54Var2 instanceof rse) {
                                            rse rseVar2 = new rse(g38Var2.getContext(), (rse) p54Var2, K0);
                                            rseVar2.setDelegate(g38Var2);
                                            rseVar2.setMaxWidth(g38Var2.x1 - pm.M(32.0f));
                                            c38Var2.addView(rseVar2, g2i.c(-2.0f, -2));
                                            g38Var2.W();
                                            rseVar = rseVar2;
                                        }
                                        g38Var2.u0(rseVar);
                                        g38Var2.x0(null, true);
                                        g38Var2.U(rseVar);
                                    }
                                    o8 o8Var8 = g38Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        g38Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, g2i.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = ave.c6;
                    int u0 = ave.u0(i5, do5Var);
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
                    bwe.R(childAt, ave.Y(u0, i, i2, i3, i6), null, bwe.M(i5), do5Var);
                }
                g38Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
