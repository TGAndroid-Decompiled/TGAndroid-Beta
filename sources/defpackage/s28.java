package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class s28 implements Runnable {
    public final byte a;
    public final q38 b;
    public final n64 c;

    public s28(q38 q38Var, n64 n64Var, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = n64Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final n64 n64Var = this.c;
        final q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.v0(n64Var);
                return;
            default:
                l38 l38Var = q38Var.r0;
                b38 b38Var = q38Var.o1;
                dp5 dp5Var = q38Var.g1;
                LinearLayout linearLayout = new LinearLayout(q38Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = n64Var instanceof u87;
                if (!z) {
                    TextView textView = new TextView(q38Var.getContext());
                    qwb.X(textView, svb.E8, dp5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(ul.o());
                    textView.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(fg6.M0(2131747347, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ktb ktbVar;
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            q38 q38Var2 = q38Var;
                            switch (b2) {
                                case 0:
                                    if (n64Var2 instanceof rw9) {
                                        ajb ajbVar = ((oib) q38Var2).e2.d1;
                                        if (ajbVar != null) {
                                            ajbVar.B();
                                        }
                                    } else {
                                        q38Var2.v0(n64Var2);
                                    }
                                    o8 o8Var = q38Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    o8 o8Var2 = q38Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q38Var2.x0(n64Var2, true);
                                    q38Var2.i0();
                                    o8 o8Var3 = q38Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q38Var2.x0(null, true);
                                    q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                    o8 o8Var4 = q38Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q38Var2.x0(null, true);
                                    q38Var2.E0((gb6) n64Var2);
                                    o8 o8Var5 = q38Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n64Var2 instanceof mbb) {
                                        ((mbb) n64Var2).r(true);
                                    } else if (n64Var2 instanceof ta9) {
                                        ((ta9) n64Var2).r(true);
                                    } else if (n64Var2 instanceof rw9) {
                                        rw9 rw9Var = (rw9) n64Var2;
                                        rw9Var.t0 = !rw9Var.t0;
                                        rw9Var.invalidate();
                                    } else {
                                        ((lg8) n64Var2).r(true);
                                    }
                                    o8 o8Var6 = q38Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n64Var2.bringToFront();
                                    o8 o8Var7 = q38Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    l38 l38Var2 = q38Var2.r0;
                                    if (n64Var2 != null) {
                                        PointF K0 = q38Var2.K0(n64Var2);
                                        if (n64Var2 instanceof mbb) {
                                            n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                            mbbVar.setDelegate(q38Var2);
                                            l38Var2.addView(mbbVar);
                                            q38Var2.W();
                                            ktbVar = mbbVar;
                                        } else if (n64Var2 instanceof ktb) {
                                            ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                            ktbVar2.setDelegate(q38Var2);
                                            ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                            l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                            q38Var2.W();
                                            ktbVar = ktbVar2;
                                        }
                                        q38Var2.u0(ktbVar);
                                        q38Var2.x0(null, true);
                                        q38Var2.U(ktbVar);
                                    }
                                    o8 o8Var8 = q38Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, n0f.o(-2, 44));
                }
                if (n64Var instanceof ktb) {
                    TextView textView2 = new TextView(q38Var.getContext());
                    qwb.X(textView2, svb.E8, dp5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(ul.o());
                    textView2.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((b38Var.c() && !b38Var.d) || q38Var.X1 > 0) {
                        textView2.setTag(3);
                        textView2.setText(fg6.M0(2131747110, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                ktb ktbVar;
                                byte b2 = r3;
                                n64 n64Var2 = n64Var;
                                q38 q38Var2 = q38Var;
                                switch (b2) {
                                    case 0:
                                        if (n64Var2 instanceof rw9) {
                                            ajb ajbVar = ((oib) q38Var2).e2.d1;
                                            if (ajbVar != null) {
                                                ajbVar.B();
                                            }
                                        } else {
                                            q38Var2.v0(n64Var2);
                                        }
                                        o8 o8Var = q38Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        o8 o8Var2 = q38Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        q38Var2.x0(n64Var2, true);
                                        q38Var2.i0();
                                        o8 o8Var3 = q38Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        q38Var2.x0(null, true);
                                        q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                        o8 o8Var4 = q38Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        q38Var2.x0(null, true);
                                        q38Var2.E0((gb6) n64Var2);
                                        o8 o8Var5 = q38Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (n64Var2 instanceof mbb) {
                                            ((mbb) n64Var2).r(true);
                                        } else if (n64Var2 instanceof ta9) {
                                            ((ta9) n64Var2).r(true);
                                        } else if (n64Var2 instanceof rw9) {
                                            rw9 rw9Var = (rw9) n64Var2;
                                            rw9Var.t0 = !rw9Var.t0;
                                            rw9Var.invalidate();
                                        } else {
                                            ((lg8) n64Var2).r(true);
                                        }
                                        o8 o8Var6 = q38Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        n64Var2.bringToFront();
                                        o8 o8Var7 = q38Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        l38 l38Var2 = q38Var2.r0;
                                        if (n64Var2 != null) {
                                            PointF K0 = q38Var2.K0(n64Var2);
                                            if (n64Var2 instanceof mbb) {
                                                n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                                mbbVar.setDelegate(q38Var2);
                                                l38Var2.addView(mbbVar);
                                                q38Var2.W();
                                                ktbVar = mbbVar;
                                            } else if (n64Var2 instanceof ktb) {
                                                ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                                ktbVar2.setDelegate(q38Var2);
                                                ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                                l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                                q38Var2.W();
                                                ktbVar = ktbVar2;
                                            }
                                            q38Var2.u0(ktbVar);
                                            q38Var2.x0(null, true);
                                            q38Var2.U(ktbVar);
                                        }
                                        o8 o8Var8 = q38Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(fg6.M0(2131747345, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                ktb ktbVar;
                                byte b2 = r3;
                                n64 n64Var2 = n64Var;
                                q38 q38Var2 = q38Var;
                                switch (b2) {
                                    case 0:
                                        if (n64Var2 instanceof rw9) {
                                            ajb ajbVar = ((oib) q38Var2).e2.d1;
                                            if (ajbVar != null) {
                                                ajbVar.B();
                                            }
                                        } else {
                                            q38Var2.v0(n64Var2);
                                        }
                                        o8 o8Var = q38Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        o8 o8Var2 = q38Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        q38Var2.x0(n64Var2, true);
                                        q38Var2.i0();
                                        o8 o8Var3 = q38Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        q38Var2.x0(null, true);
                                        q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                        o8 o8Var4 = q38Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        q38Var2.x0(null, true);
                                        q38Var2.E0((gb6) n64Var2);
                                        o8 o8Var5 = q38Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (n64Var2 instanceof mbb) {
                                            ((mbb) n64Var2).r(true);
                                        } else if (n64Var2 instanceof ta9) {
                                            ((ta9) n64Var2).r(true);
                                        } else if (n64Var2 instanceof rw9) {
                                            rw9 rw9Var = (rw9) n64Var2;
                                            rw9Var.t0 = !rw9Var.t0;
                                            rw9Var.invalidate();
                                        } else {
                                            ((lg8) n64Var2).r(true);
                                        }
                                        o8 o8Var6 = q38Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        n64Var2.bringToFront();
                                        o8 o8Var7 = q38Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        l38 l38Var2 = q38Var2.r0;
                                        if (n64Var2 != null) {
                                            PointF K0 = q38Var2.K0(n64Var2);
                                            if (n64Var2 instanceof mbb) {
                                                n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                                mbbVar.setDelegate(q38Var2);
                                                l38Var2.addView(mbbVar);
                                                q38Var2.W();
                                                ktbVar = mbbVar;
                                            } else if (n64Var2 instanceof ktb) {
                                                ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                                ktbVar2.setDelegate(q38Var2);
                                                ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                                l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                                q38Var2.W();
                                                ktbVar = ktbVar2;
                                            }
                                            q38Var2.u0(ktbVar);
                                            q38Var2.x0(null, true);
                                            q38Var2.U(ktbVar);
                                        }
                                        o8 o8Var8 = q38Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            q38Var2.h1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, n0f.o(-2, 44));
                } else if (n64Var instanceof ki6) {
                    TextView X = q38Var.X(1, fg6.M0(2131747345, null));
                    X.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ktb ktbVar;
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            q38 q38Var2 = q38Var;
                            switch (b2) {
                                case 0:
                                    if (n64Var2 instanceof rw9) {
                                        ajb ajbVar = ((oib) q38Var2).e2.d1;
                                        if (ajbVar != null) {
                                            ajbVar.B();
                                        }
                                    } else {
                                        q38Var2.v0(n64Var2);
                                    }
                                    o8 o8Var = q38Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    o8 o8Var2 = q38Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q38Var2.x0(n64Var2, true);
                                    q38Var2.i0();
                                    o8 o8Var3 = q38Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q38Var2.x0(null, true);
                                    q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                    o8 o8Var4 = q38Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q38Var2.x0(null, true);
                                    q38Var2.E0((gb6) n64Var2);
                                    o8 o8Var5 = q38Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n64Var2 instanceof mbb) {
                                        ((mbb) n64Var2).r(true);
                                    } else if (n64Var2 instanceof ta9) {
                                        ((ta9) n64Var2).r(true);
                                    } else if (n64Var2 instanceof rw9) {
                                        rw9 rw9Var = (rw9) n64Var2;
                                        rw9Var.t0 = !rw9Var.t0;
                                        rw9Var.invalidate();
                                    } else {
                                        ((lg8) n64Var2).r(true);
                                    }
                                    o8 o8Var6 = q38Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n64Var2.bringToFront();
                                    o8 o8Var7 = q38Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    l38 l38Var2 = q38Var2.r0;
                                    if (n64Var2 != null) {
                                        PointF K0 = q38Var2.K0(n64Var2);
                                        if (n64Var2 instanceof mbb) {
                                            n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                            mbbVar.setDelegate(q38Var2);
                                            l38Var2.addView(mbbVar);
                                            q38Var2.W();
                                            ktbVar = mbbVar;
                                        } else if (n64Var2 instanceof ktb) {
                                            ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                            ktbVar2.setDelegate(q38Var2);
                                            ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                            l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                            q38Var2.W();
                                            ktbVar = ktbVar2;
                                        }
                                        q38Var2.u0(ktbVar);
                                        q38Var2.x0(null, true);
                                        q38Var2.U(ktbVar);
                                    }
                                    o8 o8Var8 = q38Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X, n0f.o(-2, 44));
                } else if (n64Var instanceof gb6) {
                    TextView X2 = q38Var.X(1, fg6.M0(2131747345, null));
                    X2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ktb ktbVar;
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            q38 q38Var2 = q38Var;
                            switch (b2) {
                                case 0:
                                    if (n64Var2 instanceof rw9) {
                                        ajb ajbVar = ((oib) q38Var2).e2.d1;
                                        if (ajbVar != null) {
                                            ajbVar.B();
                                        }
                                    } else {
                                        q38Var2.v0(n64Var2);
                                    }
                                    o8 o8Var = q38Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    o8 o8Var2 = q38Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q38Var2.x0(n64Var2, true);
                                    q38Var2.i0();
                                    o8 o8Var3 = q38Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q38Var2.x0(null, true);
                                    q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                    o8 o8Var4 = q38Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q38Var2.x0(null, true);
                                    q38Var2.E0((gb6) n64Var2);
                                    o8 o8Var5 = q38Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n64Var2 instanceof mbb) {
                                        ((mbb) n64Var2).r(true);
                                    } else if (n64Var2 instanceof ta9) {
                                        ((ta9) n64Var2).r(true);
                                    } else if (n64Var2 instanceof rw9) {
                                        rw9 rw9Var = (rw9) n64Var2;
                                        rw9Var.t0 = !rw9Var.t0;
                                        rw9Var.invalidate();
                                    } else {
                                        ((lg8) n64Var2).r(true);
                                    }
                                    o8 o8Var6 = q38Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n64Var2.bringToFront();
                                    o8 o8Var7 = q38Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    l38 l38Var2 = q38Var2.r0;
                                    if (n64Var2 != null) {
                                        PointF K0 = q38Var2.K0(n64Var2);
                                        if (n64Var2 instanceof mbb) {
                                            n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                            mbbVar.setDelegate(q38Var2);
                                            l38Var2.addView(mbbVar);
                                            q38Var2.W();
                                            ktbVar = mbbVar;
                                        } else if (n64Var2 instanceof ktb) {
                                            ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                            ktbVar2.setDelegate(q38Var2);
                                            ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                            l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                            q38Var2.W();
                                            ktbVar = ktbVar2;
                                        }
                                        q38Var2.u0(ktbVar);
                                        q38Var2.x0(null, true);
                                        q38Var2.U(ktbVar);
                                    }
                                    o8 o8Var8 = q38Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X2, n0f.o(-2, 44));
                }
                if ((n64Var instanceof mbb) || (n64Var instanceof rw9) || (n64Var instanceof lg8) || (n64Var instanceof ta9)) {
                    TextView X3 = q38Var.X(4, fg6.M0(2131750643, null));
                    X3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ktb ktbVar;
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            q38 q38Var2 = q38Var;
                            switch (b2) {
                                case 0:
                                    if (n64Var2 instanceof rw9) {
                                        ajb ajbVar = ((oib) q38Var2).e2.d1;
                                        if (ajbVar != null) {
                                            ajbVar.B();
                                        }
                                    } else {
                                        q38Var2.v0(n64Var2);
                                    }
                                    o8 o8Var = q38Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    o8 o8Var2 = q38Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q38Var2.x0(n64Var2, true);
                                    q38Var2.i0();
                                    o8 o8Var3 = q38Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q38Var2.x0(null, true);
                                    q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                    o8 o8Var4 = q38Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q38Var2.x0(null, true);
                                    q38Var2.E0((gb6) n64Var2);
                                    o8 o8Var5 = q38Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n64Var2 instanceof mbb) {
                                        ((mbb) n64Var2).r(true);
                                    } else if (n64Var2 instanceof ta9) {
                                        ((ta9) n64Var2).r(true);
                                    } else if (n64Var2 instanceof rw9) {
                                        rw9 rw9Var = (rw9) n64Var2;
                                        rw9Var.t0 = !rw9Var.t0;
                                        rw9Var.invalidate();
                                    } else {
                                        ((lg8) n64Var2).r(true);
                                    }
                                    o8 o8Var6 = q38Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n64Var2.bringToFront();
                                    o8 o8Var7 = q38Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    l38 l38Var2 = q38Var2.r0;
                                    if (n64Var2 != null) {
                                        PointF K0 = q38Var2.K0(n64Var2);
                                        if (n64Var2 instanceof mbb) {
                                            n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                            mbbVar.setDelegate(q38Var2);
                                            l38Var2.addView(mbbVar);
                                            q38Var2.W();
                                            ktbVar = mbbVar;
                                        } else if (n64Var2 instanceof ktb) {
                                            ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                            ktbVar2.setDelegate(q38Var2);
                                            ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                            l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                            q38Var2.W();
                                            ktbVar = ktbVar2;
                                        }
                                        q38Var2.u0(ktbVar);
                                        q38Var2.x0(null, true);
                                        q38Var2.U(ktbVar);
                                    }
                                    o8 o8Var8 = q38Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(X3, n0f.o(-2, 44));
                }
                boolean z2 = n64Var instanceof lg8;
                if (l38Var.indexOfChild(n64Var) != l38Var.getChildCount() - 1 && !(n64Var instanceof ta9)) {
                    TextView textView3 = new TextView(q38Var.getContext());
                    qwb.X(textView3, svb.E8, dp5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(ul.o());
                    textView3.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fg6.M0(2131747350, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ktb ktbVar;
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            q38 q38Var2 = q38Var;
                            switch (b2) {
                                case 0:
                                    if (n64Var2 instanceof rw9) {
                                        ajb ajbVar = ((oib) q38Var2).e2.d1;
                                        if (ajbVar != null) {
                                            ajbVar.B();
                                        }
                                    } else {
                                        q38Var2.v0(n64Var2);
                                    }
                                    o8 o8Var = q38Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    o8 o8Var2 = q38Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q38Var2.x0(n64Var2, true);
                                    q38Var2.i0();
                                    o8 o8Var3 = q38Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q38Var2.x0(null, true);
                                    q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                    o8 o8Var4 = q38Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q38Var2.x0(null, true);
                                    q38Var2.E0((gb6) n64Var2);
                                    o8 o8Var5 = q38Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n64Var2 instanceof mbb) {
                                        ((mbb) n64Var2).r(true);
                                    } else if (n64Var2 instanceof ta9) {
                                        ((ta9) n64Var2).r(true);
                                    } else if (n64Var2 instanceof rw9) {
                                        rw9 rw9Var = (rw9) n64Var2;
                                        rw9Var.t0 = !rw9Var.t0;
                                        rw9Var.invalidate();
                                    } else {
                                        ((lg8) n64Var2).r(true);
                                    }
                                    o8 o8Var6 = q38Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n64Var2.bringToFront();
                                    o8 o8Var7 = q38Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    l38 l38Var2 = q38Var2.r0;
                                    if (n64Var2 != null) {
                                        PointF K0 = q38Var2.K0(n64Var2);
                                        if (n64Var2 instanceof mbb) {
                                            n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                            mbbVar.setDelegate(q38Var2);
                                            l38Var2.addView(mbbVar);
                                            q38Var2.W();
                                            ktbVar = mbbVar;
                                        } else if (n64Var2 instanceof ktb) {
                                            ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                            ktbVar2.setDelegate(q38Var2);
                                            ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                            l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                            q38Var2.W();
                                            ktbVar = ktbVar2;
                                        }
                                        q38Var2.u0(ktbVar);
                                        q38Var2.x0(null, true);
                                        q38Var2.U(ktbVar);
                                    }
                                    o8 o8Var8 = q38Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, n0f.o(-2, 44));
                } else if (!(n64Var instanceof qd1) && !z2 && !z && !(n64Var instanceof rw9) && !(n64Var instanceof ki6) && !(n64Var instanceof i5d) && !(n64Var instanceof gb6) && !(n64Var instanceof ta9)) {
                    TextView textView4 = new TextView(q38Var.getContext());
                    qwb.X(textView4, svb.E8, dp5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(ul.o());
                    textView4.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fg6.M0(2131747346, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            ktb ktbVar;
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            q38 q38Var2 = q38Var;
                            switch (b2) {
                                case 0:
                                    if (n64Var2 instanceof rw9) {
                                        ajb ajbVar = ((oib) q38Var2).e2.d1;
                                        if (ajbVar != null) {
                                            ajbVar.B();
                                        }
                                    } else {
                                        q38Var2.v0(n64Var2);
                                    }
                                    o8 o8Var = q38Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((ktb) n64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    o8 o8Var2 = q38Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    q38Var2.x0(n64Var2, true);
                                    q38Var2.i0();
                                    o8 o8Var3 = q38Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    q38Var2.x0(null, true);
                                    q38Var2.F0((ki6) n64Var2, new ff7(q38Var2, n64Var2, (byte) 5));
                                    o8 o8Var4 = q38Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    q38Var2.x0(null, true);
                                    q38Var2.E0((gb6) n64Var2);
                                    o8 o8Var5 = q38Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (n64Var2 instanceof mbb) {
                                        ((mbb) n64Var2).r(true);
                                    } else if (n64Var2 instanceof ta9) {
                                        ((ta9) n64Var2).r(true);
                                    } else if (n64Var2 instanceof rw9) {
                                        rw9 rw9Var = (rw9) n64Var2;
                                        rw9Var.t0 = !rw9Var.t0;
                                        rw9Var.invalidate();
                                    } else {
                                        ((lg8) n64Var2).r(true);
                                    }
                                    o8 o8Var6 = q38Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    n64Var2.bringToFront();
                                    o8 o8Var7 = q38Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    l38 l38Var2 = q38Var2.r0;
                                    if (n64Var2 != null) {
                                        PointF K0 = q38Var2.K0(n64Var2);
                                        if (n64Var2 instanceof mbb) {
                                            n64 mbbVar = new mbb(q38Var2.getContext(), (mbb) n64Var2, K0);
                                            mbbVar.setDelegate(q38Var2);
                                            l38Var2.addView(mbbVar);
                                            q38Var2.W();
                                            ktbVar = mbbVar;
                                        } else if (n64Var2 instanceof ktb) {
                                            ktb ktbVar2 = new ktb(q38Var2.getContext(), (ktb) n64Var2, K0);
                                            ktbVar2.setDelegate(q38Var2);
                                            ktbVar2.setMaxWidth(q38Var2.r1 - ul.M(32.0f));
                                            l38Var2.addView(ktbVar2, n0f.c(-2.0f, -2));
                                            q38Var2.W();
                                            ktbVar = ktbVar2;
                                        }
                                        q38Var2.u0(ktbVar);
                                        q38Var2.x0(null, true);
                                        q38Var2.U(ktbVar);
                                    }
                                    o8 o8Var8 = q38Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        q38Var2.h1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, n0f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = svb.i6;
                    int w0 = svb.w0(i5, dp5Var);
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
                    qwb.R(childAt, svb.a0(w0, i, i2, i3, i6), null, qwb.M(i5), dp5Var);
                }
                q38Var.i1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
