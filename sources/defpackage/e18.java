package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e18 implements Runnable {
    public final byte a;
    public final c28 b;
    public final j64 c;

    public e18(c28 c28Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = j64Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final j64 j64Var = this.c;
        final c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.D0(j64Var);
                return;
            default:
                x18 x18Var = c28Var.L0;
                n18 n18Var = c28Var.I1;
                po5 po5Var = c28Var.A1;
                LinearLayout linearLayout = new LinearLayout(c28Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = j64Var instanceof d87;
                if (!z) {
                    TextView textView = new TextView(c28Var.getContext());
                    vub.X(textView, xtb.E8, po5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(ol.o());
                    textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(pf6.M0(2131747386, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            qrb qrbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    c28Var2.E0(j64Var2, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var2);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof q9b) {
                                        ((q9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof c99) {
                                        ((c99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var2;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = c28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            qrbVar = q9bVar;
                                        } else if (j64Var2 instanceof qrb) {
                                            qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                            qrbVar2.setDelegate(c28Var2);
                                            qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            qrbVar = qrbVar2;
                                        }
                                        c28Var2.C0(qrbVar);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(qrbVar);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, tye.o(-2, 44));
                }
                if (j64Var instanceof qrb) {
                    TextView textView2 = new TextView(c28Var.getContext());
                    vub.X(textView2, xtb.E8, po5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(ol.o());
                    textView2.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((n18Var.c() && !n18Var.d) || c28Var.r2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(pf6.M0(2131747149, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                qrb qrbVar;
                                byte b2 = r3;
                                j64 j64Var2 = j64Var;
                                c28 c28Var2 = c28Var;
                                switch (b2) {
                                    case 0:
                                        if (j64Var2 instanceof zu9) {
                                            ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                            if (ehbVar != null) {
                                                ehbVar.B();
                                            }
                                        } else {
                                            c28Var2.D0(j64Var2);
                                        }
                                        m8 m8Var = c28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        m8 m8Var2 = c28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        c28Var2.E0(j64Var2, true);
                                        c28Var2.q0();
                                        m8 m8Var3 = c28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        c28Var2.E0(null, true);
                                        c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                        m8 m8Var4 = c28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        c28Var2.E0(null, true);
                                        c28Var2.L0((qa6) j64Var2);
                                        m8 m8Var5 = c28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (j64Var2 instanceof q9b) {
                                            ((q9b) j64Var2).r(true);
                                        } else if (j64Var2 instanceof c99) {
                                            ((c99) j64Var2).r(true);
                                        } else if (j64Var2 instanceof zu9) {
                                            zu9 zu9Var = (zu9) j64Var2;
                                            zu9Var.t0 = !zu9Var.t0;
                                            zu9Var.invalidate();
                                        } else {
                                            ((we8) j64Var2).r(true);
                                        }
                                        m8 m8Var6 = c28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        j64Var2.bringToFront();
                                        m8 m8Var7 = c28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        x18 x18Var2 = c28Var2.L0;
                                        if (j64Var2 != null) {
                                            PointF R0 = c28Var2.R0(j64Var2);
                                            if (j64Var2 instanceof q9b) {
                                                j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                                q9bVar.setDelegate(c28Var2);
                                                x18Var2.addView(q9bVar);
                                                c28Var2.e0();
                                                qrbVar = q9bVar;
                                            } else if (j64Var2 instanceof qrb) {
                                                qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                                qrbVar2.setDelegate(c28Var2);
                                                qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                                x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                                c28Var2.e0();
                                                qrbVar = qrbVar2;
                                            }
                                            c28Var2.C0(qrbVar);
                                            c28Var2.E0(null, true);
                                            c28Var2.c0(qrbVar);
                                        }
                                        m8 m8Var8 = c28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(pf6.M0(2131747384, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                qrb qrbVar;
                                byte b2 = r3;
                                j64 j64Var2 = j64Var;
                                c28 c28Var2 = c28Var;
                                switch (b2) {
                                    case 0:
                                        if (j64Var2 instanceof zu9) {
                                            ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                            if (ehbVar != null) {
                                                ehbVar.B();
                                            }
                                        } else {
                                            c28Var2.D0(j64Var2);
                                        }
                                        m8 m8Var = c28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        m8 m8Var2 = c28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        c28Var2.E0(j64Var2, true);
                                        c28Var2.q0();
                                        m8 m8Var3 = c28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        c28Var2.E0(null, true);
                                        c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                        m8 m8Var4 = c28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        c28Var2.E0(null, true);
                                        c28Var2.L0((qa6) j64Var2);
                                        m8 m8Var5 = c28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (j64Var2 instanceof q9b) {
                                            ((q9b) j64Var2).r(true);
                                        } else if (j64Var2 instanceof c99) {
                                            ((c99) j64Var2).r(true);
                                        } else if (j64Var2 instanceof zu9) {
                                            zu9 zu9Var = (zu9) j64Var2;
                                            zu9Var.t0 = !zu9Var.t0;
                                            zu9Var.invalidate();
                                        } else {
                                            ((we8) j64Var2).r(true);
                                        }
                                        m8 m8Var6 = c28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        j64Var2.bringToFront();
                                        m8 m8Var7 = c28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        x18 x18Var2 = c28Var2.L0;
                                        if (j64Var2 != null) {
                                            PointF R0 = c28Var2.R0(j64Var2);
                                            if (j64Var2 instanceof q9b) {
                                                j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                                q9bVar.setDelegate(c28Var2);
                                                x18Var2.addView(q9bVar);
                                                c28Var2.e0();
                                                qrbVar = q9bVar;
                                            } else if (j64Var2 instanceof qrb) {
                                                qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                                qrbVar2.setDelegate(c28Var2);
                                                qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                                x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                                c28Var2.e0();
                                                qrbVar = qrbVar2;
                                            }
                                            c28Var2.C0(qrbVar);
                                            c28Var2.E0(null, true);
                                            c28Var2.c0(qrbVar);
                                        }
                                        m8 m8Var8 = c28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            c28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, tye.o(-2, 44));
                } else if (j64Var instanceof uh6) {
                    TextView f0 = c28Var.f0(1, pf6.M0(2131747384, null));
                    f0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            qrb qrbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    c28Var2.E0(j64Var2, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var2);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof q9b) {
                                        ((q9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof c99) {
                                        ((c99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var2;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = c28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            qrbVar = q9bVar;
                                        } else if (j64Var2 instanceof qrb) {
                                            qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                            qrbVar2.setDelegate(c28Var2);
                                            qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            qrbVar = qrbVar2;
                                        }
                                        c28Var2.C0(qrbVar);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(qrbVar);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f0, tye.o(-2, 44));
                } else if (j64Var instanceof qa6) {
                    TextView f02 = c28Var.f0(1, pf6.M0(2131747384, null));
                    f02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            qrb qrbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    c28Var2.E0(j64Var2, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var2);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof q9b) {
                                        ((q9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof c99) {
                                        ((c99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var2;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = c28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            qrbVar = q9bVar;
                                        } else if (j64Var2 instanceof qrb) {
                                            qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                            qrbVar2.setDelegate(c28Var2);
                                            qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            qrbVar = qrbVar2;
                                        }
                                        c28Var2.C0(qrbVar);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(qrbVar);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f02, tye.o(-2, 44));
                }
                if ((j64Var instanceof q9b) || (j64Var instanceof zu9) || (j64Var instanceof we8) || (j64Var instanceof c99)) {
                    TextView f03 = c28Var.f0(4, pf6.M0(2131750642, null));
                    f03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            qrb qrbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    c28Var2.E0(j64Var2, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var2);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof q9b) {
                                        ((q9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof c99) {
                                        ((c99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var2;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = c28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            qrbVar = q9bVar;
                                        } else if (j64Var2 instanceof qrb) {
                                            qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                            qrbVar2.setDelegate(c28Var2);
                                            qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            qrbVar = qrbVar2;
                                        }
                                        c28Var2.C0(qrbVar);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(qrbVar);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f03, tye.o(-2, 44));
                }
                boolean z2 = j64Var instanceof we8;
                if (x18Var.indexOfChild(j64Var) != x18Var.getChildCount() - 1 && !(j64Var instanceof c99)) {
                    TextView textView3 = new TextView(c28Var.getContext());
                    vub.X(textView3, xtb.E8, po5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(ol.o());
                    textView3.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(pf6.M0(2131747389, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            qrb qrbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    c28Var2.E0(j64Var2, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var2);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof q9b) {
                                        ((q9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof c99) {
                                        ((c99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var2;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = c28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            qrbVar = q9bVar;
                                        } else if (j64Var2 instanceof qrb) {
                                            qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                            qrbVar2.setDelegate(c28Var2);
                                            qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            qrbVar = qrbVar2;
                                        }
                                        c28Var2.C0(qrbVar);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(qrbVar);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, tye.o(-2, 44));
                } else if (!(j64Var instanceof kd1) && !z2 && !z && !(j64Var instanceof zu9) && !(j64Var instanceof uh6) && !(j64Var instanceof m3d) && !(j64Var instanceof qa6) && !(j64Var instanceof c99)) {
                    TextView textView4 = new TextView(c28Var.getContext());
                    vub.X(textView4, xtb.E8, po5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(ol.o());
                    textView4.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(pf6.M0(2131747385, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            qrb qrbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            c28 c28Var2 = c28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof zu9) {
                                        ehb ehbVar = ((sgb) c28Var2).y2.d1;
                                        if (ehbVar != null) {
                                            ehbVar.B();
                                        }
                                    } else {
                                        c28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = c28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((qrb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    m8 m8Var2 = c28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    c28Var2.E0(j64Var2, true);
                                    c28Var2.q0();
                                    m8 m8Var3 = c28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    c28Var2.E0(null, true);
                                    c28Var2.M0((uh6) j64Var2, new me7(c28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = c28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    c28Var2.E0(null, true);
                                    c28Var2.L0((qa6) j64Var2);
                                    m8 m8Var5 = c28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof q9b) {
                                        ((q9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof c99) {
                                        ((c99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof zu9) {
                                        zu9 zu9Var = (zu9) j64Var2;
                                        zu9Var.t0 = !zu9Var.t0;
                                        zu9Var.invalidate();
                                    } else {
                                        ((we8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = c28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = c28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    x18 x18Var2 = c28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = c28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof q9b) {
                                            j64 q9bVar = new q9b(c28Var2.getContext(), (q9b) j64Var2, R0);
                                            q9bVar.setDelegate(c28Var2);
                                            x18Var2.addView(q9bVar);
                                            c28Var2.e0();
                                            qrbVar = q9bVar;
                                        } else if (j64Var2 instanceof qrb) {
                                            qrb qrbVar2 = new qrb(c28Var2.getContext(), (qrb) j64Var2, R0);
                                            qrbVar2.setDelegate(c28Var2);
                                            qrbVar2.setMaxWidth(c28Var2.L1 - ol.M(32.0f));
                                            x18Var2.addView(qrbVar2, tye.c(-2.0f, -2));
                                            c28Var2.e0();
                                            qrbVar = qrbVar2;
                                        }
                                        c28Var2.C0(qrbVar);
                                        c28Var2.E0(null, true);
                                        c28Var2.c0(qrbVar);
                                    }
                                    m8 m8Var8 = c28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        c28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, tye.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = xtb.i6;
                    int v0 = xtb.v0(i5, po5Var);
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
                    vub.R(childAt, xtb.a0(v0, i, i2, i3, i6), null, vub.M(i5), po5Var);
                }
                c28Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
