package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class d18 implements Runnable {
    public final byte a;
    public final b28 b;
    public final j64 c;

    public d18(b28 b28Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = b28Var;
        this.c = j64Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final j64 j64Var = this.c;
        final b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.D0(j64Var);
                return;
            default:
                w18 w18Var = b28Var.L0;
                m18 m18Var = b28Var.I1;
                oo5 oo5Var = b28Var.A1;
                LinearLayout linearLayout = new LinearLayout(b28Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = j64Var instanceof c87;
                if (!z) {
                    TextView textView = new TextView(b28Var.getContext());
                    uub.X(textView, wtb.E8, oo5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(ol.o());
                    textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(of6.M0(2131747386, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            prb prbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b28Var2.E0(j64Var2, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var2);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof p9b) {
                                        ((p9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof b99) {
                                        ((b99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var2;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = b28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            prbVar = p9bVar;
                                        } else if (j64Var2 instanceof prb) {
                                            prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                            prbVar2.setDelegate(b28Var2);
                                            prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            prbVar = prbVar2;
                                        }
                                        b28Var2.C0(prbVar);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(prbVar);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, sye.o(-2, 44));
                }
                if (j64Var instanceof prb) {
                    TextView textView2 = new TextView(b28Var.getContext());
                    uub.X(textView2, wtb.E8, oo5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(ol.o());
                    textView2.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((m18Var.c() && !m18Var.d) || b28Var.r2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(of6.M0(2131747149, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                prb prbVar;
                                byte b2 = r3;
                                j64 j64Var2 = j64Var;
                                b28 b28Var2 = b28Var;
                                switch (b2) {
                                    case 0:
                                        if (j64Var2 instanceof yu9) {
                                            dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                            if (dhbVar != null) {
                                                dhbVar.B();
                                            }
                                        } else {
                                            b28Var2.D0(j64Var2);
                                        }
                                        m8 m8Var = b28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
                                        }
                                        m8 m8Var2 = b28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        b28Var2.E0(j64Var2, true);
                                        b28Var2.q0();
                                        m8 m8Var3 = b28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        b28Var2.E0(null, true);
                                        b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                        m8 m8Var4 = b28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        b28Var2.E0(null, true);
                                        b28Var2.L0((pa6) j64Var2);
                                        m8 m8Var5 = b28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (j64Var2 instanceof p9b) {
                                            ((p9b) j64Var2).r(true);
                                        } else if (j64Var2 instanceof b99) {
                                            ((b99) j64Var2).r(true);
                                        } else if (j64Var2 instanceof yu9) {
                                            yu9 yu9Var = (yu9) j64Var2;
                                            yu9Var.t0 = !yu9Var.t0;
                                            yu9Var.invalidate();
                                        } else {
                                            ((ve8) j64Var2).r(true);
                                        }
                                        m8 m8Var6 = b28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        j64Var2.bringToFront();
                                        m8 m8Var7 = b28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        w18 w18Var2 = b28Var2.L0;
                                        if (j64Var2 != null) {
                                            PointF R0 = b28Var2.R0(j64Var2);
                                            if (j64Var2 instanceof p9b) {
                                                j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                                p9bVar.setDelegate(b28Var2);
                                                w18Var2.addView(p9bVar);
                                                b28Var2.e0();
                                                prbVar = p9bVar;
                                            } else if (j64Var2 instanceof prb) {
                                                prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                                prbVar2.setDelegate(b28Var2);
                                                prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                                w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                                b28Var2.e0();
                                                prbVar = prbVar2;
                                            }
                                            b28Var2.C0(prbVar);
                                            b28Var2.E0(null, true);
                                            b28Var2.c0(prbVar);
                                        }
                                        m8 m8Var8 = b28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(of6.M0(2131747384, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                prb prbVar;
                                byte b2 = r3;
                                j64 j64Var2 = j64Var;
                                b28 b28Var2 = b28Var;
                                switch (b2) {
                                    case 0:
                                        if (j64Var2 instanceof yu9) {
                                            dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                            if (dhbVar != null) {
                                                dhbVar.B();
                                            }
                                        } else {
                                            b28Var2.D0(j64Var2);
                                        }
                                        m8 m8Var = b28Var2.B1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
                                        }
                                        m8 m8Var2 = b28Var2.B1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        b28Var2.E0(j64Var2, true);
                                        b28Var2.q0();
                                        m8 m8Var3 = b28Var2.B1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        b28Var2.E0(null, true);
                                        b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                        m8 m8Var4 = b28Var2.B1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        b28Var2.E0(null, true);
                                        b28Var2.L0((pa6) j64Var2);
                                        m8 m8Var5 = b28Var2.B1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (j64Var2 instanceof p9b) {
                                            ((p9b) j64Var2).r(true);
                                        } else if (j64Var2 instanceof b99) {
                                            ((b99) j64Var2).r(true);
                                        } else if (j64Var2 instanceof yu9) {
                                            yu9 yu9Var = (yu9) j64Var2;
                                            yu9Var.t0 = !yu9Var.t0;
                                            yu9Var.invalidate();
                                        } else {
                                            ((ve8) j64Var2).r(true);
                                        }
                                        m8 m8Var6 = b28Var2.B1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        j64Var2.bringToFront();
                                        m8 m8Var7 = b28Var2.B1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        w18 w18Var2 = b28Var2.L0;
                                        if (j64Var2 != null) {
                                            PointF R0 = b28Var2.R0(j64Var2);
                                            if (j64Var2 instanceof p9b) {
                                                j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                                p9bVar.setDelegate(b28Var2);
                                                w18Var2.addView(p9bVar);
                                                b28Var2.e0();
                                                prbVar = p9bVar;
                                            } else if (j64Var2 instanceof prb) {
                                                prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                                prbVar2.setDelegate(b28Var2);
                                                prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                                w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                                b28Var2.e0();
                                                prbVar = prbVar2;
                                            }
                                            b28Var2.C0(prbVar);
                                            b28Var2.E0(null, true);
                                            b28Var2.c0(prbVar);
                                        }
                                        m8 m8Var8 = b28Var2.B1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            b28Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, sye.o(-2, 44));
                } else if (j64Var instanceof th6) {
                    TextView f0 = b28Var.f0(1, of6.M0(2131747384, null));
                    f0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            prb prbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b28Var2.E0(j64Var2, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var2);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof p9b) {
                                        ((p9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof b99) {
                                        ((b99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var2;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = b28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            prbVar = p9bVar;
                                        } else if (j64Var2 instanceof prb) {
                                            prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                            prbVar2.setDelegate(b28Var2);
                                            prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            prbVar = prbVar2;
                                        }
                                        b28Var2.C0(prbVar);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(prbVar);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f0, sye.o(-2, 44));
                } else if (j64Var instanceof pa6) {
                    TextView f02 = b28Var.f0(1, of6.M0(2131747384, null));
                    f02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            prb prbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b28Var2.E0(j64Var2, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var2);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof p9b) {
                                        ((p9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof b99) {
                                        ((b99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var2;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = b28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            prbVar = p9bVar;
                                        } else if (j64Var2 instanceof prb) {
                                            prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                            prbVar2.setDelegate(b28Var2);
                                            prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            prbVar = prbVar2;
                                        }
                                        b28Var2.C0(prbVar);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(prbVar);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f02, sye.o(-2, 44));
                }
                if ((j64Var instanceof p9b) || (j64Var instanceof yu9) || (j64Var instanceof ve8) || (j64Var instanceof b99)) {
                    TextView f03 = b28Var.f0(4, of6.M0(2131750642, null));
                    f03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            prb prbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b28Var2.E0(j64Var2, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var2);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof p9b) {
                                        ((p9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof b99) {
                                        ((b99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var2;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = b28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            prbVar = p9bVar;
                                        } else if (j64Var2 instanceof prb) {
                                            prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                            prbVar2.setDelegate(b28Var2);
                                            prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            prbVar = prbVar2;
                                        }
                                        b28Var2.C0(prbVar);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(prbVar);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f03, sye.o(-2, 44));
                }
                boolean z2 = j64Var instanceof ve8;
                if (w18Var.indexOfChild(j64Var) != w18Var.getChildCount() - 1 && !(j64Var instanceof b99)) {
                    TextView textView3 = new TextView(b28Var.getContext());
                    uub.X(textView3, wtb.E8, oo5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(ol.o());
                    textView3.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(of6.M0(2131747389, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            prb prbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b28Var2.E0(j64Var2, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var2);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof p9b) {
                                        ((p9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof b99) {
                                        ((b99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var2;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = b28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            prbVar = p9bVar;
                                        } else if (j64Var2 instanceof prb) {
                                            prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                            prbVar2.setDelegate(b28Var2);
                                            prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            prbVar = prbVar2;
                                        }
                                        b28Var2.C0(prbVar);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(prbVar);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, sye.o(-2, 44));
                } else if (!(j64Var instanceof kd1) && !z2 && !z && !(j64Var instanceof yu9) && !(j64Var instanceof th6) && !(j64Var instanceof l3d) && !(j64Var instanceof pa6) && !(j64Var instanceof b99)) {
                    TextView textView4 = new TextView(b28Var.getContext());
                    uub.X(textView4, wtb.E8, oo5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(ol.o());
                    textView4.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(of6.M0(2131747385, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            prb prbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            b28 b28Var2 = b28Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof yu9) {
                                        dhb dhbVar = ((rgb) b28Var2).y2.d1;
                                        if (dhbVar != null) {
                                            dhbVar.B();
                                        }
                                    } else {
                                        b28Var2.D0(j64Var2);
                                    }
                                    m8 m8Var = b28Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((prb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                    }
                                    m8 m8Var2 = b28Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b28Var2.E0(j64Var2, true);
                                    b28Var2.q0();
                                    m8 m8Var3 = b28Var2.B1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    b28Var2.E0(null, true);
                                    b28Var2.M0((th6) j64Var2, new le7(b28Var2, j64Var2, (byte) 5));
                                    m8 m8Var4 = b28Var2.B1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    b28Var2.E0(null, true);
                                    b28Var2.L0((pa6) j64Var2);
                                    m8 m8Var5 = b28Var2.B1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof p9b) {
                                        ((p9b) j64Var2).r(true);
                                    } else if (j64Var2 instanceof b99) {
                                        ((b99) j64Var2).r(true);
                                    } else if (j64Var2 instanceof yu9) {
                                        yu9 yu9Var = (yu9) j64Var2;
                                        yu9Var.t0 = !yu9Var.t0;
                                        yu9Var.invalidate();
                                    } else {
                                        ((ve8) j64Var2).r(true);
                                    }
                                    m8 m8Var6 = b28Var2.B1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    m8 m8Var7 = b28Var2.B1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    w18 w18Var2 = b28Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = b28Var2.R0(j64Var2);
                                        if (j64Var2 instanceof p9b) {
                                            j64 p9bVar = new p9b(b28Var2.getContext(), (p9b) j64Var2, R0);
                                            p9bVar.setDelegate(b28Var2);
                                            w18Var2.addView(p9bVar);
                                            b28Var2.e0();
                                            prbVar = p9bVar;
                                        } else if (j64Var2 instanceof prb) {
                                            prb prbVar2 = new prb(b28Var2.getContext(), (prb) j64Var2, R0);
                                            prbVar2.setDelegate(b28Var2);
                                            prbVar2.setMaxWidth(b28Var2.L1 - ol.M(32.0f));
                                            w18Var2.addView(prbVar2, sye.c(-2.0f, -2));
                                            b28Var2.e0();
                                            prbVar = prbVar2;
                                        }
                                        b28Var2.C0(prbVar);
                                        b28Var2.E0(null, true);
                                        b28Var2.c0(prbVar);
                                    }
                                    m8 m8Var8 = b28Var2.B1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        b28Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, sye.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = wtb.i6;
                    int v0 = wtb.v0(i5, oo5Var);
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
                    uub.R(childAt, wtb.a0(v0, i, i2, i3, i6), null, uub.M(i5), oo5Var);
                }
                b28Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
