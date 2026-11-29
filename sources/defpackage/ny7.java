package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ny7 implements Runnable {
    public final byte a;
    public final mz7 b;
    public final m54 c;

    public ny7(mz7 mz7Var, m54 m54Var, byte b) {
        this.a = b;
        this.b = mz7Var;
        this.c = m54Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final m54 m54Var = this.c;
        final mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.B0(m54Var);
                return;
            default:
                hz7 hz7Var = mz7Var.H0;
                wy7 wy7Var = mz7Var.E1;
                om5 om5Var = mz7Var.w1;
                LinearLayout linearLayout = new LinearLayout(mz7Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = m54Var instanceof c67;
                if (!z) {
                    TextView textView = new TextView(mz7Var.getContext());
                    asb.X(textView, brb.E8, om5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(hm.o());
                    textView.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(nd6.M0(2131747367, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tob tobVar;
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b2) {
                                case 0:
                                    if (m54Var2 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var2);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz7Var2.C0(m54Var2, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var2);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (m54Var2 instanceof s6b) {
                                        ((s6b) m54Var2).r(true);
                                    } else if (m54Var2 instanceof i69) {
                                        ((i69) m54Var2).r(true);
                                    } else if (m54Var2 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var2;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var2).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    m54Var2.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var2 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var2);
                                        if (m54Var2 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            tobVar = s6bVar;
                                        } else if (m54Var2 instanceof tob) {
                                            tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                            tobVar2.setDelegate(mz7Var2);
                                            tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            tobVar = tobVar2;
                                        }
                                        mz7Var2.A0(tobVar);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(tobVar);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, dve.o(-2, 44));
                }
                if (m54Var instanceof tob) {
                    TextView textView2 = new TextView(mz7Var.getContext());
                    asb.X(textView2, brb.E8, om5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(hm.o());
                    textView2.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((wy7Var.c() && !wy7Var.d) || mz7Var.n2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(nd6.M0(2131747130, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                tob tobVar;
                                byte b2 = r3;
                                m54 m54Var2 = m54Var;
                                mz7 mz7Var2 = mz7Var;
                                switch (b2) {
                                    case 0:
                                        if (m54Var2 instanceof hs9) {
                                            ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                            if (iebVar != null) {
                                                iebVar.B();
                                            }
                                        } else {
                                            mz7Var2.B0(m54Var2);
                                        }
                                        m8 m8Var = mz7Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        m8 m8Var2 = mz7Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        mz7Var2.C0(m54Var2, true);
                                        mz7Var2.o0();
                                        m8 m8Var3 = mz7Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                        m8 m8Var4 = mz7Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.J0((q86) m54Var2);
                                        m8 m8Var5 = mz7Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (m54Var2 instanceof s6b) {
                                            ((s6b) m54Var2).r(true);
                                        } else if (m54Var2 instanceof i69) {
                                            ((i69) m54Var2).r(true);
                                        } else if (m54Var2 instanceof hs9) {
                                            hs9 hs9Var = (hs9) m54Var2;
                                            hs9Var.t0 = !hs9Var.t0;
                                            hs9Var.invalidate();
                                        } else {
                                            ((ec8) m54Var2).r(true);
                                        }
                                        m8 m8Var6 = mz7Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        m54Var2.bringToFront();
                                        m8 m8Var7 = mz7Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        hz7 hz7Var2 = mz7Var2.H0;
                                        if (m54Var2 != null) {
                                            PointF P0 = mz7Var2.P0(m54Var2);
                                            if (m54Var2 instanceof s6b) {
                                                m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                                s6bVar.setDelegate(mz7Var2);
                                                hz7Var2.addView(s6bVar);
                                                mz7Var2.c0();
                                                tobVar = s6bVar;
                                            } else if (m54Var2 instanceof tob) {
                                                tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                                tobVar2.setDelegate(mz7Var2);
                                                tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                                hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                                mz7Var2.c0();
                                                tobVar = tobVar2;
                                            }
                                            mz7Var2.A0(tobVar);
                                            mz7Var2.C0(null, true);
                                            mz7Var2.a0(tobVar);
                                        }
                                        m8 m8Var8 = mz7Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(nd6.M0(2131747365, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                tob tobVar;
                                byte b2 = r3;
                                m54 m54Var2 = m54Var;
                                mz7 mz7Var2 = mz7Var;
                                switch (b2) {
                                    case 0:
                                        if (m54Var2 instanceof hs9) {
                                            ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                            if (iebVar != null) {
                                                iebVar.B();
                                            }
                                        } else {
                                            mz7Var2.B0(m54Var2);
                                        }
                                        m8 m8Var = mz7Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        m8 m8Var2 = mz7Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        mz7Var2.C0(m54Var2, true);
                                        mz7Var2.o0();
                                        m8 m8Var3 = mz7Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                        m8 m8Var4 = mz7Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        mz7Var2.C0(null, true);
                                        mz7Var2.J0((q86) m54Var2);
                                        m8 m8Var5 = mz7Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (m54Var2 instanceof s6b) {
                                            ((s6b) m54Var2).r(true);
                                        } else if (m54Var2 instanceof i69) {
                                            ((i69) m54Var2).r(true);
                                        } else if (m54Var2 instanceof hs9) {
                                            hs9 hs9Var = (hs9) m54Var2;
                                            hs9Var.t0 = !hs9Var.t0;
                                            hs9Var.invalidate();
                                        } else {
                                            ((ec8) m54Var2).r(true);
                                        }
                                        m8 m8Var6 = mz7Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        m54Var2.bringToFront();
                                        m8 m8Var7 = mz7Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        hz7 hz7Var2 = mz7Var2.H0;
                                        if (m54Var2 != null) {
                                            PointF P0 = mz7Var2.P0(m54Var2);
                                            if (m54Var2 instanceof s6b) {
                                                m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                                s6bVar.setDelegate(mz7Var2);
                                                hz7Var2.addView(s6bVar);
                                                mz7Var2.c0();
                                                tobVar = s6bVar;
                                            } else if (m54Var2 instanceof tob) {
                                                tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                                tobVar2.setDelegate(mz7Var2);
                                                tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                                hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                                mz7Var2.c0();
                                                tobVar = tobVar2;
                                            }
                                            mz7Var2.A0(tobVar);
                                            mz7Var2.C0(null, true);
                                            mz7Var2.a0(tobVar);
                                        }
                                        m8 m8Var8 = mz7Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            mz7Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, dve.o(-2, 44));
                } else if (m54Var instanceof sf6) {
                    TextView d0 = mz7Var.d0(1, nd6.M0(2131747365, null));
                    d0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tob tobVar;
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b2) {
                                case 0:
                                    if (m54Var2 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var2);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz7Var2.C0(m54Var2, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var2);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (m54Var2 instanceof s6b) {
                                        ((s6b) m54Var2).r(true);
                                    } else if (m54Var2 instanceof i69) {
                                        ((i69) m54Var2).r(true);
                                    } else if (m54Var2 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var2;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var2).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    m54Var2.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var2 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var2);
                                        if (m54Var2 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            tobVar = s6bVar;
                                        } else if (m54Var2 instanceof tob) {
                                            tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                            tobVar2.setDelegate(mz7Var2);
                                            tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            tobVar = tobVar2;
                                        }
                                        mz7Var2.A0(tobVar);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(tobVar);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d0, dve.o(-2, 44));
                } else if (m54Var instanceof q86) {
                    TextView d02 = mz7Var.d0(1, nd6.M0(2131747365, null));
                    d02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tob tobVar;
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b2) {
                                case 0:
                                    if (m54Var2 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var2);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz7Var2.C0(m54Var2, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var2);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (m54Var2 instanceof s6b) {
                                        ((s6b) m54Var2).r(true);
                                    } else if (m54Var2 instanceof i69) {
                                        ((i69) m54Var2).r(true);
                                    } else if (m54Var2 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var2;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var2).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    m54Var2.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var2 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var2);
                                        if (m54Var2 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            tobVar = s6bVar;
                                        } else if (m54Var2 instanceof tob) {
                                            tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                            tobVar2.setDelegate(mz7Var2);
                                            tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            tobVar = tobVar2;
                                        }
                                        mz7Var2.A0(tobVar);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(tobVar);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d02, dve.o(-2, 44));
                }
                if ((m54Var instanceof s6b) || (m54Var instanceof hs9) || (m54Var instanceof ec8) || (m54Var instanceof i69)) {
                    TextView d03 = mz7Var.d0(4, nd6.M0(2131750618, null));
                    d03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tob tobVar;
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b2) {
                                case 0:
                                    if (m54Var2 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var2);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz7Var2.C0(m54Var2, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var2);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (m54Var2 instanceof s6b) {
                                        ((s6b) m54Var2).r(true);
                                    } else if (m54Var2 instanceof i69) {
                                        ((i69) m54Var2).r(true);
                                    } else if (m54Var2 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var2;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var2).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    m54Var2.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var2 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var2);
                                        if (m54Var2 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            tobVar = s6bVar;
                                        } else if (m54Var2 instanceof tob) {
                                            tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                            tobVar2.setDelegate(mz7Var2);
                                            tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            tobVar = tobVar2;
                                        }
                                        mz7Var2.A0(tobVar);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(tobVar);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d03, dve.o(-2, 44));
                }
                boolean z2 = m54Var instanceof ec8;
                if (hz7Var.indexOfChild(m54Var) != hz7Var.getChildCount() - 1 && !(m54Var instanceof i69)) {
                    TextView textView3 = new TextView(mz7Var.getContext());
                    asb.X(textView3, brb.E8, om5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(hm.o());
                    textView3.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(nd6.M0(2131747370, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tob tobVar;
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b2) {
                                case 0:
                                    if (m54Var2 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var2);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz7Var2.C0(m54Var2, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var2);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (m54Var2 instanceof s6b) {
                                        ((s6b) m54Var2).r(true);
                                    } else if (m54Var2 instanceof i69) {
                                        ((i69) m54Var2).r(true);
                                    } else if (m54Var2 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var2;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var2).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    m54Var2.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var2 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var2);
                                        if (m54Var2 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            tobVar = s6bVar;
                                        } else if (m54Var2 instanceof tob) {
                                            tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                            tobVar2.setDelegate(mz7Var2);
                                            tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            tobVar = tobVar2;
                                        }
                                        mz7Var2.A0(tobVar);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(tobVar);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, dve.o(-2, 44));
                } else if (!(m54Var instanceof md1) && !z2 && !z && !(m54Var instanceof hs9) && !(m54Var instanceof sf6) && !(m54Var instanceof d0d) && !(m54Var instanceof q86) && !(m54Var instanceof i69)) {
                    TextView textView4 = new TextView(mz7Var.getContext());
                    asb.X(textView4, brb.E8, om5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(hm.o());
                    textView4.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(nd6.M0(2131747366, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            tob tobVar;
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            mz7 mz7Var2 = mz7Var;
                            switch (b2) {
                                case 0:
                                    if (m54Var2 instanceof hs9) {
                                        ieb iebVar = ((wdb) mz7Var2).u2.d1;
                                        if (iebVar != null) {
                                            iebVar.B();
                                        }
                                    } else {
                                        mz7Var2.B0(m54Var2);
                                    }
                                    m8 m8Var = mz7Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((tob) m54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                    m8 m8Var2 = mz7Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz7Var2.C0(m54Var2, true);
                                    mz7Var2.o0();
                                    m8 m8Var3 = mz7Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.K0((sf6) m54Var2, new yb7(mz7Var2, m54Var2, (byte) 6));
                                    m8 m8Var4 = mz7Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    mz7Var2.C0(null, true);
                                    mz7Var2.J0((q86) m54Var2);
                                    m8 m8Var5 = mz7Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (m54Var2 instanceof s6b) {
                                        ((s6b) m54Var2).r(true);
                                    } else if (m54Var2 instanceof i69) {
                                        ((i69) m54Var2).r(true);
                                    } else if (m54Var2 instanceof hs9) {
                                        hs9 hs9Var = (hs9) m54Var2;
                                        hs9Var.t0 = !hs9Var.t0;
                                        hs9Var.invalidate();
                                    } else {
                                        ((ec8) m54Var2).r(true);
                                    }
                                    m8 m8Var6 = mz7Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    m54Var2.bringToFront();
                                    m8 m8Var7 = mz7Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hz7 hz7Var2 = mz7Var2.H0;
                                    if (m54Var2 != null) {
                                        PointF P0 = mz7Var2.P0(m54Var2);
                                        if (m54Var2 instanceof s6b) {
                                            m54 s6bVar = new s6b(mz7Var2.getContext(), (s6b) m54Var2, P0);
                                            s6bVar.setDelegate(mz7Var2);
                                            hz7Var2.addView(s6bVar);
                                            mz7Var2.c0();
                                            tobVar = s6bVar;
                                        } else if (m54Var2 instanceof tob) {
                                            tob tobVar2 = new tob(mz7Var2.getContext(), (tob) m54Var2, P0);
                                            tobVar2.setDelegate(mz7Var2);
                                            tobVar2.setMaxWidth(mz7Var2.H1 - hm.L(32.0f));
                                            hz7Var2.addView(tobVar2, dve.c(-2.0f, -2));
                                            mz7Var2.c0();
                                            tobVar = tobVar2;
                                        }
                                        mz7Var2.A0(tobVar);
                                        mz7Var2.C0(null, true);
                                        mz7Var2.a0(tobVar);
                                    }
                                    m8 m8Var8 = mz7Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        mz7Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, dve.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = brb.i6;
                    int v0 = brb.v0(i5, om5Var);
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
                    asb.R(childAt, brb.a0(v0, i, i2, i3, i6), null, asb.M(i5), om5Var);
                }
                mz7Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
