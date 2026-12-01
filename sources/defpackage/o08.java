package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class o08 implements Runnable {
    public final byte a;
    public final m18 b;
    public final o54 c;

    public o08(m18 m18Var, o54 o54Var, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = o54Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final o54 o54Var = this.c;
        final m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.B0(o54Var);
                return;
            default:
                h18 h18Var = m18Var.H0;
                x08 x08Var = m18Var.E1;
                un5 un5Var = m18Var.w1;
                LinearLayout linearLayout = new LinearLayout(m18Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = o54Var instanceof j77;
                if (!z) {
                    TextView textView = new TextView(m18Var.getContext());
                    cub.X(textView, etb.E8, un5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(gl.o());
                    textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ue6.M0(2131747389, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            xqb xqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    m18Var2.C0(o54Var2, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof x8b) {
                                        ((x8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof k89) {
                                        ((k89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var2;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = m18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            xqbVar = x8bVar;
                                        } else if (o54Var2 instanceof xqb) {
                                            xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                            xqbVar2.setDelegate(m18Var2);
                                            xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            xqbVar = xqbVar2;
                                        }
                                        m18Var2.A0(xqbVar);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(xqbVar);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, vxe.o(-2, 44));
                }
                if (o54Var instanceof xqb) {
                    TextView textView2 = new TextView(m18Var.getContext());
                    cub.X(textView2, etb.E8, un5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(gl.o());
                    textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((x08Var.c() && !x08Var.d) || m18Var.n2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(ue6.M0(2131747152, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                xqb xqbVar;
                                byte b2 = r3;
                                o54 o54Var2 = o54Var;
                                m18 m18Var2 = m18Var;
                                switch (b2) {
                                    case 0:
                                        if (o54Var2 instanceof ju9) {
                                            lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                            if (lgbVar != null) {
                                                lgbVar.B();
                                            }
                                        } else {
                                            m18Var2.B0(o54Var2);
                                        }
                                        m8 m8Var = m18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        m8 m8Var2 = m18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        m18Var2.C0(o54Var2, true);
                                        m18Var2.o0();
                                        m8 m8Var3 = m18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        m18Var2.C0(null, true);
                                        m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                        m8 m8Var4 = m18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        m18Var2.C0(null, true);
                                        m18Var2.J0((w96) o54Var2);
                                        m8 m8Var5 = m18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (o54Var2 instanceof x8b) {
                                            ((x8b) o54Var2).r(true);
                                        } else if (o54Var2 instanceof k89) {
                                            ((k89) o54Var2).r(true);
                                        } else if (o54Var2 instanceof ju9) {
                                            ju9 ju9Var = (ju9) o54Var2;
                                            ju9Var.t0 = !ju9Var.t0;
                                            ju9Var.invalidate();
                                        } else {
                                            ((ge8) o54Var2).r(true);
                                        }
                                        m8 m8Var6 = m18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        o54Var2.bringToFront();
                                        m8 m8Var7 = m18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        h18 h18Var2 = m18Var2.H0;
                                        if (o54Var2 != null) {
                                            PointF P0 = m18Var2.P0(o54Var2);
                                            if (o54Var2 instanceof x8b) {
                                                o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                                x8bVar.setDelegate(m18Var2);
                                                h18Var2.addView(x8bVar);
                                                m18Var2.c0();
                                                xqbVar = x8bVar;
                                            } else if (o54Var2 instanceof xqb) {
                                                xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                                xqbVar2.setDelegate(m18Var2);
                                                xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                                h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                                m18Var2.c0();
                                                xqbVar = xqbVar2;
                                            }
                                            m18Var2.A0(xqbVar);
                                            m18Var2.C0(null, true);
                                            m18Var2.a0(xqbVar);
                                        }
                                        m8 m8Var8 = m18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(ue6.M0(2131747387, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                xqb xqbVar;
                                byte b2 = r3;
                                o54 o54Var2 = o54Var;
                                m18 m18Var2 = m18Var;
                                switch (b2) {
                                    case 0:
                                        if (o54Var2 instanceof ju9) {
                                            lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                            if (lgbVar != null) {
                                                lgbVar.B();
                                            }
                                        } else {
                                            m18Var2.B0(o54Var2);
                                        }
                                        m8 m8Var = m18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        m8 m8Var2 = m18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        m18Var2.C0(o54Var2, true);
                                        m18Var2.o0();
                                        m8 m8Var3 = m18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        m18Var2.C0(null, true);
                                        m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                        m8 m8Var4 = m18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        m18Var2.C0(null, true);
                                        m18Var2.J0((w96) o54Var2);
                                        m8 m8Var5 = m18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (o54Var2 instanceof x8b) {
                                            ((x8b) o54Var2).r(true);
                                        } else if (o54Var2 instanceof k89) {
                                            ((k89) o54Var2).r(true);
                                        } else if (o54Var2 instanceof ju9) {
                                            ju9 ju9Var = (ju9) o54Var2;
                                            ju9Var.t0 = !ju9Var.t0;
                                            ju9Var.invalidate();
                                        } else {
                                            ((ge8) o54Var2).r(true);
                                        }
                                        m8 m8Var6 = m18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        o54Var2.bringToFront();
                                        m8 m8Var7 = m18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        h18 h18Var2 = m18Var2.H0;
                                        if (o54Var2 != null) {
                                            PointF P0 = m18Var2.P0(o54Var2);
                                            if (o54Var2 instanceof x8b) {
                                                o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                                x8bVar.setDelegate(m18Var2);
                                                h18Var2.addView(x8bVar);
                                                m18Var2.c0();
                                                xqbVar = x8bVar;
                                            } else if (o54Var2 instanceof xqb) {
                                                xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                                xqbVar2.setDelegate(m18Var2);
                                                xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                                h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                                m18Var2.c0();
                                                xqbVar = xqbVar2;
                                            }
                                            m18Var2.A0(xqbVar);
                                            m18Var2.C0(null, true);
                                            m18Var2.a0(xqbVar);
                                        }
                                        m8 m8Var8 = m18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            m18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, vxe.o(-2, 44));
                } else if (o54Var instanceof zg6) {
                    TextView d0 = m18Var.d0(1, ue6.M0(2131747387, null));
                    d0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            xqb xqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    m18Var2.C0(o54Var2, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof x8b) {
                                        ((x8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof k89) {
                                        ((k89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var2;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = m18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            xqbVar = x8bVar;
                                        } else if (o54Var2 instanceof xqb) {
                                            xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                            xqbVar2.setDelegate(m18Var2);
                                            xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            xqbVar = xqbVar2;
                                        }
                                        m18Var2.A0(xqbVar);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(xqbVar);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d0, vxe.o(-2, 44));
                } else if (o54Var instanceof w96) {
                    TextView d02 = m18Var.d0(1, ue6.M0(2131747387, null));
                    d02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            xqb xqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    m18Var2.C0(o54Var2, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof x8b) {
                                        ((x8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof k89) {
                                        ((k89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var2;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = m18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            xqbVar = x8bVar;
                                        } else if (o54Var2 instanceof xqb) {
                                            xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                            xqbVar2.setDelegate(m18Var2);
                                            xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            xqbVar = xqbVar2;
                                        }
                                        m18Var2.A0(xqbVar);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(xqbVar);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d02, vxe.o(-2, 44));
                }
                if ((o54Var instanceof x8b) || (o54Var instanceof ju9) || (o54Var instanceof ge8) || (o54Var instanceof k89)) {
                    TextView d03 = m18Var.d0(4, ue6.M0(2131750642, null));
                    d03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            xqb xqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    m18Var2.C0(o54Var2, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof x8b) {
                                        ((x8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof k89) {
                                        ((k89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var2;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = m18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            xqbVar = x8bVar;
                                        } else if (o54Var2 instanceof xqb) {
                                            xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                            xqbVar2.setDelegate(m18Var2);
                                            xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            xqbVar = xqbVar2;
                                        }
                                        m18Var2.A0(xqbVar);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(xqbVar);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d03, vxe.o(-2, 44));
                }
                boolean z2 = o54Var instanceof ge8;
                if (h18Var.indexOfChild(o54Var) != h18Var.getChildCount() - 1 && !(o54Var instanceof k89)) {
                    TextView textView3 = new TextView(m18Var.getContext());
                    cub.X(textView3, etb.E8, un5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(gl.o());
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ue6.M0(2131747392, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            xqb xqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    m18Var2.C0(o54Var2, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof x8b) {
                                        ((x8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof k89) {
                                        ((k89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var2;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = m18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            xqbVar = x8bVar;
                                        } else if (o54Var2 instanceof xqb) {
                                            xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                            xqbVar2.setDelegate(m18Var2);
                                            xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            xqbVar = xqbVar2;
                                        }
                                        m18Var2.A0(xqbVar);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(xqbVar);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, vxe.o(-2, 44));
                } else if (!(o54Var instanceof yc1) && !z2 && !z && !(o54Var instanceof ju9) && !(o54Var instanceof zg6) && !(o54Var instanceof n2d) && !(o54Var instanceof w96) && !(o54Var instanceof k89)) {
                    TextView textView4 = new TextView(m18Var.getContext());
                    cub.X(textView4, etb.E8, un5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(gl.o());
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ue6.M0(2131747388, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            xqb xqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            m18 m18Var2 = m18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof ju9) {
                                        lgb lgbVar = ((zfb) m18Var2).u2.d1;
                                        if (lgbVar != null) {
                                            lgbVar.B();
                                        }
                                    } else {
                                        m18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = m18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((xqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = m18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    m18Var2.C0(o54Var2, true);
                                    m18Var2.o0();
                                    m8 m8Var3 = m18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    m18Var2.C0(null, true);
                                    m18Var2.K0((zg6) o54Var2, new td7(m18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = m18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    m18Var2.C0(null, true);
                                    m18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = m18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof x8b) {
                                        ((x8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof k89) {
                                        ((k89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof ju9) {
                                        ju9 ju9Var = (ju9) o54Var2;
                                        ju9Var.t0 = !ju9Var.t0;
                                        ju9Var.invalidate();
                                    } else {
                                        ((ge8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = m18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = m18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h18 h18Var2 = m18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = m18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof x8b) {
                                            o54 x8bVar = new x8b(m18Var2.getContext(), (x8b) o54Var2, P0);
                                            x8bVar.setDelegate(m18Var2);
                                            h18Var2.addView(x8bVar);
                                            m18Var2.c0();
                                            xqbVar = x8bVar;
                                        } else if (o54Var2 instanceof xqb) {
                                            xqb xqbVar2 = new xqb(m18Var2.getContext(), (xqb) o54Var2, P0);
                                            xqbVar2.setDelegate(m18Var2);
                                            xqbVar2.setMaxWidth(m18Var2.H1 - gl.M(32.0f));
                                            h18Var2.addView(xqbVar2, vxe.c(-2.0f, -2));
                                            m18Var2.c0();
                                            xqbVar = xqbVar2;
                                        }
                                        m18Var2.A0(xqbVar);
                                        m18Var2.C0(null, true);
                                        m18Var2.a0(xqbVar);
                                    }
                                    m8 m8Var8 = m18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        m18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, vxe.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = etb.i6;
                    int v0 = etb.v0(i5, un5Var);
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
                    cub.R(childAt, etb.a0(v0, i, i2, i3, i6), null, cub.M(i5), un5Var);
                }
                m18Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
