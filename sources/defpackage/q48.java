package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class q48 implements Runnable {
    public final byte a;
    public final o58 b;
    public final e74 c;

    public q48(o58 o58Var, e74 e74Var, byte b) {
        this.a = b;
        this.b = o58Var;
        this.c = e74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final e74 e74Var = this.c;
        final o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.v0(e74Var);
                return;
            default:
                j58 j58Var = o58Var.s0;
                z48 z48Var = o58Var.p1;
                br5 br5Var = o58Var.h1;
                LinearLayout linearLayout = new LinearLayout(o58Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = e74Var instanceof ha7;
                if (!z) {
                    TextView textView = new TextView(o58Var.getContext());
                    xyb.X(textView, vxb.y8, br5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(fi6.M0(2131747314, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pvb pvbVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            o58 o58Var2 = o58Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof ky9) {
                                        dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                        if (dlbVar != null) {
                                            dlbVar.B();
                                        }
                                    } else {
                                        o58Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = o58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = o58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    o58Var2.x0(e74Var2, true);
                                    o58Var2.i0();
                                    o8 o8Var3 = o58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    o58Var2.x0(null, true);
                                    o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = o58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    o58Var2.x0(null, true);
                                    o58Var2.E0((gd6) e74Var2);
                                    o8 o8Var5 = o58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof qdb) {
                                        ((qdb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof rc9) {
                                        ((rc9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof ky9) {
                                        ky9 ky9Var = (ky9) e74Var2;
                                        ky9Var.t0 = !ky9Var.t0;
                                        ky9Var.invalidate();
                                    } else {
                                        ((ii8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = o58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = o58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    j58 j58Var2 = o58Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = o58Var2.K0(e74Var2);
                                        if (e74Var2 instanceof qdb) {
                                            e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                            qdbVar.setDelegate(o58Var2);
                                            j58Var2.addView(qdbVar);
                                            o58Var2.W();
                                            pvbVar = qdbVar;
                                        } else if (e74Var2 instanceof pvb) {
                                            pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                            pvbVar2.setDelegate(o58Var2);
                                            pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                            j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                            o58Var2.W();
                                            pvbVar = pvbVar2;
                                        }
                                        o58Var2.u0(pvbVar);
                                        o58Var2.x0(null, true);
                                        o58Var2.U(pvbVar);
                                    }
                                    o8 o8Var8 = o58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, x2f.o(-2, 44));
                }
                if (e74Var instanceof pvb) {
                    TextView textView2 = new TextView(o58Var.getContext());
                    xyb.X(textView2, vxb.y8, br5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((z48Var.c() && !z48Var.d) || o58Var.Y1 > 0) {
                        textView2.setTag(3);
                        textView2.setText(fi6.M0(2131747077, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                pvb pvbVar;
                                byte b2 = r3;
                                e74 e74Var2 = e74Var;
                                o58 o58Var2 = o58Var;
                                switch (b2) {
                                    case 0:
                                        if (e74Var2 instanceof ky9) {
                                            dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                            if (dlbVar != null) {
                                                dlbVar.B();
                                            }
                                        } else {
                                            o58Var2.v0(e74Var2);
                                        }
                                        o8 o8Var = o58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        o8 o8Var2 = o58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        o58Var2.x0(e74Var2, true);
                                        o58Var2.i0();
                                        o8 o8Var3 = o58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        o58Var2.x0(null, true);
                                        o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                        o8 o8Var4 = o58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        o58Var2.x0(null, true);
                                        o58Var2.E0((gd6) e74Var2);
                                        o8 o8Var5 = o58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (e74Var2 instanceof qdb) {
                                            ((qdb) e74Var2).r(true);
                                        } else if (e74Var2 instanceof rc9) {
                                            ((rc9) e74Var2).r(true);
                                        } else if (e74Var2 instanceof ky9) {
                                            ky9 ky9Var = (ky9) e74Var2;
                                            ky9Var.t0 = !ky9Var.t0;
                                            ky9Var.invalidate();
                                        } else {
                                            ((ii8) e74Var2).r(true);
                                        }
                                        o8 o8Var6 = o58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        e74Var2.bringToFront();
                                        o8 o8Var7 = o58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        j58 j58Var2 = o58Var2.s0;
                                        if (e74Var2 != null) {
                                            PointF K0 = o58Var2.K0(e74Var2);
                                            if (e74Var2 instanceof qdb) {
                                                e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                                qdbVar.setDelegate(o58Var2);
                                                j58Var2.addView(qdbVar);
                                                o58Var2.W();
                                                pvbVar = qdbVar;
                                            } else if (e74Var2 instanceof pvb) {
                                                pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                                pvbVar2.setDelegate(o58Var2);
                                                pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                                j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                                o58Var2.W();
                                                pvbVar = pvbVar2;
                                            }
                                            o58Var2.u0(pvbVar);
                                            o58Var2.x0(null, true);
                                            o58Var2.U(pvbVar);
                                        }
                                        o8 o8Var8 = o58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(fi6.M0(2131747312, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                pvb pvbVar;
                                byte b2 = r3;
                                e74 e74Var2 = e74Var;
                                o58 o58Var2 = o58Var;
                                switch (b2) {
                                    case 0:
                                        if (e74Var2 instanceof ky9) {
                                            dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                            if (dlbVar != null) {
                                                dlbVar.B();
                                            }
                                        } else {
                                            o58Var2.v0(e74Var2);
                                        }
                                        o8 o8Var = o58Var2.i1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        o8 o8Var2 = o58Var2.i1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        o58Var2.x0(e74Var2, true);
                                        o58Var2.i0();
                                        o8 o8Var3 = o58Var2.i1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        o58Var2.x0(null, true);
                                        o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                        o8 o8Var4 = o58Var2.i1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        o58Var2.x0(null, true);
                                        o58Var2.E0((gd6) e74Var2);
                                        o8 o8Var5 = o58Var2.i1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (e74Var2 instanceof qdb) {
                                            ((qdb) e74Var2).r(true);
                                        } else if (e74Var2 instanceof rc9) {
                                            ((rc9) e74Var2).r(true);
                                        } else if (e74Var2 instanceof ky9) {
                                            ky9 ky9Var = (ky9) e74Var2;
                                            ky9Var.t0 = !ky9Var.t0;
                                            ky9Var.invalidate();
                                        } else {
                                            ((ii8) e74Var2).r(true);
                                        }
                                        o8 o8Var6 = o58Var2.i1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        e74Var2.bringToFront();
                                        o8 o8Var7 = o58Var2.i1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        j58 j58Var2 = o58Var2.s0;
                                        if (e74Var2 != null) {
                                            PointF K0 = o58Var2.K0(e74Var2);
                                            if (e74Var2 instanceof qdb) {
                                                e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                                qdbVar.setDelegate(o58Var2);
                                                j58Var2.addView(qdbVar);
                                                o58Var2.W();
                                                pvbVar = qdbVar;
                                            } else if (e74Var2 instanceof pvb) {
                                                pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                                pvbVar2.setDelegate(o58Var2);
                                                pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                                j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                                o58Var2.W();
                                                pvbVar = pvbVar2;
                                            }
                                            o58Var2.u0(pvbVar);
                                            o58Var2.x0(null, true);
                                            o58Var2.U(pvbVar);
                                        }
                                        o8 o8Var8 = o58Var2.i1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            o58Var2.i1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, x2f.o(-2, 44));
                } else if (e74Var instanceof kk6) {
                    TextView X = o58Var.X(1, fi6.M0(2131747312, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pvb pvbVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            o58 o58Var2 = o58Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof ky9) {
                                        dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                        if (dlbVar != null) {
                                            dlbVar.B();
                                        }
                                    } else {
                                        o58Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = o58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = o58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    o58Var2.x0(e74Var2, true);
                                    o58Var2.i0();
                                    o8 o8Var3 = o58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    o58Var2.x0(null, true);
                                    o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = o58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    o58Var2.x0(null, true);
                                    o58Var2.E0((gd6) e74Var2);
                                    o8 o8Var5 = o58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof qdb) {
                                        ((qdb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof rc9) {
                                        ((rc9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof ky9) {
                                        ky9 ky9Var = (ky9) e74Var2;
                                        ky9Var.t0 = !ky9Var.t0;
                                        ky9Var.invalidate();
                                    } else {
                                        ((ii8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = o58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = o58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    j58 j58Var2 = o58Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = o58Var2.K0(e74Var2);
                                        if (e74Var2 instanceof qdb) {
                                            e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                            qdbVar.setDelegate(o58Var2);
                                            j58Var2.addView(qdbVar);
                                            o58Var2.W();
                                            pvbVar = qdbVar;
                                        } else if (e74Var2 instanceof pvb) {
                                            pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                            pvbVar2.setDelegate(o58Var2);
                                            pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                            j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                            o58Var2.W();
                                            pvbVar = pvbVar2;
                                        }
                                        o58Var2.u0(pvbVar);
                                        o58Var2.x0(null, true);
                                        o58Var2.U(pvbVar);
                                    }
                                    o8 o8Var8 = o58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, x2f.o(-2, 44));
                } else if (e74Var instanceof gd6) {
                    TextView X2 = o58Var.X(1, fi6.M0(2131747312, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pvb pvbVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            o58 o58Var2 = o58Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof ky9) {
                                        dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                        if (dlbVar != null) {
                                            dlbVar.B();
                                        }
                                    } else {
                                        o58Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = o58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = o58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    o58Var2.x0(e74Var2, true);
                                    o58Var2.i0();
                                    o8 o8Var3 = o58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    o58Var2.x0(null, true);
                                    o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = o58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    o58Var2.x0(null, true);
                                    o58Var2.E0((gd6) e74Var2);
                                    o8 o8Var5 = o58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof qdb) {
                                        ((qdb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof rc9) {
                                        ((rc9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof ky9) {
                                        ky9 ky9Var = (ky9) e74Var2;
                                        ky9Var.t0 = !ky9Var.t0;
                                        ky9Var.invalidate();
                                    } else {
                                        ((ii8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = o58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = o58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    j58 j58Var2 = o58Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = o58Var2.K0(e74Var2);
                                        if (e74Var2 instanceof qdb) {
                                            e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                            qdbVar.setDelegate(o58Var2);
                                            j58Var2.addView(qdbVar);
                                            o58Var2.W();
                                            pvbVar = qdbVar;
                                        } else if (e74Var2 instanceof pvb) {
                                            pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                            pvbVar2.setDelegate(o58Var2);
                                            pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                            j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                            o58Var2.W();
                                            pvbVar = pvbVar2;
                                        }
                                        o58Var2.u0(pvbVar);
                                        o58Var2.x0(null, true);
                                        o58Var2.U(pvbVar);
                                    }
                                    o8 o8Var8 = o58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, x2f.o(-2, 44));
                }
                if ((e74Var instanceof qdb) || (e74Var instanceof ky9) || (e74Var instanceof ii8) || (e74Var instanceof rc9)) {
                    TextView X3 = o58Var.X(4, fi6.M0(2131750644, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pvb pvbVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            o58 o58Var2 = o58Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof ky9) {
                                        dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                        if (dlbVar != null) {
                                            dlbVar.B();
                                        }
                                    } else {
                                        o58Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = o58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = o58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    o58Var2.x0(e74Var2, true);
                                    o58Var2.i0();
                                    o8 o8Var3 = o58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    o58Var2.x0(null, true);
                                    o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = o58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    o58Var2.x0(null, true);
                                    o58Var2.E0((gd6) e74Var2);
                                    o8 o8Var5 = o58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof qdb) {
                                        ((qdb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof rc9) {
                                        ((rc9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof ky9) {
                                        ky9 ky9Var = (ky9) e74Var2;
                                        ky9Var.t0 = !ky9Var.t0;
                                        ky9Var.invalidate();
                                    } else {
                                        ((ii8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = o58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = o58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    j58 j58Var2 = o58Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = o58Var2.K0(e74Var2);
                                        if (e74Var2 instanceof qdb) {
                                            e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                            qdbVar.setDelegate(o58Var2);
                                            j58Var2.addView(qdbVar);
                                            o58Var2.W();
                                            pvbVar = qdbVar;
                                        } else if (e74Var2 instanceof pvb) {
                                            pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                            pvbVar2.setDelegate(o58Var2);
                                            pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                            j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                            o58Var2.W();
                                            pvbVar = pvbVar2;
                                        }
                                        o58Var2.u0(pvbVar);
                                        o58Var2.x0(null, true);
                                        o58Var2.U(pvbVar);
                                    }
                                    o8 o8Var8 = o58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, x2f.o(-2, 44));
                }
                boolean z2 = e74Var instanceof ii8;
                if (j58Var.indexOfChild(e74Var) != j58Var.getChildCount() - 1 && !(e74Var instanceof rc9)) {
                    TextView textView3 = new TextView(o58Var.getContext());
                    xyb.X(textView3, vxb.y8, br5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fi6.M0(2131747317, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pvb pvbVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            o58 o58Var2 = o58Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof ky9) {
                                        dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                        if (dlbVar != null) {
                                            dlbVar.B();
                                        }
                                    } else {
                                        o58Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = o58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = o58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    o58Var2.x0(e74Var2, true);
                                    o58Var2.i0();
                                    o8 o8Var3 = o58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    o58Var2.x0(null, true);
                                    o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = o58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    o58Var2.x0(null, true);
                                    o58Var2.E0((gd6) e74Var2);
                                    o8 o8Var5 = o58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof qdb) {
                                        ((qdb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof rc9) {
                                        ((rc9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof ky9) {
                                        ky9 ky9Var = (ky9) e74Var2;
                                        ky9Var.t0 = !ky9Var.t0;
                                        ky9Var.invalidate();
                                    } else {
                                        ((ii8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = o58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = o58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    j58 j58Var2 = o58Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = o58Var2.K0(e74Var2);
                                        if (e74Var2 instanceof qdb) {
                                            e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                            qdbVar.setDelegate(o58Var2);
                                            j58Var2.addView(qdbVar);
                                            o58Var2.W();
                                            pvbVar = qdbVar;
                                        } else if (e74Var2 instanceof pvb) {
                                            pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                            pvbVar2.setDelegate(o58Var2);
                                            pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                            j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                            o58Var2.W();
                                            pvbVar = pvbVar2;
                                        }
                                        o58Var2.u0(pvbVar);
                                        o58Var2.x0(null, true);
                                        o58Var2.U(pvbVar);
                                    }
                                    o8 o8Var8 = o58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, x2f.o(-2, 44));
                } else if (!(e74Var instanceof yd1) && !z2 && !z && !(e74Var instanceof ky9) && !(e74Var instanceof kk6) && !(e74Var instanceof n7d) && !(e74Var instanceof gd6) && !(e74Var instanceof rc9)) {
                    TextView textView4 = new TextView(o58Var.getContext());
                    xyb.X(textView4, vxb.y8, br5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fi6.M0(2131747313, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pvb pvbVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            o58 o58Var2 = o58Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof ky9) {
                                        dlb dlbVar = ((rkb) o58Var2).f2.d1;
                                        if (dlbVar != null) {
                                            dlbVar.B();
                                        }
                                    } else {
                                        o58Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = o58Var2.i1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pvb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = o58Var2.i1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    o58Var2.x0(e74Var2, true);
                                    o58Var2.i0();
                                    o8 o8Var3 = o58Var2.i1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    o58Var2.x0(null, true);
                                    o58Var2.F0((kk6) e74Var2, new yg7(o58Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = o58Var2.i1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    o58Var2.x0(null, true);
                                    o58Var2.E0((gd6) e74Var2);
                                    o8 o8Var5 = o58Var2.i1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof qdb) {
                                        ((qdb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof rc9) {
                                        ((rc9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof ky9) {
                                        ky9 ky9Var = (ky9) e74Var2;
                                        ky9Var.t0 = !ky9Var.t0;
                                        ky9Var.invalidate();
                                    } else {
                                        ((ii8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = o58Var2.i1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = o58Var2.i1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    j58 j58Var2 = o58Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = o58Var2.K0(e74Var2);
                                        if (e74Var2 instanceof qdb) {
                                            e74 qdbVar = new qdb(o58Var2.getContext(), (qdb) e74Var2, K0);
                                            qdbVar.setDelegate(o58Var2);
                                            j58Var2.addView(qdbVar);
                                            o58Var2.W();
                                            pvbVar = qdbVar;
                                        } else if (e74Var2 instanceof pvb) {
                                            pvb pvbVar2 = new pvb(o58Var2.getContext(), (pvb) e74Var2, K0);
                                            pvbVar2.setDelegate(o58Var2);
                                            pvbVar2.setMaxWidth(o58Var2.s1 - bm.M(32.0f));
                                            j58Var2.addView(pvbVar2, x2f.c(-2.0f, -2));
                                            o58Var2.W();
                                            pvbVar = pvbVar2;
                                        }
                                        o58Var2.u0(pvbVar);
                                        o58Var2.x0(null, true);
                                        o58Var2.U(pvbVar);
                                    }
                                    o8 o8Var8 = o58Var2.i1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        o58Var2.i1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, x2f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = vxb.c6;
                    int u0 = vxb.u0(i5, br5Var);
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
                    xyb.R(childAt, vxb.X(u0, i, i2, i3, i6), null, xyb.M(i5), br5Var);
                }
                o58Var.j1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
