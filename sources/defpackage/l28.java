package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class l28 implements Runnable {
    public final byte a;
    public final j38 b;
    public final j64 c;

    public l28(j38 j38Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = j38Var;
        this.c = j64Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final j64 j64Var = this.c;
        final j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.D0(j64Var);
                return;
            default:
                e38 e38Var = j38Var.L0;
                u28 u28Var = j38Var.I1;
                xo5 xo5Var = j38Var.A1;
                LinearLayout linearLayout = new LinearLayout(j38Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = j64Var instanceof o87;
                if (!z) {
                    TextView textView = new TextView(j38Var.getContext());
                    jwb.X(textView, lvb.E8, xo5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(pl.o());
                    textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ag6.M0(2131747346, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            dtb dtbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var2);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    j38Var2.E0(j64Var2, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var2);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof dbb) {
                                        ((dbb) j64Var2).r(true);
                                    } else if (j64Var2 instanceof ka9) {
                                        ((ka9) j64Var2).r(true);
                                    } else if (j64Var2 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var2;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var2).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = j38Var2.R0(j64Var2);
                                        if (j64Var2 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            dtbVar = dbbVar;
                                        } else if (j64Var2 instanceof dtb) {
                                            dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                            dtbVar2.setDelegate(j38Var2);
                                            dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            dtbVar = dtbVar2;
                                        }
                                        j38Var2.C0(dtbVar);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(dtbVar);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, j0f.o(-2, 44));
                }
                if (j64Var instanceof dtb) {
                    TextView textView2 = new TextView(j38Var.getContext());
                    jwb.X(textView2, lvb.E8, xo5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(pl.o());
                    textView2.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((u28Var.c() && !u28Var.d) || j38Var.r2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(ag6.M0(2131747109, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                dtb dtbVar;
                                byte b2 = r3;
                                j64 j64Var2 = j64Var;
                                j38 j38Var2 = j38Var;
                                switch (b2) {
                                    case 0:
                                        if (j64Var2 instanceof gw9) {
                                            rib ribVar = ((fib) j38Var2).y2.d1;
                                            if (ribVar != null) {
                                                ribVar.B();
                                            }
                                        } else {
                                            j38Var2.D0(j64Var2);
                                        }
                                        n8 n8Var = j38Var2.B1;
                                        if (n8Var != null && n8Var.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                        }
                                        n8 n8Var2 = j38Var2.B1;
                                        if (n8Var2 != null && n8Var2.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        j38Var2.E0(j64Var2, true);
                                        j38Var2.q0();
                                        n8 n8Var3 = j38Var2.B1;
                                        if (n8Var3 != null && n8Var3.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        j38Var2.E0(null, true);
                                        j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                        n8 n8Var4 = j38Var2.B1;
                                        if (n8Var4 != null && n8Var4.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        j38Var2.E0(null, true);
                                        j38Var2.L0((bb6) j64Var2);
                                        n8 n8Var5 = j38Var2.B1;
                                        if (n8Var5 != null && n8Var5.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (j64Var2 instanceof dbb) {
                                            ((dbb) j64Var2).r(true);
                                        } else if (j64Var2 instanceof ka9) {
                                            ((ka9) j64Var2).r(true);
                                        } else if (j64Var2 instanceof gw9) {
                                            gw9 gw9Var = (gw9) j64Var2;
                                            gw9Var.t0 = !gw9Var.t0;
                                            gw9Var.invalidate();
                                        } else {
                                            ((eg8) j64Var2).r(true);
                                        }
                                        n8 n8Var6 = j38Var2.B1;
                                        if (n8Var6 != null && n8Var6.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        j64Var2.bringToFront();
                                        n8 n8Var7 = j38Var2.B1;
                                        if (n8Var7 != null && n8Var7.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        e38 e38Var2 = j38Var2.L0;
                                        if (j64Var2 != null) {
                                            PointF R0 = j38Var2.R0(j64Var2);
                                            if (j64Var2 instanceof dbb) {
                                                j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                                dbbVar.setDelegate(j38Var2);
                                                e38Var2.addView(dbbVar);
                                                j38Var2.e0();
                                                dtbVar = dbbVar;
                                            } else if (j64Var2 instanceof dtb) {
                                                dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                                dtbVar2.setDelegate(j38Var2);
                                                dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                                e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                                j38Var2.e0();
                                                dtbVar = dtbVar2;
                                            }
                                            j38Var2.C0(dtbVar);
                                            j38Var2.E0(null, true);
                                            j38Var2.c0(dtbVar);
                                        }
                                        n8 n8Var8 = j38Var2.B1;
                                        if (n8Var8 != null && n8Var8.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(ag6.M0(2131747344, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                dtb dtbVar;
                                byte b2 = r3;
                                j64 j64Var2 = j64Var;
                                j38 j38Var2 = j38Var;
                                switch (b2) {
                                    case 0:
                                        if (j64Var2 instanceof gw9) {
                                            rib ribVar = ((fib) j38Var2).y2.d1;
                                            if (ribVar != null) {
                                                ribVar.B();
                                            }
                                        } else {
                                            j38Var2.D0(j64Var2);
                                        }
                                        n8 n8Var = j38Var2.B1;
                                        if (n8Var != null && n8Var.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                        }
                                        n8 n8Var2 = j38Var2.B1;
                                        if (n8Var2 != null && n8Var2.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        j38Var2.E0(j64Var2, true);
                                        j38Var2.q0();
                                        n8 n8Var3 = j38Var2.B1;
                                        if (n8Var3 != null && n8Var3.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        j38Var2.E0(null, true);
                                        j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                        n8 n8Var4 = j38Var2.B1;
                                        if (n8Var4 != null && n8Var4.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        j38Var2.E0(null, true);
                                        j38Var2.L0((bb6) j64Var2);
                                        n8 n8Var5 = j38Var2.B1;
                                        if (n8Var5 != null && n8Var5.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (j64Var2 instanceof dbb) {
                                            ((dbb) j64Var2).r(true);
                                        } else if (j64Var2 instanceof ka9) {
                                            ((ka9) j64Var2).r(true);
                                        } else if (j64Var2 instanceof gw9) {
                                            gw9 gw9Var = (gw9) j64Var2;
                                            gw9Var.t0 = !gw9Var.t0;
                                            gw9Var.invalidate();
                                        } else {
                                            ((eg8) j64Var2).r(true);
                                        }
                                        n8 n8Var6 = j38Var2.B1;
                                        if (n8Var6 != null && n8Var6.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        j64Var2.bringToFront();
                                        n8 n8Var7 = j38Var2.B1;
                                        if (n8Var7 != null && n8Var7.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        e38 e38Var2 = j38Var2.L0;
                                        if (j64Var2 != null) {
                                            PointF R0 = j38Var2.R0(j64Var2);
                                            if (j64Var2 instanceof dbb) {
                                                j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                                dbbVar.setDelegate(j38Var2);
                                                e38Var2.addView(dbbVar);
                                                j38Var2.e0();
                                                dtbVar = dbbVar;
                                            } else if (j64Var2 instanceof dtb) {
                                                dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                                dtbVar2.setDelegate(j38Var2);
                                                dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                                e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                                j38Var2.e0();
                                                dtbVar = dtbVar2;
                                            }
                                            j38Var2.C0(dtbVar);
                                            j38Var2.E0(null, true);
                                            j38Var2.c0(dtbVar);
                                        }
                                        n8 n8Var8 = j38Var2.B1;
                                        if (n8Var8 != null && n8Var8.isShowing()) {
                                            j38Var2.B1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, j0f.o(-2, 44));
                } else if (j64Var instanceof fi6) {
                    TextView f0 = j38Var.f0(1, ag6.M0(2131747344, null));
                    f0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            dtb dtbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var2);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    j38Var2.E0(j64Var2, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var2);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof dbb) {
                                        ((dbb) j64Var2).r(true);
                                    } else if (j64Var2 instanceof ka9) {
                                        ((ka9) j64Var2).r(true);
                                    } else if (j64Var2 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var2;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var2).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = j38Var2.R0(j64Var2);
                                        if (j64Var2 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            dtbVar = dbbVar;
                                        } else if (j64Var2 instanceof dtb) {
                                            dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                            dtbVar2.setDelegate(j38Var2);
                                            dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            dtbVar = dtbVar2;
                                        }
                                        j38Var2.C0(dtbVar);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(dtbVar);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f0, j0f.o(-2, 44));
                } else if (j64Var instanceof bb6) {
                    TextView f02 = j38Var.f0(1, ag6.M0(2131747344, null));
                    f02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            dtb dtbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var2);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    j38Var2.E0(j64Var2, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var2);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof dbb) {
                                        ((dbb) j64Var2).r(true);
                                    } else if (j64Var2 instanceof ka9) {
                                        ((ka9) j64Var2).r(true);
                                    } else if (j64Var2 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var2;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var2).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = j38Var2.R0(j64Var2);
                                        if (j64Var2 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            dtbVar = dbbVar;
                                        } else if (j64Var2 instanceof dtb) {
                                            dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                            dtbVar2.setDelegate(j38Var2);
                                            dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            dtbVar = dtbVar2;
                                        }
                                        j38Var2.C0(dtbVar);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(dtbVar);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f02, j0f.o(-2, 44));
                }
                if ((j64Var instanceof dbb) || (j64Var instanceof gw9) || (j64Var instanceof eg8) || (j64Var instanceof ka9)) {
                    TextView f03 = j38Var.f0(4, ag6.M0(2131750642, null));
                    f03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            dtb dtbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var2);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    j38Var2.E0(j64Var2, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var2);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof dbb) {
                                        ((dbb) j64Var2).r(true);
                                    } else if (j64Var2 instanceof ka9) {
                                        ((ka9) j64Var2).r(true);
                                    } else if (j64Var2 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var2;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var2).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = j38Var2.R0(j64Var2);
                                        if (j64Var2 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            dtbVar = dbbVar;
                                        } else if (j64Var2 instanceof dtb) {
                                            dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                            dtbVar2.setDelegate(j38Var2);
                                            dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            dtbVar = dtbVar2;
                                        }
                                        j38Var2.C0(dtbVar);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(dtbVar);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(f03, j0f.o(-2, 44));
                }
                boolean z2 = j64Var instanceof eg8;
                if (e38Var.indexOfChild(j64Var) != e38Var.getChildCount() - 1 && !(j64Var instanceof ka9)) {
                    TextView textView3 = new TextView(j38Var.getContext());
                    jwb.X(textView3, lvb.E8, xo5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(pl.o());
                    textView3.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ag6.M0(2131747349, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            dtb dtbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var2);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    j38Var2.E0(j64Var2, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var2);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof dbb) {
                                        ((dbb) j64Var2).r(true);
                                    } else if (j64Var2 instanceof ka9) {
                                        ((ka9) j64Var2).r(true);
                                    } else if (j64Var2 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var2;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var2).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = j38Var2.R0(j64Var2);
                                        if (j64Var2 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            dtbVar = dbbVar;
                                        } else if (j64Var2 instanceof dtb) {
                                            dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                            dtbVar2.setDelegate(j38Var2);
                                            dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            dtbVar = dtbVar2;
                                        }
                                        j38Var2.C0(dtbVar);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(dtbVar);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, j0f.o(-2, 44));
                } else if (!(j64Var instanceof ld1) && !z2 && !z && !(j64Var instanceof gw9) && !(j64Var instanceof fi6) && !(j64Var instanceof b5d) && !(j64Var instanceof bb6) && !(j64Var instanceof ka9)) {
                    TextView textView4 = new TextView(j38Var.getContext());
                    jwb.X(textView4, lvb.E8, xo5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(pl.o());
                    textView4.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ag6.M0(2131747345, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            dtb dtbVar;
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            j38 j38Var2 = j38Var;
                            switch (b2) {
                                case 0:
                                    if (j64Var2 instanceof gw9) {
                                        rib ribVar = ((fib) j38Var2).y2.d1;
                                        if (ribVar != null) {
                                            ribVar.B();
                                        }
                                    } else {
                                        j38Var2.D0(j64Var2);
                                    }
                                    n8 n8Var = j38Var2.B1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((dtb) j64Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    n8 n8Var2 = j38Var2.B1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    j38Var2.E0(j64Var2, true);
                                    j38Var2.q0();
                                    n8 n8Var3 = j38Var2.B1;
                                    if (n8Var3 != null && n8Var3.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    j38Var2.E0(null, true);
                                    j38Var2.M0((fi6) j64Var2, new xe7(j38Var2, j64Var2, (byte) 5));
                                    n8 n8Var4 = j38Var2.B1;
                                    if (n8Var4 != null && n8Var4.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    j38Var2.E0(null, true);
                                    j38Var2.L0((bb6) j64Var2);
                                    n8 n8Var5 = j38Var2.B1;
                                    if (n8Var5 != null && n8Var5.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (j64Var2 instanceof dbb) {
                                        ((dbb) j64Var2).r(true);
                                    } else if (j64Var2 instanceof ka9) {
                                        ((ka9) j64Var2).r(true);
                                    } else if (j64Var2 instanceof gw9) {
                                        gw9 gw9Var = (gw9) j64Var2;
                                        gw9Var.t0 = !gw9Var.t0;
                                        gw9Var.invalidate();
                                    } else {
                                        ((eg8) j64Var2).r(true);
                                    }
                                    n8 n8Var6 = j38Var2.B1;
                                    if (n8Var6 != null && n8Var6.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    j64Var2.bringToFront();
                                    n8 n8Var7 = j38Var2.B1;
                                    if (n8Var7 != null && n8Var7.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    e38 e38Var2 = j38Var2.L0;
                                    if (j64Var2 != null) {
                                        PointF R0 = j38Var2.R0(j64Var2);
                                        if (j64Var2 instanceof dbb) {
                                            j64 dbbVar = new dbb(j38Var2.getContext(), (dbb) j64Var2, R0);
                                            dbbVar.setDelegate(j38Var2);
                                            e38Var2.addView(dbbVar);
                                            j38Var2.e0();
                                            dtbVar = dbbVar;
                                        } else if (j64Var2 instanceof dtb) {
                                            dtb dtbVar2 = new dtb(j38Var2.getContext(), (dtb) j64Var2, R0);
                                            dtbVar2.setDelegate(j38Var2);
                                            dtbVar2.setMaxWidth(j38Var2.L1 - pl.M(32.0f));
                                            e38Var2.addView(dtbVar2, j0f.c(-2.0f, -2));
                                            j38Var2.e0();
                                            dtbVar = dtbVar2;
                                        }
                                        j38Var2.C0(dtbVar);
                                        j38Var2.E0(null, true);
                                        j38Var2.c0(dtbVar);
                                    }
                                    n8 n8Var8 = j38Var2.B1;
                                    if (n8Var8 != null && n8Var8.isShowing()) {
                                        j38Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, j0f.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = lvb.i6;
                    int v0 = lvb.v0(i5, xo5Var);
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
                    jwb.R(childAt, lvb.a0(v0, i, i2, i3, i6), null, jwb.M(i5), xo5Var);
                }
                j38Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
