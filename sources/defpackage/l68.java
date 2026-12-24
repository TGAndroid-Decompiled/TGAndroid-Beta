package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class l68 implements Runnable {
    public final byte a;
    public final l78 b;
    public final e74 c;

    public l68(l78 l78Var, e74 e74Var, byte b) {
        this.a = b;
        this.b = l78Var;
        this.c = e74Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final e74 e74Var = this.c;
        final l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.v0(e74Var);
                return;
            default:
                h78 h78Var = l78Var.s0;
                w68 w68Var = l78Var.r1;
                rr5 rr5Var = l78Var.j1;
                LinearLayout linearLayout = new LinearLayout(l78Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = e74Var instanceof pb7;
                if (!z) {
                    TextView textView = new TextView(l78Var.getContext());
                    r1c.X(textView, p0c.y8, rr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(wi6.M0(2131747265, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hyb hybVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    l78Var2.x0(e74Var2, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var2);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof rfb) {
                                        ((rfb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof te9) {
                                        ((te9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var2;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = l78Var2.K0(e74Var2);
                                        if (e74Var2 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            hybVar = rfbVar;
                                        } else if (e74Var2 instanceof hyb) {
                                            hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                            hybVar2.setDelegate(l78Var2);
                                            hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            hybVar = hybVar2;
                                        }
                                        l78Var2.u0(hybVar);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(hybVar);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, n6f.o(-2, 44));
                }
                if (e74Var instanceof hyb) {
                    TextView textView2 = new TextView(l78Var.getContext());
                    r1c.X(textView2, p0c.y8, rr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((w68Var.c() && !w68Var.d) || l78Var.a2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(wi6.M0(2131747028, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                hyb hybVar;
                                byte b2 = r3;
                                e74 e74Var2 = e74Var;
                                l78 l78Var2 = l78Var;
                                switch (b2) {
                                    case 0:
                                        if (e74Var2 instanceof k0a) {
                                            onb onbVar = ((bnb) l78Var2).h2.d1;
                                            if (onbVar != null) {
                                                onbVar.B();
                                            }
                                        } else {
                                            l78Var2.v0(e74Var2);
                                        }
                                        o8 o8Var = l78Var2.k1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        o8 o8Var2 = l78Var2.k1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        l78Var2.x0(e74Var2, true);
                                        l78Var2.i0();
                                        o8 o8Var3 = l78Var2.k1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        l78Var2.x0(null, true);
                                        l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                        o8 o8Var4 = l78Var2.k1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        l78Var2.x0(null, true);
                                        l78Var2.E0((xd6) e74Var2);
                                        o8 o8Var5 = l78Var2.k1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (e74Var2 instanceof rfb) {
                                            ((rfb) e74Var2).r(true);
                                        } else if (e74Var2 instanceof te9) {
                                            ((te9) e74Var2).r(true);
                                        } else if (e74Var2 instanceof k0a) {
                                            k0a k0aVar = (k0a) e74Var2;
                                            k0aVar.t0 = !k0aVar.t0;
                                            k0aVar.invalidate();
                                        } else {
                                            ((dk8) e74Var2).r(true);
                                        }
                                        o8 o8Var6 = l78Var2.k1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        e74Var2.bringToFront();
                                        o8 o8Var7 = l78Var2.k1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        h78 h78Var2 = l78Var2.s0;
                                        if (e74Var2 != null) {
                                            PointF K0 = l78Var2.K0(e74Var2);
                                            if (e74Var2 instanceof rfb) {
                                                e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                                rfbVar.setDelegate(l78Var2);
                                                h78Var2.addView(rfbVar);
                                                l78Var2.W();
                                                hybVar = rfbVar;
                                            } else if (e74Var2 instanceof hyb) {
                                                hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                                hybVar2.setDelegate(l78Var2);
                                                hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                                h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                                l78Var2.W();
                                                hybVar = hybVar2;
                                            }
                                            l78Var2.u0(hybVar);
                                            l78Var2.x0(null, true);
                                            l78Var2.U(hybVar);
                                        }
                                        o8 o8Var8 = l78Var2.k1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(wi6.M0(2131747263, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                hyb hybVar;
                                byte b2 = r3;
                                e74 e74Var2 = e74Var;
                                l78 l78Var2 = l78Var;
                                switch (b2) {
                                    case 0:
                                        if (e74Var2 instanceof k0a) {
                                            onb onbVar = ((bnb) l78Var2).h2.d1;
                                            if (onbVar != null) {
                                                onbVar.B();
                                            }
                                        } else {
                                            l78Var2.v0(e74Var2);
                                        }
                                        o8 o8Var = l78Var2.k1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        o8 o8Var2 = l78Var2.k1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        l78Var2.x0(e74Var2, true);
                                        l78Var2.i0();
                                        o8 o8Var3 = l78Var2.k1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        l78Var2.x0(null, true);
                                        l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                        o8 o8Var4 = l78Var2.k1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        l78Var2.x0(null, true);
                                        l78Var2.E0((xd6) e74Var2);
                                        o8 o8Var5 = l78Var2.k1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (e74Var2 instanceof rfb) {
                                            ((rfb) e74Var2).r(true);
                                        } else if (e74Var2 instanceof te9) {
                                            ((te9) e74Var2).r(true);
                                        } else if (e74Var2 instanceof k0a) {
                                            k0a k0aVar = (k0a) e74Var2;
                                            k0aVar.t0 = !k0aVar.t0;
                                            k0aVar.invalidate();
                                        } else {
                                            ((dk8) e74Var2).r(true);
                                        }
                                        o8 o8Var6 = l78Var2.k1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        e74Var2.bringToFront();
                                        o8 o8Var7 = l78Var2.k1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        h78 h78Var2 = l78Var2.s0;
                                        if (e74Var2 != null) {
                                            PointF K0 = l78Var2.K0(e74Var2);
                                            if (e74Var2 instanceof rfb) {
                                                e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                                rfbVar.setDelegate(l78Var2);
                                                h78Var2.addView(rfbVar);
                                                l78Var2.W();
                                                hybVar = rfbVar;
                                            } else if (e74Var2 instanceof hyb) {
                                                hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                                hybVar2.setDelegate(l78Var2);
                                                hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                                h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                                l78Var2.W();
                                                hybVar = hybVar2;
                                            }
                                            l78Var2.u0(hybVar);
                                            l78Var2.x0(null, true);
                                            l78Var2.U(hybVar);
                                        }
                                        o8 o8Var8 = l78Var2.k1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            l78Var2.k1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, n6f.o(-2, 44));
                } else if (e74Var instanceof bl6) {
                    TextView X = l78Var.X(1, wi6.M0(2131747263, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hyb hybVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    l78Var2.x0(e74Var2, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var2);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof rfb) {
                                        ((rfb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof te9) {
                                        ((te9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var2;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = l78Var2.K0(e74Var2);
                                        if (e74Var2 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            hybVar = rfbVar;
                                        } else if (e74Var2 instanceof hyb) {
                                            hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                            hybVar2.setDelegate(l78Var2);
                                            hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            hybVar = hybVar2;
                                        }
                                        l78Var2.u0(hybVar);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(hybVar);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, n6f.o(-2, 44));
                } else if (e74Var instanceof xd6) {
                    TextView X2 = l78Var.X(1, wi6.M0(2131747263, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hyb hybVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    l78Var2.x0(e74Var2, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var2);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof rfb) {
                                        ((rfb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof te9) {
                                        ((te9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var2;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = l78Var2.K0(e74Var2);
                                        if (e74Var2 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            hybVar = rfbVar;
                                        } else if (e74Var2 instanceof hyb) {
                                            hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                            hybVar2.setDelegate(l78Var2);
                                            hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            hybVar = hybVar2;
                                        }
                                        l78Var2.u0(hybVar);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(hybVar);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, n6f.o(-2, 44));
                }
                if ((e74Var instanceof rfb) || (e74Var instanceof k0a) || (e74Var instanceof dk8) || (e74Var instanceof te9)) {
                    TextView X3 = l78Var.X(4, wi6.M0(2131750641, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hyb hybVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    l78Var2.x0(e74Var2, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var2);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof rfb) {
                                        ((rfb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof te9) {
                                        ((te9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var2;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = l78Var2.K0(e74Var2);
                                        if (e74Var2 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            hybVar = rfbVar;
                                        } else if (e74Var2 instanceof hyb) {
                                            hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                            hybVar2.setDelegate(l78Var2);
                                            hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            hybVar = hybVar2;
                                        }
                                        l78Var2.u0(hybVar);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(hybVar);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, n6f.o(-2, 44));
                }
                boolean z2 = e74Var instanceof dk8;
                if (h78Var.indexOfChild(e74Var) != h78Var.getChildCount() - 1 && !(e74Var instanceof te9)) {
                    TextView textView3 = new TextView(l78Var.getContext());
                    r1c.X(textView3, p0c.y8, rr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(wi6.M0(2131747268, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hyb hybVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    l78Var2.x0(e74Var2, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var2);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof rfb) {
                                        ((rfb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof te9) {
                                        ((te9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var2;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = l78Var2.K0(e74Var2);
                                        if (e74Var2 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            hybVar = rfbVar;
                                        } else if (e74Var2 instanceof hyb) {
                                            hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                            hybVar2.setDelegate(l78Var2);
                                            hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            hybVar = hybVar2;
                                        }
                                        l78Var2.u0(hybVar);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(hybVar);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, n6f.o(-2, 44));
                } else if (!(e74Var instanceof vd1) && !z2 && !z && !(e74Var instanceof k0a) && !(e74Var instanceof bl6) && !(e74Var instanceof ibd) && !(e74Var instanceof xd6) && !(e74Var instanceof te9)) {
                    TextView textView4 = new TextView(l78Var.getContext());
                    r1c.X(textView4, p0c.y8, rr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(wi6.M0(2131747264, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hyb hybVar;
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            l78 l78Var2 = l78Var;
                            switch (b2) {
                                case 0:
                                    if (e74Var2 instanceof k0a) {
                                        onb onbVar = ((bnb) l78Var2).h2.d1;
                                        if (onbVar != null) {
                                            onbVar.B();
                                        }
                                    } else {
                                        l78Var2.v0(e74Var2);
                                    }
                                    o8 o8Var = l78Var2.k1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hyb) e74Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    o8 o8Var2 = l78Var2.k1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    l78Var2.x0(e74Var2, true);
                                    l78Var2.i0();
                                    o8 o8Var3 = l78Var2.k1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    l78Var2.x0(null, true);
                                    l78Var2.F0((bl6) e74Var2, new ji7(l78Var2, e74Var2, (byte) 5));
                                    o8 o8Var4 = l78Var2.k1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    l78Var2.x0(null, true);
                                    l78Var2.E0((xd6) e74Var2);
                                    o8 o8Var5 = l78Var2.k1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (e74Var2 instanceof rfb) {
                                        ((rfb) e74Var2).r(true);
                                    } else if (e74Var2 instanceof te9) {
                                        ((te9) e74Var2).r(true);
                                    } else if (e74Var2 instanceof k0a) {
                                        k0a k0aVar = (k0a) e74Var2;
                                        k0aVar.t0 = !k0aVar.t0;
                                        k0aVar.invalidate();
                                    } else {
                                        ((dk8) e74Var2).r(true);
                                    }
                                    o8 o8Var6 = l78Var2.k1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    e74Var2.bringToFront();
                                    o8 o8Var7 = l78Var2.k1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    h78 h78Var2 = l78Var2.s0;
                                    if (e74Var2 != null) {
                                        PointF K0 = l78Var2.K0(e74Var2);
                                        if (e74Var2 instanceof rfb) {
                                            e74 rfbVar = new rfb(l78Var2.getContext(), (rfb) e74Var2, K0);
                                            rfbVar.setDelegate(l78Var2);
                                            h78Var2.addView(rfbVar);
                                            l78Var2.W();
                                            hybVar = rfbVar;
                                        } else if (e74Var2 instanceof hyb) {
                                            hyb hybVar2 = new hyb(l78Var2.getContext(), (hyb) e74Var2, K0);
                                            hybVar2.setDelegate(l78Var2);
                                            hybVar2.setMaxWidth(l78Var2.u1 - bm.M(32.0f));
                                            h78Var2.addView(hybVar2, n6f.c(-2.0f, -2));
                                            l78Var2.W();
                                            hybVar = hybVar2;
                                        }
                                        l78Var2.u0(hybVar);
                                        l78Var2.x0(null, true);
                                        l78Var2.U(hybVar);
                                    }
                                    o8 o8Var8 = l78Var2.k1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        l78Var2.k1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, n6f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = p0c.c6;
                    int u0 = p0c.u0(i5, rr5Var);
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
                    r1c.R(childAt, p0c.Y(u0, i, i2, i3, i6), null, r1c.M(i5), rr5Var);
                }
                l78Var.l1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
