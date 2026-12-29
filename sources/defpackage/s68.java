package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class s68 implements Runnable {
    public final byte a;
    public final q78 b;
    public final o74 c;

    public s68(q78 q78Var, o74 o74Var, byte b) {
        this.a = b;
        this.b = q78Var;
        this.c = o74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final o74 o74Var = this.c;
        final q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.v0(o74Var);
                return;
            default:
                m78 m78Var = q78Var.v0;
                c78 c78Var = q78Var.u1;
                jr5 jr5Var = q78Var.m1;
                LinearLayout linearLayout = new LinearLayout(q78Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = o74Var instanceof nb7;
                if (!z) {
                    TextView textView = new TextView(q78Var.getContext());
                    ane.X(textView, yle.y8, jr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(nm.o());
                    textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(fj6.M0(2131747204, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pje pjeVar;
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b2) {
                                case 0:
                                    if (o74Var2 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var2);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q78Var2.x0(o74Var2, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var2);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o74Var2 instanceof qdb) {
                                        ((qdb) o74Var2).r(true);
                                    } else if (o74Var2 instanceof zd9) {
                                        ((zd9) o74Var2).r(true);
                                    } else if (o74Var2 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var2;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var2).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o74Var2.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var2 != null) {
                                        PointF K0 = q78Var2.K0(o74Var2);
                                        if (o74Var2 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            pjeVar = qdbVar;
                                        } else if (o74Var2 instanceof pje) {
                                            pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                            pjeVar2.setDelegate(q78Var2);
                                            pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            pjeVar = pjeVar2;
                                        }
                                        q78Var2.u0(pjeVar);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(pjeVar);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, euh.o(-2, 44));
                }
                if (o74Var instanceof pje) {
                    TextView textView2 = new TextView(q78Var.getContext());
                    ane.X(textView2, yle.y8, jr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(nm.o());
                    textView2.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((c78Var.c() && !c78Var.d) || q78Var.d2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(fj6.M0(2131746967, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                pje pjeVar;
                                byte b2 = r3;
                                o74 o74Var2 = o74Var;
                                q78 q78Var2 = q78Var;
                                switch (b2) {
                                    case 0:
                                        if (o74Var2 instanceof uz9) {
                                            ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                            if (ilbVar != null) {
                                                ilbVar.B();
                                            }
                                        } else {
                                            q78Var2.v0(o74Var2);
                                        }
                                        m8 m8Var = q78Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        m8 m8Var2 = q78Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        q78Var2.x0(o74Var2, true);
                                        q78Var2.i0();
                                        m8 m8Var3 = q78Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        q78Var2.x0(null, true);
                                        q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                        m8 m8Var4 = q78Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        q78Var2.x0(null, true);
                                        q78Var2.E0((rd6) o74Var2);
                                        m8 m8Var5 = q78Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (o74Var2 instanceof qdb) {
                                            ((qdb) o74Var2).r(true);
                                        } else if (o74Var2 instanceof zd9) {
                                            ((zd9) o74Var2).r(true);
                                        } else if (o74Var2 instanceof uz9) {
                                            uz9 uz9Var = (uz9) o74Var2;
                                            uz9Var.w0 = !uz9Var.w0;
                                            uz9Var.invalidate();
                                        } else {
                                            ((wj8) o74Var2).r(true);
                                        }
                                        m8 m8Var6 = q78Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        o74Var2.bringToFront();
                                        m8 m8Var7 = q78Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        m78 m78Var2 = q78Var2.v0;
                                        if (o74Var2 != null) {
                                            PointF K0 = q78Var2.K0(o74Var2);
                                            if (o74Var2 instanceof qdb) {
                                                o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                                qdbVar.setDelegate(q78Var2);
                                                m78Var2.addView(qdbVar);
                                                q78Var2.W();
                                                pjeVar = qdbVar;
                                            } else if (o74Var2 instanceof pje) {
                                                pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                                pjeVar2.setDelegate(q78Var2);
                                                pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                                m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                                q78Var2.W();
                                                pjeVar = pjeVar2;
                                            }
                                            q78Var2.u0(pjeVar);
                                            q78Var2.x0(null, true);
                                            q78Var2.U(pjeVar);
                                        }
                                        m8 m8Var8 = q78Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(fj6.M0(2131747202, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                pje pjeVar;
                                byte b2 = r3;
                                o74 o74Var2 = o74Var;
                                q78 q78Var2 = q78Var;
                                switch (b2) {
                                    case 0:
                                        if (o74Var2 instanceof uz9) {
                                            ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                            if (ilbVar != null) {
                                                ilbVar.B();
                                            }
                                        } else {
                                            q78Var2.v0(o74Var2);
                                        }
                                        m8 m8Var = q78Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        m8 m8Var2 = q78Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        q78Var2.x0(o74Var2, true);
                                        q78Var2.i0();
                                        m8 m8Var3 = q78Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        q78Var2.x0(null, true);
                                        q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                        m8 m8Var4 = q78Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        q78Var2.x0(null, true);
                                        q78Var2.E0((rd6) o74Var2);
                                        m8 m8Var5 = q78Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (o74Var2 instanceof qdb) {
                                            ((qdb) o74Var2).r(true);
                                        } else if (o74Var2 instanceof zd9) {
                                            ((zd9) o74Var2).r(true);
                                        } else if (o74Var2 instanceof uz9) {
                                            uz9 uz9Var = (uz9) o74Var2;
                                            uz9Var.w0 = !uz9Var.w0;
                                            uz9Var.invalidate();
                                        } else {
                                            ((wj8) o74Var2).r(true);
                                        }
                                        m8 m8Var6 = q78Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        o74Var2.bringToFront();
                                        m8 m8Var7 = q78Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        m78 m78Var2 = q78Var2.v0;
                                        if (o74Var2 != null) {
                                            PointF K0 = q78Var2.K0(o74Var2);
                                            if (o74Var2 instanceof qdb) {
                                                o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                                qdbVar.setDelegate(q78Var2);
                                                m78Var2.addView(qdbVar);
                                                q78Var2.W();
                                                pjeVar = qdbVar;
                                            } else if (o74Var2 instanceof pje) {
                                                pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                                pjeVar2.setDelegate(q78Var2);
                                                pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                                m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                                q78Var2.W();
                                                pjeVar = pjeVar2;
                                            }
                                            q78Var2.u0(pjeVar);
                                            q78Var2.x0(null, true);
                                            q78Var2.U(pjeVar);
                                        }
                                        m8 m8Var8 = q78Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            q78Var2.n1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, euh.o(-2, 44));
                } else if (o74Var instanceof kl6) {
                    TextView X = q78Var.X(1, fj6.M0(2131747202, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pje pjeVar;
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b2) {
                                case 0:
                                    if (o74Var2 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var2);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q78Var2.x0(o74Var2, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var2);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o74Var2 instanceof qdb) {
                                        ((qdb) o74Var2).r(true);
                                    } else if (o74Var2 instanceof zd9) {
                                        ((zd9) o74Var2).r(true);
                                    } else if (o74Var2 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var2;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var2).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o74Var2.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var2 != null) {
                                        PointF K0 = q78Var2.K0(o74Var2);
                                        if (o74Var2 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            pjeVar = qdbVar;
                                        } else if (o74Var2 instanceof pje) {
                                            pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                            pjeVar2.setDelegate(q78Var2);
                                            pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            pjeVar = pjeVar2;
                                        }
                                        q78Var2.u0(pjeVar);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(pjeVar);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, euh.o(-2, 44));
                } else if (o74Var instanceof rd6) {
                    TextView X2 = q78Var.X(1, fj6.M0(2131747202, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pje pjeVar;
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b2) {
                                case 0:
                                    if (o74Var2 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var2);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q78Var2.x0(o74Var2, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var2);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o74Var2 instanceof qdb) {
                                        ((qdb) o74Var2).r(true);
                                    } else if (o74Var2 instanceof zd9) {
                                        ((zd9) o74Var2).r(true);
                                    } else if (o74Var2 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var2;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var2).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o74Var2.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var2 != null) {
                                        PointF K0 = q78Var2.K0(o74Var2);
                                        if (o74Var2 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            pjeVar = qdbVar;
                                        } else if (o74Var2 instanceof pje) {
                                            pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                            pjeVar2.setDelegate(q78Var2);
                                            pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            pjeVar = pjeVar2;
                                        }
                                        q78Var2.u0(pjeVar);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(pjeVar);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, euh.o(-2, 44));
                }
                if ((o74Var instanceof qdb) || (o74Var instanceof uz9) || (o74Var instanceof wj8) || (o74Var instanceof zd9)) {
                    TextView X3 = q78Var.X(4, fj6.M0(2131750608, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pje pjeVar;
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b2) {
                                case 0:
                                    if (o74Var2 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var2);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q78Var2.x0(o74Var2, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var2);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o74Var2 instanceof qdb) {
                                        ((qdb) o74Var2).r(true);
                                    } else if (o74Var2 instanceof zd9) {
                                        ((zd9) o74Var2).r(true);
                                    } else if (o74Var2 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var2;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var2).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o74Var2.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var2 != null) {
                                        PointF K0 = q78Var2.K0(o74Var2);
                                        if (o74Var2 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            pjeVar = qdbVar;
                                        } else if (o74Var2 instanceof pje) {
                                            pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                            pjeVar2.setDelegate(q78Var2);
                                            pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            pjeVar = pjeVar2;
                                        }
                                        q78Var2.u0(pjeVar);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(pjeVar);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, euh.o(-2, 44));
                }
                boolean z2 = o74Var instanceof wj8;
                if (m78Var.indexOfChild(o74Var) != m78Var.getChildCount() - 1 && !(o74Var instanceof zd9)) {
                    TextView textView3 = new TextView(q78Var.getContext());
                    ane.X(textView3, yle.y8, jr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(nm.o());
                    textView3.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fj6.M0(2131747207, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pje pjeVar;
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b2) {
                                case 0:
                                    if (o74Var2 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var2);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q78Var2.x0(o74Var2, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var2);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o74Var2 instanceof qdb) {
                                        ((qdb) o74Var2).r(true);
                                    } else if (o74Var2 instanceof zd9) {
                                        ((zd9) o74Var2).r(true);
                                    } else if (o74Var2 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var2;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var2).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o74Var2.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var2 != null) {
                                        PointF K0 = q78Var2.K0(o74Var2);
                                        if (o74Var2 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            pjeVar = qdbVar;
                                        } else if (o74Var2 instanceof pje) {
                                            pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                            pjeVar2.setDelegate(q78Var2);
                                            pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            pjeVar = pjeVar2;
                                        }
                                        q78Var2.u0(pjeVar);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(pjeVar);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, euh.o(-2, 44));
                } else if (!(o74Var instanceof be1) && !z2 && !z && !(o74Var instanceof uz9) && !(o74Var instanceof kl6) && !(o74Var instanceof kyf) && !(o74Var instanceof rd6) && !(o74Var instanceof zd9)) {
                    TextView textView4 = new TextView(q78Var.getContext());
                    ane.X(textView4, yle.y8, jr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(nm.o());
                    textView4.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fj6.M0(2131747203, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            pje pjeVar;
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            q78 q78Var2 = q78Var;
                            switch (b2) {
                                case 0:
                                    if (o74Var2 instanceof uz9) {
                                        ilb ilbVar = ((wkb) q78Var2).k2.g1;
                                        if (ilbVar != null) {
                                            ilbVar.B();
                                        }
                                    } else {
                                        q78Var2.v0(o74Var2);
                                    }
                                    m8 m8Var = q78Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((pje) o74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    m8 m8Var2 = q78Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q78Var2.x0(o74Var2, true);
                                    q78Var2.i0();
                                    m8 m8Var3 = q78Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q78Var2.x0(null, true);
                                    q78Var2.F0((kl6) o74Var2, new fh7(q78Var2, o74Var2, (byte) 7));
                                    m8 m8Var4 = q78Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q78Var2.x0(null, true);
                                    q78Var2.E0((rd6) o74Var2);
                                    m8 m8Var5 = q78Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o74Var2 instanceof qdb) {
                                        ((qdb) o74Var2).r(true);
                                    } else if (o74Var2 instanceof zd9) {
                                        ((zd9) o74Var2).r(true);
                                    } else if (o74Var2 instanceof uz9) {
                                        uz9 uz9Var = (uz9) o74Var2;
                                        uz9Var.w0 = !uz9Var.w0;
                                        uz9Var.invalidate();
                                    } else {
                                        ((wj8) o74Var2).r(true);
                                    }
                                    m8 m8Var6 = q78Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o74Var2.bringToFront();
                                    m8 m8Var7 = q78Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    m78 m78Var2 = q78Var2.v0;
                                    if (o74Var2 != null) {
                                        PointF K0 = q78Var2.K0(o74Var2);
                                        if (o74Var2 instanceof qdb) {
                                            o74 qdbVar = new qdb(q78Var2.getContext(), (qdb) o74Var2, K0);
                                            qdbVar.setDelegate(q78Var2);
                                            m78Var2.addView(qdbVar);
                                            q78Var2.W();
                                            pjeVar = qdbVar;
                                        } else if (o74Var2 instanceof pje) {
                                            pje pjeVar2 = new pje(q78Var2.getContext(), (pje) o74Var2, K0);
                                            pjeVar2.setDelegate(q78Var2);
                                            pjeVar2.setMaxWidth(q78Var2.x1 - nm.M(32.0f));
                                            m78Var2.addView(pjeVar2, euh.c(-2.0f, -2));
                                            q78Var2.W();
                                            pjeVar = pjeVar2;
                                        }
                                        q78Var2.u0(pjeVar);
                                        q78Var2.x0(null, true);
                                        q78Var2.U(pjeVar);
                                    }
                                    m8 m8Var8 = q78Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        q78Var2.n1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, euh.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = yle.c6;
                    int u0 = yle.u0(i5, jr5Var);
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
                    ane.R(childAt, yle.Y(u0, i, i2, i3, i6), null, ane.M(i5), jr5Var);
                }
                q78Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
