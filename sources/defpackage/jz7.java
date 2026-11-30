package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jz7 implements Runnable {
    public final byte a;
    public final h08 b;
    public final t44 c;

    public jz7(h08 h08Var, t44 t44Var, byte b) {
        this.a = b;
        this.b = h08Var;
        this.c = t44Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final t44 t44Var = this.c;
        final h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.B0(t44Var);
                return;
            default:
                c08 c08Var = h08Var.H0;
                sz7 sz7Var = h08Var.E1;
                xm5 xm5Var = h08Var.w1;
                LinearLayout linearLayout = new LinearLayout(h08Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = t44Var instanceof k67;
                if (!z) {
                    TextView textView = new TextView(h08Var.getContext());
                    vsb.X(textView, xrb.E8, xm5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(hl.o());
                    textView.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(xd6.M0(2131747391, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ppb ppbVar;
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b2) {
                                case 0:
                                    if (t44Var2 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var2);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h08Var2.C0(t44Var2, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var2);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (t44Var2 instanceof r7b) {
                                        ((r7b) t44Var2).r(true);
                                    } else if (t44Var2 instanceof g79) {
                                        ((g79) t44Var2).r(true);
                                    } else if (t44Var2 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var2;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var2).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    t44Var2.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var2 != null) {
                                        PointF P0 = h08Var2.P0(t44Var2);
                                        if (t44Var2 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            ppbVar = r7bVar;
                                        } else if (t44Var2 instanceof ppb) {
                                            ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                            ppbVar2.setDelegate(h08Var2);
                                            ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            ppbVar = ppbVar2;
                                        }
                                        h08Var2.A0(ppbVar);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(ppbVar);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, rwe.o(-2, 44));
                }
                if (t44Var instanceof ppb) {
                    TextView textView2 = new TextView(h08Var.getContext());
                    vsb.X(textView2, xrb.E8, xm5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(hl.o());
                    textView2.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((sz7Var.c() && !sz7Var.d) || h08Var.n2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(xd6.M0(2131747154, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                ppb ppbVar;
                                byte b2 = r3;
                                t44 t44Var2 = t44Var;
                                h08 h08Var2 = h08Var;
                                switch (b2) {
                                    case 0:
                                        if (t44Var2 instanceof gt9) {
                                            gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                            if (gfbVar != null) {
                                                gfbVar.B();
                                            }
                                        } else {
                                            h08Var2.B0(t44Var2);
                                        }
                                        m8 m8Var = h08Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        m8 m8Var2 = h08Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        h08Var2.C0(t44Var2, true);
                                        h08Var2.o0();
                                        m8 m8Var3 = h08Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        h08Var2.C0(null, true);
                                        h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                        m8 m8Var4 = h08Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        h08Var2.C0(null, true);
                                        h08Var2.J0((y86) t44Var2);
                                        m8 m8Var5 = h08Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (t44Var2 instanceof r7b) {
                                            ((r7b) t44Var2).r(true);
                                        } else if (t44Var2 instanceof g79) {
                                            ((g79) t44Var2).r(true);
                                        } else if (t44Var2 instanceof gt9) {
                                            gt9 gt9Var = (gt9) t44Var2;
                                            gt9Var.t0 = !gt9Var.t0;
                                            gt9Var.invalidate();
                                        } else {
                                            ((cd8) t44Var2).r(true);
                                        }
                                        m8 m8Var6 = h08Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        t44Var2.bringToFront();
                                        m8 m8Var7 = h08Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        c08 c08Var2 = h08Var2.H0;
                                        if (t44Var2 != null) {
                                            PointF P0 = h08Var2.P0(t44Var2);
                                            if (t44Var2 instanceof r7b) {
                                                t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                                r7bVar.setDelegate(h08Var2);
                                                c08Var2.addView(r7bVar);
                                                h08Var2.c0();
                                                ppbVar = r7bVar;
                                            } else if (t44Var2 instanceof ppb) {
                                                ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                                ppbVar2.setDelegate(h08Var2);
                                                ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                                c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                                h08Var2.c0();
                                                ppbVar = ppbVar2;
                                            }
                                            h08Var2.A0(ppbVar);
                                            h08Var2.C0(null, true);
                                            h08Var2.a0(ppbVar);
                                        }
                                        m8 m8Var8 = h08Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(xd6.M0(2131747389, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                ppb ppbVar;
                                byte b2 = r3;
                                t44 t44Var2 = t44Var;
                                h08 h08Var2 = h08Var;
                                switch (b2) {
                                    case 0:
                                        if (t44Var2 instanceof gt9) {
                                            gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                            if (gfbVar != null) {
                                                gfbVar.B();
                                            }
                                        } else {
                                            h08Var2.B0(t44Var2);
                                        }
                                        m8 m8Var = h08Var2.x1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        m8 m8Var2 = h08Var2.x1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        h08Var2.C0(t44Var2, true);
                                        h08Var2.o0();
                                        m8 m8Var3 = h08Var2.x1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        h08Var2.C0(null, true);
                                        h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                        m8 m8Var4 = h08Var2.x1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        h08Var2.C0(null, true);
                                        h08Var2.J0((y86) t44Var2);
                                        m8 m8Var5 = h08Var2.x1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (t44Var2 instanceof r7b) {
                                            ((r7b) t44Var2).r(true);
                                        } else if (t44Var2 instanceof g79) {
                                            ((g79) t44Var2).r(true);
                                        } else if (t44Var2 instanceof gt9) {
                                            gt9 gt9Var = (gt9) t44Var2;
                                            gt9Var.t0 = !gt9Var.t0;
                                            gt9Var.invalidate();
                                        } else {
                                            ((cd8) t44Var2).r(true);
                                        }
                                        m8 m8Var6 = h08Var2.x1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        t44Var2.bringToFront();
                                        m8 m8Var7 = h08Var2.x1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        c08 c08Var2 = h08Var2.H0;
                                        if (t44Var2 != null) {
                                            PointF P0 = h08Var2.P0(t44Var2);
                                            if (t44Var2 instanceof r7b) {
                                                t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                                r7bVar.setDelegate(h08Var2);
                                                c08Var2.addView(r7bVar);
                                                h08Var2.c0();
                                                ppbVar = r7bVar;
                                            } else if (t44Var2 instanceof ppb) {
                                                ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                                ppbVar2.setDelegate(h08Var2);
                                                ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                                c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                                h08Var2.c0();
                                                ppbVar = ppbVar2;
                                            }
                                            h08Var2.A0(ppbVar);
                                            h08Var2.C0(null, true);
                                            h08Var2.a0(ppbVar);
                                        }
                                        m8 m8Var8 = h08Var2.x1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            h08Var2.x1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, rwe.o(-2, 44));
                } else if (t44Var instanceof cg6) {
                    TextView d0 = h08Var.d0(1, xd6.M0(2131747389, null));
                    d0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ppb ppbVar;
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b2) {
                                case 0:
                                    if (t44Var2 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var2);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h08Var2.C0(t44Var2, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var2);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (t44Var2 instanceof r7b) {
                                        ((r7b) t44Var2).r(true);
                                    } else if (t44Var2 instanceof g79) {
                                        ((g79) t44Var2).r(true);
                                    } else if (t44Var2 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var2;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var2).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    t44Var2.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var2 != null) {
                                        PointF P0 = h08Var2.P0(t44Var2);
                                        if (t44Var2 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            ppbVar = r7bVar;
                                        } else if (t44Var2 instanceof ppb) {
                                            ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                            ppbVar2.setDelegate(h08Var2);
                                            ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            ppbVar = ppbVar2;
                                        }
                                        h08Var2.A0(ppbVar);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(ppbVar);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d0, rwe.o(-2, 44));
                } else if (t44Var instanceof y86) {
                    TextView d02 = h08Var.d0(1, xd6.M0(2131747389, null));
                    d02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ppb ppbVar;
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b2) {
                                case 0:
                                    if (t44Var2 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var2);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h08Var2.C0(t44Var2, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var2);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (t44Var2 instanceof r7b) {
                                        ((r7b) t44Var2).r(true);
                                    } else if (t44Var2 instanceof g79) {
                                        ((g79) t44Var2).r(true);
                                    } else if (t44Var2 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var2;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var2).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    t44Var2.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var2 != null) {
                                        PointF P0 = h08Var2.P0(t44Var2);
                                        if (t44Var2 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            ppbVar = r7bVar;
                                        } else if (t44Var2 instanceof ppb) {
                                            ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                            ppbVar2.setDelegate(h08Var2);
                                            ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            ppbVar = ppbVar2;
                                        }
                                        h08Var2.A0(ppbVar);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(ppbVar);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d02, rwe.o(-2, 44));
                }
                if ((t44Var instanceof r7b) || (t44Var instanceof gt9) || (t44Var instanceof cd8) || (t44Var instanceof g79)) {
                    TextView d03 = h08Var.d0(4, xd6.M0(2131750642, null));
                    d03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ppb ppbVar;
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b2) {
                                case 0:
                                    if (t44Var2 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var2);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h08Var2.C0(t44Var2, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var2);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (t44Var2 instanceof r7b) {
                                        ((r7b) t44Var2).r(true);
                                    } else if (t44Var2 instanceof g79) {
                                        ((g79) t44Var2).r(true);
                                    } else if (t44Var2 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var2;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var2).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    t44Var2.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var2 != null) {
                                        PointF P0 = h08Var2.P0(t44Var2);
                                        if (t44Var2 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            ppbVar = r7bVar;
                                        } else if (t44Var2 instanceof ppb) {
                                            ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                            ppbVar2.setDelegate(h08Var2);
                                            ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            ppbVar = ppbVar2;
                                        }
                                        h08Var2.A0(ppbVar);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(ppbVar);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d03, rwe.o(-2, 44));
                }
                boolean z2 = t44Var instanceof cd8;
                if (c08Var.indexOfChild(t44Var) != c08Var.getChildCount() - 1 && !(t44Var instanceof g79)) {
                    TextView textView3 = new TextView(h08Var.getContext());
                    vsb.X(textView3, xrb.E8, xm5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(hl.o());
                    textView3.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(xd6.M0(2131747394, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ppb ppbVar;
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b2) {
                                case 0:
                                    if (t44Var2 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var2);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h08Var2.C0(t44Var2, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var2);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (t44Var2 instanceof r7b) {
                                        ((r7b) t44Var2).r(true);
                                    } else if (t44Var2 instanceof g79) {
                                        ((g79) t44Var2).r(true);
                                    } else if (t44Var2 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var2;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var2).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    t44Var2.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var2 != null) {
                                        PointF P0 = h08Var2.P0(t44Var2);
                                        if (t44Var2 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            ppbVar = r7bVar;
                                        } else if (t44Var2 instanceof ppb) {
                                            ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                            ppbVar2.setDelegate(h08Var2);
                                            ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            ppbVar = ppbVar2;
                                        }
                                        h08Var2.A0(ppbVar);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(ppbVar);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, rwe.o(-2, 44));
                } else if (!(t44Var instanceof nc1) && !z2 && !z && !(t44Var instanceof gt9) && !(t44Var instanceof cg6) && !(t44Var instanceof j1d) && !(t44Var instanceof y86) && !(t44Var instanceof g79)) {
                    TextView textView4 = new TextView(h08Var.getContext());
                    vsb.X(textView4, xrb.E8, xm5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(hl.o());
                    textView4.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(xd6.M0(2131747390, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ppb ppbVar;
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            h08 h08Var2 = h08Var;
                            switch (b2) {
                                case 0:
                                    if (t44Var2 instanceof gt9) {
                                        gfb gfbVar = ((ueb) h08Var2).u2.d1;
                                        if (gfbVar != null) {
                                            gfbVar.B();
                                        }
                                    } else {
                                        h08Var2.B0(t44Var2);
                                    }
                                    m8 m8Var = h08Var2.x1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ppb) t44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    m8 m8Var2 = h08Var2.x1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h08Var2.C0(t44Var2, true);
                                    h08Var2.o0();
                                    m8 m8Var3 = h08Var2.x1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    h08Var2.C0(null, true);
                                    h08Var2.K0((cg6) t44Var2, new sc7(h08Var2, t44Var2, (byte) 5));
                                    m8 m8Var4 = h08Var2.x1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    h08Var2.C0(null, true);
                                    h08Var2.J0((y86) t44Var2);
                                    m8 m8Var5 = h08Var2.x1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (t44Var2 instanceof r7b) {
                                        ((r7b) t44Var2).r(true);
                                    } else if (t44Var2 instanceof g79) {
                                        ((g79) t44Var2).r(true);
                                    } else if (t44Var2 instanceof gt9) {
                                        gt9 gt9Var = (gt9) t44Var2;
                                        gt9Var.t0 = !gt9Var.t0;
                                        gt9Var.invalidate();
                                    } else {
                                        ((cd8) t44Var2).r(true);
                                    }
                                    m8 m8Var6 = h08Var2.x1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    t44Var2.bringToFront();
                                    m8 m8Var7 = h08Var2.x1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c08 c08Var2 = h08Var2.H0;
                                    if (t44Var2 != null) {
                                        PointF P0 = h08Var2.P0(t44Var2);
                                        if (t44Var2 instanceof r7b) {
                                            t44 r7bVar = new r7b(h08Var2.getContext(), (r7b) t44Var2, P0);
                                            r7bVar.setDelegate(h08Var2);
                                            c08Var2.addView(r7bVar);
                                            h08Var2.c0();
                                            ppbVar = r7bVar;
                                        } else if (t44Var2 instanceof ppb) {
                                            ppb ppbVar2 = new ppb(h08Var2.getContext(), (ppb) t44Var2, P0);
                                            ppbVar2.setDelegate(h08Var2);
                                            ppbVar2.setMaxWidth(h08Var2.H1 - hl.M(32.0f));
                                            c08Var2.addView(ppbVar2, rwe.c(-2.0f, -2));
                                            h08Var2.c0();
                                            ppbVar = ppbVar2;
                                        }
                                        h08Var2.A0(ppbVar);
                                        h08Var2.C0(null, true);
                                        h08Var2.a0(ppbVar);
                                    }
                                    m8 m8Var8 = h08Var2.x1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        h08Var2.x1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, rwe.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = xrb.i6;
                    int v0 = xrb.v0(i5, xm5Var);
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
                    vsb.R(childAt, xrb.a0(v0, i, i2, i3, i6), null, vsb.M(i5), xm5Var);
                }
                h08Var.y1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
