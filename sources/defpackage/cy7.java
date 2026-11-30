package defpackage;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cy7 implements Runnable {
    public final byte a;
    public final az7 b;
    public final q44 c;

    public cy7(az7 az7Var, q44 q44Var, byte b) {
        this.a = b;
        this.b = az7Var;
        this.c = q44Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        final q44 q44Var = this.c;
        final az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.B0(q44Var);
                return;
            default:
                vy7 vy7Var = az7Var.B0;
                ly7 ly7Var = az7Var.y1;
                tl5 tl5Var = az7Var.q1;
                LinearLayout linearLayout = new LinearLayout(az7Var.getContext());
                linearLayout.setOrientation(0);
                boolean z = q44Var instanceof i57;
                if (!z) {
                    TextView textView = new TextView(az7Var.getContext());
                    nrb.X(textView, pqb.E8, tl5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(gl.o());
                    textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(sc6.M0(2131747391, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hob hobVar;
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b2) {
                                case 0:
                                    if (q44Var2 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var2);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    az7Var2.C0(q44Var2, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var2);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (q44Var2 instanceof l6b) {
                                        ((l6b) q44Var2).r(true);
                                    } else if (q44Var2 instanceof a69) {
                                        ((a69) q44Var2).r(true);
                                    } else if (q44Var2 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var2;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var2).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    q44Var2.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var2 != null) {
                                        PointF P0 = az7Var2.P0(q44Var2);
                                        if (q44Var2 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            hobVar = l6bVar;
                                        } else if (q44Var2 instanceof hob) {
                                            hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                            hobVar2.setDelegate(az7Var2);
                                            hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            hobVar = hobVar2;
                                        }
                                        az7Var2.A0(hobVar);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(hobVar);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView, que.o(-2, 44));
                }
                if (q44Var instanceof hob) {
                    TextView textView2 = new TextView(az7Var.getContext());
                    nrb.X(textView2, pqb.E8, tl5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(gl.o());
                    textView2.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((ly7Var.c() && !ly7Var.d) || az7Var.h2 > 0) {
                        textView2.setTag(3);
                        textView2.setText(sc6.M0(2131747154, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                hob hobVar;
                                byte b2 = r3;
                                q44 q44Var2 = q44Var;
                                az7 az7Var2 = az7Var;
                                switch (b2) {
                                    case 0:
                                        if (q44Var2 instanceof zr9) {
                                            zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                            if (zdbVar != null) {
                                                zdbVar.B();
                                            }
                                        } else {
                                            az7Var2.B0(q44Var2);
                                        }
                                        m8 m8Var = az7Var2.r1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        m8 m8Var2 = az7Var2.r1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        az7Var2.C0(q44Var2, true);
                                        az7Var2.o0();
                                        m8 m8Var3 = az7Var2.r1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        az7Var2.C0(null, true);
                                        az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                        m8 m8Var4 = az7Var2.r1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        az7Var2.C0(null, true);
                                        az7Var2.J0((v76) q44Var2);
                                        m8 m8Var5 = az7Var2.r1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (q44Var2 instanceof l6b) {
                                            ((l6b) q44Var2).r(true);
                                        } else if (q44Var2 instanceof a69) {
                                            ((a69) q44Var2).r(true);
                                        } else if (q44Var2 instanceof zr9) {
                                            zr9 zr9Var = (zr9) q44Var2;
                                            zr9Var.t0 = !zr9Var.t0;
                                            zr9Var.invalidate();
                                        } else {
                                            ((vb8) q44Var2).r(true);
                                        }
                                        m8 m8Var6 = az7Var2.r1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        q44Var2.bringToFront();
                                        m8 m8Var7 = az7Var2.r1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        vy7 vy7Var2 = az7Var2.B0;
                                        if (q44Var2 != null) {
                                            PointF P0 = az7Var2.P0(q44Var2);
                                            if (q44Var2 instanceof l6b) {
                                                q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                                l6bVar.setDelegate(az7Var2);
                                                vy7Var2.addView(l6bVar);
                                                az7Var2.c0();
                                                hobVar = l6bVar;
                                            } else if (q44Var2 instanceof hob) {
                                                hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                                hobVar2.setDelegate(az7Var2);
                                                hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                                vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                                az7Var2.c0();
                                                hobVar = hobVar2;
                                            }
                                            az7Var2.A0(hobVar);
                                            az7Var2.C0(null, true);
                                            az7Var2.a0(hobVar);
                                        }
                                        m8 m8Var8 = az7Var2.r1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(1);
                        textView2.setText(sc6.M0(2131747389, null));
                        textView2.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public final void onClick(View view) {
                                hob hobVar;
                                byte b2 = r3;
                                q44 q44Var2 = q44Var;
                                az7 az7Var2 = az7Var;
                                switch (b2) {
                                    case 0:
                                        if (q44Var2 instanceof zr9) {
                                            zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                            if (zdbVar != null) {
                                                zdbVar.B();
                                            }
                                        } else {
                                            az7Var2.B0(q44Var2);
                                        }
                                        m8 m8Var = az7Var2.r1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        try {
                                            ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        m8 m8Var2 = az7Var2.r1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        az7Var2.C0(q44Var2, true);
                                        az7Var2.o0();
                                        m8 m8Var3 = az7Var2.r1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 3:
                                        az7Var2.C0(null, true);
                                        az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                        m8 m8Var4 = az7Var2.r1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 4:
                                        az7Var2.C0(null, true);
                                        az7Var2.J0((v76) q44Var2);
                                        m8 m8Var5 = az7Var2.r1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 5:
                                        if (q44Var2 instanceof l6b) {
                                            ((l6b) q44Var2).r(true);
                                        } else if (q44Var2 instanceof a69) {
                                            ((a69) q44Var2).r(true);
                                        } else if (q44Var2 instanceof zr9) {
                                            zr9 zr9Var = (zr9) q44Var2;
                                            zr9Var.t0 = !zr9Var.t0;
                                            zr9Var.invalidate();
                                        } else {
                                            ((vb8) q44Var2).r(true);
                                        }
                                        m8 m8Var6 = az7Var2.r1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    case 6:
                                        q44Var2.bringToFront();
                                        m8 m8Var7 = az7Var2.r1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                    default:
                                        vy7 vy7Var2 = az7Var2.B0;
                                        if (q44Var2 != null) {
                                            PointF P0 = az7Var2.P0(q44Var2);
                                            if (q44Var2 instanceof l6b) {
                                                q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                                l6bVar.setDelegate(az7Var2);
                                                vy7Var2.addView(l6bVar);
                                                az7Var2.c0();
                                                hobVar = l6bVar;
                                            } else if (q44Var2 instanceof hob) {
                                                hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                                hobVar2.setDelegate(az7Var2);
                                                hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                                vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                                az7Var2.c0();
                                                hobVar = hobVar2;
                                            }
                                            az7Var2.A0(hobVar);
                                            az7Var2.C0(null, true);
                                            az7Var2.a0(hobVar);
                                        }
                                        m8 m8Var8 = az7Var2.r1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            az7Var2.r1.d(true);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, que.o(-2, 44));
                } else if (q44Var instanceof xe6) {
                    TextView d0 = az7Var.d0(1, sc6.M0(2131747389, null));
                    d0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hob hobVar;
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b2) {
                                case 0:
                                    if (q44Var2 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var2);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    az7Var2.C0(q44Var2, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var2);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (q44Var2 instanceof l6b) {
                                        ((l6b) q44Var2).r(true);
                                    } else if (q44Var2 instanceof a69) {
                                        ((a69) q44Var2).r(true);
                                    } else if (q44Var2 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var2;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var2).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    q44Var2.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var2 != null) {
                                        PointF P0 = az7Var2.P0(q44Var2);
                                        if (q44Var2 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            hobVar = l6bVar;
                                        } else if (q44Var2 instanceof hob) {
                                            hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                            hobVar2.setDelegate(az7Var2);
                                            hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            hobVar = hobVar2;
                                        }
                                        az7Var2.A0(hobVar);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(hobVar);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d0, que.o(-2, 44));
                } else if (q44Var instanceof v76) {
                    TextView d02 = az7Var.d0(1, sc6.M0(2131747389, null));
                    d02.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hob hobVar;
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b2) {
                                case 0:
                                    if (q44Var2 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var2);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    az7Var2.C0(q44Var2, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var2);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (q44Var2 instanceof l6b) {
                                        ((l6b) q44Var2).r(true);
                                    } else if (q44Var2 instanceof a69) {
                                        ((a69) q44Var2).r(true);
                                    } else if (q44Var2 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var2;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var2).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    q44Var2.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var2 != null) {
                                        PointF P0 = az7Var2.P0(q44Var2);
                                        if (q44Var2 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            hobVar = l6bVar;
                                        } else if (q44Var2 instanceof hob) {
                                            hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                            hobVar2.setDelegate(az7Var2);
                                            hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            hobVar = hobVar2;
                                        }
                                        az7Var2.A0(hobVar);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(hobVar);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d02, que.o(-2, 44));
                }
                if ((q44Var instanceof l6b) || (q44Var instanceof zr9) || (q44Var instanceof vb8) || (q44Var instanceof a69)) {
                    TextView d03 = az7Var.d0(4, sc6.M0(2131750642, null));
                    d03.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hob hobVar;
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b2) {
                                case 0:
                                    if (q44Var2 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var2);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    az7Var2.C0(q44Var2, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var2);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (q44Var2 instanceof l6b) {
                                        ((l6b) q44Var2).r(true);
                                    } else if (q44Var2 instanceof a69) {
                                        ((a69) q44Var2).r(true);
                                    } else if (q44Var2 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var2;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var2).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    q44Var2.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var2 != null) {
                                        PointF P0 = az7Var2.P0(q44Var2);
                                        if (q44Var2 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            hobVar = l6bVar;
                                        } else if (q44Var2 instanceof hob) {
                                            hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                            hobVar2.setDelegate(az7Var2);
                                            hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            hobVar = hobVar2;
                                        }
                                        az7Var2.A0(hobVar);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(hobVar);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(d03, que.o(-2, 44));
                }
                boolean z2 = q44Var instanceof vb8;
                if (vy7Var.indexOfChild(q44Var) != vy7Var.getChildCount() - 1 && !(q44Var instanceof a69)) {
                    TextView textView3 = new TextView(az7Var.getContext());
                    nrb.X(textView3, pqb.E8, tl5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(gl.o());
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(sc6.M0(2131747394, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hob hobVar;
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b2) {
                                case 0:
                                    if (q44Var2 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var2);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    az7Var2.C0(q44Var2, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var2);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (q44Var2 instanceof l6b) {
                                        ((l6b) q44Var2).r(true);
                                    } else if (q44Var2 instanceof a69) {
                                        ((a69) q44Var2).r(true);
                                    } else if (q44Var2 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var2;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var2).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    q44Var2.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var2 != null) {
                                        PointF P0 = az7Var2.P0(q44Var2);
                                        if (q44Var2 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            hobVar = l6bVar;
                                        } else if (q44Var2 instanceof hob) {
                                            hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                            hobVar2.setDelegate(az7Var2);
                                            hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            hobVar = hobVar2;
                                        }
                                        az7Var2.A0(hobVar);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(hobVar);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, que.o(-2, 44));
                } else if (!(q44Var instanceof mc1) && !z2 && !z && !(q44Var instanceof zr9) && !(q44Var instanceof xe6) && !(q44Var instanceof tzc) && !(q44Var instanceof v76) && !(q44Var instanceof a69)) {
                    TextView textView4 = new TextView(az7Var.getContext());
                    nrb.X(textView4, pqb.E8, tl5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(gl.o());
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(sc6.M0(2131747390, "PaintDuplicate"));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            hob hobVar;
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            az7 az7Var2 = az7Var;
                            switch (b2) {
                                case 0:
                                    if (q44Var2 instanceof zr9) {
                                        zdb zdbVar = ((ndb) az7Var2).o2.d1;
                                        if (zdbVar != null) {
                                            zdbVar.B();
                                        }
                                    } else {
                                        az7Var2.B0(q44Var2);
                                    }
                                    m8 m8Var = az7Var2.r1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 1:
                                    try {
                                        ((hob) q44Var2).getEditText().onTextContextMenuItem(16908337);
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    m8 m8Var2 = az7Var2.r1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 2:
                                    az7Var2.C0(q44Var2, true);
                                    az7Var2.o0();
                                    m8 m8Var3 = az7Var2.r1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 3:
                                    az7Var2.C0(null, true);
                                    az7Var2.K0((xe6) q44Var2, new qb7(az7Var2, q44Var2, (byte) 4));
                                    m8 m8Var4 = az7Var2.r1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 4:
                                    az7Var2.C0(null, true);
                                    az7Var2.J0((v76) q44Var2);
                                    m8 m8Var5 = az7Var2.r1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 5:
                                    if (q44Var2 instanceof l6b) {
                                        ((l6b) q44Var2).r(true);
                                    } else if (q44Var2 instanceof a69) {
                                        ((a69) q44Var2).r(true);
                                    } else if (q44Var2 instanceof zr9) {
                                        zr9 zr9Var = (zr9) q44Var2;
                                        zr9Var.t0 = !zr9Var.t0;
                                        zr9Var.invalidate();
                                    } else {
                                        ((vb8) q44Var2).r(true);
                                    }
                                    m8 m8Var6 = az7Var2.r1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                case 6:
                                    q44Var2.bringToFront();
                                    m8 m8Var7 = az7Var2.r1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    vy7 vy7Var2 = az7Var2.B0;
                                    if (q44Var2 != null) {
                                        PointF P0 = az7Var2.P0(q44Var2);
                                        if (q44Var2 instanceof l6b) {
                                            q44 l6bVar = new l6b(az7Var2.getContext(), (l6b) q44Var2, P0);
                                            l6bVar.setDelegate(az7Var2);
                                            vy7Var2.addView(l6bVar);
                                            az7Var2.c0();
                                            hobVar = l6bVar;
                                        } else if (q44Var2 instanceof hob) {
                                            hob hobVar2 = new hob(az7Var2.getContext(), (hob) q44Var2, P0);
                                            hobVar2.setDelegate(az7Var2);
                                            hobVar2.setMaxWidth(az7Var2.B1 - gl.M(32.0f));
                                            vy7Var2.addView(hobVar2, que.c(-2.0f, -2));
                                            az7Var2.c0();
                                            hobVar = hobVar2;
                                        }
                                        az7Var2.A0(hobVar);
                                        az7Var2.C0(null, true);
                                        az7Var2.a0(hobVar);
                                    }
                                    m8 m8Var8 = az7Var2.r1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        az7Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView4, que.o(-2, 44));
                }
                for (int i4 = 0; i4 < linearLayout.getChildCount(); i4++) {
                    View childAt = linearLayout.getChildAt(i4);
                    int i5 = pqb.i6;
                    int v0 = pqb.v0(i5, tl5Var);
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
                    nrb.R(childAt, pqb.a0(v0, i, i2, i3, i6), null, nrb.M(i5), tl5Var);
                }
                az7Var.s1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
