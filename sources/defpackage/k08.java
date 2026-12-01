package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k08 implements Runnable {
    public final byte a;
    public final i18 b;
    public final o54 c;

    public k08(i18 i18Var, o54 o54Var, byte b) {
        this.a = b;
        this.b = i18Var;
        this.c = o54Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final o54 o54Var = this.c;
        final i18 i18Var = this.b;
        switch (b) {
            case 0:
                i18Var.B0(o54Var);
                return;
            default:
                d18 d18Var = i18Var.H0;
                t08 t08Var = i18Var.E1;
                un5 un5Var = i18Var.w1;
                LinearLayout linearLayout = new LinearLayout(i18Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = o54Var instanceof j77;
                if (!z) {
                    TextView textView = new TextView(i18Var.getContext());
                    xtb.X(textView, zsb.E8, un5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(gl.o());
                    textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ue6.M0(2131747391, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            sqb sqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            i18 i18Var2 = i18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof fu9) {
                                        hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                        if (hgbVar != null) {
                                            hgbVar.B();
                                        }
                                    } else {
                                        i18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = i18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = i18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i18Var2.C0(o54Var2, true);
                                    i18Var2.o0();
                                    m8 m8Var3 = i18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    i18Var2.C0(null, true);
                                    i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = i18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    i18Var2.C0(null, true);
                                    i18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = i18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof t8b) {
                                        ((t8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof g89) {
                                        ((g89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof fu9) {
                                        fu9 fu9Var = (fu9) o54Var2;
                                        fu9Var.t0 = !fu9Var.t0;
                                        fu9Var.invalidate();
                                    } else {
                                        ((ce8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = i18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = i18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    d18 d18Var2 = i18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = i18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof t8b) {
                                            o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                            t8bVar.setDelegate(i18Var2);
                                            d18Var2.addView(t8bVar);
                                            i18Var2.c0();
                                            sqbVar = t8bVar;
                                        } else if (o54Var2 instanceof sqb) {
                                            sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                            sqbVar2.setDelegate(i18Var2);
                                            sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                            d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                            i18Var2.c0();
                                            sqbVar = sqbVar2;
                                        }
                                        i18Var2.A0(sqbVar);
                                        i18Var2.C0(null, true);
                                        i18Var2.a0(sqbVar);
                                    }
                                    m8 m8Var8 = i18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, rxe.o(-2, 44));
                }
                if (o54Var instanceof sqb) {
                    TextView textView2 = new TextView(i18Var.getContext());
                    xtb.X(textView2, zsb.E8, un5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(gl.o());
                    textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((t08Var.c() && !t08Var.d) || i18Var.n2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(ue6.M0(2131747154, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                sqb sqbVar;
                                byte b2 = r3;
                                o54 o54Var2 = o54Var;
                                i18 i18Var2 = i18Var;
                                switch (b2) {
                                    case 0:
                                        if (o54Var2 instanceof fu9) {
                                            hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                            if (hgbVar != null) {
                                                hgbVar.B();
                                            }
                                        } else {
                                            i18Var2.B0(o54Var2);
                                        }
                                        m8 m8Var = i18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        m8 m8Var2 = i18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        i18Var2.C0(o54Var2, true);
                                        i18Var2.o0();
                                        m8 m8Var3 = i18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        i18Var2.C0(null, true);
                                        i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                        m8 m8Var4 = i18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        i18Var2.C0(null, true);
                                        i18Var2.J0((w96) o54Var2);
                                        m8 m8Var5 = i18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (o54Var2 instanceof t8b) {
                                            ((t8b) o54Var2).r(true);
                                        } else if (o54Var2 instanceof g89) {
                                            ((g89) o54Var2).r(true);
                                        } else if (o54Var2 instanceof fu9) {
                                            fu9 fu9Var = (fu9) o54Var2;
                                            fu9Var.t0 = !fu9Var.t0;
                                            fu9Var.invalidate();
                                        } else {
                                            ((ce8) o54Var2).r(true);
                                        }
                                        m8 m8Var6 = i18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        o54Var2.bringToFront();
                                        m8 m8Var7 = i18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        d18 d18Var2 = i18Var2.H0;
                                        if (o54Var2 != null) {
                                            PointF P0 = i18Var2.P0(o54Var2);
                                            if (o54Var2 instanceof t8b) {
                                                o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                                t8bVar.setDelegate(i18Var2);
                                                d18Var2.addView(t8bVar);
                                                i18Var2.c0();
                                                sqbVar = t8bVar;
                                            } else if (o54Var2 instanceof sqb) {
                                                sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                                sqbVar2.setDelegate(i18Var2);
                                                sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                                d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                                i18Var2.c0();
                                                sqbVar = sqbVar2;
                                            }
                                            i18Var2.A0(sqbVar);
                                            i18Var2.C0(null, true);
                                            i18Var2.a0(sqbVar);
                                        }
                                        m8 m8Var8 = i18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(ue6.M0(2131747389, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                sqb sqbVar;
                                byte b2 = r3;
                                o54 o54Var2 = o54Var;
                                i18 i18Var2 = i18Var;
                                switch (b2) {
                                    case 0:
                                        if (o54Var2 instanceof fu9) {
                                            hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                            if (hgbVar != null) {
                                                hgbVar.B();
                                            }
                                        } else {
                                            i18Var2.B0(o54Var2);
                                        }
                                        m8 m8Var = i18Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        m8 m8Var2 = i18Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        i18Var2.C0(o54Var2, true);
                                        i18Var2.o0();
                                        m8 m8Var3 = i18Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        i18Var2.C0(null, true);
                                        i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                        m8 m8Var4 = i18Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        i18Var2.C0(null, true);
                                        i18Var2.J0((w96) o54Var2);
                                        m8 m8Var5 = i18Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (o54Var2 instanceof t8b) {
                                            ((t8b) o54Var2).r(true);
                                        } else if (o54Var2 instanceof g89) {
                                            ((g89) o54Var2).r(true);
                                        } else if (o54Var2 instanceof fu9) {
                                            fu9 fu9Var = (fu9) o54Var2;
                                            fu9Var.t0 = !fu9Var.t0;
                                            fu9Var.invalidate();
                                        } else {
                                            ((ce8) o54Var2).r(true);
                                        }
                                        m8 m8Var6 = i18Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        o54Var2.bringToFront();
                                        m8 m8Var7 = i18Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        d18 d18Var2 = i18Var2.H0;
                                        if (o54Var2 != null) {
                                            PointF P0 = i18Var2.P0(o54Var2);
                                            if (o54Var2 instanceof t8b) {
                                                o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                                t8bVar.setDelegate(i18Var2);
                                                d18Var2.addView(t8bVar);
                                                i18Var2.c0();
                                                sqbVar = t8bVar;
                                            } else if (o54Var2 instanceof sqb) {
                                                sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                                sqbVar2.setDelegate(i18Var2);
                                                sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                                d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                                i18Var2.c0();
                                                sqbVar = sqbVar2;
                                            }
                                            i18Var2.A0(sqbVar);
                                            i18Var2.C0(null, true);
                                            i18Var2.a0(sqbVar);
                                        }
                                        m8 m8Var8 = i18Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            i18Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, rxe.o(-2, 44));
                } else if (o54Var instanceof zg6) {
                    TextView d0 = i18Var.d0(1, ue6.M0(2131747389, null));
                    d0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            sqb sqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            i18 i18Var2 = i18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof fu9) {
                                        hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                        if (hgbVar != null) {
                                            hgbVar.B();
                                        }
                                    } else {
                                        i18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = i18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = i18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i18Var2.C0(o54Var2, true);
                                    i18Var2.o0();
                                    m8 m8Var3 = i18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    i18Var2.C0(null, true);
                                    i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = i18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    i18Var2.C0(null, true);
                                    i18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = i18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof t8b) {
                                        ((t8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof g89) {
                                        ((g89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof fu9) {
                                        fu9 fu9Var = (fu9) o54Var2;
                                        fu9Var.t0 = !fu9Var.t0;
                                        fu9Var.invalidate();
                                    } else {
                                        ((ce8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = i18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = i18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    d18 d18Var2 = i18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = i18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof t8b) {
                                            o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                            t8bVar.setDelegate(i18Var2);
                                            d18Var2.addView(t8bVar);
                                            i18Var2.c0();
                                            sqbVar = t8bVar;
                                        } else if (o54Var2 instanceof sqb) {
                                            sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                            sqbVar2.setDelegate(i18Var2);
                                            sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                            d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                            i18Var2.c0();
                                            sqbVar = sqbVar2;
                                        }
                                        i18Var2.A0(sqbVar);
                                        i18Var2.C0(null, true);
                                        i18Var2.a0(sqbVar);
                                    }
                                    m8 m8Var8 = i18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d0, rxe.o(-2, 44));
                } else if (o54Var instanceof w96) {
                    TextView d02 = i18Var.d0(1, ue6.M0(2131747389, null));
                    d02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            sqb sqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            i18 i18Var2 = i18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof fu9) {
                                        hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                        if (hgbVar != null) {
                                            hgbVar.B();
                                        }
                                    } else {
                                        i18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = i18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = i18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i18Var2.C0(o54Var2, true);
                                    i18Var2.o0();
                                    m8 m8Var3 = i18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    i18Var2.C0(null, true);
                                    i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = i18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    i18Var2.C0(null, true);
                                    i18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = i18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof t8b) {
                                        ((t8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof g89) {
                                        ((g89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof fu9) {
                                        fu9 fu9Var = (fu9) o54Var2;
                                        fu9Var.t0 = !fu9Var.t0;
                                        fu9Var.invalidate();
                                    } else {
                                        ((ce8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = i18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = i18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    d18 d18Var2 = i18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = i18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof t8b) {
                                            o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                            t8bVar.setDelegate(i18Var2);
                                            d18Var2.addView(t8bVar);
                                            i18Var2.c0();
                                            sqbVar = t8bVar;
                                        } else if (o54Var2 instanceof sqb) {
                                            sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                            sqbVar2.setDelegate(i18Var2);
                                            sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                            d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                            i18Var2.c0();
                                            sqbVar = sqbVar2;
                                        }
                                        i18Var2.A0(sqbVar);
                                        i18Var2.C0(null, true);
                                        i18Var2.a0(sqbVar);
                                    }
                                    m8 m8Var8 = i18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d02, rxe.o(-2, 44));
                }
                if ((o54Var instanceof t8b) || (o54Var instanceof fu9) || (o54Var instanceof ce8) || (o54Var instanceof g89)) {
                    TextView d03 = i18Var.d0(4, ue6.M0(2131750642, null));
                    d03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            sqb sqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            i18 i18Var2 = i18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof fu9) {
                                        hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                        if (hgbVar != null) {
                                            hgbVar.B();
                                        }
                                    } else {
                                        i18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = i18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = i18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i18Var2.C0(o54Var2, true);
                                    i18Var2.o0();
                                    m8 m8Var3 = i18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    i18Var2.C0(null, true);
                                    i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = i18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    i18Var2.C0(null, true);
                                    i18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = i18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof t8b) {
                                        ((t8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof g89) {
                                        ((g89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof fu9) {
                                        fu9 fu9Var = (fu9) o54Var2;
                                        fu9Var.t0 = !fu9Var.t0;
                                        fu9Var.invalidate();
                                    } else {
                                        ((ce8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = i18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = i18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    d18 d18Var2 = i18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = i18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof t8b) {
                                            o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                            t8bVar.setDelegate(i18Var2);
                                            d18Var2.addView(t8bVar);
                                            i18Var2.c0();
                                            sqbVar = t8bVar;
                                        } else if (o54Var2 instanceof sqb) {
                                            sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                            sqbVar2.setDelegate(i18Var2);
                                            sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                            d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                            i18Var2.c0();
                                            sqbVar = sqbVar2;
                                        }
                                        i18Var2.A0(sqbVar);
                                        i18Var2.C0(null, true);
                                        i18Var2.a0(sqbVar);
                                    }
                                    m8 m8Var8 = i18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d03, rxe.o(-2, 44));
                }
                boolean z2 = o54Var instanceof ce8;
                if (d18Var.indexOfChild(o54Var) != d18Var.getChildCount() - 1 && !(o54Var instanceof g89)) {
                    TextView textView3 = new TextView(i18Var.getContext());
                    xtb.X(textView3, zsb.E8, un5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(gl.o());
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ue6.M0(2131747394, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            sqb sqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            i18 i18Var2 = i18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof fu9) {
                                        hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                        if (hgbVar != null) {
                                            hgbVar.B();
                                        }
                                    } else {
                                        i18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = i18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = i18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i18Var2.C0(o54Var2, true);
                                    i18Var2.o0();
                                    m8 m8Var3 = i18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    i18Var2.C0(null, true);
                                    i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = i18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    i18Var2.C0(null, true);
                                    i18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = i18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof t8b) {
                                        ((t8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof g89) {
                                        ((g89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof fu9) {
                                        fu9 fu9Var = (fu9) o54Var2;
                                        fu9Var.t0 = !fu9Var.t0;
                                        fu9Var.invalidate();
                                    } else {
                                        ((ce8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = i18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = i18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    d18 d18Var2 = i18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = i18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof t8b) {
                                            o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                            t8bVar.setDelegate(i18Var2);
                                            d18Var2.addView(t8bVar);
                                            i18Var2.c0();
                                            sqbVar = t8bVar;
                                        } else if (o54Var2 instanceof sqb) {
                                            sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                            sqbVar2.setDelegate(i18Var2);
                                            sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                            d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                            i18Var2.c0();
                                            sqbVar = sqbVar2;
                                        }
                                        i18Var2.A0(sqbVar);
                                        i18Var2.C0(null, true);
                                        i18Var2.a0(sqbVar);
                                    }
                                    m8 m8Var8 = i18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, rxe.o(-2, 44));
                } else if (!(o54Var instanceof yc1) && !z2 && !z && !(o54Var instanceof fu9) && !(o54Var instanceof zg6) && !(o54Var instanceof j2d) && !(o54Var instanceof w96) && !(o54Var instanceof g89)) {
                    TextView textView4 = new TextView(i18Var.getContext());
                    xtb.X(textView4, zsb.E8, un5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(gl.o());
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ue6.M0(2131747390, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            sqb sqbVar;
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            i18 i18Var2 = i18Var;
                            switch (b2) {
                                case 0:
                                    if (o54Var2 instanceof fu9) {
                                        hgb hgbVar = ((vfb) i18Var2).u2.d1;
                                        if (hgbVar != null) {
                                            hgbVar.B();
                                        }
                                    } else {
                                        i18Var2.B0(o54Var2);
                                    }
                                    m8 m8Var = i18Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((sqb) o54Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    m8 m8Var2 = i18Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i18Var2.C0(o54Var2, true);
                                    i18Var2.o0();
                                    m8 m8Var3 = i18Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    i18Var2.C0(null, true);
                                    i18Var2.K0((zg6) o54Var2, new td7(i18Var2, o54Var2, (byte) 5));
                                    m8 m8Var4 = i18Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    i18Var2.C0(null, true);
                                    i18Var2.J0((w96) o54Var2);
                                    m8 m8Var5 = i18Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (o54Var2 instanceof t8b) {
                                        ((t8b) o54Var2).r(true);
                                    } else if (o54Var2 instanceof g89) {
                                        ((g89) o54Var2).r(true);
                                    } else if (o54Var2 instanceof fu9) {
                                        fu9 fu9Var = (fu9) o54Var2;
                                        fu9Var.t0 = !fu9Var.t0;
                                        fu9Var.invalidate();
                                    } else {
                                        ((ce8) o54Var2).r(true);
                                    }
                                    m8 m8Var6 = i18Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    o54Var2.bringToFront();
                                    m8 m8Var7 = i18Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    d18 d18Var2 = i18Var2.H0;
                                    if (o54Var2 != null) {
                                        PointF P0 = i18Var2.P0(o54Var2);
                                        if (o54Var2 instanceof t8b) {
                                            o54 t8bVar = new t8b(i18Var2.getContext(), (t8b) o54Var2, P0);
                                            t8bVar.setDelegate(i18Var2);
                                            d18Var2.addView(t8bVar);
                                            i18Var2.c0();
                                            sqbVar = t8bVar;
                                        } else if (o54Var2 instanceof sqb) {
                                            sqb sqbVar2 = new sqb(i18Var2.getContext(), (sqb) o54Var2, P0);
                                            sqbVar2.setDelegate(i18Var2);
                                            sqbVar2.setMaxWidth(i18Var2.H1 - gl.M(32.0f));
                                            d18Var2.addView(sqbVar2, rxe.c(-2.0f, -2));
                                            i18Var2.c0();
                                            sqbVar = sqbVar2;
                                        }
                                        i18Var2.A0(sqbVar);
                                        i18Var2.C0(null, true);
                                        i18Var2.a0(sqbVar);
                                    }
                                    m8 m8Var8 = i18Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        i18Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, rxe.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = zsb.i6;
                    int v0 = zsb.v0(i5, un5Var);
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
                    xtb.R(childAt, zsb.a0(v0, i, i2, i3, i6), null, xtb.M(i5), un5Var);
                }
                i18Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
